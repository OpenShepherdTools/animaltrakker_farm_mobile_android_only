package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Trait(
    override val id: EntityId,
    override val name: String,
    val typeId: EntityId,
    val unitsTypeId: EntityId,
    val order: Int
) : Parcelable, HasIdentity, HasName {
    companion object {

        const val TYPE_ID_BASIC_RAW = "00000000-0000-0000-0000-000000000001" //TODO: UUID CONSTANT
        const val TYPE_ID_UNIT_RAW = "00000000-0000-0000-0000-000000000002" //TODO: UUID CONSTANT
        const val TYPE_ID_OPTION_RAW = "00000000-0000-0000-0000-000000000003" //TODO: UUID CONSTANT

        val TYPE_ID_BASIC = EntityId(TYPE_ID_BASIC_RAW)
        val TYPE_ID_UNIT = EntityId(TYPE_ID_UNIT_RAW)
        val TYPE_ID_OPTION = EntityId(TYPE_ID_OPTION_RAW)
    }
}
