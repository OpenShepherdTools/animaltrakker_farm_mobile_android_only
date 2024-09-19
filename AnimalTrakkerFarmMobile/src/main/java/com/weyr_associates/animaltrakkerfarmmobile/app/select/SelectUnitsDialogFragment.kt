package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.FragmentResultListenerRegistrar
import com.weyr_associates.animaltrakkerfarmmobile.app.core.asFragmentResultListenerRegistrar
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.EntityItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDelegateFactory
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDisplayTextProvider
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.itemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.optionalItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.UnitOfMeasureRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.model.UnitOfMeasure
import com.weyr_associates.animaltrakkerfarmmobile.model.filterByName

class SelectUnitsDialogFragment : SelectItemDialogFragment<UnitOfMeasure>(
    UnitOfMeasure::class.java,
    R.string.title_select_units
) {
    companion object {
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_UNITS) =
            SelectUnitsDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_UNITS = "REQUEST_KEY_SELECT_UNITS"
    }

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<UnitOfMeasure> {
        return Factory(context)
    }

    private class Factory(context: Context) : EntityItemDelegateFactory<UnitOfMeasure,Int>(context) {
        override fun createDataSource(): ItemDataSource<UnitOfMeasure> {
            return object : EntityItemDataSource<UnitOfMeasure>(appContext) {
                private val repo = UnitOfMeasureRepositoryImpl(databaseHandler)
                override suspend fun queryItems(filterText: String): List<UnitOfMeasure> {
                    return repo.queryUnitsOfMeasure().filterByName(filterText)
                }
            }
        }
    }
}

// region Launch Helpers

fun FragmentActivity.unitsSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<UnitOfMeasure>? = null,
    onItemSelected: (UnitOfMeasure) -> Unit
): ItemSelectionPresenter<UnitOfMeasure> {
    return unitsSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun FragmentActivity.optionalUnitsSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<UnitOfMeasure>? = null,
    onItemSelected: (UnitOfMeasure?) -> Unit
): ItemSelectionPresenter<UnitOfMeasure> {
    return optionalUnitsSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun Fragment.unitsSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<UnitOfMeasure>? = null,
    onItemSelected: (UnitOfMeasure) -> Unit
): ItemSelectionPresenter<UnitOfMeasure> {
    return unitsSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun Fragment.optionalUnitsSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<UnitOfMeasure>? = null,
    onItemSelected: (UnitOfMeasure?) -> Unit
): ItemSelectionPresenter<UnitOfMeasure> {
    return optionalUnitsSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

private fun unitsSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    button: Button?,
    requestKey: String?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<UnitOfMeasure>?,
    onItemSelected: (UnitOfMeasure) -> Unit
): ItemSelectionPresenter<UnitOfMeasure> {
    val requestKeyActual = requestKey ?: SelectUnitsDialogFragment.REQUEST_KEY_SELECT_UNITS
    return itemSelectionPresenter(
        registrar,
        requestKeyActual,
        button,
        hintText,
        itemDisplayTextProvider.orNameAsDefault(),
        onItemSelected
    ) { SelectUnitsDialogFragment.newInstance(requestKeyActual) }
}

private fun optionalUnitsSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    button: Button?,
    requestKey: String?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<UnitOfMeasure>?,
    onItemSelected: (UnitOfMeasure?) -> Unit
): ItemSelectionPresenter<UnitOfMeasure> {
    val requestKeyActual = requestKey ?: SelectUnitsDialogFragment.REQUEST_KEY_SELECT_UNITS
    return optionalItemSelectionPresenter(
        registrar,
        requestKeyActual,
        button,
        hintText,
        itemDisplayTextProvider.orNameAsDefault(),
        onItemSelected
    ) { SelectUnitsDialogFragment.newInstance(requestKeyActual) }
}

// endregion
