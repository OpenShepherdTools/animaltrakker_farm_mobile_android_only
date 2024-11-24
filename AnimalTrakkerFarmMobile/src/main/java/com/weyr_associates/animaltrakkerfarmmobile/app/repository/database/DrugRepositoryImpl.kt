package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import android.content.ContentValues
import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.DrugRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugLotTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugWithdrawalTable
import com.weyr_associates.animaltrakkerfarmmobile.database.Sql
import com.weyr_associates.animaltrakkerfarmmobile.database.getBoolean
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getOptInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getOptString
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.Drug
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugApplicationInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugDosageSpec
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugType
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugWithdrawalSpec
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.LocalDateTime

class DrugRepositoryImpl(private val databaseHandler: DatabaseHandler) : DrugRepository {
    override suspend fun queryDrugTypes(): List<DrugType> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                DrugTypeTable.Sql.QUERY_ALL_DRUG_TYPES,
                emptyArray()
            ).use { cursor ->
                cursor.readAllItems(DrugTypeTable::drugTypeFromCursor)
            }
        }
    }

    override suspend fun queryDrugsByType(drugTypeId: Int): List<Drug> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                DrugTable.Sql.QUERY_DRUGS_BY_TYPE,
                arrayOf(drugTypeId.toString())
            ).use { cursor ->
                cursor.readAllItems(DrugTable::drugFromCursor)
            }
        }
    }

    override suspend fun queryAvailableDrugsByType(drugTypeId: Int): List<DrugApplicationInfo> {
        return withContext(Dispatchers.IO) {
            val drugApplicationInfo = databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_AVAILABLE_DRUGS_BY_TYPE,
                arrayOf(drugTypeId.toString())
            ).use { cursor ->
                cursor.readAllItems(::drugApplicationInfoFromCursor)
            }
            drugApplicationInfo.map {
                it.copy(drugDosageSpecs = queryDrugDosageSpecs(it.drugId))
            }
        }
    }

    override suspend fun queryDrugDosageSpecForSpecies(drugId: Int, speciesId: Int): DrugDosageSpec? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_DRUG_DOSAGE_SPEC_FOR_DRUG_FOR_SPECIES,
                arrayOf(drugId.toString(), speciesId.toString())
            ).use { cursor ->
                cursor.readFirstItem(::drugDosageSpecFromCursor)
            }
        }
    }

    override suspend fun addDrug(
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
    ): Long {
        return databaseHandler.writableDatabase.run {
            val timeStampString = Sql.formatDateTime(timeStamp)
            beginTransaction()
            val drugLotId: Long
            try {
                val drugId = insertOrThrow(
                    DrugTable.NAME,
                    null,
                    ContentValues().apply {
                        put(DrugTable.Columns.TYPE_ID, drugTypeId)
                        put(DrugTable.Columns.OFFICIAL_NAME, officialDrugName)
                        put(DrugTable.Columns.GENERIC_NAME, genericDrugName)
                        put(DrugTable.Columns.IS_REMOVABLE, Sql.booleanValue(isRemovable))
                        put(DrugTable.Columns.USER_TASK_NAME, Sql.NULLISH)
                        put(DrugTable.Columns.CREATED, timeStampString)
                        put(DrugTable.Columns.MODIFIED, timeStampString)
                    }
                )
                insertOrThrow(
                    DrugWithdrawalTable.NAME,
                    null,
                    ContentValues().apply {
                        put(DrugWithdrawalTable.Columns.DRUG_ID, drugId)
                        put(DrugWithdrawalTable.Columns.SPECIES_ID, speciesId)
                        put(DrugWithdrawalTable.Columns.OFFICIAL_DRUG_DOSAGE, officialDrugDose)
                        put(DrugWithdrawalTable.Columns.USER_DRUG_DOSAGE, userDrugDose)
                        put(DrugWithdrawalTable.Columns.OFF_LABEL, Sql.booleanValue(isOffLabel))
                        offLabelVetContactId?.let {
                            put(DrugWithdrawalTable.Columns.OFF_LABEL_VET_CONTACT_ID, it)
                        } ?: put(DrugWithdrawalTable.Columns.OFF_LABEL_VET_CONTACT_ID, Sql.NULLISH)
                        if (meatWithdrawalSpec != null) {
                            put(DrugWithdrawalTable.Columns.MEAT_WITHDRAWAL, meatWithdrawalSpec.withdrawal)
                            put(DrugWithdrawalTable.Columns.USER_MEAT_WITHDRAWAL, meatWithdrawalSpec.userWithdrawal)
                            put(DrugWithdrawalTable.Columns.MEAT_WITHDRAWAL_UNITS_ID, meatWithdrawalSpec.withdrawalUnitsId)
                        } else {
                            putNull(DrugWithdrawalTable.Columns.MEAT_WITHDRAWAL)
                            putNull(DrugWithdrawalTable.Columns.USER_MEAT_WITHDRAWAL)
                            putNull(DrugWithdrawalTable.Columns.MEAT_WITHDRAWAL_UNITS_ID)
                        }
                        if (milkWithdrawalSpec != null) {
                            put(DrugWithdrawalTable.Columns.MILK_WITHDRAWAL, milkWithdrawalSpec.withdrawal)
                            put(DrugWithdrawalTable.Columns.USER_MILK_WITHDRAWAL, milkWithdrawalSpec.userWithdrawal)
                            put(DrugWithdrawalTable.Columns.MILK_WITHDRAWAL_UNITS_ID, milkWithdrawalSpec.withdrawalUnitsId)
                        } else {
                            putNull(DrugWithdrawalTable.Columns.MILK_WITHDRAWAL)
                            putNull(DrugWithdrawalTable.Columns.USER_MILK_WITHDRAWAL)
                            putNull(DrugWithdrawalTable.Columns.MILK_WITHDRAWAL_UNITS_ID)
                        }
                    }
                )
                drugLotId = insertOrThrow(
                    DrugLotTable.NAME,
                    null,
                    ContentValues().apply {
                        put(DrugLotTable.Columns.DRUG_ID, drugId)
                        put(DrugLotTable.Columns.LOT, drugLot)
                        put(DrugLotTable.Columns.EXPIRATION_DATE, Sql.formatDate(expirationDate))
                        cost?.let {
                            put(DrugLotTable.Columns.COST, it)
                        } ?: put(DrugLotTable.Columns.COST, Sql.NULLISH)
                        currencyUnitsId?.let {
                            put(DrugLotTable.Columns.COST_UNITS_ID, it)
                        } ?: put(DrugLotTable.Columns.COST_UNITS_ID, Sql.NULLISH)
                        put(DrugLotTable.Columns.AMOUNT_PURCHASED, amountPurchased)
                        purchaseDate?.let {
                            put(DrugLotTable.Columns.PURCHASE_DATE, Sql.formatDate(it))
                        } ?: put(DrugLotTable.Columns.PURCHASE_DATE, Sql.NULLISH)
                        put(DrugLotTable.Columns.DISPOSE_DATE, Sql.NULLISH)
                        put(DrugLotTable.Columns.IS_GONE, Sql.booleanValue(false))
                    }
                )
                setTransactionSuccessful()
            } finally {
                endTransaction()
            }
            drugLotId
        }
    }

    private suspend fun queryDrugDosageSpecs(drugId: Int): List<DrugDosageSpec> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_DRUG_DOSAGE_SPECS_FOR_DRUG,
                arrayOf(drugId.toString())
            ).use { cursor ->
                cursor.readAllItems(::drugDosageSpecFromCursor)
            }
        }
    }

    companion object {

        const val SQL_QUERY_AVAILABLE_DRUGS_BY_TYPE =
            """SELECT * FROM ${DrugLotTable.NAME}
                JOIN ${DrugTable.NAME}
                ON ${DrugLotTable.NAME}.${DrugLotTable.Columns.DRUG_ID} =
                    ${DrugTable.NAME}.${DrugTable.Columns.ID}
                WHERE ${DrugTable.Columns.TYPE_ID} = ?
                AND ${DrugLotTable.Columns.IS_GONE} = 0"""

        const val SQL_QUERY_DRUG_DOSAGE_SPECS_FOR_DRUG =
            """SELECT * FROM ${DrugWithdrawalTable.NAME}
                WHERE ${DrugWithdrawalTable.Columns.DRUG_ID} = ?"""

        const val SQL_QUERY_DRUG_DOSAGE_SPEC_FOR_DRUG_FOR_SPECIES =
            """SELECT * FROM ${DrugWithdrawalTable.NAME}
                WHERE ${DrugWithdrawalTable.Columns.DRUG_ID} = ?
                AND ${DrugWithdrawalTable.Columns.SPECIES_ID} = ?"""

        fun drugApplicationInfoFromCursor(cursor: Cursor): DrugApplicationInfo {
            return DrugApplicationInfo(
                drugId = cursor.getInt(DrugLotTable.Columns.DRUG_ID),
                drugTypeId = cursor.getInt(DrugTable.Columns.TYPE_ID),
                officialDrugName = cursor.getString(DrugTable.Columns.OFFICIAL_NAME),
                genericDrugName = cursor.getString(DrugTable.Columns.GENERIC_NAME),
                drugLotId = cursor.getInt(DrugLotTable.Columns.ID),
                lot = cursor.getOptString(DrugLotTable.Columns.LOT),
                isGone = cursor.getBoolean(DrugLotTable.Columns.IS_GONE),
                drugDosageSpecs = emptyList()
            )
        }

        fun drugDosageSpecFromCursor(cursor: Cursor): DrugDosageSpec {
            val meatWithdrawal = cursor.getOptInt(DrugWithdrawalTable.Columns.MEAT_WITHDRAWAL)
            val userMeatWithdrawal = cursor.getOptInt(DrugWithdrawalTable.Columns.USER_MEAT_WITHDRAWAL)
            val meatWithdrawalUnitsId = cursor.getOptInt(DrugWithdrawalTable.Columns.MEAT_WITHDRAWAL_UNITS_ID)

            val meatWithdrawalSpec = DrugWithdrawalSpec.create(
                withdrawal = meatWithdrawal,
                userWithdrawal = userMeatWithdrawal,
                withdrawalUnitsId = meatWithdrawalUnitsId
            )

            val milkWithdrawal = cursor.getOptInt(DrugWithdrawalTable.Columns.MILK_WITHDRAWAL)
            val userMilkWithdrawal = cursor.getOptInt(DrugWithdrawalTable.Columns.USER_MILK_WITHDRAWAL)
            val milkWithdrawalUnitsId = cursor.getOptInt(DrugWithdrawalTable.Columns.MILK_WITHDRAWAL_UNITS_ID)

            val milkWithdrawalSpec = DrugWithdrawalSpec.create(
                withdrawal = milkWithdrawal,
                userWithdrawal = userMilkWithdrawal,
                withdrawalUnitsId = milkWithdrawalUnitsId
            )

            return DrugDosageSpec(
                id = cursor.getInt(DrugWithdrawalTable.Columns.ID),
                drugId = cursor.getInt(DrugWithdrawalTable.Columns.DRUG_ID),
                speciesId = cursor.getInt(DrugWithdrawalTable.Columns.SPECIES_ID),
                officialDrugDosage = cursor.getString(DrugWithdrawalTable.Columns.OFFICIAL_DRUG_DOSAGE),
                userDrugDosage = cursor.getOptString(DrugWithdrawalTable.Columns.USER_DRUG_DOSAGE),
                meatWithdrawalSpec = meatWithdrawalSpec,
                milkWithdrawalSpec = milkWithdrawalSpec
            )
        }
    }
}
