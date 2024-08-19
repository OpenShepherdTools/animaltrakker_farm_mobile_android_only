package com.weyr_associates.animaltrakkerfarmmobile.app.animal.info

import androidx.core.view.isGone
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.id.AnimalIdsPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewAnimalBasicInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalWeight

class AnimalBasicInfoPresenter(binding: ViewAnimalBasicInfoBinding? = null) {

    private val animalHeaderPresenter = AnimalBasicInfoHeaderPresenter(binding?.header)
    private val animalWeightPresenter = AnimalWeightPresenter(binding?.animalWeight)
    private val animalIdsPresenter = AnimalIdsPresenter(binding?.animalIds)

    var binding: ViewAnimalBasicInfoBinding? = binding
        set(value) {
            field = value
            animalHeaderPresenter.binding = value?.header
            animalIdsPresenter.binding = value?.animalIds
            bindViews()
        }

    var displayFlockAndBreed: Boolean
        get() = animalHeaderPresenter.displayFlockAndBreed
        set(value) { animalHeaderPresenter.displayFlockAndBreed = value }

    var displayAnimalWeight: Boolean = false
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    var displayAnimalIdInfo: Boolean = true
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }

        }

    var animalBasicInfo: AnimalBasicInfo? = null
        set(value) {
            field = value
            bindViews()
        }

    var animalWeight: AnimalWeight? = null
        set(value) {
            field = value
            bindViews()
        }

    private fun bindViews() {
        val binding = binding ?: return
        animalHeaderPresenter.animalBasicInfo = animalBasicInfo
        animalWeightPresenter.animalWeight = if (displayAnimalWeight)
            animalWeight else null
        binding.dividerHeaderAndWeight.isGone = !displayAnimalWeight
        binding.animalWeight.root.isGone = !displayAnimalWeight
        animalIdsPresenter.idBasicInfoItems = if (displayAnimalIdInfo)
            animalBasicInfo?.ids else null
        binding.animalIds.root.isGone = !displayAnimalIdInfo
    }
}
