package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

@Parcelize
data class AnimalGeneticCharacteristics(
    val animalId: EntityId,
    val geneticCharacteristics: List<AnimalGeneticCharacteristic>
) : Parcelable

@Parcelize
data class AnimalGeneticCharacteristic(
    val id: EntityId,
    val geneticCharacteristicId: EntityId,
    val geneticCharacteristicValueId: EntityId,
    val geneticCharacteristic: GeneticCharacteristic,
    val calculationMethod: GeneticCharacteristic.CalculationMethod,
    val date: LocalDate,
    val time: LocalTime
) : Parcelable {
    @IgnoredOnParcel
    val dateTime: LocalDateTime by lazy {
        date.atTime(time)
    }
}

sealed interface GeneticCharacteristic : Parcelable {
    companion object {
        val ID_CODON_112 = EntityId(1)
        val ID_CODON_136 = EntityId(2)
        val ID_CODON_141 = EntityId(3)
        val ID_CODON_154 = EntityId(4)
        val ID_CODON_171 = EntityId(5)
        val ID_HORN_TYPE = EntityId(6)
        val ID_COAT_COLOR = EntityId(7)
    }

    enum class Type(val id: Int) {
        CODON(0),
        COAT_COLOR(1),
        HORN_TYPE(2)
    }

    @Parcelize
    data class CalculationMethod(
        val id: EntityId,
        val name: String,
        val order: Int = -1
    ) : Parcelable

    val id: EntityId
    val name: String
    val type: Type
}

enum class Codon(val id: EntityId, val code: String) {
    CODE_112(GeneticCharacteristic.ID_CODON_112, "112"),
    CODE_136(GeneticCharacteristic.ID_CODON_136, "136"),
    CODE_141(GeneticCharacteristic.ID_CODON_141, "141"),
    CODE_154(GeneticCharacteristic.ID_CODON_154, "154"),
    CODE_171(GeneticCharacteristic.ID_CODON_171, "171");

    companion object {
        fun fromId(id: EntityId): Codon? {
            return entries.firstOrNull { it.id == id }
        }
    }
}

@Parcelize
data class CodonCharacteristic(
    override val id: EntityId,
    override val name: String,
    val codon: Codon,
    val alleles: String
) : GeneticCharacteristic, Parcelable {
    @IgnoredOnParcel
    override val type: GeneticCharacteristic.Type
        get() = GeneticCharacteristic.Type.CODON
}

@Parcelize
data class CoatColorCharacteristic(
    override val id: EntityId,
    override val name: String,
    val coatColor: String,
    val coatColorAbbreviation: String
) : GeneticCharacteristic, Parcelable {
    @IgnoredOnParcel
    override val type: GeneticCharacteristic.Type
        get() = GeneticCharacteristic.Type.COAT_COLOR
}

@Parcelize
data class HornTypeCharacteristic(
    override val id: EntityId,
    override val name: String,
    val hornType: String,
    val hornTypeAbbreviation: String
) : GeneticCharacteristic, Parcelable {
    @IgnoredOnParcel
    override val type: GeneticCharacteristic.Type
        get() = GeneticCharacteristic.Type.HORN_TYPE
}
