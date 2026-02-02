package com.weyr_associates.animaltrakkerfarmmobile.app.device

import android.content.Intent
import android.os.IBinder
import androidx.lifecycle.LifecycleService
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterDeviceBinder
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderDeviceBinder

class DevicesService : LifecycleService() {

    companion object {
        @JvmStatic
        var isRunning: Boolean = false
            private set

        const val ACTION_BIND_DRAFTER = "atrkkr.device.bind.drafter"
        const val ACTION_BIND_READER = "atrkkr.device.bind.reader"
    }

    private lateinit var drafterDeviceBinder: DrafterDeviceBinder
    private lateinit var readerDeviceBinder: ReaderDeviceBinder

    override fun onCreate() {
        super.onCreate()
        isRunning = true

        drafterDeviceBinder = DrafterDeviceBinder(this, lifecycleScope)
            .also { it.start() }

        readerDeviceBinder = ReaderDeviceBinder(this, lifecycleScope)
            .also { it.start() }
    }

    override fun onBind(intent: Intent): IBinder? {
        super.onBind(intent)
        return when (intent.action) {
            ACTION_BIND_DRAFTER -> drafterDeviceBinder
            ACTION_BIND_READER -> readerDeviceBinder
            else -> return null
        }
    }

    override fun onDestroy() {
        drafterDeviceBinder.stop()
        readerDeviceBinder.stop()
        super.onDestroy()
    }
}
