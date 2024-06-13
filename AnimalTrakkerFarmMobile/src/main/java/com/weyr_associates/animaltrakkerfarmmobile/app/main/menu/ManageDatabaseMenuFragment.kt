package com.weyr_associates.animaltrakkerfarmmobile.app.main.menu

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.weyr_associates.animaltrakkerfarmmobile.LoadAnimalList
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.databinding.FragmentMenuManageDatabaseBinding

class ManageDatabaseMenuFragment : Fragment(R.layout.fragment_menu_manage_database) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(FragmentMenuManageDatabaseBinding.bind(view)) {
            btnSelectDatabase.setOnClickListener {
                startActivity(Intent(requireActivity(), LoadAnimalList::class.java))
            }
            listOf(
                btnBackupDbToStorage,
                btnBackupDbToUsbDrive
            ).forEach { it.deactivate() }
        }
    }
}
