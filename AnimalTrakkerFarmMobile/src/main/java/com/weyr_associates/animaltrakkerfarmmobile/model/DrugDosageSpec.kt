package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.IgnoredOnParcel
import kotlinx.parcelize.Parcelize

@Parcelize
data class DrugDosageSpec(
    override val id: Int,
    val drugId: Int,
    val speciesId: Int,
    val officialDrugDosage: String,
    val userDrugDosage: String?,
    val meatWithdrawalSpec: DrugWithdrawalSpec?,
    val milkWithdrawalSpec: DrugWithdrawalSpec?
) : Parcelable, HasIdentity<Int> {
    @IgnoredOnParcel
    val effectiveDrugDosage: String =
        userDrugDosage ?: officialDrugDosage
}
