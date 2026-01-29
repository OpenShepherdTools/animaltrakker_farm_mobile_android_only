package com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter

import android.content.Context
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.db.DrafterLogDatabaseHelper
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionManager
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.StateFlow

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

//        val drafterSettings: DrafterSettings = DrafterSettingsPreferences(this)
//        manager = ConnectionManager.create(
//            this, drafterSettings.drafterMacAddress
//        ).also { it.start() }

//        val connectionFlow = manager.state.onEach {
//            val message = when (it) {
//                is ConnectionState.Stopped -> "Stopped"
//                is ConnectionState.Disconnected -> "Disconnected - " + when (it.reason) {
//                    DisconnectReason.MissingPermission -> "Permission"
//                    DisconnectReason.BluetoothDisabled -> "Bluetooth"
//                    DisconnectReason.ConnectionFailed -> "Connection"
//                    DisconnectReason.NoMacAddress -> "Unconfigured"
//                    DisconnectReason.ConfigurationChange -> "ConfigurationChanged"
//                    DisconnectReason.ReconnectRequested -> "ReconnectRequested"
//                }
//                is ConnectionState.Connected -> "Connected -> ${it.connection.macAddress}"
//                is ConnectionState.Connecting -> "Connecting -> ${it.macAddress}"
//            }
//            Log.i("CONN_STATE", message)
//        }.flatMapLatest { state ->
//            when (state) {
//                is ConnectionState.Connected -> {
//                    connectionReaderFlow(state.connection)
//                }
//                else -> emptyFlow()
//            }
//        }
//        collectLatestOnStart(connectionFlow) { message ->
//            Log.i("CONN_STATE", "Received: $message")
//        }
    }

//    private fun connectionReaderFlow(connection: Connection) = flow {
//        val buffer = ByteArray(1024)
//        while (true) {
//            when (val result = connection.read(buffer)) {
//                is Result.Success -> {
//                    val read = result.data
//                    if (0 < read) {
//                        emit(buffer.decodeToString(0, read, false))
//                    } else {
//                        emit("No message received")
//                    }
//                }
//                is Result.Failure -> {
//                    Log.i("CONN_STATE", "Failed to read from socket.")
//                    connection.reconnect()
//                    break
//                }
//            }
//        }
//    }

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

        private val drafterSettings: DrafterSettings = DrafterSettingsPreferences(context)
        private val connectionManager = ConnectionManager.create(context, drafterSettings.drafterMacAddress)

        private val logDatabase = DrafterLogDatabaseHelper.getInstance(context)

        fun start() {
            connectionManager.start()
        }

        fun stop() {
            connectionManager.stop()
        }

        override val connectionState: StateFlow<ConnectionState>
            get() = connectionManager.state

        override fun sendOpenGateCommand(gateNumber: Int) {
        }

        override fun sendCommand(command: String) {
        }

        override fun reconnect() {
            connectionManager.requestReconnect()
        }
    }
}
