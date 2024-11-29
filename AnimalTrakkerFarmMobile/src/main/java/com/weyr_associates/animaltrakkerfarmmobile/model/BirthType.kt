package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class BirthType(
    override val id: EntityId,
    override val name: String,
    val abbreviation: String,
    val order: Int
) : Parcelable, HasIdentity, HasName {
    companion object {

        const val ID_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000042" //TODO: UUID CONSTANT
        val ID_UNKNOWN = EntityId(ID_UNKNOWN_RAW)

        val ID_SINGLE = EntityId("00000000-0000-0000-0000-000000000001") //TODO: UUID CONSTANT
        val ID_TWIN = EntityId("00000000-0000-0000-0000-000000000002") //TODO: UUID CONSTANT
        val ID_TRIPLET = EntityId("00000000-0000-0000-0000-000000000003") //TODO: UUID CONSTANT
        val ID_QUADRUPLET = EntityId("00000000-0000-0000-0000-000000000004") //TODO: UUID CONSTANT
        val ID_QUINTUPLET = EntityId("00000000-0000-0000-0000-000000000005") //TODO: UUID CONSTANT
        val ID_SEXTUPLET = EntityId("00000000-0000-0000-0000-000000000006") //TODO: UUID CONSTANT
        val ID_SEVEN = EntityId("00000000-0000-0000-0000-000000000007") //TODO: UUID CONSTANT
        val ID_EIGHT = EntityId("00000000-0000-0000-0000-000000000008") //TODO: UUID CONSTANT
        val ID_NINE = EntityId("00000000-0000-0000-0000-000000000009") //TODO: UUID CONSTANT
        val ID_TEN = EntityId("00000000-0000-0000-0000-000000000010") //TODO: UUID CONSTANT
        val ID_ELEVEN = EntityId("00000000-0000-0000-0000-000000000011") //TODO: UUID CONSTANT
        val ID_TWELVE = EntityId("00000000-0000-0000-0000-000000000012") //TODO: UUID CONSTANT
        val ID_THIRTEEN = EntityId("00000000-0000-0000-0000-000000000013") //TODO: UUID CONSTANT
        val ID_FOURTEEN = EntityId("00000000-0000-0000-0000-000000000014") //TODO: UUID CONSTANT
        val ID_FIFTEEN = EntityId("00000000-0000-0000-0000-000000000015") //TODO: UUID CONSTANT
        val ID_SIXTEEN = EntityId("00000000-0000-0000-0000-000000000016") //TODO: UUID CONSTANT

        const val BIRTH_TYPE_MISSING = "Missing Birth Type"

        fun mapOffspringCountToBirthType(count: Int): EntityId {
            return when (count) {
                1 -> ID_SINGLE
                2 -> ID_TWIN
                3 -> ID_TRIPLET
                4 -> ID_QUADRUPLET
                5 -> ID_QUINTUPLET
                6 -> ID_SEXTUPLET
                7 -> ID_SEVEN
                8 -> ID_EIGHT
                9 -> ID_NINE
                10 -> ID_TEN
                11 -> ID_ELEVEN
                12 -> ID_TWELVE
                13 -> ID_THIRTEEN
                14 -> ID_FOURTEEN
                15 -> ID_FIFTEEN
                16 -> ID_SIXTEEN
                else -> ID_UNKNOWN
            }
        }
    }
}
