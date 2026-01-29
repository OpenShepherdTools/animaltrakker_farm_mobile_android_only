package com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.StateFlow

interface DrafterDevice {
    val connectionState: StateFlow<ConnectionState>
    fun sendOpenGateCommand(gateNumber: Int)
    fun sendCommand(command: String)
    fun reconnect()
}
