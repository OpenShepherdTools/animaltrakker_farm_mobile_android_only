package com.weyr_associates.animaltrakkerfarmmobile.app.preferences

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import androidx.preference.EditTextPreference
import androidx.preference.Preference
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.preferences.PrefsDataStoreAdapter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.text.InputFilters
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.DrafterSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.DrafterSettingsPreferences
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.KEY_DRAFTER_MAC_ADDRESS
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.KEY_DRAFTER_READER_EID_TIMEOUT_MS
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.KEY_DRAFTER_READER_MAC_ADDRESS
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.KEY_DRAFTER_SCALE_MAC_ADDRESS
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafterSettingsDataStore

class DrafterSettingsPreferenceFragment : BasePreferencesFragment() {

    private lateinit var drafterSettings: DrafterSettings

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /*
            Preferences Fragments are not able to "watch" values
            in data stores like they are SharedPreferences,
            so we must watch the flows of various settings
            here and update the summary of preferences
            views when their values change.
        */
        drafterSettings = DrafterSettingsPreferences(requireContext())
        mapOf(
            KEY_DRAFTER_MAC_ADDRESS to drafterSettings.drafterMacAddress,
            KEY_DRAFTER_READER_MAC_ADDRESS to drafterSettings.readerMacAddress,
            KEY_DRAFTER_SCALE_MAC_ADDRESS to drafterSettings.scaleMacAddress
        ).forEach { (key, flow) ->
            collectLatestOnStart(flow) {
                findPreference<BluetoothDevicePreference>(key)?.let {
                    it.summaryProvider = null
                    it.summary = it.entry
                }
            }
        }
        collectLatestOnStart(drafterSettings.readerEIDTimeoutMillis) { timeoutMillis ->
            findPreference<EditTextPreference>(KEY_DRAFTER_READER_EID_TIMEOUT_MS)?.let {
                it.text = timeoutMillis.toString()
                it.summaryProvider = Preference.SummaryProvider<EditTextPreference> {
                    "$timeoutMillis ms"
                }
            }
        }
    }

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        preferenceManager.preferenceDataStore = PrefsDataStoreAdapter(requireContext().drafterSettingsDataStore)
        setPreferencesFromResource(R.xml.preferences_drafter_settings, rootKey)
        /*
            We want to set summaries when values change, so
            remove any default or built in summary providers.
            They won't work anyway because of the inability
            to monitor changes mentioned above.
        */
        arrayOf(KEY_DRAFTER_MAC_ADDRESS, KEY_DRAFTER_READER_MAC_ADDRESS, KEY_DRAFTER_SCALE_MAC_ADDRESS).forEach { key ->
            findPreference<BluetoothDevicePreference>(key)?.let {
                it.summaryProvider = null
            }
        }
        findPreference<EditTextPreference>(KEY_DRAFTER_READER_EID_TIMEOUT_MS)?.let { preference ->
            preference.setOnBindEditTextListener { editText ->
                editText.setInputType(EditorInfo.TYPE_CLASS_NUMBER)
                editText.filters = arrayOf(InputFilters.DIGITS)
            }
        }
    }
}
