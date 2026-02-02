package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

import android.content.Context
import android.os.Binder
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.LogType
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.DrafterSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.DrafterSettingsPreferences
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionManager
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.DisconnectReason
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.plus

class ReaderDeviceBinder(
    context: Context,
    private val coroutineScope: CoroutineScope
) : Binder(), ReaderDevice {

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

    private suspend fun writeToLog(type: LogType, message: String) {
        logRepository.insertLog(ReaderDevice.DEVICE_NAME, type, message, writeLogDispatcher)
    }
}
