package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter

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
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus

class DrafterDeviceBinder(
    context: Context,
    private val coroutineScope: CoroutineScope
) : Binder(), DrafterDevice {

    companion object {
        private const val READ_BUFFER_SIZE = 128
    }

    private var isRunning = false

    private val drafterSettings: DrafterSettings = DrafterSettingsPreferences(context)

    private val logRepository = DeviceLogRepositoryImpl.Companion.getInstance(context)

    private var connectionMonitorJob: Job? = null

    private val containmentDispatcher = Dispatchers.Default.limitedParallelism(1)
    private val writeLogDispatcher = Dispatchers.IO.limitedParallelism(1)

    private val connectionManager = ConnectionManager.create(
        context,
        drafterSettings.drafterMacAddress,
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

    override val connectionState: StateFlow<ConnectionState>
        get() = connectionManager.state

    private val _captureState = MutableStateFlow(CaptureState.NONE)
    override val captureState: StateFlow<CaptureState> = _captureState.asStateFlow()

    private val _events = MutableSharedFlow<DrafterEvent>()
    override val events: SharedFlow<DrafterEvent> = _events.asSharedFlow()

    override fun sendOpenGateCommand(gateNumber: Int) {
        sendCommand(Protocol.Messages.makeOpenGateMessage(gateNumber))
    }

    override fun sendCommand(command: String) {
        coroutineScope.launch(containmentDispatcher) {
            connectionManager.state.value.takeAs<ConnectionState.Connected>()?.let {
                sendMessage(it.connection, command)
            }
        }
    }

    override fun reconnect() {
        connectionManager.requestReconnect()
    }

    private fun monitorConnectionState(): Job {
        return connectionManager.state
            .logConnectionStateChanges()
            .monitorForConnections()
            .handleConnection()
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

    private fun Flow<ConnectionState>.monitorForConnections(): Flow<Connection> {
        return filterIsInstance<ConnectionState.Connected>()
            .map { it.connection }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun Flow<Connection>.handleConnection(): Flow<Unit> {
        return flatMapLatest { connection ->
            Protocol.messageParser(readDataPacketsFrom(connection))
                .onEach { message -> handleMessage(connection, message) }
                .map { }
        }
    }

    private suspend fun handleMessage(connection: Connection, message: Message) {
        when (message.type) {
            Message.Type.PROTOCOL -> handleProtocolMessage(connection, message.content)
            else -> Unit
        }
        writeToLog(
            type = LogType.RECEIVED,
            message = "${message.type} : \"${message.content}\""
        )
    }

    private suspend fun handleProtocolMessage(connection: Connection, message: String) {
        when {
            message == Protocol.Messages.MODEL_QUERY -> {
                sendMessage(connection, Protocol.Messages.MODEL_RESPONSE)
            }
            message == Protocol.Messages.EVENT_TARGET_CLAMPED -> {
                _captureState.update { CaptureState.CAPTURED }
                _events.emit(DrafterEvent.Captured)
            }
            message == Protocol.Messages.EVENT_TARGET_RECLAMPED -> {
                _captureState.update { CaptureState.CAPTURED }
                _events.emit(DrafterEvent.Captured)
            }
            message.startsWith(Protocol.Messages.EVENT_TARGET_RELEASED) -> {
                val paramString = message.removePrefix(Protocol.Messages.EVENT_TARGET_RELEASED)
                val unframed = paramString.removePrefix(Protocol.Messages.EVENT_GATE_OPENED_PREFIX)
                    .removeSuffix(Protocol.Messages.EVENT_GATE_OPENED_SUFFIX)
                val gateNumber = unframed.toIntOrNull()
                _captureState.update { CaptureState.NONE }
                _events.emit(DrafterEvent.Released(gateNumber ?: 0))
                if (null == gateNumber || gateNumber !in 1..9  ) {
                    writeToLog(
                        LogType.ERROR,
                        "Received gate message with indeterminate gate number or suspicious gate number: $message"
                    )
                }
            }
        }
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

    private suspend fun sendMessage(connection: Connection, message: String) {
        val result = connection.write(message.toByteArray(Charsets.US_ASCII))
        when (result) {
            is Result.Success -> {
                writeToLog(LogType.SENT, message)
            }
            is Result.Failure -> {
                writeToLog(
                    type = LogType.ERROR,
                    message = "Failed to send message, reconnect requested: \"${message}\""
                )
                connection.reconnect()
            }
        }
    }

    private suspend fun writeToLog(type: LogType, message: String) {
        logRepository.insertLog(DrafterDevice.DEVICE_NAME, type, message, writeLogDispatcher)
    }
}
