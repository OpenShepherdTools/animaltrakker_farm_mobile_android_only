package com.weyr_associates.animaltrakkerfarmmobile.app.core

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ErrorReport(
    val action: String,
    val summary: String,
    val error: Throwable?
) : Parcelable
