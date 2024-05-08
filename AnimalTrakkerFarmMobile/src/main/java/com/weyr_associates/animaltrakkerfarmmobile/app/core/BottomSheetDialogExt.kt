package com.weyr_associates.animaltrakkerfarmmobile.app.core

import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog

fun BottomSheetDialog.makeFullScreenModal() {
    with(behavior) {
        isHideable = false
        isDraggable = false
        isFitToContents = false
        halfExpandedRatio = 0.99f
        saveFlags = BottomSheetBehavior.SAVE_ALL
        state = BottomSheetBehavior.STATE_EXPANDED
    }
}
