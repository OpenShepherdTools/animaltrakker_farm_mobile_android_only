package com.weyr_associates.animaltrakkerfarmmobile.app.preferences

import android.os.Bundle
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.preferences.PrefsDataStoreAdapter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.drafterSettingsDataStore

class DrafterSettingsPreferenceFragment : BasePreferencesFragment() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        preferenceManager.preferenceDataStore = PrefsDataStoreAdapter(lifecycleScope, requireContext().drafterSettingsDataStore)
        setPreferencesFromResource(R.xml.preferences_drafter_settings, rootKey)
    }
}
