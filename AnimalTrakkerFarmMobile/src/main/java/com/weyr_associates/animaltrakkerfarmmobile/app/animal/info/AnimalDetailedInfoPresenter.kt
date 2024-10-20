package com.weyr_associates.animaltrakkerfarmmobile.app.animal.info

import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewAnimalBasicInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalDetails

class AnimalDetailedInfoPresenter(binding: ViewAnimalBasicInfoBinding? = null) {

    private val animalBasicInfoPresenter = AnimalBasicInfoPresenter(binding).apply {
        displayShowAnimalDetailsButton = false
        displayFlockAndBreed = true
        displayAnimalLifetime = true
        displayAnimalRearing = true
        displayAnimalPedigree = true
        displayAnimalBreeders = true
        displayAnimalWeight = true
        displayAnimalIdInfo = true
    }

    var binding: ViewAnimalBasicInfoBinding? = binding
        set(value) {
            field = value
            animalBasicInfoPresenter.binding = value
        }

    var animalDetails: AnimalDetails? = null
        set(value) {
            field = value
            spreadValues()
        }

    private fun spreadValues() {
        val animalDetails = animalDetails
        if (animalDetails != null) {
            with(animalBasicInfoPresenter) {
                animalBasicInfo = animalDetails.basicInfo
                animalLifetime = animalDetails.lifetime
                animalRearing = animalDetails.rearing
                animalPedigree = animalDetails.pedigree
                animalBreeders = animalDetails.breeders
                animalWeight = animalDetails.weight
            }
        } else {
            with(animalBasicInfoPresenter) {
                animalBasicInfo = null
                animalLifetime = null
                animalRearing = null
                animalPedigree = null
                animalBreeders = null
                animalWeight = null
            }
        }
    }
}
