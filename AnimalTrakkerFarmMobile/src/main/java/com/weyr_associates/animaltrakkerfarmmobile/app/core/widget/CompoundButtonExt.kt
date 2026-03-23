package com.weyr_associates.animaltrakkerfarmmobile.app.core.widget

import android.widget.CompoundButton

fun CompoundButton.updateCheckedState(isChecked: Boolean, listener: CompoundButton.OnCheckedChangeListener) {
    setOnCheckedChangeListener(null)
    setChecked(isChecked)
    setOnCheckedChangeListener(listener)
}
