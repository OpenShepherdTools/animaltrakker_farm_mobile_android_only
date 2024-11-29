package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Parcelize
data class Species(
    override val id: EntityId,
    val commonName: String,
    val genericName: String,
    val earlyFemaleBreedingAgeDays: Int,
    val earlyGestationLengthDays: Int,
    val lateGestationLengthDays: Int,
    val typicalGestationLengthDays: Int
) : Parcelable, HasIdentity, HasName {

    @IgnoredOnParcel
    override val name: String = commonName

    companion object {

        const val ID_SHEEP_RAW = "00000000-0000-0000-0000-000000000001" //TODO: UUID CONSTANT
        const val ID_GOAT_RAW = "00000000-0000-0000-0000-000000000002" //TODO: UUID CONSTANT
        const val ID_CATTLE_RAW = "00000000-0000-0000-0000-000000000003" //TODO: UUID CONSTANT
        const val ID_HORSE_RAW = "00000000-0000-0000-0000-000000000004" //TODO: UUID CONSTANT
        const val ID_DONKEY_RAW = "00000000-0000-0000-0000-000000000005" //TODO: UUID CONSTANT
        const val ID_PIG_RAW = "00000000-0000-0000-0000-000000000006" //TODO: UUID CONSTANT

        val ID_SHEEP = EntityId(ID_SHEEP_RAW)
        val ID_GOAT = EntityId(ID_GOAT_RAW)
        val ID_CATTLE = EntityId(ID_CATTLE_RAW)
        val ID_HORSE = EntityId(ID_HORSE_RAW)
        val ID_DONKEY = EntityId(ID_DONKEY_RAW)
        val ID_PIG = EntityId(ID_PIG_RAW)
    }
}
