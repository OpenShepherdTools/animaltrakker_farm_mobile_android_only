package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UnitOfMeasure(
    override val id: EntityId,
    override val name: String,
    override val abbreviation: String,
    val type: Type,
    val order: Int = Int.MAX_VALUE
) : Parcelable, HasIdentity, HasName, HasAbbreviation {
    companion object {

        const val SALE_PRICE_US_DOLLARS_RAW = "00000000-0000-0000-0000-000000000008" //TODO: UUID CONSTANT

        const val TIME_UNIT_DAYS_RAW = "00000000-0000-0000-0000-000000000005" //TODO: UUID CONSTANT
        const val TIME_UNIT_HOURS_RAW = "00000000-0000-0000-0000-000000000006" //TODO: UUID CONSTANT
        const val TIME_UNIT_YEARS_RAW = "00000000-0000-0000-0000-000000000021" //TODO: UUID CONSTANT
        const val TIME_UNIT_MONTHS_RAW = "00000000-0000-0000-0000-000000000022" //TODO: UUID CONSTANT
        const val TIME_UNIT_WEEKS_RAW = "00000000-0000-0000-0000-000000000023" //TODO: UUID CONSTANT
        const val TIME_UNIT_SECONDS_RAW = "00000000-0000-0000-0000-000000000024" //TODO: UUID CONSTANT

        val SALE_PRICE_US_DOLLARS = EntityId(SALE_PRICE_US_DOLLARS_RAW)

        val TIME_UNIT_DAYS = EntityId(TIME_UNIT_DAYS_RAW)
        val TIME_UNIT_HOURS = EntityId(TIME_UNIT_HOURS_RAW)
        val TIME_UNIT_YEARS = EntityId(TIME_UNIT_YEARS_RAW)
        val TIME_UNIT_MONTHS = EntityId(TIME_UNIT_MONTHS_RAW)
        val TIME_UNIT_WEEKS = EntityId(TIME_UNIT_WEEKS_RAW)
        val TIME_UNIT_SECONDS = EntityId(TIME_UNIT_SECONDS_RAW)

        val NONE = UnitOfMeasure(
            id = EntityId.UNKNOWN,
            name = "None",
            abbreviation = "None",
            type = Type.NONE,
            order = Int.MAX_VALUE
        )
    }

    @Parcelize
    data class Type(
        val id: EntityId,
        val name: String,
        val order: Int = Int.MAX_VALUE
    ) : Parcelable {
        companion object {
            val NONE = Type(
                id = EntityId.UNKNOWN,
                name = "None",
                order = Int.MAX_VALUE
            )

            const val ID_WEIGHT_RAW = "00000000-0000-0000-0000-000000000001" //TODO: UUID CONSTANT
            const val ID_CURRENCY_RAW = "00000000-0000-0000-0000-000000000003" //TODO: UUID CONSTANT
            const val ID_TIME_RAW = "00000000-0000-0000-0000-000000000004" //TODO: UUID CONSTANT

            val ID_WEIGHT = EntityId(ID_WEIGHT_RAW)
            val ID_CURRENCY = EntityId(ID_CURRENCY_RAW)
            val ID_TIME = EntityId(ID_TIME_RAW)
        }
        val isWeight: Boolean
            get() = when (id) {
                ID_WEIGHT -> true
                else -> false
            }
    }
}
