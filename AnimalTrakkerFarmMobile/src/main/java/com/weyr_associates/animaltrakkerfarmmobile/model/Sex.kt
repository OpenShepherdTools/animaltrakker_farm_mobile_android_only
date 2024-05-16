package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Sex(
    val id: Int,
    val name: String,
    val abbreviation: String,
    val standard: String,
    val standardAbbreviation: String,
    val order: Int,
    val speciesId: Int
) : Parcelable
