package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class ServiceType(
    override val id: EntityId,
    override val name: String,
    override val abbreviation: String,
    val order: Int
) : Parcelable, HasIdentity, HasName, HasAbbreviation {
    companion object {
        const val ID_NATURAL_COVER_RAW = "00000000-0000-0000-0000-000000000001" //TODO: UUID CONSTANT
        val ID_NATURAL_COVER = EntityId(ID_NATURAL_COVER_RAW)
    }
}
