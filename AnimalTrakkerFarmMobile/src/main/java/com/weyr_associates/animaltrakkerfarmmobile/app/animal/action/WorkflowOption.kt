package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
enum class WorkflowOption : Parcelable {
    DRUG,
    CHECK_HOOVES,
    CHECK_HORNS,
    SHOE,
    SHEAR,
    WEAN,
    WEIGH,
    NOTE,
    ALERT,
    TISSUE_SAMPLE,
    EVALUATION
}
