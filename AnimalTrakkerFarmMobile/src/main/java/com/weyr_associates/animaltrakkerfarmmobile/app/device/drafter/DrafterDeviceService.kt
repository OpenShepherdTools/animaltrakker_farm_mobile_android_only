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
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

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
        private val connectionManager = ConnectionManager.create(context, drafterSettings.drafterMacAddress)

        private val logRepository = DrafterLogRepositoryImpl.getInstance(context)

        private var connectionMonitorJob: Job? = null

        fun start() {
            if (!isRunning) {
                connectionManager.start()
                connectionMonitorJob = coroutineScope.launch {
                    monitorConnection()
                }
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
            sendCommand(Protocol.ENVELOPE_BRACKETS.stuffWith("GN0${gateNumber}"))
        }

        override fun sendCommand(command: String) {
            connectionManager.state.value.takeAs<ConnectionState.Connected>()?.let {
                coroutineScope.launch { sendMessage(it.connection, command) }
            }
        }

        override fun reconnect() {
            connectionManager.requestReconnect()
        }

        @OptIn(ExperimentalCoroutinesApi::class)
        private suspend fun monitorConnection() {
            connectionManager.state.onEach {
                val logMessage = when (it) {
                    is ConnectionState.Stopped -> "Stopped"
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
                withContext(Dispatchers.IO) {
                    logRepository.insertLog(LogType.INFO, logMessage)
                }
            }.flatMapLatest { connectionState ->
                when (connectionState) {
                    is ConnectionState.Connected -> {
                        Protocol.messageParser(
                            readMessages(connectionState.connection)
                        )
                    }
                    else -> emptyFlow()
                }
            }.collect { message ->
                withContext(Dispatchers.IO) {
                    logRepository.insertLog(
                        LogType.RECEIVED,
                        "${message.type} : \"${message.content}\""
                    )
                }
            }
        }

        private fun readMessages(connection: Connection) = flow {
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
                        logRepository.insertLog(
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
            withContext(Dispatchers.IO) {
                val result = connection.write(message.toByteArray(Charsets.US_ASCII))
                when (result) {
                    is Result.Success -> {
                        logRepository.insertLog(LogType.SENT, message)
                    }
                    is Result.Failure -> {
                        logRepository.insertLog(
                            type = LogType.ERROR,
                            message = "Failed to send message, reconnect requested: \"${message}\""
                        )
                        connection.reconnect()
                    }
                }
            }
        }
    }
}
