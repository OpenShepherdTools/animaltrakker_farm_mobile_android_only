package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.IdLocation
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdLocationRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdLocationRepositoryImpl

class SelectIdLocationDialogFragment : SelectItemDialogFragment<IdLocation>(
    IdLocation::class.java,
    R.string.title_select_id_location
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

    private lateinit var databaseHandler: DatabaseHandler
    private lateinit var idLocationRepo: IdLocationRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databaseHandler = DatabaseHandler.create(requireContext())
        idLocationRepo = IdLocationRepositoryImpl(databaseHandler)
    }

    override fun onDestroy() {
        super.onDestroy()
        databaseHandler.close()
    }

    override fun queryItems(): List<IdLocation> {
        return idLocationRepo.queryIdLocations()
    }

    override fun textForItem(item: IdLocation): String {
        return item.name
    }
}
