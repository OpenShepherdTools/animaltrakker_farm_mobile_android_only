package com.weyr_associates.animaltrakkerfarmmobile.model

import com.weyr_associates.animaltrakkerfarmmobile.model.Species.Companion.ID_CATTLE
import com.weyr_associates.animaltrakkerfarmmobile.model.Species.Companion.ID_DONKEY
import com.weyr_associates.animaltrakkerfarmmobile.model.Species.Companion.ID_GOAT
import com.weyr_associates.animaltrakkerfarmmobile.model.Species.Companion.ID_HORSE
import com.weyr_associates.animaltrakkerfarmmobile.model.Species.Companion.ID_PIG
import com.weyr_associates.animaltrakkerfarmmobile.model.Species.Companion.ID_SHEEP

object Animal {

    const val ID_UNKNOWN_SIRE_SHEEP_RAW = "00000000-0000-0000-0000-000000014754" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_SIRE_GOAT_RAW = "00000000-0000-0000-0000-000000014854" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_SIRE_CATTLE_RAW = "00000000-0000-0000-0000-000000014856" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_SIRE_HORSE_RAW = "00000000-0000-0000-0000-000000014858" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_SIRE_DONKEY_RAW = "00000000-0000-0000-0000-000000014860" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_SIRE_PIG_RAW = "00000000-0000-0000-0000-000000014862" //TODO: UUID CONSTANT

    val ID_UNKNOWN_SIRE_SHEEP = EntityId(ID_UNKNOWN_SIRE_SHEEP_RAW)
    val ID_UNKNOWN_SIRE_GOAT = EntityId(ID_UNKNOWN_SIRE_GOAT_RAW)
    val ID_UNKNOWN_SIRE_CATTLE = EntityId(ID_UNKNOWN_SIRE_CATTLE_RAW)
    val ID_UNKNOWN_SIRE_HORSE = EntityId(ID_UNKNOWN_SIRE_HORSE_RAW)
    val ID_UNKNOWN_SIRE_DONKEY = EntityId(ID_UNKNOWN_SIRE_DONKEY_RAW)
    val ID_UNKNOWN_SIRE_PIG = EntityId(ID_UNKNOWN_SIRE_PIG_RAW)

    const val ID_UNKNOWN_DAM_SHEEP_RAW = "00000000-0000-0000-0000-000000014755" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_DAM_GOAT_RAW = "00000000-0000-0000-0000-000000014855" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_DAM_CATTLE_RAW = "00000000-0000-0000-0000-000000014857" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_DAM_HORSE_RAW = "00000000-0000-0000-0000-000000014859" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_DAM_DONKEY_RAW = "00000000-0000-0000-0000-000000014861" //TODO: UUID CONSTANT
    const val ID_UNKNOWN_DAM_PIG_RAW = "00000000-0000-0000-0000-000000014863" //TODO: UUID CONSTANT

    val ID_UNKNOWN_DAM_SHEEP = EntityId(ID_UNKNOWN_DAM_SHEEP_RAW)
    val ID_UNKNOWN_DAM_GOAT = EntityId(ID_UNKNOWN_DAM_GOAT_RAW)
    val ID_UNKNOWN_DAM_CATTLE = EntityId(ID_UNKNOWN_DAM_CATTLE_RAW)
    val ID_UNKNOWN_DAM_HORSE = EntityId(ID_UNKNOWN_DAM_HORSE_RAW)
    val ID_UNKNOWN_DAM_DONKEY = EntityId(ID_UNKNOWN_DAM_DONKEY_RAW)
    val ID_UNKNOWN_DAM_PIG = EntityId(ID_UNKNOWN_DAM_PIG_RAW)

    fun isUnknownAnimal(animalId: EntityId): Boolean {
        return when (animalId) {
            ID_UNKNOWN_SIRE_SHEEP,
            ID_UNKNOWN_SIRE_GOAT,
            ID_UNKNOWN_SIRE_CATTLE,
            ID_UNKNOWN_SIRE_HORSE,
            ID_UNKNOWN_SIRE_DONKEY,
            ID_UNKNOWN_SIRE_PIG,
            ID_UNKNOWN_DAM_SHEEP,
            ID_UNKNOWN_DAM_GOAT,
            ID_UNKNOWN_DAM_CATTLE,
            ID_UNKNOWN_DAM_HORSE,
            ID_UNKNOWN_DAM_DONKEY,
            ID_UNKNOWN_DAM_PIG -> true
            else -> false
        }
    }

    fun unknownSireIdForSpecies(speciesId: EntityId): EntityId = when (speciesId) {
        ID_SHEEP -> ID_UNKNOWN_SIRE_SHEEP
        ID_GOAT -> ID_UNKNOWN_SIRE_GOAT
        ID_CATTLE -> ID_UNKNOWN_SIRE_CATTLE
        ID_HORSE -> ID_UNKNOWN_SIRE_HORSE
        ID_DONKEY -> ID_UNKNOWN_SIRE_DONKEY
        ID_PIG -> ID_UNKNOWN_SIRE_PIG
        else -> EntityId.UNKNOWN
    }

    fun unknownDamIdForSpecies(speciesId: EntityId): EntityId = when (speciesId) {
        ID_SHEEP -> ID_UNKNOWN_DAM_SHEEP
        ID_GOAT -> ID_UNKNOWN_DAM_GOAT
        ID_CATTLE -> ID_UNKNOWN_DAM_CATTLE
        ID_HORSE -> ID_UNKNOWN_DAM_HORSE
        ID_DONKEY -> ID_UNKNOWN_DAM_DONKEY
        ID_PIG -> ID_UNKNOWN_DAM_PIG
        else -> EntityId.UNKNOWN
    }
}
