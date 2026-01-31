package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.StateFlow

interface DrafterDevice {

    companion object {
        const val DEVICE_NAME = "TEPARI_DRAFTER"
    }

    val connectionState: StateFlow<ConnectionState>
    fun sendOpenGateCommand(gateNumber: Int)
    fun sendCommand(command: String)
    fun reconnect()
}
