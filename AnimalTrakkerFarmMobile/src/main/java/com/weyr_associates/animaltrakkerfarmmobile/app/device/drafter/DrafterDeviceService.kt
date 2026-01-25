package com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter

import androidx.lifecycle.LifecycleService
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionManager

class DrafterDeviceService : LifecycleService() {

    companion object {
        @JvmStatic
        var isRunning: Boolean = false
            private set
    }

    private lateinit var manager: ConnectionManager

    override fun onCreate() {

        super.onCreate()

        isRunning = true

        val drafterSettings: DrafterSettings = DrafterSettingsPreferences(this)
        manager = ConnectionManager.create(this, drafterSettings.drafterMacAddress)
            .also { it.start() }
    }

    override fun onDestroy() {
        manager.stop()
        super.onDestroy()
    }
}
