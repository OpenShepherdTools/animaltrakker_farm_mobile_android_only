package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.StateFlow

data class PropState<T> (
    val prop: T?,
    val isLoading: Boolean = false,
    val inError: Boolean = false
)

interface ReaderDevice {
    companion object {
        const val DEVICE_NAME = "TEPARI_READER"
    }

    val connectionState: StateFlow<ConnectionState>

    val version: StateFlow<PropState<String>>
    val canQueryVersion: StateFlow<Boolean>

    val mode: StateFlow<PropState<Mode>>
    val canQueryMode: StateFlow<Boolean>
    val canChangeMode: StateFlow<Boolean>

    val lastEID: StateFlow<String?>

    fun queryVersion()
    fun queryMode()
    fun changeMode(mode: Mode)
    fun captureEID()
    fun reconnect()
}
