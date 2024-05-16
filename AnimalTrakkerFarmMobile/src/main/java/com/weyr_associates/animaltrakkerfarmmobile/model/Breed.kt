package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Breed(
    val id: Int,
    val name: String,
    val abbreviation: String,
    val order: Int,
    val speciedId: Int
) : Parcelable
