package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.graphics.drawable.Drawable
import android.view.View
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.R

abstract class AnimalActionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    protected val checkBoxDrawableComplete: Drawable
    protected val checkBoxDrawableIncomplete: Drawable
    protected val backgroundDrawableComplete: Drawable
    protected val backgroundDrawableIncomplete: Drawable
    protected val backgroundDrawableDisabled: Drawable

    init {
        with(itemView.context) {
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
            backgroundDrawableDisabled = requireNotNull(
                ContextCompat.getDrawable(this, R.drawable.background_action_item_disabled)
            )
        }
    }
}
