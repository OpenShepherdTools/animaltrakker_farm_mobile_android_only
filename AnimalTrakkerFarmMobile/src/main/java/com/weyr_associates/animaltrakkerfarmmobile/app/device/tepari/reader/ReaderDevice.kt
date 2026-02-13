package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

data class PropState<T> (
    val prop: T?,
    val isLoading: Boolean = false,
    val inError: Boolean = false
)

sealed interface ReaderEvent {
    data class CapturedEID(val prefix: String, val idNumber: String) : ReaderEvent {
        val eid by lazy { "${prefix}_${idNumber}" }
    }
    data object CaptureEIDFailed : ReaderEvent
}

interface ReaderDevice {
    companion object {
        const val DEVICE_NAME = "TEPARI_READER"
        const val DEFAULT_EID_TIMEOUT_MS = 5000
        const val MIN_EID_TIMEOUT_MS = 0
        const val MAX_EID_TIMEOUT_MS = 25500
    }

    val connectionState: StateFlow<ConnectionState>
    val events: SharedFlow<ReaderEvent>

    val version: StateFlow<PropState<String>>

    val mode: StateFlow<PropState<Mode>>

    val lastEID: StateFlow<String?>

    fun queryVersion()
    fun queryMode()
    fun changeMode(mode: Mode)
    fun captureEID()
    fun reconnect()
}
