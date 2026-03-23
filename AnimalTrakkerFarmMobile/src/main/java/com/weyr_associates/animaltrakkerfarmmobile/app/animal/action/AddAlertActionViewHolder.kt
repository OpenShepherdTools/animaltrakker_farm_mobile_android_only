package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.alert.AddAlertAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionCheckoffBinding

class AddAlertActionViewHolder(
    private val binding: ItemAnimalActionCheckoffBinding,
    private val onActionActivated: (AddAlertAction) -> Unit,
    private val onActionMenuActivated: (AddAlertAction) -> Unit
) : AnimalActionViewHolder(binding.root) {

    fun bind(action: AddAlertAction) {
        binding.root.isEnabled = true
        binding.imageMoreOptions.isEnabled = true
        binding.imageActionIcon.isVisible = true
        binding.imageActionIcon.setImageResource(R.drawable.ic_add_alert)
        binding.textActionName.text = binding.root.context.getString(R.string.text_add_alert)
        binding.textActionDescription.isVisible = true
        binding.textActionDescription.text = action.configuration.alertText
        binding.root.background = when {
            action.isComplete -> backgroundDrawableActive
            else -> backgroundDrawableInactive
        }
        binding.imageCompleteness.setImageDrawable(if (action.isComplete)
            checkBoxDrawableChecked else checkBoxDrawableUnchecked
        )
        binding.root.setOnClickListener {
            onActionActivated.invoke(action)
        }
        binding.imageMoreOptions.setOnClickListener {
            onActionMenuActivated.invoke(action)
        }
    }
}
