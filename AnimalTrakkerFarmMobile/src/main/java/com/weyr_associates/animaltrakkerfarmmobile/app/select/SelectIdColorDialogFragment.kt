package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdColorRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdColorRepositoryImpl

class SelectIdColorDialogFragment : SelectItemDialogFragment<IdColor>(
    IdColor::class.java,
    R.string.title_select_id_color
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

    private lateinit var databaseHandler: DatabaseHandler
    private lateinit var idColorRepo: IdColorRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databaseHandler = DatabaseHandler.create(requireContext())
        idColorRepo = IdColorRepositoryImpl(databaseHandler)
    }

    override fun onDestroy() {
        super.onDestroy()
        databaseHandler.close()
    }

    override fun queryItems(): List<IdColor> {
        return idColorRepo.queryIdColors()
    }

    override fun textForItem(item: IdColor): String {
        return item.name
    }
}
