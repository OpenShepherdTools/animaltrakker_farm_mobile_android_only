package com.weyr_associates.animaltrakkerfarmmobile.app.core.select

import android.widget.Button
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
