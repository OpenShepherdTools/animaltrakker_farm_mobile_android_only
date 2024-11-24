package com.weyr_associates.animaltrakkerfarmmobile.app.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.Drug
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugApplicationInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugDosageSpec
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugType
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugWithdrawalSpec
import java.time.LocalDate
import java.time.LocalDateTime

interface DrugRepository {

    suspend fun queryDrugTypes(): List<DrugType>
    suspend fun queryDrugsByType(drugTypeId: Int): List<Drug>
    suspend fun queryAvailableDrugsByType(drugTypeId: Int): List<DrugApplicationInfo>
    suspend fun queryDrugDosageSpecForSpecies(drugId: Int, speciesId: Int): DrugDosageSpec?

    suspend fun addDrug(
        drugTypeId: Int,
        officialDrugName: String,
        genericDrugName: String,
        drugLot: String,
        speciesId: Int,
        officialDrugDose: String,
        userDrugDose: String,
        expirationDate: LocalDate,
        isRemovable: Boolean,
        isOffLabel: Boolean,
        offLabelVetContactId: Int?,
        meatWithdrawalSpec: DrugWithdrawalSpec?,
        milkWithdrawalSpec: DrugWithdrawalSpec?,
        cost: Float?,
        currencyUnitsId: Int?,
        amountPurchased: String,
        purchaseDate: LocalDate?,
        timeStamp: LocalDateTime
    ): Long
}
