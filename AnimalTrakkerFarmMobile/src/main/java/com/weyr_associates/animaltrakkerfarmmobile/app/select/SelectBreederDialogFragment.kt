package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DiffUtil.ItemCallback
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
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.BreederRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectBreederDialogFragment.Companion.REQUEST_KEY_SELECT_BREEDER
import com.weyr_associates.animaltrakkerfarmmobile.model.Breeder
import com.weyr_associates.animaltrakkerfarmmobile.model.filterByName

class SelectBreederDialogFragment : SelectItemDialogFragment<Breeder>(
    Breeder::class.java,
    R.string.title_select_breeder
) {

    companion object {
        @JvmStatic
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_BREEDER) =
            SelectBreederDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_BREEDER = "REQUEST_KEY_SELECT_BREEDER"
    }

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<Breeder> {
        return Factory(context)
    }

    private class Factory(context: Context) : ItemDelegateFactory<Breeder> {

        private val appContext = context.applicationContext

        override fun createDataSource(): ItemDataSource<Breeder> {
            return object : EntityItemDataSource<Breeder>(appContext) {
                private val breederRepo = BreederRepositoryImpl(databaseHandler)
                override suspend fun queryItems(filterText: String): List<Breeder> {
                    return breederRepo.queryBreeders().filterByName(filterText)
                }
            }
        }

        override fun createItemDiffCallback(): ItemCallback<Breeder> {
            return object : ItemCallback<Breeder>() {
                override fun areItemsTheSame(oldItem: Breeder, newItem: Breeder): Boolean {
                    return oldItem.id == newItem.id && oldItem.type == newItem.type
                }

                override fun areContentsTheSame(oldItem: Breeder, newItem: Breeder): Boolean {
                    return oldItem == newItem
                }
            }
        }

        override fun createDisplayTextProvider(): ItemDisplayTextProvider<Breeder> {
            return NameDisplayTextProvider
        }
    }
}

// region Launch Helpers

fun FragmentActivity.breederSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<Breeder>? = null,
    onItemSelected: (Breeder) -> Unit
): ItemSelectionPresenter<Breeder> {
    return breederSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun Fragment.breederSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<Breeder>? = null,
    onItemSelected: (Breeder) -> Unit
): ItemSelectionPresenter<Breeder> {
    return breederSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

private fun breederSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    button: Button?,
    requestKey: String?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<Breeder>?,
    onItemSelected: (Breeder) -> Unit
): ItemSelectionPresenter<Breeder> {
    val requestKeyActual = requestKey ?: REQUEST_KEY_SELECT_BREEDER
    return itemSelectionPresenter(
        registrar,
        requestKeyActual,
        button,
        hintText,
        itemDisplayTextProvider.orNameAsDefault(),
        onItemSelected
    ) { SelectBreederDialogFragment.newInstance(requestKeyActual) }
}

// endregion
