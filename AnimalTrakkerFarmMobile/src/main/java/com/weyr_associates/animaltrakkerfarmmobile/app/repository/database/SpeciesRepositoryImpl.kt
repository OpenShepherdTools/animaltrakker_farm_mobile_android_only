package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase
import com.weyr_associates.animaltrakkerfarmmobile.database.SpeciesTable
import com.weyr_associates.animaltrakkerfarmmobile.database.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.Species
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SpeciesRepositoryImpl(private val systemDatabase: SystemDatabase) :
    com.weyr_associates.animaltrakkerfarmmobile.app.repository.SpeciesRepository {
    override suspend fun querySpeciesById(id: Int): Species? {
        return withContext(Dispatchers.IO) {
            systemDatabase.readableDatabase.rawQuery(
                SpeciesTable.Sql.SQL_QUERY_SPECIES_BY_ID,
                arrayOf(id.toString())
            )?.use { cursor ->
                cursor.readFirstItem(SpeciesTable::speciesFromCursor)
            }
        }
    }
}
