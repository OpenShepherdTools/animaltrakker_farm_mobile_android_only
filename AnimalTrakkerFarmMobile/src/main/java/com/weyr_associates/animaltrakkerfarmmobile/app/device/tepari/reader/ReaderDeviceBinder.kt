package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

import android.content.Context
import android.os.Binder
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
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
import kotlinx.coroutines.flow.asSharedFlow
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

        private const val NUM_DIGITS_EID_PREFIX = 3
        private const val NUM_DIGITS_EID_NUMBER = 12
    }

    private enum class Command {
        QUERY_VERSION,
        QUERY_MODE,
        CHANGE_MODE,
        CAPTURE_EID,
    }

    interface ControlState {
        val version: PropState<String>
        val mode: PropState<Mode>
        val lastEID: String?
    }

    private enum class InitializationStep {
        MODE,
        FORMAT,
        EID_TIMEOUT
    }

    private data class Initializing(
        val step: InitializationStep
    ) : ControlState {
        override val version: PropState<String> = PropState(prop = null)
        override val mode: PropState<Mode> = PropState(prop = null)
        override val lastEID: String? = null
    }

    private data object DisconnectedControlState : ControlState {
        override val version: PropState<String> = PropState(prop = null)
        override val mode: PropState<Mode> = PropState(prop = null)
        override val lastEID: String? = null
    }

    private data class ConnectedControlState(
        override val version: PropState<String> = PropState(prop = null),
        override val mode: PropState<Mode> = PropState(prop = null),
        override val lastEID: String? = null,
        val pendingCommand: Command? = null
    ) : ControlState

    private sealed interface ControlEvent {
        data class MessageReceived(val received: Received.Message) : ControlEvent
        data object RequestTimeout : ControlEvent
        data object QueryVersion : ControlEvent
        data object QueryMode : ControlEvent
        data class ChangeMode(val mode: Mode) : ControlEvent
        data object CaptureEid : ControlEvent
    }

    private var isRunning = false

    private val drafterSettings: DrafterSettings = DrafterSettingsPreferences(context)

    private val eidTimeout = drafterSettings.readerEIDTimeoutMillis
        .stateIn(coroutineScope, SharingStarted.Lazily, ReaderDevice.DEFAULT_EID_TIMEOUT_MS)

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
    private val triggerCaptureEid = MutableSharedFlow<ControlEvent.CaptureEid>()

    override val connectionState: StateFlow<ConnectionState>
        get() = connectionManager.state

    private val _events = MutableSharedFlow<ReaderEvent>()
    override val events = _events.asSharedFlow()

    override val version: StateFlow<PropState<String>> = controlState.map { it.version }
            .stateIn(coroutineScope, SharingStarted.Lazily, PropState(prop = null))

    override val mode: StateFlow<PropState<Mode>> = controlState.map { it.mode }
        .stateIn(coroutineScope, SharingStarted.Lazily, PropState(prop = null))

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

    override fun captureEID() {
        coroutineScope.launch {
            triggerCaptureEid.emit(ControlEvent.CaptureEid)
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
        var hasLoggedConnecting = false
        return onEach {
            val shouldLog = it !is ConnectionState.Connecting &&
                    (it !is ConnectionState.Disconnected || it.reason != DisconnectReason.ConnectionFailed) ||
                    (it is ConnectionState.Connecting && !hasLoggedConnecting)

            if (shouldLog) {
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
                when {
                    it is ConnectionState.Connecting -> { hasLoggedConnecting = true }
                    it !is ConnectionState.Disconnected ||
                        it.reason != DisconnectReason.ConnectionFailed -> { hasLoggedConnecting = false }
                    else -> Unit
                }
                writeToLog(LogType.INFO, logMessage)
            }
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun Flow<ConnectionState>.monitorControlState(): Flow<ControlState> {
        return flatMapLatest { connectionState ->
            when (connectionState) {
                is ConnectionState.Connected -> {
                    val controlEventFlow = merge(
                        triggerQueryVersion,
                        triggerQueryMode,
                        triggerChangeMode,
                        triggerCaptureEid,
                        handleConnection(connectionState.connection)
                            .map { ControlEvent.MessageReceived(it) },
                    )
                    reduceControlState(connectionState.connection, controlEventFlow)
                }
                else -> flowOf(DisconnectedControlState)
            }
        }
    }

    private fun reduceControlState(connection: Connection, controlEvents: Flow<ControlEvent>): Flow<ControlState> {
        return controlEvents.scan<ControlEvent, ControlState>(Initializing(step = InitializationStep.MODE)) { currentState, event ->
            when (currentState) {
                //When initializing we do not process events other than received messages
                is Initializing if event is ControlEvent.MessageReceived -> {
                    handleInitializationEvents(connection, currentState, event.received)
                }
                is ConnectedControlState -> {
                    handleConnectedEvents(connection, currentState, event)
                }
                else -> currentState
            }
        }.onStart {
            sendMessage(connection, Protocol.makeSetModeCommand(Mode.SLAVE_REQUEST))
        }
    }

    private suspend fun handleInitializationEvents(connection: Connection, state: Initializing, message: Received.Message): ControlState {
        // We are initializing, we are only interested in ACK and NAK to commands we have sent.
        if (message.command != Protocol.BYTE_ACK && message.command != Protocol.BYTE_NAK) {
            return state
        }
        val isAck = message.command == Protocol.BYTE_ACK
        val reqCommand = message.data()[0] // Possibly code for command we sent.

        when (state.step) {
            InitializationStep.MODE if reqCommand == Protocol.BYTE_CMD_SET_CONFIG -> {
                if (isAck) {
                    sendMessage(connection, Protocol.makeSetFormatToFramedEID())
                    return Initializing(step = InitializationStep.FORMAT)
                } else {
                    writeToLog(
                        LogType.ERROR,
                        "Received NAK when attempting to initialize mode: ${message.payload().toHexString(HEX_FORMAT)}"
                    )
                }
            }
            InitializationStep.FORMAT if reqCommand == Protocol.BYTE_CMD_SET_CONFIG -> {
                if (isAck) {
                    sendMessage(connection, Protocol.makeSetEIDTimeout(eidTimeout.value))
                    return Initializing(step = InitializationStep.EID_TIMEOUT)
                } else {
                    writeToLog(
                        LogType.ERROR,
                        "Received NAK when attempting to initialize eid format: ${message.payload().toHexString(HEX_FORMAT)}"
                    )
                }
            }
            InitializationStep.EID_TIMEOUT if reqCommand == Protocol.BYTE_CMD_SET_CONFIG -> {
                if (isAck) {
                    return ConnectedControlState()
                } else {
                    writeToLog(
                        LogType.ERROR,
                        "Received NAK when attempting to initialize eid timeout: ${message.payload().toHexString(HEX_FORMAT)}"
                    )
                }
            }
            else -> return state
        }
        return state
    }

    private suspend fun handleConnectedEvents(connection: Connection, state: ConnectedControlState, event: ControlEvent): ControlState {
        return when (event) {
            is ControlEvent.QueryVersion -> {
                sendMessage(connection, Protocol.CMD_GET_VERSION)
                state.copy(
                    version = state.version.copy(isLoading = true),
                    pendingCommand = Command.QUERY_VERSION
                )
            }
            is ControlEvent.QueryMode -> {
                sendMessage(connection, Protocol.CMD_GET_MODE)
                state.copy(
                    mode = state.mode.copy(isLoading = true),
                    pendingCommand = Command.QUERY_MODE
                )
            }
            is ControlEvent.ChangeMode -> {
                sendMessage(connection, Protocol.makeSetModeCommand(event.mode))
                state.copy(
                    mode = state.mode.copy(isLoading = true),
                    pendingCommand = Command.CHANGE_MODE
                )
            }
            is ControlEvent.CaptureEid -> {
                sendMessage(connection, Protocol.CMD_GET_SINGLE_ID)
                state.copy(pendingCommand = Command.CAPTURE_EID)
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
                                state.copy(
                                    version = PropState(
                                        prop = if (isSuccess)
                                            data.sliceArray(1 until data.size - 1)
                                                .toString(Charsets.US_ASCII) else null,
                                        isLoading = false,
                                        inError = !isSuccess
                                    ),
                                    pendingCommand = null
                                )
                            }
                            Protocol.BYTE_CMD_GET_CONFIG -> {
                                if (!isSuccess) {
                                    writeToLog(LogType.ERROR, "NAK when querying mode.")
                                }
                                state.copy(
                                    mode = PropState(
                                        prop = if (isSuccess) Mode.fromConfigRegister(
                                            event.received.data()[1]
                                        ) else null,
                                        isLoading = false,
                                        inError = !isSuccess
                                    ),
                                    pendingCommand = null
                                )
                            }
                            Protocol.BYTE_CMD_SET_CONFIG -> {
                                if (isSuccess) {
                                    sendMessage(connection, Protocol.CMD_GET_MODE)
                                    state.copy(
                                        mode = state.mode.copy(
                                            isLoading = false,
                                            inError = false
                                        ),
                                        pendingCommand = null
                                    )
                                } else {
                                    writeToLog(LogType.ERROR, "NAK when setting mode.")
                                    state.copy(
                                        mode = PropState(
                                            prop = null,
                                            isLoading = false,
                                            inError = true
                                        ),
                                        pendingCommand = null
                                    )
                                }
                            }
                            else -> state
                        }
                    }
                    Protocol.BYTE_CMD_REC_EID -> {
                        val data = received.data()
                        val idLength = data[Protocol.DATA_ID_INDEX_ID_LENGTH].toInt()
                        if (1 == idLength) {
                            if (state.pendingCommand == Command.CAPTURE_EID) {
                                _events.emit(ReaderEvent.CaptureEIDFailed)
                                state.copy(pendingCommand = null)
                            } else {
                                state
                            }
                        } else {
                            val idBytes = data.sliceArray(Protocol.DATA_ID_INDEX_ID_START until idLength)
                            val idString = idBytes.toString(Charsets.US_ASCII).removePrefix("0")
                            if (state.pendingCommand == Command.CAPTURE_EID) {
                                val prefix = idString.take(NUM_DIGITS_EID_PREFIX)
                                val idNumber = idString.takeLast(NUM_DIGITS_EID_NUMBER)
                                _events.emit(ReaderEvent.CapturedEID(prefix, idNumber))
                            }
                            state.copy(
                                lastEID = idString,
                                pendingCommand = when (val currentCommand = state.pendingCommand) {
                                    Command.CAPTURE_EID -> null
                                    else -> currentCommand
                                }
                            )
                        }
                    }
                    else -> state
                }
            }
            else -> state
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
