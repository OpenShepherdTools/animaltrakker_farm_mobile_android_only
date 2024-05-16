package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.State
import com.weyr_associates.animaltrakkerfarmmobile.repository.StateRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.StateRepositoryImpl

class SelectStateBottomSheetFragment : SelectItemDialogFragment<State>(
    State::class.java,
    R.string.title_select_state
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_STATE) =
            SelectStateBottomSheetFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_STATE = "REQUEST_KEY_SELECT_STATE"
    }

    private lateinit var databaseHandler: DatabaseHandler
    private lateinit var statesRepo: StateRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databaseHandler = DatabaseHandler.create(requireContext())
        statesRepo = StateRepositoryImpl(databaseHandler)
    }

    override fun onDestroy() {
        super.onDestroy()
        databaseHandler.closeDB()
    }

    override fun queryItems(): List<State> {
        return statesRepo.queryStates()
    }

    override fun textForItem(item: State): String {
        return item.name
    }
}
