package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Sex(
    override val id: Int,
    override val name: String,
    override val abbreviation: String,
    val standard: String,
    val standardAbbreviation: String,
    val order: Int,
    val speciesId: Int
) : Parcelable, HasIdentity<Int>, HasName, HasAbbreviation
