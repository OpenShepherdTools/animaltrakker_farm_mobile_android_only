package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Drug(
    override val id: Int,
    val typeId: Int,
    val officialName: String,
    val genericName: String,
    val isRemovable: Boolean,
    val userTaskName: String
) : Parcelable, HasIdentity<Int>, HasName {

    override val name: String
        get() = genericName
}
