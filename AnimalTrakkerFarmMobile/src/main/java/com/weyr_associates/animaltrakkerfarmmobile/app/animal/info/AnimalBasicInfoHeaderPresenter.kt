package com.weyr_associates.animaltrakkerfarmmobile.app.animal.info

import android.content.Context
import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.details.AnimalDetailsActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.note.TakeNotesActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.model.formattedForDisplay
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewAnimalBasicInfoHeaderBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo

class AnimalBasicInfoHeaderPresenter(binding: ViewAnimalBasicInfoHeaderBinding? = null) {

    var binding: ViewAnimalBasicInfoHeaderBinding? = binding
        set(value) {
            field = value
            bindViews()
        }

    var animalBasicInfo: AnimalBasicInfo? = null
        set(value) {
            field = value
            bindViews()
        }

    var displayFlockAndBreed: Boolean = true
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    var displayTakeNote: Boolean = true
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    var displayAddAlert: Boolean = true
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    var displayShowDetails: Boolean = true
        set(value) {
            if (field != value) {
                field = value
                bindViews()
            }
        }

    private fun bindViews() {
        val binding = binding ?: return
        val context = binding.root.context
        binding.textAnimalName.text = animalBasicInfo?.name ?: ""
        binding.imageAddNote.isVisible = displayTakeNote
        binding.imageAddNote.setOnClickListener {
            animalBasicInfo?.let {
                context.startActivity(TakeNotesActivity.newIntent(context, it.id))
            }
        }
        binding.imageAddAlert.isVisible = displayAddAlert
        binding.imageAddAlert.setOnClickListener {
            //TODO: Add open add animal alert here
        }
        binding.imageAnimalDetails.isVisible = displayShowDetails
        binding.imageAnimalDetails.setOnClickListener {
            animalBasicInfo?.let {
                context.startActivity(
                    AnimalDetailsActivity.newIntent(context, it.id)
                )
            }
        }
        binding.textAnimalSex.text = animalBasicInfo?.sexName ?: ""
        binding.textAnimalAge.text = animalBasicInfo?.animalAge?.formattedForDisplay(context) ?: ""
        binding.imageAnimalDead.isVisible = animalBasicInfo?.isDead ?: false
        binding.dividerVerticalFlockAndBreedName.isVisible = displayFlockAndBreed
        binding.dividerHorizontalFlockNameBreedName.isVisible = displayFlockAndBreed
        binding.textFlockLabel.isVisible = displayFlockAndBreed
        with(binding.textFlockName) {
            isVisible = displayFlockAndBreed
            text = if (displayFlockAndBreed) {
                animalBasicInfo?.let {
                    it.flockPrefix ?: getNotApplicableString(context)
                } ?: ""
            } else null
        }
        binding.textBreedLabel.isVisible = displayFlockAndBreed
        with(binding.textBreedName) {
            isVisible = displayFlockAndBreed
            text = if (displayFlockAndBreed) {
                animalBasicInfo?.breedName ?: ""
            } else null
        }
    }

    private fun getNotApplicableString(context: Context): String {
        return context.getString(R.string.text_not_applicable)
    }
}
