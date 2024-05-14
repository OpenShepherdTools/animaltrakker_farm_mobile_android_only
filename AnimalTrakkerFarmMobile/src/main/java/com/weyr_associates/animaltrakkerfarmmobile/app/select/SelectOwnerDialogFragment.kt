package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.Contact
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.repository.ContactRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.OwnerRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.ContactRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.OwnerRepositoryImpl

class SelectOwnerDialogFragment : SelectItemDialogFragment<Owner>(
    Owner::class.java,
    R.string.title_select_owner
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_OWNER) =
            SelectOwnerDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_OWNER = "REQUEST_KEY_SELECT_OWNER"
    }

    private lateinit var databaseHandler: DatabaseHandler
    private lateinit var ownerRepo: OwnerRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databaseHandler = DatabaseHandler.create(requireContext())
        ownerRepo = OwnerRepositoryImpl(databaseHandler)
    }

    override fun queryItems(): List<Owner> {
        return ownerRepo.queryOwners()
    }

    override fun textForItem(item: Owner): String {
        return item.name
    }
}
