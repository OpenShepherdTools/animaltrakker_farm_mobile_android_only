package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Laboratory(
    override val id: EntityId,
    val companyId: Int,
    override val name: String,
    val licenseNumber: String,
    val order: Int
) : Parcelable, HasIdentity, HasName {
    companion object {
        const val LAB_COMPANY_ID_OPTIMAL_LIVESTOCK_RAW = "00000000-0000-0000-0000-000000000660" //TODO: UUID CONSTANT
        val LAB_COMPANY_ID_OPTIMAL_LIVESTOCK = EntityId(LAB_COMPANY_ID_OPTIMAL_LIVESTOCK_RAW)
    }
}
