package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale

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
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus

class ScaleDeviceBinder(
    context: Context,
    private val coroutineScope: CoroutineScope
) : Binder(), ScaleDevice {

    companion object {
        private const val READ_BUFFER_SIZE = 128
    }

    private var isRunning = false

    private val drafterSettings: DrafterSettings = DrafterSettingsPreferences(context)

    private val logRepository = DeviceLogRepositoryImpl.getInstance(context)

    private var connectionMonitorJob: Job? = null

    private val containmentDispatcher = Dispatchers.Default.limitedParallelism(1)
    private val writeLogDispatcher = Dispatchers.IO.limitedParallelism(1)

    private val connectionManager = ConnectionManager.create(
        context,
        drafterSettings.scaleMacAddress,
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

    private val _events = MutableSharedFlow<ScaleEvent>()
    override val events = _events.asSharedFlow()

    private val lockedWeight = MutableSharedFlow<Float?>()
    override val lastLockedWeight: StateFlow<Float?> = lockedWeight.stateIn(
        coroutineScope, SharingStarted.WhileSubscribed(), null)

    override fun sendCommand(command: String) {
        coroutineScope.launch(containmentDispatcher) {
            connectionManager.state.value.takeAs<ConnectionState.Connected>()?.let {
                sendMessage(it.connection, command)
            }
        }
    }

    override fun sendEID(prefix: String, idNumber: String) {
        coroutineScope.launch {
            connectionManager.state.value.takeAs<ConnectionState.Connected>()?.let {
                sendMessage(it.connection, "$prefix $idNumber")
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
            .handleMessages()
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
    private fun Flow<Connection>.handleConnection(): Flow<Message> {
        return flatMapLatest { connection ->
            Protocol.messageParser(readDataPacketsFrom(connection))
        }
    }

    private fun Flow<Message>.handleMessages(): Flow<Unit> {
        return onEach { handleMessage(it) }.map { }
    }

    private val TRIM_CHARS = Protocol.ENVELOPES
        .map { listOf(it.open, it.close) }
        .flatMap { it }
        .toCharArray()

    private suspend fun handleMessage(message: Message) {
        if (message.type == Message.Type.PROTOCOL) {
            val unpacked = message.content.trim(*TRIM_CHARS)
            if (unpacked.startsWith(Protocol.MSG_ID_WEIGHT_LOCKED)) {
                val weightString = unpacked.removePrefix(Protocol.MSG_ID_WEIGHT_LOCKED)
                val weight = weightString.toFloatOrNull()
                if (weight != null) {
                    _events.emit(ScaleEvent.CapturedWeight(weight))
                    lockedWeight.emit(weight)
                }
            }
        }
        writeToLog(
            type = LogType.RECEIVED,
            message = "${message.type} : \"${message.content}\""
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

    private suspend fun sendMessage(connection: Connection, message: String) {
        val toBeSent = "$message\r\n"
        val result = connection.write(toBeSent.toByteArray(Charsets.US_ASCII))
        when (result) {
            is Result.Success -> {
                writeToLog(LogType.SENT, message)
            }
            is Result.Failure -> {
                writeToLog(
                    type = LogType.ERROR,
                    message = "Failed to send message, reconnect requested: \"${toBeSent}\""
                )
                connection.reconnect()
            }
        }
    }

    private suspend fun writeToLog(type: LogType, message: String) {
        logRepository.insertLog(ScaleDevice.DEVICE_NAME, type, message, writeLogDispatcher)
    }
}
