package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.flow.StateFlow

interface ReaderDevice {
    companion object {
        const val DEVICE_NAME = "TEPARI_READER"
    }

    val connectionState: StateFlow<ConnectionState>
    fun reconnect()
}
