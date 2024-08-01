package com.weyr_associates.animaltrakkerfarmmobile.app.device.scale

import android.content.Context
import android.os.Message
import androidx.lifecycle.Lifecycle
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceServiceConnection

class ScaleDeviceConnection(
    context: Context, lifecycle: Lifecycle
) : DeviceServiceConnection(context, lifecycle, ScaleDeviceService::class.java) {
    override val isDeviceServiceRunning: Boolean
        get() = ScaleDeviceService.isScaleRunning

    override fun onMessageReceived(message: Message) {

    }
}
