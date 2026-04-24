package com.weyr_associates.animaltrakkerfarmmobile.database.sql

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.database.core.Column
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getEntityId
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.CompanyLaboratoryTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.CompanyTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.ContactTable
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.RegistryInfoTable
import com.weyr_associates.animaltrakkerfarmmobile.model.Breeder

object BreederUnion {

    fun breederFromCursor(cursor: Cursor): Breeder {
        return Breeder(
            id = cursor.getEntityId(Columns.ID),
            type = Breeder.Type.fromCode(cursor.getInt(Columns.TYPE)),
            name = cursor.getString(Columns.NAME),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Sql {
        val SQL_QUERY_ALL_BREEDERS get() =
            """SELECT ${Columns.ID},
                ${Columns.TYPE},
                ${Columns.NAME},
                ROW_NUMBER() OVER (
                    ORDER BY ${Columns.TYPE} DESC,
                        company_display_order ASC,
                        contact_display_order ASC
                ) AS ${Columns.ORDER}
                FROM (
                    SELECT ${CompanyTable.Columns.ID} AS ${Columns.ID},
                        CAST(${Breeder.Type.TYPE_ID_COMPANY} AS INTEGER) AS ${Columns.TYPE},
                        ${CompanyTable.Columns.NAME} AS ${Columns.NAME},
                        ROW_NUMBER() OVER (
                            ORDER BY ${CompanyTable.Columns.NAME} ASC
                        ) AS company_display_order,
                        NULL as contact_display_order
                    FROM ${CompanyTable.NAME}
                    WHERE ${CompanyTable.Columns.ID} NOT IN (
                        SELECT ${RegistryInfoTable.Columns.COMPANY_ID}
                        FROM ${RegistryInfoTable.NAME}
                    )
                    AND ${CompanyTable.Columns.ID} NOT IN (
                        SELECT ${CompanyLaboratoryTable.Columns.COMPANY_ID}
                        FROM ${CompanyLaboratoryTable.NAME}
                    )
                    UNION
                    SELECT ${ContactTable.Columns.ID} AS ${Columns.ID},
                        CAST(${Breeder.Type.TYPE_ID_CONTACT} AS INTEGER) AS ${Columns.TYPE},
                        ${ContactTable.Columns.FIRST_NAME} ||
                        ' ' ||
                        ${ContactTable.Columns.LAST_NAME} AS ${Columns.NAME},
                        NULL AS company_display_order,
                        ROW_NUMBER() OVER (
                            ORDER BY ${ContactTable.Columns.LAST_NAME} ASC,
                                ${ContactTable.Columns.FIRST_NAME} ASC
                        ) AS contact_display_order
                    FROM ${ContactTable.NAME}
                )"""

        val SQL_QUERY_BREEDER_BY_ID_AND_TYPE get() =
                    """SELECT * FROM ($SQL_QUERY_ALL_BREEDERS)
                        WHERE ${Columns.ID} = ? AND ${Columns.TYPE} = ?"""
    }

    object Columns {
        val ID = Column.NotNull("id_breederid")
        val TYPE = Column.NotNull("breeder_type")
        val NAME = Column.NotNull("breeder_name")
        val ORDER = Column.NotNull("breeder_display_order")
    }
}
