package com.weyr_associates.animaltrakkerfarmmobile

import androidx.annotation.DrawableRes

object EidDeviceState {
    @JvmStatic
    @DrawableRes
    fun iconForState(state: String): Int = when (state) {
        eidService.STATE_STRING_NONE -> R.drawable.ic_bluetooth_disabled
        eidService.STATE_STRING_LISTEN,
            eidService.STATE_STRING_SCANNING,
            eidService.STATE_STRING_CONNECTING -> R.drawable.ic_bluetooth_searching
        eidService.STATE_STRING_CONNECTED -> R.drawable.ic_bluetooth_connected
        else -> R.drawable.ic_bluetooth_disabled
    }
}
