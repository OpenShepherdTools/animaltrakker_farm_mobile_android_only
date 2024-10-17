package com.weyr_associates.animaltrakkerfarmmobile.app.animal.info

import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewAnimalBreedersBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBreeders

class AnimalBreedersPresenter(binding: ViewAnimalBreedersBinding? = null) {

    var binding: ViewAnimalBreedersBinding? = binding
        set(value) {
            field = value
            bindViews()
        }

    var animalBreeders: AnimalBreeders? = null
        set(value) {
            field = value
            bindViews()
        }

    private fun bindViews() {
        val binding = binding ?: return
        val breeders = animalBreeders
        if (breeders != null) {
            with(binding) {
                textAnimalBreederName.text = breeders.breederName
                textSireBreederName.text = breeders.sireBreederName
                textDamBreederName.text = breeders.damBreederName
            }
        } else {
            with(binding) {
                textAnimalBreederName.text = ""
                textSireBreederName.text = ""
                textDamBreederName.text = ""
            }
        }
    }
}
