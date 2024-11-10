package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.drug.DrugAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionDrugBinding

class DrugActionViewHolder(
    private val binding: ItemAnimalActionDrugBinding,
    private val onActionActivated: (DrugAction) -> Unit,
    private val onActionMenuActivated: (DrugAction) -> Unit
) : AnimalActionViewHolder(binding.root) {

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
