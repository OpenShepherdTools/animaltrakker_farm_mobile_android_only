package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

const val KEY_DRAFTER_MAC_ADDRESS = "drafter_mac_address"

val PREF_KEY_DRAFTER_MAC_ADDRESS = stringPreferencesKey(KEY_DRAFTER_MAC_ADDRESS)

val Context.drafterSettingsDataStore: DataStore<Preferences> by preferencesDataStore("settings_device_drafter")

interface DrafterSettings {
    val drafterMacAddress: Flow<String?>
    suspend fun updateDrafterMacAddress(macAddress: String?)
}

class DrafterSettingsPreferences(context: Context) : DrafterSettings {

    private val applicationContext: Context = context.applicationContext

    override val drafterMacAddress: Flow<String?>
        get() = applicationContext.drafterSettingsDataStore.data
            .map { preferences -> preferences[PREF_KEY_DRAFTER_MAC_ADDRESS] }
            .distinctUntilChanged()

    override suspend fun updateDrafterMacAddress(macAddress: String?) {
        applicationContext.drafterSettingsDataStore.edit { preferences ->
            if (macAddress == null) {
                preferences.remove(PREF_KEY_DRAFTER_MAC_ADDRESS)
            } else {
                preferences[PREF_KEY_DRAFTER_MAC_ADDRESS] = macAddress
            }
        }
    }


}
