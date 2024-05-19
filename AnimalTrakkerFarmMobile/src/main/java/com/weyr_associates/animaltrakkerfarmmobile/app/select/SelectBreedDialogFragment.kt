package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.os.Bundle
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.EntityItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDelegateFactory
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.model.Breed
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.BreedRepositoryImpl

class SelectBreedDialogFragment : SelectItemDialogFragment<Breed>(
    Breed::class.java,
    R.string.title_select_breed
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

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<Breed> {
        return Factory(context, requireArguments().getInt(EXTRA_SPECIES_ID))
    }

    private class Factory(
        context: Context,
        private val speciesId: Int
    ) : EntityItemDelegateFactory<Breed, Int>(context) {
        override fun createDataSource(): ItemDataSource<Breed> {
            return object : EntityItemDataSource<Breed>(appContext) {
                private val breedRepo = BreedRepositoryImpl(databaseHandler)
                override suspend fun queryItems(filterText: String): List<Breed> {
                    return breedRepo.queryBreedsForSpecies(speciesId).filter {
                        it.name.contains(filterText)
                    }
                }
            }
        }
    }
}
