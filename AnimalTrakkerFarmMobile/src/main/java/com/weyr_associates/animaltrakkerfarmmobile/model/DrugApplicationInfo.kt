package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DrugApplicationInfo(
    val drugLotId: Int,
    val drugId: Int,
    val drugTypeId: Int,
    val officialDrugName: String,
    val genericDrugName: String,
    val lot: String?,
    val isGone: Boolean,
    val drugDosageSpecs: List<DrugDosageSpec>
) : Parcelable, HasIdentity<Int>, HasName {

    override val id: Int
        get() = drugLotId

    override val name: String
        get() = "$genericDrugName Lot $lot"
}
