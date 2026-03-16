package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.notes.TakeNotesAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionCheckoffBinding

class TakeNotesActionViewHolder(
    private val binding: ItemAnimalActionCheckoffBinding,
    private val onActionActivated: (TakeNotesAction) -> Unit,
    private val onActionMenuActivated: (TakeNotesAction) -> Unit

) : AnimalActionViewHolder(binding.root) {

    fun bind(action: TakeNotesAction) {
        binding.root.isEnabled = true
        binding.imageMoreOptions.isEnabled = true
        binding.imageActionIcon.isVisible = true
        binding.imageActionIcon.setImageResource(R.drawable.ic_add_note)
        binding.textActionName.text = binding.root.context.getString(R.string.text_take_notes)
        binding.textActionDescription.isVisible = true
        binding.textActionDescription.text = action.configuration.customNote?.takeIf { it.isNotBlank() }
            ?: action.configuration.predefinedNotes.joinToString { it.text }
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
