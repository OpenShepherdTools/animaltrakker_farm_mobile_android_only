package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class State(
    val id: Int,
    val name: String,
    val abbreviation: String,
    val countryId: Int,
    val order: Int
) : Parcelable
