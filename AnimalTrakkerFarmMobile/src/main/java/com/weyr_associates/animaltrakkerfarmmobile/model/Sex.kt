package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Sex(
    override val id: EntityId,
    override val name: String,
    override val abbreviation: String,
    val standard: String,
    val standardAbbreviation: String,
    val order: Int,
    val speciesId: EntityId
) : Parcelable, HasIdentity, HasName, HasAbbreviation {

    companion object {

        const val ID_SHEEP_RAM_RAW = "00000000-0000-0000-0000-000000000001" //TODO: UUID CONSTANT
        const val ID_SHEEP_EWE_RAW = "00000000-0000-0000-0000-000000000002" //TODO: UUID CONSTANT
        const val ID_SHEEP_WETHER_RAW = "00000000-0000-0000-0000-000000000003" //TODO: UUID CONSTANT
        const val ID_SHEEP_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000004" //TODO: UUID CONSTANT
        const val ID_GOAT_BUCK_RAW = "00000000-0000-0000-0000-000000000005" //TODO: UUID CONSTANT
        const val ID_GOAT_DOE_RAW = "00000000-0000-0000-0000-000000000006" //TODO: UUID CONSTANT
        const val ID_GOAT_WETHER_RAW = "00000000-0000-0000-0000-000000000007" //TODO: UUID CONSTANT
        const val ID_GOAT_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000008" //TODO: UUID CONSTANT
        const val ID_CATTLE_BULL_RAW = "00000000-0000-0000-0000-000000000009" //TODO: UUID CONSTANT
        const val ID_CATTLE_COW_RAW = "00000000-0000-0000-0000-000000000010" //TODO: UUID CONSTANT
        const val ID_CATTLE_STEER_RAW = "00000000-0000-0000-0000-000000000011" //TODO: UUID CONSTANT
        const val ID_CATTLE_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000012" //TODO: UUID CONSTANT
        const val ID_HORSE_STALLION_RAW = "00000000-0000-0000-0000-000000000013" //TODO: UUID CONSTANT
        const val ID_HORSE_MARE_RAW = "00000000-0000-0000-0000-000000000014" //TODO: UUID CONSTANT
        const val ID_HORSE_GELDING_RAW = "00000000-0000-0000-0000-000000000015" //TODO: UUID CONSTANT
        const val ID_HORSE_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000016" //TODO: UUID CONSTANT
        const val ID_DONKEY_JACK_RAW = "00000000-0000-0000-0000-000000000017" //TODO: UUID CONSTANT
        const val ID_DONKEY_JENNY_RAW = "00000000-0000-0000-0000-000000000018" //TODO: UUID CONSTANT
        const val ID_DONKEY_GELDING_RAW = "00000000-0000-0000-0000-000000000019" //TODO: UUID CONSTANT
        const val ID_DONKEY_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000020" //TODO: UUID CONSTANT
        const val ID_PIG_BOAR_RAW = "00000000-0000-0000-0000-000000000021" //TODO: UUID CONSTANT
        const val ID_PIG_SOW_RAW = "00000000-0000-0000-0000-000000000022" //TODO: UUID CONSTANT
        const val ID_PIG_BARROW_RAW = "00000000-0000-0000-0000-000000000023" //TODO: UUID CONSTANT
        const val ID_PIG_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000024" //TODO: UUID CONSTANT

        val ID_SHEEP_RAM = EntityId(ID_SHEEP_RAM_RAW)
        val ID_SHEEP_EWE = EntityId(ID_SHEEP_EWE_RAW)
        val ID_SHEEP_WETHER = EntityId(ID_SHEEP_WETHER_RAW)
        val ID_SHEEP_UNKNOWN = EntityId(ID_SHEEP_UNKNOWN_RAW)
        val ID_GOAT_BUCK = EntityId(ID_GOAT_BUCK_RAW)
        val ID_GOAT_DOE = EntityId(ID_GOAT_DOE_RAW)
        val ID_GOAT_WETHER = EntityId(ID_GOAT_WETHER_RAW)
        val ID_GOAT_UNKNOWN = EntityId(ID_GOAT_UNKNOWN_RAW)
        val ID_CATTLE_BULL = EntityId(ID_CATTLE_BULL_RAW)
        val ID_CATTLE_COW = EntityId(ID_CATTLE_COW_RAW)
        val ID_CATTLE_STEER = EntityId(ID_CATTLE_STEER_RAW)
        val ID_CATTLE_UNKNOWN = EntityId(ID_CATTLE_UNKNOWN_RAW)
        val ID_HORSE_STALLION = EntityId(ID_HORSE_STALLION_RAW)
        val ID_HORSE_MARE = EntityId(ID_HORSE_MARE_RAW)
        val ID_HORSE_GELDING = EntityId(ID_HORSE_GELDING_RAW)
        val ID_HORSE_UNKNOWN = EntityId(ID_HORSE_UNKNOWN_RAW)
        val ID_DONKEY_JACK = EntityId(ID_DONKEY_JACK_RAW)
        val ID_DONKEY_JENNY = EntityId(ID_DONKEY_JENNY_RAW)
        val ID_DONKEY_GELDING = EntityId(ID_DONKEY_GELDING_RAW)
        val ID_DONKEY_UNKNOWN = EntityId(ID_DONKEY_UNKNOWN_RAW)
        val ID_PIG_BOAR = EntityId(ID_PIG_BOAR_RAW)
        val ID_PIG_SOW = EntityId(ID_PIG_SOW_RAW)
        val ID_PIG_BARROW = EntityId(ID_PIG_BARROW_RAW)
        val ID_PIG_UNKNOWN = EntityId(ID_PIG_UNKNOWN_RAW)

        fun speciesIdFromSexId(sexId: EntityId): EntityId = when (sexId) {
            ID_SHEEP_RAM,
            ID_SHEEP_EWE,
            ID_SHEEP_WETHER,
            ID_SHEEP_UNKNOWN -> Species.ID_SHEEP
            ID_GOAT_BUCK,
            ID_GOAT_DOE,
            ID_GOAT_WETHER,
            ID_GOAT_UNKNOWN -> Species.ID_GOAT
            ID_CATTLE_BULL,
            ID_CATTLE_COW,
            ID_CATTLE_STEER,
            ID_CATTLE_UNKNOWN -> Species.ID_CATTLE
            ID_HORSE_STALLION,
            ID_HORSE_MARE,
            ID_HORSE_GELDING,
            ID_HORSE_UNKNOWN -> Species.ID_HORSE
            ID_DONKEY_JACK,
            ID_DONKEY_JENNY,
            ID_DONKEY_GELDING,
            ID_DONKEY_UNKNOWN -> Species.ID_DONKEY
            ID_PIG_BOAR,
            ID_PIG_SOW,
            ID_PIG_BARROW,
            ID_PIG_UNKNOWN -> Species.ID_PIG
            else -> EntityId.UNKNOWN
        }

        fun isFemale(sexId: EntityId): Boolean = when (sexId) {
            ID_SHEEP_EWE,
            ID_GOAT_DOE,
            ID_CATTLE_COW,
            ID_HORSE_MARE,
            ID_DONKEY_JENNY,
            ID_PIG_SOW -> true
            else -> false
        }

        fun isMale(sexId: EntityId): Boolean = when (sexId) {
            ID_SHEEP_RAM,
            ID_GOAT_BUCK,
            ID_CATTLE_BULL,
            ID_HORSE_STALLION,
            ID_DONKEY_JACK,
            ID_PIG_BOAR -> true
            else -> false
        }

        fun isCastrate(sexId: EntityId): Boolean = when (sexId) {
            ID_SHEEP_WETHER,
            ID_GOAT_WETHER,
            ID_CATTLE_STEER,
            ID_HORSE_GELDING,
            ID_DONKEY_GELDING,
            ID_PIG_BARROW -> true
            else -> false
        }
    }
}
