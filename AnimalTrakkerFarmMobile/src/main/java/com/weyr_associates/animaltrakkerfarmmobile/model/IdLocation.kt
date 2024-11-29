package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class IdLocation(
    override val id: EntityId,
    override val name: String,
    override val abbreviation: String,
    val order: Int
) : Parcelable, HasIdentity, HasName, HasAbbreviation {
    companion object {
        const val ID_LOCATION_ID_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000006" //TODO: UUID CONSTANT
        val ID_LOCATION_ID_UNKNOWN = EntityId(ID_LOCATION_ID_UNKNOWN_RAW)
    }
}
