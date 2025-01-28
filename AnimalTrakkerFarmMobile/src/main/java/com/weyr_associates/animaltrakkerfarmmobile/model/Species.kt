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
    val earlyGestationLengthDays: Int
) : Parcelable, HasIdentity, HasName {

    @IgnoredOnParcel
    override val name: String = commonName

    companion object {

        val ID_SHEEP = EntityId(1)
        val ID_GOAT = EntityId(2)
        val ID_CATTLE = EntityId(3)
        val ID_HORSE = EntityId(4)
        val ID_DONKEY = EntityId(5)
        val ID_PIG = EntityId(6)

        val ANIMAL_ID_UNKNOWN_SIRE_SHEEP = EntityId(14754)
        val ANIMAL_ID_UNKNOWN_SIRE_GOAT = EntityId(14854)
        val ANIMAL_ID_UNKNOWN_SIRE_CATTLE = EntityId(14856)
        val ANIMAL_ID_UNKNOWN_SIRE_HORSE = EntityId(14858)
        val ANIMAL_ID_UNKNOWN_SIRE_DONKEY = EntityId(14860)
        val ANIMAL_ID_UNKNOWN_SIRE_PIG = EntityId(14862)

        val ANIMAL_ID_UNKNOWN_DAM_SHEEP = EntityId(14755)
        val ANIMAL_ID_UNKNOWN_DAM_GOAT = EntityId(14855)
        val ANIMAL_ID_UNKNOWN_DAM_CATTLE = EntityId(14857)
        val ANIMAL_ID_UNKNOWN_DAM_HORSE = EntityId(14859)
        val ANIMAL_ID_UNKNOWN_DAM_DONKEY = EntityId(14861)
        val ANIMAL_ID_UNKNOWN_DAM_PIG = EntityId(14863)

        fun unknownSireIdForSpecies(speciesId: EntityId): EntityId = when (speciesId) {
            ID_SHEEP -> ANIMAL_ID_UNKNOWN_SIRE_SHEEP
            ID_GOAT -> ANIMAL_ID_UNKNOWN_SIRE_GOAT
            ID_CATTLE -> ANIMAL_ID_UNKNOWN_SIRE_CATTLE
            ID_HORSE -> ANIMAL_ID_UNKNOWN_SIRE_HORSE
            ID_DONKEY -> ANIMAL_ID_UNKNOWN_SIRE_DONKEY
            ID_PIG -> ANIMAL_ID_UNKNOWN_SIRE_PIG
            else -> EntityId.UNKNOWN
        }

        fun unknownDamIdForSpecies(speciesId: EntityId): EntityId = when (speciesId) {
            ID_SHEEP -> ANIMAL_ID_UNKNOWN_DAM_SHEEP
            ID_GOAT -> ANIMAL_ID_UNKNOWN_DAM_GOAT
            ID_CATTLE -> ANIMAL_ID_UNKNOWN_DAM_CATTLE
            ID_HORSE -> ANIMAL_ID_UNKNOWN_DAM_HORSE
            ID_DONKEY -> ANIMAL_ID_UNKNOWN_DAM_DONKEY
            ID_PIG -> ANIMAL_ID_UNKNOWN_DAM_PIG
            else -> EntityId.UNKNOWN
        }

        fun isUnknownAnimal(animalId: EntityId): Boolean {
            return when (animalId) {
                ANIMAL_ID_UNKNOWN_SIRE_SHEEP,
                ANIMAL_ID_UNKNOWN_SIRE_GOAT,
                ANIMAL_ID_UNKNOWN_SIRE_CATTLE,
                ANIMAL_ID_UNKNOWN_SIRE_HORSE,
                ANIMAL_ID_UNKNOWN_SIRE_DONKEY,
                ANIMAL_ID_UNKNOWN_SIRE_PIG,
                ANIMAL_ID_UNKNOWN_DAM_SHEEP,
                ANIMAL_ID_UNKNOWN_DAM_GOAT,
                ANIMAL_ID_UNKNOWN_DAM_CATTLE,
                ANIMAL_ID_UNKNOWN_DAM_HORSE,
                ANIMAL_ID_UNKNOWN_DAM_DONKEY,
                ANIMAL_ID_UNKNOWN_DAM_PIG -> true
                else -> false
            }
        }
    }
}
