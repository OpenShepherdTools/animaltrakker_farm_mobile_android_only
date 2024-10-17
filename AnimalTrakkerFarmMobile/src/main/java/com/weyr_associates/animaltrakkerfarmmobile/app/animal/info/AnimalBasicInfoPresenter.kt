package com.weyr_associates.animaltrakkerfarmmobile.app.animal.info

import androidx.core.view.isGone
import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.details.AnimalDetailsActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.id.AnimalIdsPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewAnimalBasicInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBreeders
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalLifetime
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalPedigree
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalRearing
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalWeight

class AnimalBasicInfoPresenter(binding: ViewAnimalBasicInfoBinding? = null) {

    private val animalHeaderPresenter = AnimalBasicInfoHeaderPresenter(binding?.header)
    private val animalLifetimePresenter = AnimalLifetimePresenter(binding?.animalLifetime)
    private val animalRearingPresenter = AnimalRearingPresenter(binding?.animalRearing)
    private val animalPedigreePresenter = AnimalPedigreePresenter(binding?.animalPedigree)
    private val animalBreedersPresenter = AnimalBreedersPresenter(binding?.animalBreeders)
    private val animalWeightPresenter = AnimalWeightPresenter(binding?.animalWeight)
    private val animalIdsPresenter = AnimalIdsPresenter(binding?.animalIds)

    var binding: ViewAnimalBasicInfoBinding? = binding
        set(value) {
            field = value
            animalHeaderPresenter.binding = value?.header
            animalLifetimePresenter.binding = value?.animalLifetime
            animalRearingPresenter.binding = value?.animalRearing
            animalPedigreePresenter.binding = value?.animalPedigree
            animalBreedersPresenter.binding = value?.animalBreeders
            animalWeightPresenter.binding = value?.animalWeight
            animalIdsPresenter.binding = value?.animalIds
            bindViews()
        }

    var displayAnimalDetailsButton: Boolean = true
        set(value) {
            field = value
            bindViews()
        }

    var onAnimalDetailsClicked: (() -> Unit)? = {
        binding?.root?.context?.let { context ->
            animalBasicInfo?.id?.let { animalId ->
                context.startActivity(
                    AnimalDetailsActivity.newIntent(context, animalId)
                )
            }
        }
    }

    var displayFlockAndBreed: Boolean
        get() = animalHeaderPresenter.displayFlockAndBreed
        set(value) { animalHeaderPresenter.displayFlockAndBreed = value }

    var displayAnimalLifetime: Boolean = false
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    var displayAnimalRearing: Boolean = false
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    var displayAnimalPedigree: Boolean = false
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    var displayAnimalBreeders: Boolean = false
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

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

    private fun bindViews() {
        val binding = binding ?: return
        binding.buttonAnimalDetails.isVisible = displayAnimalDetailsButton
        binding.buttonAnimalDetails.setOnClickListener(
            if (displayAnimalDetailsButton) {
                { onAnimalDetailsClicked?.invoke() }
            } else null
        )
        animalHeaderPresenter.animalBasicInfo = animalBasicInfo
        animalLifetimePresenter.animalLifetime = if (displayAnimalLifetime)
            animalLifetime else null
        animalRearingPresenter.animalRearing = if (displayAnimalRearing)
            animalRearing else null
        animalPedigreePresenter.animalPedigree = if (displayAnimalPedigree)
            animalPedigree else null
        animalBreedersPresenter.animalBreeders = if (displayAnimalBreeders)
            animalBreeders else null
        animalWeightPresenter.animalWeight = if (displayAnimalWeight)
            animalWeight else null
        binding.dividerLifetime.isGone = !displayAnimalLifetime
        binding.animalLifetime.root.isGone = !displayAnimalLifetime
        binding.dividerRearing.isGone = !displayAnimalRearing
        binding.animalRearing.root.isGone = !displayAnimalRearing
        binding.dividerPedigree.isGone = !displayAnimalPedigree
        binding.animalPedigree.root.isGone = !displayAnimalPedigree
        binding.dividerBreeders.isGone = !displayAnimalBreeders
        binding.animalBreeders.root.isGone = !displayAnimalBreeders
        binding.dividerWeight.isGone = !displayAnimalWeight
        binding.animalWeight.root.isGone = !displayAnimalWeight
        animalIdsPresenter.idBasicInfoItems = if (displayAnimalIdInfo)
            animalBasicInfo?.ids else null
        binding.animalIds.root.isGone = !displayAnimalIdInfo
    }
}
