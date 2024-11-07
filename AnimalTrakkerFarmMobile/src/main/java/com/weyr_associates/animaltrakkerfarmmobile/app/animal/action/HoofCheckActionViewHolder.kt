package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import androidx.core.view.isInvisible
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.care.hooves.HoofCheckAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionHoofCheckBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.Hoof
import com.weyr_associates.animaltrakkerfarmmobile.model.HoofCheck
import com.weyr_associates.animaltrakkerfarmmobile.model.Hooves
import com.weyr_associates.animaltrakkerfarmmobile.model.hasAll
import com.weyr_associates.animaltrakkerfarmmobile.model.hasNone

class HoofCheckActionViewHolder(
    private val binding: ItemAnimalActionHoofCheckBinding,
    private val onActionActivated: (HoofCheckAction) -> Unit,
    private val onActionMenuActivated: (HoofCheckAction) -> Unit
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

    fun bind(hoofCheckAction: HoofCheckAction) {
        binding.root.background = if (hoofCheckAction.isComplete)
            backgroundDrawableComplete else backgroundDrawableIncomplete
        binding.imageCompleteness.setImageDrawable(
            if (hoofCheckAction.isComplete) checkBoxDrawableComplete
            else checkBoxDrawableIncomplete
        )
        binding.root.setOnClickListener { onActionActivated(hoofCheckAction) }
        binding.imageMoreOptions.setOnClickListener { onActionMenuActivated(hoofCheckAction) }
        binding.containerHoofCheckSummary.isInvisible = !hoofCheckAction.isComplete
        summarizeHoofCheck(hoofCheckAction.hoofCheck)
    }

    private fun summarizeHoofCheck(hoofCheck: HoofCheck?) {
        binding.textTrimmedSummary.text = hoofCheck?.let { listHooves(it.trimmed) } ?: ""
        binding.textRotSummary.text = hoofCheck?.let { listHooves(it.withFootRotObserved) } ?: ""
        binding.textScaldSummary.text = hoofCheck?.let { listHooves(it.withFootScaldObserved) } ?: ""
    }

    private fun listHooves(hooves: Hooves): String {
        return when {
            hooves.hasNone() -> "None"
            hooves.hasAll() -> "All"
            else -> Hoof.entries.filter { hooves.contains(it) }.sortedBy { it.ordinal }
                .joinToString(",") { it.abbreviation }
        }
    }
}
