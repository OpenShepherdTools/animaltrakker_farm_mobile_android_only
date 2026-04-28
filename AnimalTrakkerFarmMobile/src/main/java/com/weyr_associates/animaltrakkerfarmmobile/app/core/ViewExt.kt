package com.weyr_associates.animaltrakkerfarmmobile.app.core

import android.view.View
import android.view.inputmethod.InputMethodManager

fun View.hideKeyboard() {
    context.getSystemService(InputMethodManager::class.java)
        ?.hideSoftInputFromWindow(windowToken, 0)
}
