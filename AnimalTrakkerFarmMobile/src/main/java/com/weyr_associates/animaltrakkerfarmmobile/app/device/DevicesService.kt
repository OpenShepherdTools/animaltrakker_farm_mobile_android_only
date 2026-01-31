package com.weyr_associates.animaltrakkerfarmmobile.app.device

import android.content.Intent
import android.os.IBinder
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterDeviceBinder

class DevicesService : LifecycleService() {

    companion object {
        @JvmStatic
        var isRunning: Boolean = false
            private set

        const val ACTION_BIND_DRAFTER = "atrkkr.device.bind.drafter"
    }

    private lateinit var drafterDeviceBinder: DrafterDeviceBinder

    override fun onCreate() {
        super.onCreate()
        isRunning = true

        drafterDeviceBinder = DrafterDeviceBinder(this, lifecycleScope)
            .also { it.start() }
    }

    override fun onBind(intent: Intent): IBinder? {
        super.onBind(intent)
        return when (intent.action) {
            ACTION_BIND_DRAFTER -> drafterDeviceBinder
            else -> return null
        }
    }

    override fun onDestroy() {
        drafterDeviceBinder.stop()
        super.onDestroy()
    }
}
