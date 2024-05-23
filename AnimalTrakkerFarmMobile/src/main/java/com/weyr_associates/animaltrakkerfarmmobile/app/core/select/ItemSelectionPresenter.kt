package com.weyr_associates.animaltrakkerfarmmobile.app.core.select

import android.os.Bundle
import android.os.Parcelable
import android.widget.Button
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.FragmentResultListener
import com.weyr_associates.animaltrakkerfarmmobile.app.core.FragmentResultListenerRegistrar
import java.lang.ref.WeakReference

class ItemSelectionPresenter<T>(button: Button? = null) {

    private var _button: WeakReference<Button?> = WeakReference(button)

    init {
        _button.get()?.setOnClickListener { onSelectItem.invoke() }
    }

    var button: Button?
        get() = _button.get()
        set(value) {
            _button.get()?.setOnClickListener(null)
            _button = WeakReference(value)
            value?.setOnClickListener { onSelectItem.invoke() }
        }

    var onSelectItem: () -> Unit = {}
    var itemDisplayTextProvider: ItemDisplayTextProvider<T> = ToStringItemDisplayTextProvider()
    var noItemDisplayTextProvider: NoItemDisplayTextProvider = EmptyNoItemDisplayTextProvider

    fun displaySelectedItem(item: T?) {
        val button = _button.get() ?: return
        button.text = when {
            item == null -> noItemDisplayTextProvider.displayTextForNoItem()
            else -> itemDisplayTextProvider.displayTextForItem(item)
        }
    }
}

fun intItemSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    requestKey: String,
    button: Button?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<Int>,
    onItemSelected: (Int) -> Unit,
    dialogFactory: () -> DialogFragment
): ItemSelectionPresenter<Int> {
    return itemSelectionPresenter(
        registrar,
        requestKey,
        button,
        hintText,
        itemDisplayTextProvider,
        onItemSelected = { _, data ->
            onItemSelected.invoke(
                data.selectedIntItem()
            )
        },
        dialogFactory
    )
}

fun stringItemSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    requestKey: String,
    button: Button?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<String>,
    onItemSelected: (String) -> Unit,
    dialogFactory: () -> DialogFragment
): ItemSelectionPresenter<String> {
    return itemSelectionPresenter(
        registrar,
        requestKey,
        button,
        hintText,
        itemDisplayTextProvider,
        onItemSelected = { _, data ->
            onItemSelected.invoke(
                data.selectedStringItem()
            )
        },
        dialogFactory
    )
}

fun <T> itemSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    requestKey: String,
    button: Button?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<T>,
    onItemSelected: (T) -> Unit,
    dialogFactory: () -> DialogFragment
): ItemSelectionPresenter<T> where T : Parcelable {
    return itemSelectionPresenter(
        registrar,
        requestKey,
        button,
        hintText,
        itemDisplayTextProvider,
        onItemSelected = { _, data ->
            @Suppress("DEPRECATION")
            onItemSelected.invoke(
                requireNotNull(
                    data.getParcelable(
                        SelectItem.EXTRA_SELECTED_ITEM
                    )
                )
            )
        },
        dialogFactory
    )
}

fun <T> itemSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    requestKey: String,
    button: Button?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<T>,
    onItemSelected: (String, Bundle) -> Unit,
    dialogFactory: () -> DialogFragment
): ItemSelectionPresenter<T> {
    return createItemSelectionPresenter(
        button, hintText, itemDisplayTextProvider
    ).also {
        registerToShowForFragmentResult(registrar, requestKey, it, onItemSelected) {
            dialogFactory.invoke()
        }
    }
}

private fun <T> createItemSelectionPresenter(
    button: Button?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<T>
): ItemSelectionPresenter<T> {
    return ItemSelectionPresenter<T>(button).apply {
        this.itemDisplayTextProvider = itemDisplayTextProvider
        this.noItemDisplayTextProvider = NoItemDisplayTextProvider { hintText ?: "" }
    }
}

private fun registerToShowForFragmentResult(
    registrar: FragmentResultListenerRegistrar,
    requestKey: String,
    presenter: ItemSelectionPresenter<*>,
    resultListener: FragmentResultListener,
    dialogFactory: () -> DialogFragment
) {
    registrar.registerForFragmentResult(
        requestKey, resultListener
    )
    presenter.onSelectItem = {
        dialogFactory.invoke().show(
            registrar.fragmentManager, requestKey
        )
    }
}
