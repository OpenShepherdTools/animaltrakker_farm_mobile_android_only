package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
enum class WorkflowOption : Parcelable {
    DRUG,
    VACCINE,
    DEWORMER,
    CHECK_HOOVES,
    CHECK_HORNS,
    SHOE,
    SHEAR,
    WEAN,
    WEIGH,
    NOTE,
    ALERT
}
