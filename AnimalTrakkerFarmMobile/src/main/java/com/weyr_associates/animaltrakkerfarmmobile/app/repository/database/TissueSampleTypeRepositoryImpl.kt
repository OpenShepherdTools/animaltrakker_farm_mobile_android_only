package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueSampleTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueSampleTypeTable.Sql.SQL_QUERY_TISSUE_SAMPLE_TYPES
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueSampleTypeTable.Sql.SQL_QUERY_TISSUE_SAMPLE_TYPE_BY_ID
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleType

class TissueSampleTypeRepositoryImpl(
    private val systemDatabase: SystemDatabase
) : com.weyr_associates.animaltrakkerfarmmobile.app.repository.TissueSampleTypeRepository {

    override fun queryTissueSampleTypes(): List<TissueSampleType> {
        return systemDatabase.readableDatabase.rawQuery(
            SQL_QUERY_TISSUE_SAMPLE_TYPES, emptyArray()
        )?.use { cursor ->
            return cursor.readAllItems(TissueSampleTypeTable::tissueSampleTypeFrom)
        } ?: emptyList()
    }

    override fun queryTissueSampleTypeById(id: Int): TissueSampleType? {
        return systemDatabase.readableDatabase.rawQuery(
            SQL_QUERY_TISSUE_SAMPLE_TYPE_BY_ID, arrayOf(id.toString())
        )?.use { cursor ->
            return cursor.readFirstItem(TissueSampleTypeTable::tissueSampleTypeFrom)
        }
    }
}