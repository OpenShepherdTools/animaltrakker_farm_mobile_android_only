package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.menu.MenuOption
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue.TissueSampleAction
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.weight.WeightAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionCheckoffBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionTissueSampleBinding

class TissueSampleActionViewHolder(
    private val binding: ItemAnimalActionTissueSampleBinding,
    private val onActionActivated: (TissueSampleAction) -> Unit,
    private val onActionMenuActivated: (TissueSampleAction) -> Unit,
    private val onActionMenuOptionTriggered: (TissueSampleAction, MenuOption) -> Unit
) : AnimalActionViewHolder(binding.root) {

    fun bind(action: TissueSampleAction) {
        binding.root.isEnabled = true
        binding.imageMoreOptions.isEnabled = true
        binding.imageActionIcon.isVisible = false
        binding.textActionName.text = binding.root.context.getString(R.string.text_tissue_sample)
        binding.textActionDescription.isVisible = true
        binding.textActionDescription.text = "${action.configuration.test.name}\n${action.configuration.laboratory.name}"
        binding.root.background = when {
            action.isBlocked -> backgroundDrawableBlocked
            action.isComplete -> backgroundDrawableActive
            else -> backgroundDrawableInactive
        }
        binding.imageCompleteness.setImageDrawable(if (action.isComplete)
            checkBoxDrawableChecked else checkBoxDrawableUnchecked
        )
        binding.root.setOnClickListener {
            onActionActivated.invoke(action)
        }
        binding.buttonPrint.setOnClickListener {
            onActionMenuOptionTriggered.invoke(action, MenuOption.PRINT)
        }
        binding.imageMoreOptions.setOnClickListener {
            onActionMenuActivated.invoke(action)
        }
    }
}
