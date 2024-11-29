package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class IdColor(
    override val id: EntityId,
    override val name: String,
    override val abbreviation: String,
    val order: Int
) : Parcelable, HasIdentity, HasName, HasAbbreviation {
    companion object {

        const val ID_COLOR_ID_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000014" //TODO: UUID CONSTANT
        const val ID_COLOR_ID_NOT_APPLICABLE_RAW = "00000000-0000-0000-0000-000000000015" //TODO: UUID CONSTANT

        val ID_COLOR_ID_UNKNOWN = EntityId(ID_COLOR_ID_UNKNOWN_RAW)
        val ID_COLOR_ID_NOT_APPLICABLE = EntityId(ID_COLOR_ID_NOT_APPLICABLE_RAW)
    }
}
