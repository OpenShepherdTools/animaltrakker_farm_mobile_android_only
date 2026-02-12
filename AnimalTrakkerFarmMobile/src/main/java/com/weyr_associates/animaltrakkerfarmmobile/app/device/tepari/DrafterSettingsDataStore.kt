package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderDevice
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

const val KEY_DRAFTER_MAC_ADDRESS = "drafter_mac_address"
const val KEY_DRAFTER_READER_MAC_ADDRESS = "drafter_reader_mac_address"
const val KEY_DRAFTER_READER_EID_TIMEOUT_MS = "drafter_reader_eid_timeout_ms"
const val KEY_DRAFTER_SCALE_MAC_ADDRESS = "drafter_scale_mac_address"

val PREF_KEY_DRAFTER_MAC_ADDRESS = stringPreferencesKey(KEY_DRAFTER_MAC_ADDRESS)
val PREF_KEY_DRAFTER_READER_MAC_ADDRESS = stringPreferencesKey(KEY_DRAFTER_READER_MAC_ADDRESS)
val PREF_KEY_DRAFTER_READER_EID_TIMEOUT_MS = stringPreferencesKey(KEY_DRAFTER_READER_EID_TIMEOUT_MS)
val PREF_KEY_DRAFTER_SCALE_MAC_ADDRESS = stringPreferencesKey(KEY_DRAFTER_SCALE_MAC_ADDRESS)

val Context.drafterSettingsDataStore: DataStore<Preferences> by preferencesDataStore("settings_device_drafter")

interface DrafterSettings {
    val drafterMacAddress: Flow<String?>
    suspend fun updateDrafterMacAddress(macAddress: String?)

    val readerMacAddress: Flow<String?>
    suspend fun updateReaderMacAddress(macAddress: String?)

    val readerEIDTimeoutMillis: Flow<Int>
    suspend fun updateReaderEIDTimeoutMillis(timeoutMillis: Int)

    val scaleMacAddress: Flow<String?>
    suspend fun updateScaleMacAddress(macAddress: String?)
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

    override val readerMacAddress: Flow<String?>
        get() = applicationContext.drafterSettingsDataStore.data
            .map { preferences -> preferences[PREF_KEY_DRAFTER_READER_MAC_ADDRESS] }
            .distinctUntilChanged()

    override suspend fun updateReaderMacAddress(macAddress: String?) {
        applicationContext.drafterSettingsDataStore.edit { preferences ->
            if (macAddress == null) {
                preferences.remove(PREF_KEY_DRAFTER_READER_MAC_ADDRESS)
            } else {
                preferences[PREF_KEY_DRAFTER_READER_MAC_ADDRESS] = macAddress
            }
        }
    }

    override val readerEIDTimeoutMillis: Flow<Int>
        get() = applicationContext.drafterSettingsDataStore.data
            .map { preferences ->
                val storedString = preferences[PREF_KEY_DRAFTER_READER_EID_TIMEOUT_MS] ?: ""
                val storedInt = storedString.toIntOrNull() ?: ReaderDevice.DEFAULT_EID_TIMEOUT_MS
                storedInt.coerceIn(ReaderDevice.MIN_EID_TIMEOUT_MS, ReaderDevice.MAX_EID_TIMEOUT_MS)
            }
            .distinctUntilChanged()

    override suspend fun updateReaderEIDTimeoutMillis(timeoutMillis: Int) {
        applicationContext.drafterSettingsDataStore.edit { preferences ->
            val actualVal = timeoutMillis.coerceIn(ReaderDevice.MIN_EID_TIMEOUT_MS, ReaderDevice.MAX_EID_TIMEOUT_MS)
            preferences[PREF_KEY_DRAFTER_READER_EID_TIMEOUT_MS] = actualVal.toString()
        }
    }

    override val scaleMacAddress: Flow<String?>
        get() = applicationContext.drafterSettingsDataStore.data
            .map { preferences -> preferences[PREF_KEY_DRAFTER_SCALE_MAC_ADDRESS] }
            .distinctUntilChanged()

    override suspend fun updateScaleMacAddress(macAddress: String?) {
        applicationContext.drafterSettingsDataStore.edit { preferences ->
            if (macAddress == null) {
                preferences.remove(PREF_KEY_DRAFTER_SCALE_MAC_ADDRESS)
            } else {
                preferences[PREF_KEY_DRAFTER_SCALE_MAC_ADDRESS] = macAddress
            }
        }
    }
}
