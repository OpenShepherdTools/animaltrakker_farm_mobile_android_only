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
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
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

    override val connectionState: StateFlow<ConnectionState>
        get() = connectionManager.state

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

    private fun Flow<ConnectionState>.monitorForConnections(): Flow<Connection> {
        return filterIsInstance<ConnectionState.Connected>()
            .map { it.connection }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun Flow<Connection>.handleConnection(): Flow<Unit> {
        return flatMapLatest { connection ->
            flow<Unit> {
                while (true) {
                    val result1 = sendMessage(connection, Protocol.CMD_GET_VERSION)
                    delay(3000)
                    val result2 = sendMessage(connection, Protocol.CMD_GET_MODE)
                    if (result1 is Result.Failure || result2 is Result.Failure) {
                        break;
                    }
                    delay(5000)
                }
            }.launchIn(coroutineScope + Dispatchers.IO.limitedParallelism(1))
            Protocol.messageParser(readDataPacketsFrom(connection))
                .onEach { message -> handleMessage(connection, message) }
                .map { }
        }
    }

    private suspend fun handleMessage(connection: Connection, message: Received) {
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
                    message = "Failed to send message, reconnect requested: \"${message}\""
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
