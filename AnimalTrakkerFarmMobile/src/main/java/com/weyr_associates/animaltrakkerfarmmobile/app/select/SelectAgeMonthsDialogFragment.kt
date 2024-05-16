package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment

class SelectAgeMonthsDialogFragment : SelectItemDialogFragment<Int>(
    Int::class.java,
    R.string.title_select_age_in_months
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_AGE_MONTHS) =
            SelectAgeMonthsDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_AGE_MONTHS = "REQUEST_KEY_SELECT_AGE_MONTHS"
    }

    override fun queryItems(): List<Int> {
        return (0..11).toList()
    }

    override fun textForItem(item: Int): String {
        return getString(R.string.age_months,
            item,
            resources.getQuantityString(R.plurals.age_number_of_months, item)
        )
    }
}
