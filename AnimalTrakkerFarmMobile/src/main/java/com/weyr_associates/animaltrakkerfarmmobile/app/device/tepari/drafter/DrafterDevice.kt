package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

enum class CaptureState {
    NONE,
    CAPTURED
}

sealed interface DrafterEvent {
    data object Captured : DrafterEvent
    data class Released(val gateNumber: Int) : DrafterEvent
}

interface DrafterDevice {

    companion object {
        const val DEVICE_NAME = "TEPARI_DRAFTER"
    }

    val connectionState: StateFlow<ConnectionState>
    val captureState: StateFlow<CaptureState>
    val events: SharedFlow<DrafterEvent>
    fun sendOpenGateCommand(gateNumber: Int)
    fun sendCommand(command: String)
    fun reconnect()
}
