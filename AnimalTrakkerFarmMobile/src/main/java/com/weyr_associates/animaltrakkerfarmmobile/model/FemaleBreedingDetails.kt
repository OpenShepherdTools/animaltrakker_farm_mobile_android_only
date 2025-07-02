package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize
import java.time.LocalDate

@Parcelize
data class FemaleBreedingDetails(
    val breedingId: EntityId,
    val animalId: EntityId,
    val dateIn: LocalDate,
    val dateOut: LocalDate?,
    val serviceType: ServiceType,
    val born: List<Total>,
    val weaned: List<Total>
) : Parcelable {
    sealed interface Total : Parcelable {
        val name: String
        val value: Int
    }
    @Parcelize
    data class TotalBySex(val sex: Sex, override val value: Int) : Total {
        @IgnoredOnParcel
        override val name: String = sex.name
    }
}
