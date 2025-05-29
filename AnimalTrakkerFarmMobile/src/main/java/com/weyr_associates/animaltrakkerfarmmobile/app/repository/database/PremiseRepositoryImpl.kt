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
import com.weyr_associates.animaltrakkerfarmmobile.model.PremiseJurisdiction
import com.weyr_associates.animaltrakkerfarmmobile.model.PremiseType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PremiseRepositoryImpl(private val databaseHandler: DatabaseHandler) : PremiseRepository {

    override suspend fun queryPremiseById(premiseId: EntityId): Premise? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_PREMISE_BY_ID,
                arrayOf(premiseId.toString())
            ).use { cursor -> cursor.readFirstItem(::premiseFromCursor) }
        }
    }

    override suspend fun queryPremiseNickname(premiseId: EntityId, ownerId: EntityId, ownerType: Owner.Type): String? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                when (ownerType) {
                    Owner.Type.CONTACT -> SQL_QUERY_PREMISE_NICKNAME_FOR_CONTACT
                    Owner.Type.COMPANY -> SQL_QUERY_PREMISE_NICKNAME_FOR_COMPANY
                },
                arrayOf(premiseId.toString(), ownerId.toString())
            ).use { cursor ->
                cursor.takeIf { it.moveToFirst() }
                    ?.getString(PremiseNicknameTable.Columns.NICKNAME)
            }
        }
    }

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

    override suspend fun queryPhysicalPremisesForOwner(ownerId: EntityId, ownerType: Owner.Type): List<Premise> {
        return withContext(Dispatchers.IO) {
            val physicalPremisesQuery = when (ownerType) {
                Owner.Type.CONTACT -> SQL_QUERY_CONTACT_PHYSICAL_PREMISES
                Owner.Type.COMPANY -> SQL_QUERY_COMPANY_PHYSICAL_PREMISES
            }
            databaseHandler.readableDatabase.rawQuery(
                physicalPremisesQuery,
                arrayOf(ownerId.toString())
            ).use { cursor -> cursor.readAllItems(::premiseFromCursor) }
        }
    }

    companion object {

        val SQL_QUERY_PREMISE_BY_ID get() =
            """SELECT
                ${PremiseTable.NAME}.*,
                ${StatesTable.NAME}.${StatesTable.Columns.NAME},
                ${CountryTable.NAME}.${CountryTable.Columns.NAME},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ID},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.NAME},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ORDER},
                NULL AS ${PremiseNicknameTable.Columns.NICKNAME}
                FROM ${PremiseTable.NAME}
                INNER JOIN ${StatesTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.STATE_ID} =
                        ${StatesTable.NAME}.${StatesTable.Columns.ID}
                INNER JOIN ${CountryTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.COUNTRY_ID} =
                        ${CountryTable.NAME}.${CountryTable.Columns.ID}
                LEFT OUTER JOIN ${PremiseJurisdictionTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.JURISDICTION_ID} =
                        ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ID}
                WHERE ${PremiseTable.NAME}.${PremiseTable.Columns.ID} = ?1"""

        val SQL_QUERY_PREMISE_NICKNAME_FOR_CONTACT get() =
            """SELECT * FROM ${PremiseNicknameTable.NAME}
                WHERE ${PremiseNicknameTable.Columns.PREMISE_ID} = ?1
                    AND ${PremiseNicknameTable.Columns.CONTACT_ID} = ?2"""

        val SQL_QUERY_PREMISE_NICKNAME_FOR_COMPANY get() =
            """SELECT * FROM ${PremiseNicknameTable.NAME}
                WHERE ${PremiseNicknameTable.Columns.PREMISE_ID} = ?1
                    AND ${PremiseNicknameTable.Columns.COMPANY_ID} = ?2"""

        val SQL_QUERY_CONTACT_CURRENT_PHYSICAL_PREMISE get() =
            """$SQL_QUERY_CONTACT_PHYSICAL_PREMISES
                LIMIT 1"""

        val SQL_QUERY_CONTACT_PHYSICAL_PREMISES get() =
            """SELECT
                ${PremiseTable.NAME}.*,
                ${StatesTable.NAME}.${StatesTable.Columns.NAME},
                ${CountryTable.NAME}.${CountryTable.Columns.NAME},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ID},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.NAME},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ORDER},
                ${PremiseNicknameTable.NAME}.${PremiseNicknameTable.Columns.NICKNAME}
                FROM ${PremiseTable.NAME}
                INNER JOIN ${StatesTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.STATE_ID} =
                        ${StatesTable.NAME}.${StatesTable.Columns.ID}
                INNER JOIN ${CountryTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.COUNTRY_ID} =
                        ${CountryTable.NAME}.${CountryTable.Columns.ID}
                INNER JOIN ${ContactPremiseTable.NAME}
                    ON ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.PREMISE_ID} =
                        ${PremiseTable.NAME}.${PremiseTable.Columns.ID}
                LEFT OUTER JOIN ${PremiseJurisdictionTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.JURISDICTION_ID} =
                        ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ID}
                LEFT OUTER JOIN ${PremiseNicknameTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.ID} =
                        ${PremiseNicknameTable.NAME}.${PremiseNicknameTable.Columns.PREMISE_ID} AND
                        ${PremiseNicknameTable.NAME}.${PremiseNicknameTable.Columns.CONTACT_ID} = ?1
                WHERE ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.CONTACT_ID} = ?1
                AND (${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_PHYSICAL_RAW}' OR
                    ${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_BOTH_RAW}')
                AND ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.USAGE_END} IS NULL
                ORDER BY ${ContactPremiseTable.NAME}.${ContactPremiseTable.Columns.USAGE_START} DESC"""

        val SQL_QUERY_COMPANY_CURRENT_PHYSICAL_PREMISE get() =
            """$SQL_QUERY_COMPANY_PHYSICAL_PREMISES
                LIMIT 1"""

        private val SQL_QUERY_COMPANY_PHYSICAL_PREMISES get() =
            """SELECT
                ${PremiseTable.NAME}.*,
                ${StatesTable.NAME}.${StatesTable.Columns.NAME},
                ${CountryTable.NAME}.${CountryTable.Columns.NAME},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ID},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.NAME},
                ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ORDER},
                ${PremiseNicknameTable.NAME}.${PremiseNicknameTable.Columns.NICKNAME}
                FROM ${PremiseTable.NAME}
                INNER JOIN ${StatesTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.STATE_ID} =
                        ${StatesTable.NAME}.${StatesTable.Columns.ID}
                INNER JOIN ${CountryTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.COUNTRY_ID} =
                        ${CountryTable.NAME}.${CountryTable.Columns.ID}
                INNER JOIN ${CompanyPremiseTable.NAME}
                    ON ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.PREMISE_ID} =
                        ${PremiseTable.NAME}.${PremiseTable.Columns.ID}
                LEFT OUTER JOIN ${PremiseJurisdictionTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.JURISDICTION_ID} =
                        ${PremiseJurisdictionTable.NAME}.${PremiseJurisdictionTable.Columns.ID}
                LEFT OUTER JOIN ${PremiseNicknameTable.NAME}
                    ON ${PremiseTable.NAME}.${PremiseTable.Columns.ID} =
                        ${PremiseNicknameTable.NAME}.${PremiseNicknameTable.Columns.PREMISE_ID} AND
                        ${PremiseNicknameTable.NAME}.${PremiseNicknameTable.Columns.COMPANY_ID} = ?1
                WHERE ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.COMPANY_ID} = ?1
                AND (${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_PHYSICAL_RAW}' OR
                    ${PremiseTable.NAME}.${PremiseTable.Columns.TYPE_ID} = '${PremiseType.ID_BOTH_RAW}')
                AND ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.USAGE_END} IS NULL
                ORDER BY ${CompanyPremiseTable.NAME}.${CompanyPremiseTable.Columns.USAGE_START} DESC"""

        private fun premiseFromCursor(cursor: Cursor): Premise {
            val address1 = cursor.getOptString(PremiseTable.Columns.ADDRESS1)
            val address2 = cursor.getOptString(PremiseTable.Columns.ADDRESS2)
            val city = cursor.getOptString(PremiseTable.Columns.CITY)
            val state = cursor.getOptString(StatesTable.Columns.NAME)
            val postCode = cursor.getOptString(PremiseTable.Columns.POSTCODE)
            val country = cursor.getOptString(CountryTable.Columns.NAME)
            val latitude = cursor.getOptFloat(PremiseTable.Columns.LATITUDE)
            val longitude = cursor.getOptFloat(PremiseTable.Columns.LONGITUDE)
            return Premise(
                id = cursor.getEntityId(PremiseTable.Columns.ID),
                number = cursor.getOptString(PremiseTable.Columns.PREMISE_NUMBER),
                nickname = cursor.getOptString(PremiseNicknameTable.Columns.NICKNAME),
                address = Premise.Address.from(
                    address1,
                    address2,
                    city,
                    state,
                    postCode,
                    country
                ),
                geoLocation = Premise.GeoLocation.from(latitude, longitude),
                jurisdiction = optionalPremiseJurisdictionFromCursor(cursor)
            )
        }

        private fun optionalPremiseJurisdictionFromCursor(cursor: Cursor): PremiseJurisdiction? {
            val id = cursor.getOptEntityId(PremiseJurisdictionTable.Columns.ID)
            return id?.let {
                PremiseJurisdiction(
                    id = it,
                    name = cursor.getString(PremiseJurisdictionTable.Columns.NAME),
                    order = cursor.getInt(PremiseJurisdictionTable.Columns.ORDER)
                )
            }
        }
    }
}
