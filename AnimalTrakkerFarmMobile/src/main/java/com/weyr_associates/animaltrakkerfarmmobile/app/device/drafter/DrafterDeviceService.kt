package com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter

import android.content.Context
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.takeAs
import com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.db.DrafterLogRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.db.LogType
import com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.protocol.Message
import com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.protocol.Partial
import com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.protocol.Protocol
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.Connection
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionManager
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.DisconnectReason
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.plus

class DrafterDeviceService : LifecycleService() {

    companion object {
        @JvmStatic
        var isRunning: Boolean = false
            private set
    }

    private lateinit var drafterDeviceBinder: DrafterDeviceBinder

    override fun onCreate() {
        super.onCreate()
        isRunning = true

        drafterDeviceBinder = DrafterDeviceBinder(this, lifecycleScope)
            .also { it.start() }
    }

    override fun onBind(intent: Intent): IBinder {
        super.onBind(intent)
        return drafterDeviceBinder
    }

    override fun onDestroy() {
        drafterDeviceBinder.stop()
        super.onDestroy()
    }

    private class DrafterDeviceBinder(
        context: Context,
        private val coroutineScope: CoroutineScope
    ) : Binder(), DrafterDevice {

        companion object {
            private const val READ_BUFFER_SIZE = 128
        }

        private var isRunning = false

        private val drafterSettings: DrafterSettings = DrafterSettingsPreferences(context)

        private val logRepository = DrafterLogRepositoryImpl.getInstance(context)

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
            when (message) {
                Protocol.Messages.MODEL_QUERY -> {
                    sendMessage(connection,Protocol.Messages.MODEL_RESPONSE)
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
            logRepository.insertLog(type, message, writeLogDispatcher)
        }
    }
}
