package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.Company
import com.weyr_associates.animaltrakkerfarmmobile.model.DeathReason
import com.weyr_associates.animaltrakkerfarmmobile.model.UserType

object DeathReasonTable : TableSpec {

    const val NAME = "death_reason_table"

    fun deathReasonFromCursor(cursor: Cursor): DeathReason {
        val contactId = cursor.getEntityId(Columns.CONTACT_ID)
        val companyId = cursor.getEntityId(Columns.COMPANY_ID)
        return DeathReason(
            id = cursor.getEntityId(Columns.ID),
            reason = cursor.getString(Columns.REASON),
            userId = when {
                contactId.isValid -> contactId
                companyId.isValid -> companyId
                else -> throw IllegalStateException("Unable to determine user id. Contact and company are both 0.")
            },
            userType = when {
                contactId.isValid -> UserType.CONTACT
                companyId.isValid -> UserType.COMPANY
                else -> throw IllegalStateException("Unable to determine user type. Contact and company are both 0.")
            },
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        const val ID = "id_deathreasonid"
        const val REASON = "death_reason"
        const val CONTACT_ID = "id_contactid"
        const val COMPANY_ID = "id_companyid"
        const val ORDER = "death_reason_display_order"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }

    object Sql {
        const val QUERY_DEATH_REASONS_ALL =
            """SELECT * FROM ${DeathReasonTable.NAME}"""

        const val ORDER_BY_DEATH_REASON_ORDER =
            """ORDER BY ${Columns.ORDER} ASC"""

        const val QUERY_DEATH_REASONS_FOR_CONTACT_USER_AND_DEFAULTS =
            """$QUERY_DEATH_REASONS_ALL
                WHERE ${Columns.CONTACT_ID} = ?
                    OR ${Columns.COMPANY_ID} = ${Company.ID_GENERIC}
                $ORDER_BY_DEATH_REASON_ORDER"""

        const val QUERY_DEATH_REASONS_FOR_COMPANY_USER_AND_DEFAULTS =
            """$QUERY_DEATH_REASONS_ALL
                WHERE ${Columns.COMPANY_ID} = ?
                    OR ${Columns.COMPANY_ID} = ${Company.ID_GENERIC}
                $ORDER_BY_DEATH_REASON_ORDER"""

        const val QUERY_DEATH_REASONS_DEFAULTS_ONLY =
            """$QUERY_DEATH_REASONS_ALL
                WHERE ${Columns.COMPANY_ID} = ${Company.ID_GENERIC}
                $ORDER_BY_DEATH_REASON_ORDER"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: String = Columns.ID
}
