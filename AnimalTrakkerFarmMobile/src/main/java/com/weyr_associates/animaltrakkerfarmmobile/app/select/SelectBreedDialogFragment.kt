package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.Breed
import com.weyr_associates.animaltrakkerfarmmobile.repository.BreedRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.BreedRepositoryImpl

class SelectBreedDialogFragment : SelectItemDialogFragment<Breed>(
    Breed::class.java, R.string.title_select_breed
) {

    companion object {
        @JvmStatic
        fun newInstance(speciesId: Int, requestKey: String = REQUEST_KEY_SELECT_BREED) =
            SelectBreedDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                    putInt(EXTRA_SPECIES_ID, speciesId)
                }
            }

        const val REQUEST_KEY_SELECT_BREED = "REQUEST_KEY_SELECT_BREED"
        private const val EXTRA_SPECIES_ID = "EXTRA_SPECIES_ID"
    }

    private lateinit var databaseHandler: DatabaseHandler
    private lateinit var breedRepo: BreedRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        databaseHandler = DatabaseHandler.create(requireContext())
        breedRepo = BreedRepositoryImpl(databaseHandler)
    }

    override fun onDestroy() {
        super.onDestroy()
        databaseHandler.close()
    }

    override fun queryItems(): List<Breed> {
        return breedRepo.queryBreedsForSpecies(
            requireArguments().getInt(EXTRA_SPECIES_ID)
        )
    }

    override fun textForItem(item: Breed): String {
        return item.name
    }
}
