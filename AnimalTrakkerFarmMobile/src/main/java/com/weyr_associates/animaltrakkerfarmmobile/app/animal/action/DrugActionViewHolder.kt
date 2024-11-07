package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.drug.DrugAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionDrugBinding

class DrugActionViewHolder(
    private val binding: ItemAnimalActionDrugBinding,
    private val onActionActivated: (DrugAction) -> Unit,
    private val onActionMenuActivated: (DrugAction) -> Unit
) : AnimalActionViewHolder(binding.root) {

    private val checkBoxDrawableComplete: Drawable
    private val checkBoxDrawableIncomplete: Drawable
    private val backgroundDrawableComplete: Drawable
    private val backgroundDrawableIncomplete: Drawable

    init {
        with(binding.root.context) {
            checkBoxDrawableComplete = requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.ic_check_box_checked)
            )
            checkBoxDrawableIncomplete = requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.ic_check_box_outline_blank)
            )
            backgroundDrawableComplete = requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.background_action_item_complete)
            )
            backgroundDrawableIncomplete= requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.background_action_item_incomplete)
            )
        }
    }

    fun bind(drugAction: DrugAction) {
        binding.root.background = if (drugAction.isComplete)
            backgroundDrawableComplete else backgroundDrawableIncomplete
        binding.imageCompleteness.setImageDrawable(
            if (drugAction.isComplete) checkBoxDrawableComplete
            else checkBoxDrawableIncomplete
        )
        binding.textDrugName.text = drugAction.configuration.drug.genericName
        binding.textDrugLocation.text = drugAction.configuration.location.abbreviation
        binding.textLot.text = drugAction.configuration.drug.lot
        binding.root.setOnClickListener {
            onActionActivated.invoke(drugAction)
        }
        binding.imageMoreOptions.setOnClickListener {
            onActionMenuActivated.invoke(drugAction)
        }
    }
}