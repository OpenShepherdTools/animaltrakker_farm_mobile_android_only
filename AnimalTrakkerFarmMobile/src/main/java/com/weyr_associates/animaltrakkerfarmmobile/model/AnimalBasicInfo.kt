package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AnimalBasicInfo(
    override val id: Int,
    override val name: String,
    val flockPrefix: String?,
    val ownerName: String?,
    val ids: List<IdBasicInfo> = emptyList(),
    val speciesId: Int,
    val speciesCommonName: String
) : Parcelable, HasIdentity<Int>, HasName
