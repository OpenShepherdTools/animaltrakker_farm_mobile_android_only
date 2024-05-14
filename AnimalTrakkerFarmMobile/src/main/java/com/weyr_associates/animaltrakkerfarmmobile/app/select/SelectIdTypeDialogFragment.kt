package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdTypeRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdTypeRepositoryImpl

class SelectIdTypeDialogFragment : SelectItemDialogFragment<IdType>(
    IdType::class.java,
    R.string.title_select_id_type
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_ID_TYPE) =
            SelectIdTypeDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_ID_TYPE = "REQUEST_KEY_SELECT_ID_TYPE"
    }

    private lateinit var databaseHandler: DatabaseHandler
    private lateinit var idTypeRepo: IdTypeRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databaseHandler = DatabaseHandler.create(requireContext())
        idTypeRepo = IdTypeRepositoryImpl(databaseHandler)
    }

    override fun onDestroy() {
        super.onDestroy()
        databaseHandler.close()
    }

    override fun queryItems(): List<IdType> {
        return idTypeRepo.queryIdTypes()
    }

    override fun textForItem(item: IdType): String {
        return item.name
    }
}
