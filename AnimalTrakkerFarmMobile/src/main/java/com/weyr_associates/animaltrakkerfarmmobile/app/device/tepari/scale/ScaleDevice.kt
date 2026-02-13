package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

sealed interface ScaleEvent {
    data class CapturedWeight(val weight: Float) : ScaleEvent
}

interface ScaleDevice {

    companion object {
        const val DEVICE_NAME = "TEPARI_SCALE"
    }

    val connectionState: StateFlow<ConnectionState>
    val events: SharedFlow<ScaleEvent>
    val lastLockedWeight: StateFlow<Float?>
    fun sendCommand(command: String)
    fun sendEID(prefix: String, idNumber: String)
    fun reconnect()
}
