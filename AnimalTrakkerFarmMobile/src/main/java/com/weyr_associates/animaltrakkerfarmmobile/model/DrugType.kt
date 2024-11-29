package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DrugType(
    override val id: EntityId,
    override val name: String,
    val order: Int
) : Parcelable, HasIdentity, HasName {
    companion object {

        const val ID_DEWORMER_RAW = "00000000-0000-0000-0000-000000000001" //TODO: UUID CONSTANT
        const val ID_VACCINE_RAW = "00000000-0000-0000-0000-000000000002" //TODO: UUID CONSTANT
        const val ID_ANTIBIOTIC_RAW = "00000000-0000-0000-0000-000000000003" //TODO: UUID CONSTANT
        const val ID_HORMONE_RAW = "00000000-0000-0000-0000-000000000004" //TODO: UUID CONSTANT
        const val ID_COCCIDIOSTAT_RAW = "00000000-0000-0000-0000-000000000005" //TODO: UUID CONSTANT
        const val ID_FEED_SUPPLEMENT_RAW = "00000000-0000-0000-0000-000000000006" //TODO: UUID CONSTANT
        const val ID_ANALGESIC_RAW = "00000000-0000-0000-0000-000000000007" //TODO: UUID CONSTANT

        val ID_DEWORMER = EntityId(ID_DEWORMER_RAW)
        val ID_VACCINE = EntityId(ID_VACCINE_RAW)
        val ID_ANTIBIOTIC = EntityId(ID_ANTIBIOTIC_RAW)
        val ID_HORMONE = EntityId(ID_HORMONE_RAW)
        val ID_COCCIDIOSTAT = EntityId(ID_COCCIDIOSTAT_RAW)
        val ID_FEED_SUPPLEMENT = EntityId(ID_FEED_SUPPLEMENT_RAW)
        val ID_ANALGESIC = EntityId(ID_ANALGESIC_RAW)
    }
}
