package com.weyr_associates.animaltrakkerfarmmobile.preferences

import android.bluetooth.BluetoothManager
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import androidx.preference.EditTextPreference
import androidx.preference.Preference
import com.weyr_associates.animaltrakkerfarmmobile.R

class ReaderSettingsPreferencesFragment : BasePreferencesFragment() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setupRaceReaderFileNameMod()
    }

    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preferences_reader_settings, rootKey)
    }

    private fun setupReaderSettings() {
        //Check if there is a Bluetooth device. If not, disable option for Receiver settings
        val preference = findPreference<Preference>("readersettings")
        if (preference != null) {
            val bta = context?.getSystemService(BluetoothManager::class.java)?.adapter
            if (bta == null) {
                preference.isEnabled = false
                preference.setSummary("No Bluetooth Device Found")
            } else {
                preference.isEnabled = true
                preference.setSummary("")
            }
        }
    }

    private fun setupRaceReaderFileNameMod() {
        val preference = findPreference<EditTextPreference>("filenamemod")
        preference?.setOnBindEditTextListener { editText: EditText ->
            editText.inputType = InputType.TYPE_CLASS_NUMBER
        }
    }
}
