package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

@Parcelize
data class AnimalGeneticCharacteristics(
    val animalId: Int,
    val geneticCharacteristics: List<AnimalGeneticCharacteristic>
) : Parcelable

@Parcelize
data class AnimalGeneticCharacteristic(
    val id: Int,
    val geneticCharacteristicId: Int,
    val geneticCharacteristicValueId: Int,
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
        const val ID_CODON_112 = 1
        const val ID_CODON_136 = 2
        const val ID_CODON_141 = 3
        const val ID_CODON_154 = 4
        const val ID_CODON_171 = 5
        const val ID_HORN_TYPE = 6
        const val ID_COAT_COLOR = 7
    }

    enum class Type(val id: Int) {
        CODON(0),
        COAT_COLOR(1),
        HORN_TYPE(2)
    }

    @Parcelize
    data class CalculationMethod(
        val id: Int,
        val name: String,
        val order: Int = -1
    ) : Parcelable

    val id: Int
    val name: String
    val type: Type
}

enum class Codon(val id: Int, val code: String) {
    CODE_112(GeneticCharacteristic.ID_CODON_112, "112"),
    CODE_136(GeneticCharacteristic.ID_CODON_136, "136"),
    CODE_141(GeneticCharacteristic.ID_CODON_141, "141"),
    CODE_154(GeneticCharacteristic.ID_CODON_154, "154"),
    CODE_171(GeneticCharacteristic.ID_CODON_171, "171");

    companion object {
        fun fromId(id: Int): Codon? {
            return entries.firstOrNull { it.id == id }
        }
    }
}

@Parcelize
data class CodonCharacteristic(
    override val id: Int,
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
    override val id: Int,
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
    override val id: Int,
    override val name: String,
    val hornType: String,
    val hornTypeAbbreviation: String
) : GeneticCharacteristic, Parcelable {
    @IgnoredOnParcel
    override val type: GeneticCharacteristic.Type
        get() = GeneticCharacteristic.Type.HORN_TYPE
}
