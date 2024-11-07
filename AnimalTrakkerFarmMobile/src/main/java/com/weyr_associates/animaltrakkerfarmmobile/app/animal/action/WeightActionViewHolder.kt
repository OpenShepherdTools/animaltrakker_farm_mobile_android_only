package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.annotation.SuppressLint
import android.graphics.drawable.Drawable
import androidx.core.content.ContextCompat
import androidx.core.view.isGone
import androidx.core.view.isInvisible
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.weight.WeightAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionWeightBinding

class WeightActionViewHolder(
    private val binding: ItemAnimalActionWeightBinding,
    private val onActionActivated: (WeightAction) -> Unit,
    private val onActionMenuActivated: (WeightAction) -> Unit
) : AnimalActionViewHolder(binding.root) {

    private val backgroundDrawableComplete: Drawable
    private val backgroundDrawableIncomplete: Drawable

    init {
        with(binding.root.context) {
            backgroundDrawableComplete = requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.background_action_item_complete)
            )
            backgroundDrawableIncomplete = requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.background_action_item_incomplete)
            )
        }
    }

    @SuppressLint("DefaultLocale")
    fun bind(weightAction: WeightAction) {
        binding.root.background = if (weightAction.isComplete)
            backgroundDrawableComplete else backgroundDrawableIncomplete
        binding.root.setOnClickListener {
            onActionActivated.invoke(weightAction)
        }
        binding.buttonEdit.setOnClickListener {
            onActionMenuActivated.invoke(weightAction)
        }
        binding.textTapToScanWeight.isInvisible = weightAction.weight != null
        binding.textWeight.isGone = weightAction.weight == null
        binding.textWeight.text = weightAction.weight?.let {
            "${String.format("%.2f", it)} ${weightAction.units.abbreviation}"
        }
    }
}