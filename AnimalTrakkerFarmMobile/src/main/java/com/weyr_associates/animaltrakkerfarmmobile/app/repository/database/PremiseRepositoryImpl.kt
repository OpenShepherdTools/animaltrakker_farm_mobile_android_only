package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.PremiseRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.CompanyPremiseTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.ContactPremiseTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.CountryTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.PremiseJurisdictionTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.PremiseNicknameTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.PremiseTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.StatesTable
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getEntityId
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getOptEntityId
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getOptFloat
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getOptString
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.Premise
import com.weyr_associates.animaltrakkerfarmmobile.model.PremiseType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PremiseRepositoryImpl(private val databaseHandler: DatabaseHandler) : PremiseRepository {

    override suspend fun queryPhysicalPremiseForOwner(ownerId: EntityId, ownerType: Owner.Type): Premise? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                when (ownerType) {
                    Owner.Type.CONTACT -> SQL_QUERY_CONTACT_CURRENT_PHYSICAL_PREMISE
                    Owner.Type.COMPANY -> SQL_QUERY_COMPANY_CURRENT_PHYSICAL_PREMISE
                },
                arrayOf(ownerId.toString())
            ).use { cursor -> cursor.readFirstItem(::premiseFromCursor) }
        }
    }

    companion object {
        val SQL_QUERY_CONTACT_CURRENT_PHYSICAL_PREMISE get() =
            """SELECT ${PremiseTable.NAME}.${PremiseTable.Columns.ID}
                FROM ${PremiseTable.NAME}
                INNER JOIN ${ContactPremiseTable.NAME}
                    ON ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.PREMISE_ID} =
                        ${PremiseTable.NAME}.${PremiseTable.Columns.ID}
                WHERE ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.CONTACT_ID} = ?
                AND (${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_PHYSICAL_RAW}' OR
                    ${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_BOTH_RAW}')
                AND ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.USAGE_END} IS NULL
                ORDER BY ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.USAGE_START} DESC
                LIMIT 1"""

        val SQL_QUERY_COMPANY_CURRENT_PHYSICAL_PREMISE get() =
            """SELECT ${PremiseTable.NAME}.${PremiseTable.Columns.ID}
                FROM ${CompanyPremiseTable.NAME}
                INNER JOIN ${PremiseTable.NAME}
                    ON ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.PREMISE_ID} =
                        ${PremiseTable.NAME}.${PremiseTable.Columns.ID}
                WHERE ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.COMPANY_ID} = ?
                AND (${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_PHYSICAL_RAW}' OR
                    ${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_BOTH_RAW}')
                AND ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.USAGE_END} IS NULL
                ORDER BY ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.USAGE_START} DESC
                LIMIT 1"""

        private fun premiseFromCursor(cursor: Cursor): Premise {
            return Premise(id = cursor.getEntityId(PremiseTable.Columns.ID))
        }
    }
}
