package com.weyr_associates.animaltrakkerfarmmobile.app.main.menu

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.care.hooves.EditHoofCheckActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.care.drugs.AdministerDrugsActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.core.checkDatabaseIsPresentThen
import com.weyr_associates.animaltrakkerfarmmobile.databinding.FragmentMenuAnimalCareBinding

class AnimalCareMenuFragment : Fragment(R.layout.fragment_menu_animal_care) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(FragmentMenuAnimalCareBinding.bind(view)) {
            btnAdministerDrugs.setOnClickListener {
                checkDatabaseIsPresentThen {
                    startActivity(
                        AdministerDrugsActivity.newIntentToAdministerDrugs(requireContext())
                    )
                }
            }
            btnVaccinateDeworm.setOnClickListener {
                checkDatabaseIsPresentThen {
                    startActivity(
                        AdministerDrugsActivity.newIntentToVaccinateAndDeworm(requireContext())
                    )
                }
            }
            btnGeneralAnimalCare.setOnClickListener {
                checkDatabaseIsPresentThen {
                    startActivity(
                        Intent(requireContext(), EditHoofCheckActivity::class.java)
                    )
                }
            }
            listOf(
                /*btnGeneralAnimalCare,*/
                btnGroupVaccinateDeworm,
                btnGroupGeneralAnimalCare
            ).forEach { it.deactivate() }
        }
    }
}