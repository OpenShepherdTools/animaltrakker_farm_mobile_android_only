package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.FragmentResultListenerRegistrar
import com.weyr_associates.animaltrakkerfarmmobile.app.core.asFragmentResultListenerRegistrar
import com.weyr_associates.animaltrakkerfarmmobile.app.core.getEntityId
import com.weyr_associates.animaltrakkerfarmmobile.app.core.putEntityId
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.EntityItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDelegateFactory
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDisplayTextProvider
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.itemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.SexRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectSexDialogFragment.Companion.REQUEST_KEY_SELECT_SEX
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import com.weyr_associates.animaltrakkerfarmmobile.model.filterByName

class SelectSexDialogFragment : SelectItemDialogFragment<Sex>(
    Sex::class.java,
    R.string.title_select_sex,
    provideFilter = false
) {

    companion object {
        @JvmStatic
        fun newInstance(
            speciesId: EntityId,
            allowedSexStandards: Set<SexStandard> = emptySet(),
            requestKey: String = REQUEST_KEY_SELECT_SEX
        ) = SelectSexDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                    putEntityId(EXTRA_SPECIES_ID, speciesId)
                    putStringArrayList(
                        EXTRA_ALLOWED_SEX_STANDARDS,
                        ArrayList(allowedSexStandards.map { it.code })
                    )
                }
            }

        const val REQUEST_KEY_SELECT_SEX = "REQUEST_KEY_SELECT_SEX"
        private const val EXTRA_SPECIES_ID = "EXTRA_SPECIES_ID"
        private const val EXTRA_ALLOWED_SEX_STANDARDS = "EXTRA_ALLOWED_SEX_STANDARDS"
    }

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<Sex> {
        val allowedCodes = requireArguments()
            .getStringArrayList(EXTRA_ALLOWED_SEX_STANDARDS)
            ?.toSet() ?: emptySet()
        return Factory(
            context,
            requireArguments().getEntityId(EXTRA_SPECIES_ID),
            allowedCodes
        )
    }

    private class Factory(
        context: Context,
        private val speciesId: EntityId,
        private val allowedStandardCodes: Set<String>
    ) : EntityItemDelegateFactory<Sex>(context) {
        override fun createDataSource(): ItemDataSource<Sex> {
            return object : EntityItemDataSource<Sex>(appContext) {
                private val sexRepo = SexRepositoryImpl(databaseHandler)
                override suspend fun queryItems(filterText: String): List<Sex> {
                    return sexRepo.querySexesForSpeciesId(speciesId)
                        .let { sexes ->
                            if (allowedStandardCodes.isEmpty()) sexes
                            else sexes.filter { allowedStandardCodes.contains(it.standardAbbreviation) }
                        }
                        .filterByName(filterText)
                }
            }
        }
    }
}

// region Launch Helpers

fun FragmentActivity.sexSelectionPresenter(
    speciesId: EntityId,
    allowedSexStandards: Set<SexStandard> = emptySet(),
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<Sex>? = null,
    onItemSelected: (Sex) -> Unit
): ItemSelectionPresenter<Sex> {
    return sexSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        speciesId,
        allowedSexStandards,
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun Fragment.sexSelectionPresenter(
    speciesId: EntityId,
    allowedSexStandards: Set<SexStandard> = emptySet(),
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<Sex>? = null,
    onItemSelected: (Sex) -> Unit
): ItemSelectionPresenter<Sex> {
    return sexSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        speciesId,
        allowedSexStandards,
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

private fun sexSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    speciesId: EntityId,
    allowedSexStandards: Set<SexStandard>,
    button: Button?,
    requestKey: String?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<Sex>?,
    onItemSelected: (Sex) -> Unit
): ItemSelectionPresenter<Sex> {
    val requestKeyActual = requestKey ?: REQUEST_KEY_SELECT_SEX
    return itemSelectionPresenter(
        registrar,
        requestKeyActual,
        button,
        hintText,
        itemDisplayTextProvider.orNameAsDefault(),
        onItemSelected
    ) { SelectSexDialogFragment.newInstance(speciesId, allowedSexStandards, requestKeyActual) }
}

// endregion
