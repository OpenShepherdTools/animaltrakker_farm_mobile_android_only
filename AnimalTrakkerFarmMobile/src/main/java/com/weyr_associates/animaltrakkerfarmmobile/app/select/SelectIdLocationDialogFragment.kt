package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.EntityItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDelegateFactory
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.IdLocation
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdLocationRepositoryImpl

class SelectIdLocationDialogFragment : SelectItemDialogFragment<IdLocation>(
    IdLocation::class.java,
    R.string.title_select_id_location,
    provideFilter = false
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_ID_LOCATION) =
            SelectIdLocationDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_ID_LOCATION = "REQUEST_KEY_SELECT_ID_LOCATION"
    }

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<IdLocation> {
        return Factory(context)
    }

    private class Factory(
        context: Context
    ) : EntityItemDelegateFactory<IdLocation, Int>(context) {
        override fun createDataSource(): ItemDataSource<IdLocation> {
            return object : EntityItemDataSource<IdLocation>(appContext) {
                private val idLocationRepo = IdLocationRepositoryImpl(databaseHandler)
                override suspend fun queryItems(filterText: String): List<IdLocation> {
                    return idLocationRepo.queryIdLocations().filter {
                        it.name.contains(filterText)
                    }
                }
            }
        }
    }
}
