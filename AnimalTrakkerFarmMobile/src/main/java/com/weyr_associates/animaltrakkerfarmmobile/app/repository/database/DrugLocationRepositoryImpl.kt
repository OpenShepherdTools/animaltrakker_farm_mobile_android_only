package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.repository.DrugLocationRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugLocationTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugLocationTable.drugLocationFromCursor
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugLocation
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DrugLocationRepositoryImpl(private val systemDatabase: SystemDatabase) : DrugLocationRepository {
    override suspend fun queryAllDrugLocations(): List<DrugLocation> {
        return withContext(Dispatchers.IO) {
            systemDatabase.readableDatabase.rawQuery(
                DrugLocationTable.Sql.QUERY_ALL_DRUG_LOCATIONS,
                arrayOf()
            )?.use { cursor ->
                cursor.readAllItems(::drugLocationFromCursor)
            } ?: emptyList()
        }
    }
}
