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
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectIdTypeDialogFragment.Companion.REQUEST_KEY_SELECT_ID_TYPE
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.filterByName
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdTypeRepositoryImpl

class SelectIdTypeDialogFragment : SelectItemDialogFragment<IdType>(
    IdType::class.java,
    R.string.title_select_id_type,
    provideFilter = false
) {

    companion object {
        @JvmStatic
        fun newInstance(
            requestKey: String = REQUEST_KEY_SELECT_ID_TYPE,
            isOptional: Boolean = false
        ) =
            SelectIdTypeDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                    putBoolean(SelectItem.EXTRA_IS_OPTIONAL, isOptional)
                }
            }

        const val REQUEST_KEY_SELECT_ID_TYPE = "REQUEST_KEY_SELECT_ID_TYPE"
    }

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<IdType> {
        return Factory(context)
    }

    private class Factory(
        context: Context
    ) : EntityItemDelegateFactory<IdType, Int>(context) {
        override fun createDataSource(): ItemDataSource<IdType> {
            return object : EntityItemDataSource<IdType>(appContext) {
                private val idTypeRepo = IdTypeRepositoryImpl(databaseHandler)
                override suspend fun queryItems(filterText: String): List<IdType> {
                    return idTypeRepo.queryIdTypes().filterByName(filterText)
                }
            }
        }
    }
}

// region Launch Helpers

fun FragmentActivity.idTypeSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<IdType>? = null,
    onItemSelected: (IdType) -> Unit
): ItemSelectionPresenter<IdType> {
    return idTypeSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun FragmentActivity.optionalIdTypeSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<IdType>? = null,
    onItemSelected: (IdType?) -> Unit
): ItemSelectionPresenter<IdType> {
    return optionalIdTypeSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun Fragment.idTypeSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<IdType>? = null,
    onItemSelected: (IdType) -> Unit
): ItemSelectionPresenter<IdType> {
    return idTypeSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun Fragment.optionalIdTypeSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<IdType>? = null,
    onItemSelected: (IdType?) -> Unit
): ItemSelectionPresenter<IdType> {
    return optionalIdTypeSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

private fun idTypeSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    button: Button?,
    requestKey: String?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<IdType>?,
    onItemSelected: (IdType) -> Unit
): ItemSelectionPresenter<IdType> {
    val requestKeyActual = requestKey ?: REQUEST_KEY_SELECT_ID_TYPE
    return itemSelectionPresenter(
        registrar,
        requestKeyActual,
        button,
        hintText,
        itemDisplayTextProvider.orNameAsDefault(),
        onItemSelected
    ) { SelectIdTypeDialogFragment.newInstance(requestKeyActual) }
}

private fun optionalIdTypeSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    button: Button?,
    requestKey: String?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<IdType>?,
    onItemSelected: (IdType?) -> Unit
): ItemSelectionPresenter<IdType> {
    val requestKeyActual = requestKey ?: REQUEST_KEY_SELECT_ID_TYPE
    return optionalItemSelectionPresenter(
        registrar,
        requestKeyActual,
        button,
        hintText,
        itemDisplayTextProvider.orNameAsDefault(),
        onItemSelected
    ) { SelectIdTypeDialogFragment.newInstance(requestKeyActual) }
}

// endregion
