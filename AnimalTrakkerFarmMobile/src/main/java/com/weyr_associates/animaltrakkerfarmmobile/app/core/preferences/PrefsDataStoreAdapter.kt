package com.weyr_associates.animaltrakkerfarmmobile.app.core.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.preference.PreferenceDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class PrefsDataStoreAdapter(
    private val scope: CoroutineScope,
    private val dataStore: DataStore<Preferences>
) : PreferenceDataStore() {

    override fun getString(key: String, defValue: String?): String? {
        return runBlocking {
            dataStore.data.map { it[stringPreferencesKey(key)] }
                .firstOrNull() ?: defValue
        }
    }

    override fun putString(key: String, value: String?) {
        scope.launch {
            dataStore.edit { preferences ->
                if (value == null) {
                    preferences.remove(stringPreferencesKey(key))
                } else {
                    preferences[stringPreferencesKey(key)] = value
                }
            }
        }
    }

    override fun getStringSet(
        key: String,
        defValues: Set<String?>?
    ): Set<String?>? {
        return runBlocking {
            dataStore.data.map { it[stringSetPreferencesKey(key)] }
                .firstOrNull() ?: defValues
        }
    }

    override fun putStringSet(
        key: String,
        values: Set<String>?
    ) {
        scope.launch {
            dataStore.edit { preferences ->
                if (values == null) {
                    preferences.remove(stringSetPreferencesKey(key))
                } else {
                    preferences[stringSetPreferencesKey(key)] = values
                }
            }
        }
    }

    override fun getInt(key: String, defValue: Int): Int {
        return runBlocking {
            dataStore.data.map { it[intPreferencesKey(key)] }
                .firstOrNull() ?: defValue
        }
    }

    override fun putInt(key: String, value: Int) {
        scope.launch {
            dataStore.edit { preferences ->
                preferences[intPreferencesKey(key)] = value
            }
        }
    }

    override fun getLong(key: String, defValue: Long): Long {
        return runBlocking {
            dataStore.data.map { it[longPreferencesKey(key)] }
                .firstOrNull() ?: defValue
        }
    }

    override fun putLong(key: String, value: Long) {
        scope.launch {
            dataStore.edit { preferences ->
                preferences[longPreferencesKey(key)] = value
            }
        }
    }

    override fun getFloat(key: String, defValue: Float): Float {
        return runBlocking {
            dataStore.data.map { it[floatPreferencesKey(key)] }
                .firstOrNull() ?: defValue
        }
    }

    override fun putFloat(key: String, value: Float) {
        scope.launch {
            dataStore.edit { preferences ->
                preferences[floatPreferencesKey(key)] = value
            }
        }
    }

    override fun getBoolean(key: String, defValue: Boolean): Boolean {
        return runBlocking {
            dataStore.data.map { it[booleanPreferencesKey(key)] }
                .firstOrNull() ?: defValue
        }
    }

    override fun putBoolean(key: String, value: Boolean) {
        scope.launch {
            dataStore.edit { preferences ->
                preferences[booleanPreferencesKey(key)] = value
            }
        }
    }
}
