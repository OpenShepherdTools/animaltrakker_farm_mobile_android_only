package com.weyr_associates.animaltrakkerfarmmobile.app.animal.history.breeding.details

import androidx.fragment.app.Fragment
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.viewBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.FragmentAnimalBreedingDetailsBinding

interface AnimalBreedingDetailsViewModelContract {

}

abstract class AnimalBreedingDetailsFragment : Fragment(R.layout.fragment_animal_breeding_details) {
    protected abstract val viewModel: AnimalBreedingDetailsViewModelContract
    private val binding by viewBinding<FragmentAnimalBreedingDetailsBinding>()
}
