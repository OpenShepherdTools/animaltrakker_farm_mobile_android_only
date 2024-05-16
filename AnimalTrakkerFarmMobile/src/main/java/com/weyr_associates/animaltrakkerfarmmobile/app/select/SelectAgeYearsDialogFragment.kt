package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment

class SelectAgeYearsDialogFragment() : SelectItemDialogFragment<Int>(
    Int::class.java,
    R.string.title_select_age_in_years
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_AGE_YEARS) =
            SelectAgeYearsDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
            }
        }

        const val REQUEST_KEY_SELECT_AGE_YEARS = "REQUEST_KEY_SELECT_AGE_YEARS"
    }
    override fun queryItems(): List<Int> {
        return (0..11).toList()
    }

    override fun textForItem(item: Int): String {
        return getString(
            R.string.age_years,
            item,
            resources.getQuantityString(R.plurals.age_number_of_years, item)
        )
    }
}
