package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.StateFlow

interface ScaleDevice {

    companion object {
        const val DEVICE_NAME = "TEPARI_SCALE"
    }

    val connectionState: StateFlow<ConnectionState>
    val lastLockedWeight: StateFlow<Float?>
    fun sendCommand(command: String)
    fun reconnect()
}
