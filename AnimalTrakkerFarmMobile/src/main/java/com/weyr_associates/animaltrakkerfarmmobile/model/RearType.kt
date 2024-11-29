package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class RearType(
    override val id: EntityId,
    override val name: String,
    val abbreviation: String,
    val order: Int
) : Parcelable, HasIdentity, HasName {
    companion object {

        const val ID_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000042" //TODO: UUID CONSTANT
        val ID_UNKNOWN = EntityId(ID_UNKNOWN_RAW)

        const val REAR_TYPE_MISSING = "Missing Rear Type"
    }
}
