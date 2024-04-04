package com.weyr_associates.animaltrakkerfarmmobile.preferences

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.R

class EditPreferencesFragment : BasePreferencesFragment() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preferences, rootKey)
    }
}
