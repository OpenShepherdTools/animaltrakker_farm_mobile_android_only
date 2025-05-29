package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.SexTable
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.SexRepository
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

class SexRepositoryImpl(private val databaseHandler: DatabaseHandler) : SexRepository {

    companion object {
        private val SQL_QUERY_SEXES_BY_SPECIES_ID get() =
            """SELECT * FROM ${SexTable.NAME}
                WHERE ${SexTable.Columns.SPECIES_ID} = ?
                ORDER BY ${SexTable.Columns.ORDER}"""

        private val SQL_QUERY_SEXES_BY_ID get() =
            """SELECT * FROM ${SexTable.NAME}
                WHERE ${SexTable.Columns.ID} = ?"""
    }

    override fun querySexes(speciesId: EntityId): List<Sex> {
        return databaseHandler.readableDatabase.rawQuery(SQL_QUERY_SEXES_BY_SPECIES_ID, arrayOf(speciesId.toString()))
            .use { it.readAllItems(SexTable::sexFromCursor) }
    }

    override fun querySex(id: EntityId): Sex? {
        return databaseHandler.readableDatabase.rawQuery(SQL_QUERY_SEXES_BY_ID, arrayOf(id.toString()))
            .use { it.readFirstItem(SexTable::sexFromCursor) }
    }
}
