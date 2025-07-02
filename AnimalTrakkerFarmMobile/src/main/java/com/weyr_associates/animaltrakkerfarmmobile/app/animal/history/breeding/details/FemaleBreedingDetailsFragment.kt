package com.weyr_associates.animaltrakkerfarmmobile.app.animal.history.breeding.details

import android.os.Bundle
import androidx.fragment.app.Fragment
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.putEntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

class FemaleBreedingDetailsFragment : Fragment(R.layout.fragment_female_breeding_details) {
    companion object {
        fun newInstance(animalId: EntityId) = FemaleBreedingDetailsFragment().apply {
            arguments = Bundle().apply {
                putEntityId(EXTRA_ANIMAL_ID, animalId)
            }
        }
        private const val EXTRA_ANIMAL_ID = "EXTRA_ANIMAL_ID"
    }
}
