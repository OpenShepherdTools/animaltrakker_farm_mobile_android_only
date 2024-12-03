package com.weyr_associates.animaltrakkerfarmmobile.app.main.menu

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.checkDatabaseIsPresentThen
import com.weyr_associates.animaltrakkerfarmmobile.app.core.viewBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.FragmentMenuSetupDrugsBinding

class SetupDrugsMenuFragment : Fragment(R.layout.fragment_menu_setup_drugs){

    private val binding by viewBinding<FragmentMenuSetupDrugsBinding>()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding) {
            btnAddDrug.setOnClickListener {
                checkDatabaseIsPresentThen {
                    startActivity(com.weyr_associates.animaltrakkerfarmmobile.app.animal.care.drugs.AddDrugActivity.newIntentToAdd(requireContext()))
                }
            }
            btnAddDrugLot.setOnClickListener {
                checkDatabaseIsPresentThen {
                    startActivity(Intent(requireContext(), com.weyr_associates.animaltrakkerfarmmobile.app.animal.care.drugs.lots.AddDrugLotActivity::class.java))
                }
            }
            listOf(
                btnAddDrugDose,
                btnAddOffLabelDose,
            ).forEach { it.deactivate() }
        }
    }
}