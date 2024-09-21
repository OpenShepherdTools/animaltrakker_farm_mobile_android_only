package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueSampleContainerTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueSampleContainerTypeTable.Sql.SQL_QUERY_TISSUE_SAMPLE_CONTAINER_TYPES
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueSampleContainerTypeTable.Sql.SQL_QUERY_TISSUE_SAMPLE_CONTAINER_TYPE_BY_ID
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleContainerType

class TissueSampleContainerTypeRepositoryImpl(
    private val systemDatabase: SystemDatabase
) : com.weyr_associates.animaltrakkerfarmmobile.app.repository.TissueSampleContainerTypeRepository {
    override fun queryTissueSampleContainerTypes(): List<TissueSampleContainerType> {
        return systemDatabase.readableDatabase.rawQuery(
            SQL_QUERY_TISSUE_SAMPLE_CONTAINER_TYPES,
            emptyArray()
        )?.use { cursor ->
            return cursor.readAllItems(TissueSampleContainerTypeTable::tissueSampleContainerTypeFrom)
        } ?: emptyList()
    }

    override fun queryTissueSampleContainerTypeById(id: Int): TissueSampleContainerType? {
        return systemDatabase.readableDatabase.rawQuery(
            SQL_QUERY_TISSUE_SAMPLE_CONTAINER_TYPE_BY_ID,
            arrayOf(id.toString())
        )?.use { cursor ->
            return cursor.readFirstItem(TissueSampleContainerTypeTable::tissueSampleContainerTypeFrom)
        }
    }
}
