package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.os.Bundle
import androidx.recyclerview.widget.DiffUtil
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDelegateFactory
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDisplayTextProvider
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.recyclerview.SimpleItemCallbacks

class SelectAgeMonthsDialogFragment : SelectItemDialogFragment<Int>(
    Int::class.java,
    R.string.title_select_age_in_months,
    provideFilter = false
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

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<Int> {
        return Factory(context)
    }

    private class Factory(context: Context) : ItemDelegateFactory<Int> {

        private val appContext: Context = context.applicationContext

        override fun createDataSource(): ItemDataSource<Int> {
            return object : ItemDataSource<Int> {
                override suspend fun queryItems(filterText: String): List<Int> {
                    return (0..11).toList()
                }
            }
        }

        override fun createItemDiffCallback(): DiffUtil.ItemCallback<Int> {
            return SimpleItemCallbacks.INTEGERS
        }

        override fun createDisplayTextProvider(): ItemDisplayTextProvider<Int> {
            return ItemDisplayTextProvider { item ->
                appContext.getString(
                    R.string.format_age_months,
                    item,
                    appContext.resources.getQuantityString(R.plurals.age_number_of_months, item)
                )
            }
        }
    }
}
