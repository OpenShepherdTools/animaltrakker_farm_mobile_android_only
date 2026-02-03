package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

import android.content.Context
import android.os.Binder
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.takeAs
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.LogType
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.DrafterSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.DrafterSettingsPreferences
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.Connection
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionManager
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.DisconnectReason
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.scan
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus

class ReaderDeviceBinder(
    context: Context,
    private val coroutineScope: CoroutineScope
) : Binder(), ReaderDevice {

    companion object {
        private const val READ_BUFFER_SIZE = 256

        private val HEX_FORMAT = HexFormat {
            upperCase = true
            number {
                prefix = "0x"
                removeLeadingZeros = false
            }
            bytes {
                bytesPerGroup = 1
                groupSeparator = "."
            }
        }
    }

    interface ControlState {
        val version: PropState<String>
        val canQueryVersion: Boolean
        val mode: PropState<Mode>
        val canQueryMode: Boolean
        val canChangeMode: Boolean
        val lastEID: String?
    }

    private enum class Command {
        QUERY_VERSION,
        QUERY_MODE,
        CHANGE_MODE
    }

    private data class Initialization(
        val hasRequestedVersion: Boolean = false,
        val hasReceivedVersion: Boolean = false,
        val hasRequestedMode: Boolean = false,
        val hasReceivedMode: Boolean = false
    ) {
        val isInitialized: Boolean by lazy {
            isVersionInitialized && isModeInitialized
        }

        val isVersionInitialized by lazy {
            hasRequestedVersion && hasReceivedVersion
        }

        val isModeInitialized by lazy {
            hasRequestedMode && hasReceivedMode
        }
    }

    private data object DisconnectedControlState : ControlState {
        override val version: PropState<String> = PropState(prop = null)
        override val canQueryVersion: Boolean = false
        override val mode: PropState<Mode> = PropState(prop = null)
        override val canQueryMode: Boolean = false
        override val canChangeMode: Boolean = false
        override val lastEID: String? = null
    }

    private data class ConnectedControlState(
        val initialization: Initialization = Initialization(),
        override val version: PropState<String> = PropState(prop = null),
        override val canQueryVersion: Boolean = false,
        override val mode: PropState<Mode> = PropState(prop = null),
        override val canQueryMode: Boolean = false,
        override val canChangeMode: Boolean = false,
        override val lastEID: String? = null,
        val pendingCommand: Command? = null
    ) : ControlState {
        val isAcceptingCommands = initialization.isInitialized && pendingCommand == null
    }

    private sealed interface ControlEvent {
        data object Initialize : ControlEvent
        data class MessageReceived(val received: Received.Message) : ControlEvent
        data object RequestTimeout : ControlEvent
        data object QueryVersion : ControlEvent
        data object QueryMode : ControlEvent
        data class ChangeMode(val mode: Mode) : ControlEvent
    }

    private var isRunning = false

    private val drafterSettings: DrafterSettings = DrafterSettingsPreferences(context)

    private val logRepository = DeviceLogRepositoryImpl.getInstance(context)

    private var connectionMonitorJob: Job? = null

    private val containmentDispatcher = Dispatchers.Default.limitedParallelism(1)
    private val writeLogDispatcher = Dispatchers.IO.limitedParallelism(1)

    private val connectionManager = ConnectionManager.create(
        context,
        drafterSettings.readerMacAddress,
        coroutineScope,
        containmentDispatcher
    )

    fun start() {
        if (!isRunning) {
            connectionManager.start()
            connectionMonitorJob = monitorConnectionState()
            isRunning = true
        }
    }

    fun stop() {
        if (isRunning) {
            connectionManager.stop()
            connectionMonitorJob?.cancel()
            connectionMonitorJob = null
            isRunning = false
        }
    }

    private val controlState = MutableStateFlow<ControlState>(DisconnectedControlState)

    private val triggerQueryVersion = MutableSharedFlow<ControlEvent.QueryVersion>()
    private val triggerQueryMode = MutableSharedFlow<ControlEvent.QueryMode>()
    private val triggerChangeMode = MutableSharedFlow<ControlEvent.ChangeMode>()

    override val connectionState: StateFlow<ConnectionState>
        get() = connectionManager.state

    override val version: StateFlow<PropState<String>> = controlState.map { it.version }
            .stateIn(coroutineScope, SharingStarted.Lazily, PropState(prop = null))

    override val canQueryVersion: StateFlow<Boolean> = controlState.map { it.canQueryVersion }
        .stateIn(coroutineScope, SharingStarted.Lazily, false)

    override val mode: StateFlow<PropState<Mode>> = controlState.map { it.mode }
        .stateIn(coroutineScope, SharingStarted.Lazily, PropState(prop = null))

    override val canQueryMode: StateFlow<Boolean> = controlState.map { it.canQueryMode }
        .stateIn(coroutineScope, SharingStarted.Lazily, false)

    override val canChangeMode: StateFlow<Boolean> = controlState.map { it.canChangeMode }
        .stateIn(coroutineScope, SharingStarted.Lazily, false)

    override val lastEID: StateFlow<String?> = controlState.map { it.lastEID }
        .stateIn(coroutineScope, SharingStarted.Lazily, null)

    override fun queryVersion() {
        coroutineScope.launch {
            triggerQueryVersion.emit(ControlEvent.QueryVersion)
        }
    }

    override fun queryMode() {
        coroutineScope.launch {
            triggerQueryMode.emit(ControlEvent.QueryMode)
        }
    }

    override fun changeMode(mode: Mode) {
        coroutineScope.launch {
            triggerChangeMode.emit(ControlEvent.ChangeMode(mode))
        }
    }

    override fun reconnect() {
        connectionManager.requestReconnect()
    }

    private fun monitorConnectionState(): Job {
        return connectionManager.state
            .logConnectionStateChanges()
            .monitorControlState()
            .onEach { newState -> controlState.update { newState } }
            .launchIn(coroutineScope + containmentDispatcher)
    }

    private fun Flow<ConnectionState>.logConnectionStateChanges(): Flow<ConnectionState> {
        return onEach {
            val logMessage = when (it) {
                is ConnectionState.Stopped -> "Host Service Stopped"
                is ConnectionState.Disconnected -> "Disconnected - " + when (it.reason) {
                    DisconnectReason.MissingPermission -> "Bluetooth Permission Missing"
                    DisconnectReason.BluetoothDisabled -> "Bluetooth Disabled"
                    DisconnectReason.ConnectionFailed -> "Connection Attempt Failed"
                    DisconnectReason.NoMacAddress -> "Unconfigured Device"
                    DisconnectReason.ConfigurationChange -> "Device Configuration Changed"
                    DisconnectReason.ReconnectRequested -> "Reconnect Requested"
                }

                is ConnectionState.Connected -> "Connected to ${it.connection.macAddress}"
                is ConnectionState.Connecting -> "Connecting to ${it.macAddress}"
            }
            writeToLog(LogType.INFO, logMessage)
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun Flow<ConnectionState>.monitorControlState(): Flow<ControlState> {
        return flatMapLatest { connectionState ->
            when (connectionState) {
                is ConnectionState.Connected -> {
                    val triggerQueryVersion = triggerQueryVersion.filter {
                        controlState.value.takeAs<ConnectedControlState>()?.isAcceptingCommands ?: false
                    }
                    val triggerQueryMode = triggerQueryMode.filter {
                        controlState.value.takeAs<ConnectedControlState>()?.isAcceptingCommands ?: false
                    }
                    val triggerChangeMode = triggerChangeMode.filter {
                        controlState.value.takeAs<ConnectedControlState>()?.isAcceptingCommands ?: false
                    }
                    val controlEventFlow = merge(
                        triggerQueryVersion,
                        triggerQueryMode,
                        triggerChangeMode,
                        triggerChangeMode,
                        handleConnection(connectionState.connection)
                            .map { ControlEvent.MessageReceived(it) },
                    )
                    reduceControlState(connectionState.connection, controlEventFlow)
                }
                else -> flowOf(DisconnectedControlState)
            }
        }
    }

    private fun reduceControlState(connection: Connection, controlEvents: Flow<ControlEvent>): Flow<ConnectedControlState> {
        return controlEvents.onStart { emit(ControlEvent.Initialize) }
            .scan(ConnectedControlState(canChangeMode = false, canQueryVersion = false)) { currentState, event ->
                when (event) {
                    is ControlEvent.Initialize -> {
                        if (!currentState.initialization.isInitialized) {
                            if (!currentState.initialization.hasRequestedVersion) {
                                sendMessage(connection, Protocol.CMD_GET_VERSION)
                                currentState.copy(
                                    initialization = currentState.initialization.copy(hasRequestedVersion = true),
                                    version = currentState.version.copy(isLoading = true, inError = false),
                                    pendingCommand = Command.QUERY_VERSION
                                )
                            } else if (currentState.initialization.hasReceivedVersion &&
                                currentState.initialization.hasRequestedMode) {
                                sendMessage(connection, Protocol.CMD_GET_MODE)
                                currentState.copy(
                                    initialization = currentState.initialization.copy(hasRequestedMode = true),
                                    mode = currentState.mode.copy(isLoading = true, inError = false),
                                    pendingCommand = Command.QUERY_MODE
                                )
                            } else {
                                currentState
                            }
                        } else {
                            currentState
                        }
                    }
                    is ControlEvent.QueryVersion -> {
                        if (currentState.isAcceptingCommands) {
                            sendMessage(connection, Protocol.CMD_GET_VERSION)
                            currentState.copy(
                                version = currentState.version.copy(isLoading = true),
                                canQueryVersion = false,
                                pendingCommand = Command.QUERY_VERSION
                            )
                        } else {
                            currentState
                        }
                    }
                    is ControlEvent.QueryMode -> {
                        if (currentState.isAcceptingCommands) {
                            sendMessage(connection, Protocol.CMD_GET_MODE)
                            currentState.copy(
                                mode = currentState.mode.copy(isLoading = true),
                                canQueryMode = false,
                                pendingCommand = Command.QUERY_MODE
                            )
                        } else {
                            currentState
                        }
                    }
                    is ControlEvent.ChangeMode -> {
                        if (currentState.isAcceptingCommands) {
                            sendMessage(connection, Protocol.CMD_GET_MODE)
                            currentState.copy(
                                mode = currentState.mode.copy(isLoading = true),
                                canChangeMode = false,
                                pendingCommand = Command.CHANGE_MODE
                            )
                        } else {
                            currentState
                        }
                    }
                    is ControlEvent.MessageReceived -> {
                        val received = event.received
                        when (val ack = received.command) {
                            Protocol.BYTE_ACK, Protocol.BYTE_NAK -> {
                                val isSuccess = ack == Protocol.BYTE_ACK
                                val data = received.data()
                                val command = received.data()[0]
                                when (command) {
                                    Protocol.BYTE_CMD_GET_VERSION -> {
                                        if (!isSuccess) {
                                            writeToLog(LogType.ERROR, "NAK when querying version.")
                                        }
                                        currentState.copy(
                                            initialization = currentState.initialization.copy(
                                                hasReceivedVersion = true
                                            ),
                                            version = PropState(
                                                prop = if (isSuccess)
                                                    data.sliceArray(1 until data.size - 1)
                                                        .toString(Charsets.US_ASCII) else null,
                                                isLoading = false,
                                                inError = !isSuccess
                                            ),
                                            canQueryVersion = true,
                                            pendingCommand = null
                                        )
                                    }
                                    Protocol.BYTE_CMD_GET_CONFIG -> {
                                        if (!isSuccess) {
                                            writeToLog(LogType.ERROR, "NAK when querying mode.")
                                        }
                                        currentState.copy(
                                            initialization = currentState.initialization.copy(
                                                hasReceivedMode = true
                                            ),
                                            mode = PropState(
                                                prop = if (isSuccess) Mode.fromConfigRegister(
                                                    event.received.data()[1]
                                                ) else null,
                                                isLoading = false,
                                                inError = !isSuccess
                                            ),
                                            canQueryMode = true,
                                            pendingCommand = null
                                        )
                                    }
                                    Protocol.BYTE_CMD_SET_CONFIG -> {
                                        if (isSuccess) {
                                            sendMessage(connection, Protocol.CMD_GET_MODE)
                                            currentState.copy(
                                                mode = currentState.mode.copy(
                                                    isLoading = false,
                                                    inError = false
                                                ),
                                                canChangeMode = true,
                                                canQueryMode = false,
                                                pendingCommand = Command.QUERY_MODE
                                            )
                                        } else {
                                            writeToLog(LogType.ERROR, "NAK when setting mode.")
                                            currentState.copy(
                                                mode = PropState(
                                                    prop = null,
                                                    isLoading = false,
                                                    inError = true
                                                ),
                                                canChangeMode = true,
                                                pendingCommand = null
                                            )
                                        }
                                    }
                                    else -> currentState
                                }
                            }
                            else -> currentState
                        }
                    }
                    is ControlEvent.RequestTimeout -> {
                        currentState
                    }
                }
            }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun handleConnection(connection: Connection): Flow<Received.Message> {
        return Protocol.messageParser(readDataPacketsFrom(connection))
            .onEach { message -> handleMessage(message) }
            .filterIsInstance<Received.Message>()
    }

    private suspend fun handleMessage(message: Received) {
        val tag = when (message) {
            is Received.Message -> "MESSAGE(CRC:${if (message.isCrcValid) "VALID" else "INVALID"})"
            is Received.Slop -> "SLOP"
        }
        writeToLog(
            type = LogType.RECEIVED,
            message = "$tag : ${message.contents().toHexString(HEX_FORMAT)}"
        )
    }

    private fun readDataPacketsFrom(connection: Connection) = flow {
        while (true) {
            val buffer = ByteArray(READ_BUFFER_SIZE)
            when (val result = connection.read(buffer)) {
                is Result.Success -> {
                    val read = result.data
                    if (0 < read) {
                        emit(Partial(buffer, read))
                    }
                }

                is Result.Failure -> {
                    writeToLog(
                        type = LogType.ERROR,
                        message = "Failed to receive message, reconnect requested"
                    )
                    connection.reconnect()
                    break
                }
            }
        }
    }

    private suspend fun sendMessage(connection: Connection, message: ByteArray): Result<Unit, Connection.Error> {
        val result = connection.write(message)
        when (result) {
            is Result.Success -> {
                writeToLog(LogType.SENT, message.toHexString(HEX_FORMAT))
            }
            is Result.Failure -> {
                writeToLog(
                    type = LogType.ERROR,
                    message = "Failed to send message, reconnect requested: \"${message.toHexString(HEX_FORMAT)}\""
                )
                connection.reconnect()
            }
        }
        return result
    }

    private suspend fun writeToLog(type: LogType, message: String) {
        logRepository.insertLog(ReaderDevice.DEVICE_NAME, type, message, writeLogDispatcher)
    }
}
