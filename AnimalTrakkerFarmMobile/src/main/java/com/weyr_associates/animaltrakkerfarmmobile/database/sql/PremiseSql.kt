package com.weyr_associates.animaltrakkerfarmmobile.database.sql

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.database.core.Column
import com.weyr_associates.animaltrakkerfarmmobile.database.core.JoinType
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getEntityId
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getOptFloat
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getOptString
import com.weyr_associates.animaltrakkerfarmmobile.database.core.isNotNull
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.CountryTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.PremiseNicknameTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.PremiseTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.StatesTable
import com.weyr_associates.animaltrakkerfarmmobile.model.Premise

fun projectionForPremiseModel(
    tableQualifier: String? = null,
    columnQualifier: String? = null,
    includeNickname: Boolean = false
): String {
    return """
        |${PremiseTable.project(tableQualifier, columnQualifier) { allColumns() }},
        |${StatesTable.project(tableQualifier, columnQualifier) { arrayOf(NAME) }},
        |${CountryTable.project(tableQualifier, columnQualifier) { arrayOf(NAME) }},
        |${projectionForPremiseJurisdictionModel(tableQualifier, columnQualifier)},
        |${if (includeNickname) PremiseNicknameTable.aliasWith(tableQualifier) else "NULL"} AS ${PremiseNicknameTable.Columns.NICKNAME.qualifiedBy(columnQualifier)}
    """.trimMargin()
}

fun joinForPremiseModel(
    joinType: JoinType,
    foreignKeyTableName: String,
    foreignKeyColumn: Column,
    premiseQualifier: String? = null
): String {
    val premiseTableAliasName = PremiseTable.aliasWith(premiseQualifier)
    return """
        |${PremiseTable.join(joinType, premiseQualifier, foreignKeyTableName, foreignKeyColumn)}
        |${StatesTable.join(JoinType.OUTER_LEFT, premiseQualifier, premiseTableAliasName, PremiseTable.Columns.STATE_ID)}
        |${CountryTable.join(JoinType.OUTER_LEFT, premiseQualifier, premiseTableAliasName, PremiseTable.Columns.COUNTRY_ID)}
        |${joinForPremiseJurisdictionModel(JoinType.OUTER_LEFT, premiseTableAliasName, PremiseTable.Columns.JURISDICTION_ID, premiseQualifier)}
    """.trimMargin()
}

fun Cursor.readPremise(colQualifier: String? = null): Premise {
    val address1 = getOptString(PremiseTable.Columns.ADDRESS1.qualifiedBy(colQualifier))
    val address2 = getOptString(PremiseTable.Columns.ADDRESS2.qualifiedBy(colQualifier))
    val city = getOptString(PremiseTable.Columns.CITY.qualifiedBy(colQualifier))
    val state = getOptString(StatesTable.Columns.NAME.qualifiedBy(colQualifier))
    val postCode = getOptString(PremiseTable.Columns.POSTCODE.qualifiedBy(colQualifier))
    val country = getOptString(CountryTable.Columns.NAME.qualifiedBy(colQualifier))
    val latitude = getOptFloat(PremiseTable.Columns.LATITUDE.qualifiedBy(colQualifier))
    val longitude = getOptFloat(PremiseTable.Columns.LONGITUDE.qualifiedBy(colQualifier))
    return Premise(
        id = getEntityId(PremiseTable.Columns.ID.qualifiedBy(colQualifier)),
        number = getOptString(PremiseTable.Columns.PREMISE_NUMBER.qualifiedBy(colQualifier)),
        nickname = getOptString(PremiseNicknameTable.Columns.NICKNAME.qualifiedBy(colQualifier)),
        address = Premise.Address.from(
            address1,
            address2,
            city,
            state,
            postCode,
            country
        ),
        geoLocation = Premise.GeoLocation.from(latitude, longitude),
        jurisdiction = readOptPremiseJurisdiction(colQualifier)
    )
}

fun Cursor.readOptPremise(colQualifier: String? = null): Premise? {
    return takeIf { it.isNotNull(PremiseTable.Columns.ID.qualifiedBy(colQualifier)) }
        ?.readPremise(colQualifier)
}
