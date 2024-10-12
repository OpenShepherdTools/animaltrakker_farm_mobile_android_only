package com.weyr_associates.animaltrakkerfarmmobile.app.animal.info

import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewAnimalPedigreeBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalPedigree

class AnimalPedigreePresenter(binding: ViewAnimalPedigreeBinding? = null) {

    var binding: ViewAnimalPedigreeBinding? = binding
        set(value) {
            field = value
            bindViews()
        }

    var animalPedigree: AnimalPedigree? = null
        set(value) {
            field = value
            bindViews()
        }

    private fun bindViews() {
        val binding = binding ?: return
        val pedigree = animalPedigree
        if (pedigree != null) {
            with(binding) {
                textSireFlockName.text = pedigree.sireFlockPrefix
                textSireAnimalName.text = pedigree.sireName
                textSireOwnerName.text = pedigree.sireOwnerName
                textDamFlockName.text = pedigree.damFlockPrefix
                textDamAnimalName.text = pedigree.damName
                textDamOwnerName.text = pedigree.damOwnerName
            }
        } else {
            with(binding) {
                textSireFlockName.text = ""
                textSireAnimalName.text = ""
                textSireOwnerName.text = ""
                textDamFlockName.text = ""
                textDamAnimalName.text = ""
                textDamOwnerName.text = ""
            }
        }
    }
}
