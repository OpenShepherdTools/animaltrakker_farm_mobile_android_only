package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.EntityItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDelegateFactory
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdColorRepositoryImpl

class SelectIdColorDialogFragment : SelectItemDialogFragment<IdColor>(
    IdColor::class.java,
    R.string.title_select_id_color,
    provideFilter = false
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_ID_COLOR) =
            SelectIdColorDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_ID_COLOR = "REQUEST_KEY_SELECT_ID_COLOR"
    }

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<IdColor> {
        return Factory(context)
    }

    private class Factory(
        context: Context
    ) : EntityItemDelegateFactory<IdColor, Int>(context) {
        override fun createDataSource(): ItemDataSource<IdColor> {
            return object : EntityItemDataSource<IdColor>(appContext) {
                private val idColorRepo = IdColorRepositoryImpl(databaseHandler)
                override suspend fun queryItems(filterText: String): List<IdColor> {
                    return idColorRepo.queryIdColors().filter {
                        it.name.contains(filterText)
                    }
                }
            }
        }
    }
}
