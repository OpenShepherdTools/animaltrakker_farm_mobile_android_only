package com.weyr_associates.animaltrakkerfarmmobile

import androidx.fragment.app.Fragment

fun Fragment.checkDatabaseIsPresentThen(onPresent: () -> Unit) {
    requireActivity().checkDatabaseIsPresentThen(onPresent)
}
