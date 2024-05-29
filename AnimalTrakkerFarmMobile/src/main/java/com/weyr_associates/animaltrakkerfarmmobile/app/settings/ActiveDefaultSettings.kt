package com.weyr_associates.animaltrakkerfarmmobile.app.settings

import android.content.SharedPreferences
import com.weyr_associates.animaltrakkerfarmmobile.model.DefaultSettings

class ActiveDefaultSettings(private val preferences: SharedPreferences) {
    companion object {
        const val PREFS_KEY_ACTIVE_DEFAULT_SETTINGS_ID = "ACTIVE_DEFAULT_SETTINGS_ID"
    }

    fun loadActiveDefaultSettingsId(): Int {
        return preferences.getInt(
            PREFS_KEY_ACTIVE_DEFAULT_SETTINGS_ID,
            DefaultSettings.DEFAULT_SETTINGS_ID
        )
    }

    fun saveActiveDefaultSettingsId(id: Int) {
        preferences.edit()
            .putInt(PREFS_KEY_ACTIVE_DEFAULT_SETTINGS_ID, id)
            .apply()
    }
}
