package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.app.Activity
import android.widget.Button
import androidx.annotation.StringRes
import androidx.fragment.app.Fragment
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.NoItemDisplayTextProvider
import com.weyr_associates.animaltrakkerfarmmobile.model.HasAbbreviation
import com.weyr_associates.animaltrakkerfarmmobile.model.HasName

fun <T> entitySelectionPresenterForName(
    button: Button? = null, onSelectItem: (() -> Unit)? = null, hintText: String? = null
): ItemSelectionPresenter<T> where T : HasName {
    return ItemSelectionPresenter<T>(button).apply {
        itemDisplayTextProvider = NameDisplayTextProvider
        if (onSelectItem != null) { this.onSelectItem = onSelectItem }
        if (hintText != null) { noItemDisplayTextProvider = NoItemDisplayTextProvider { hintText }}
    }
}

fun <T> Activity.entitySelectionPresenterForName(
    button: Button? = null, onSelectItem: (() -> Unit)? = null, @StringRes hintTextResId: Int? = null
): ItemSelectionPresenter<T> where T : HasName {
    return entitySelectionPresenterForName(button, onSelectItem, hintTextResId?.let { getString(it) })
}

fun <T> Fragment.entitySelectionPresenterForName(
    button: Button? = null, onSelectItem: (() -> Unit)? = null, @StringRes hintTextResId: Int? = null
): ItemSelectionPresenter<T> where T : HasName {
    return entitySelectionPresenterForName(button, onSelectItem, hintTextResId?.let { getString(it) })
}

fun <T> entitySelectionPresenterForAbbreviation(
    button: Button? = null, onSelectItem: (() -> Unit)? = null, hintText: String? = null
): ItemSelectionPresenter<T> where T : HasAbbreviation {
    return ItemSelectionPresenter<T>(button).apply {
        itemDisplayTextProvider = AbbreviationDisplayTextProvider
        if (onSelectItem != null) { this.onSelectItem = onSelectItem }
        if (hintText != null) { noItemDisplayTextProvider = NoItemDisplayTextProvider { hintText }}
    }
}

fun <T> Activity.entitySelectionPresenterForAbbreviation(
    button: Button? = null, onSelectItem: (() -> Unit)? = null, @StringRes hintTextResId: Int? = null
): ItemSelectionPresenter<T> where T : HasAbbreviation {
    return entitySelectionPresenterForAbbreviation(button, onSelectItem, hintTextResId?.let { getString(it) })
}

fun <T> Fragment.entitySelectionPresenterForAbbreviation(
    button: Button? = null, onSelectItem: (() -> Unit)? = null, @StringRes hintTextResId: Int? = null
): ItemSelectionPresenter<T> where T : HasAbbreviation {
    return entitySelectionPresenterForAbbreviation(button, onSelectItem, hintTextResId?.let { getString(it) })
}
