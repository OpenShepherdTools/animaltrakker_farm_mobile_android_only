package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import androidx.core.view.isInvisible
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.care.horns.HornCheckAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionHornCheckBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.Horn
import com.weyr_associates.animaltrakkerfarmmobile.model.HornCheck
import com.weyr_associates.animaltrakkerfarmmobile.model.Horns
import com.weyr_associates.animaltrakkerfarmmobile.model.hasAll
import com.weyr_associates.animaltrakkerfarmmobile.model.hasNone

class HornCheckActionViewHolder(
    private val binding: ItemAnimalActionHornCheckBinding,
    private val onActionActivated: (HornCheckAction) -> Unit,
    private val onActionMenuActivated: (HornCheckAction) -> Unit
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
            backgroundDrawableIncomplete = requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.background_action_item_incomplete)
            )
        }
    }

    fun bind(hornCheckAction: HornCheckAction) {
        binding.root.background = if (hornCheckAction.isComplete)
            backgroundDrawableComplete else backgroundDrawableIncomplete
        binding.imageCompleteness.setImageDrawable(
            if (hornCheckAction.isComplete) checkBoxDrawableComplete
            else checkBoxDrawableIncomplete
        )
        binding.root.setOnClickListener { onActionActivated(hornCheckAction) }
        binding.imageMoreOptions.setOnClickListener { onActionMenuActivated(hornCheckAction) }
        binding.containerHornCheckSummary.isInvisible = !hornCheckAction.isComplete
        summarizeHornCheck(hornCheckAction.hornCheck)
    }

    private fun summarizeHornCheck(hornCheck: HornCheck?) {
        binding.textBadSummary.text = hornCheck?.let { listHorns(it.badHorns) } ?: ""
        binding.textSawedSummary.text = hornCheck?.let { listHorns(it.sawedHorns) } ?: ""
    }

    private fun listHorns(horns: Horns): String {
        return when {
            horns.hasNone() -> "None"
            horns.hasAll() -> "Both"
            else -> Horn.entries.filter { horns.contains(it) }.sortedBy { it.ordinal }
                .joinToString(",") { it.abbreviation }
        }
    }
}
