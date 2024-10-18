package com.weyr_associates.animaltrakkerfarmmobile.app.animal.lookup

import androidx.core.view.isGone
import androidx.core.view.isInvisible
import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.info.AnimalBasicInfoPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewLookupAnimalInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBreeders
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalLifetime
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalPedigree
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalRearing
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalWeight

class LookupAnimalInfoPresenter(binding: ViewLookupAnimalInfoBinding? = null) {

    private val animalBasicInfoPresenter = AnimalBasicInfoPresenter(binding?.animalBasicInfo)
    private val noAnimalInfoPresenter = NoAnimalInfoPresenter(binding?.noAnimalInfo)

    var binding: ViewLookupAnimalInfoBinding? = binding
        set(value) {
            field = value
            animalBasicInfoPresenter.binding = binding?.animalBasicInfo
            noAnimalInfoPresenter.binding = binding?.noAnimalInfo
            bindViews()
        }

    var displayAnimalDetailsButton: Boolean
        get() = animalBasicInfoPresenter.displayAnimalDetailsButton
        set(value) { animalBasicInfoPresenter.displayAnimalDetailsButton = value }

    var onAnimalDetailsClicked: (() -> Unit)?
        get() = animalBasicInfoPresenter.onAnimalDetailsClicked
        set(value) { animalBasicInfoPresenter.onAnimalDetailsClicked = value }

    var displayFlockAndBreed: Boolean
        get() = animalBasicInfoPresenter.displayFlockAndBreed
        set(value) { animalBasicInfoPresenter.displayFlockAndBreed = value }

    var displayAnimalLifetime: Boolean
        get() = animalBasicInfoPresenter.displayAnimalLifetime
        set(value) { animalBasicInfoPresenter.displayAnimalLifetime = value }

    var displayAnimalRearing: Boolean
        get() = animalBasicInfoPresenter.displayAnimalRearing
        set(value) { animalBasicInfoPresenter.displayAnimalRearing = value }

    var displayAnimalPedigree: Boolean
        get() = animalBasicInfoPresenter.displayAnimalPedigree
        set(value) { animalBasicInfoPresenter.displayAnimalPedigree = value }

    var displayAnimalBreeders: Boolean
        get() = animalBasicInfoPresenter.displayAnimalBreeders
        set(value) { animalBasicInfoPresenter.displayAnimalBreeders = value }

    var displayAnimalWeight: Boolean
        get() = animalBasicInfoPresenter.displayAnimalWeight
        set(value) { animalBasicInfoPresenter.displayAnimalWeight = value }

    var displayAnimalIdInfo: Boolean
        get() = animalBasicInfoPresenter.displayAnimalIdInfo
        set(value) { animalBasicInfoPresenter.displayAnimalIdInfo = value }

    var animalInfoState: LookupAnimalInfo.AnimalInfoState? = null
        set(value) {
            field = value
            bindViews()
        }

    var animalLifetime: AnimalLifetime? = null
        set(value) {
            field = value
            bindViews()
        }

    var animalRearing: AnimalRearing? = null
        set(value) {
            field = value
            bindViews()
        }

    var animalPedigree: AnimalPedigree? = null
        set(value) {
            field = value
            bindViews()
        }

    var animalBreeders: AnimalBreeders? = null
        set(value) {
            field = value
            bindViews()
        }

    var animalWeight: AnimalWeight? = null
        set(value) {
            field = value
            bindViews()
        }

    var onAddAnimalWithEIDClicked: ((String) -> Unit)? = null
        set(value) {
            field = value
            noAnimalInfoPresenter.onAddAnimalWithEIDClicked = value
        }

    private fun bindViews() {
        val binding = binding ?: return
        noAnimalInfoPresenter.animalInfoState = animalInfoState
        animalBasicInfoPresenter.animalLifetime = animalLifetime
        animalBasicInfoPresenter.animalRearing = animalRearing
        animalBasicInfoPresenter.animalPedigree = animalPedigree
        animalBasicInfoPresenter.animalBreeders = animalBreeders
        animalBasicInfoPresenter.animalWeight = animalWeight
        when (val animalInfoState = animalInfoState) {
            null -> {
                animalBasicInfoPresenter.animalBasicInfo = null
                binding.animalBasicInfo.root.isInvisible = true
                binding.noAnimalInfo.root.isGone = true
            }
            LookupAnimalInfo.AnimalInfoState.Initial -> {
                animalBasicInfoPresenter.animalBasicInfo = null
                binding.animalBasicInfo.root.isInvisible = true
                binding.noAnimalInfo.root.isVisible = true
            }
            is LookupAnimalInfo.AnimalInfoState.Loaded -> {
                animalBasicInfoPresenter.animalBasicInfo = animalInfoState.animalBasicInfo
                binding.animalBasicInfo.root.isVisible = true
                binding.noAnimalInfo.root.isGone = true
            }
            is LookupAnimalInfo.AnimalInfoState.NotFound -> {
                animalBasicInfoPresenter.animalBasicInfo = null
                binding.animalBasicInfo.root.isInvisible = true
                binding.noAnimalInfo.root.isVisible = true
            }
        }
    }
}
