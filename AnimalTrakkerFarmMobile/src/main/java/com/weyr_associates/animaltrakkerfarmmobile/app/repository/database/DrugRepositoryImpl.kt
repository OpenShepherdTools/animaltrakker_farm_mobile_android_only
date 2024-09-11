package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.repository.DrugRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.model.Drug
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DrugRepositoryImpl(private val databaseHandler: DatabaseHandler) : DrugRepository {
    override suspend fun queryDrugTypes(): List<DrugType> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                DrugTypeTable.Sql.QUERY_ALL_DRUG_TYPES,
                emptyArray()
            )?.use { cursor ->
                cursor.readAllItems(DrugTypeTable::drugTypeFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryDrugsByType(drugTypeId: Int): List<Drug> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                DrugTable.Sql.QUERY_AVAILABLE_DRUGS_BY_TYPE,
                arrayOf(drugTypeId.toString())
            )?.use { cursor ->
                cursor.readAllItems(DrugTable::drugFromCursor)
            } ?: emptyList()
        }
    }
}
