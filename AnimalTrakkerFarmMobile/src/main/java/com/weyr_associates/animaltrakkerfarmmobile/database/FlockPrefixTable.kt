package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.FlockPrefix
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner

object FlockPrefixTable {

    const val NAME = "flock_prefix_table"

    object Columns {
        const val ID = "id_flockprefixid"
        const val PREFIX = "flock_prefix"
        const val OWNER_CONTACT_ID = "id_prefixowner_id_contactid"
        const val OWNER_COMPANY_ID = "id_prefixowner_id_companyid"
        const val REGISTRY_COMPANY_ID = "id_registry_id_companyid"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }

    object Sql {
        const val QUERY_FLOCK_PREFIX_BY_ID =
            """SELECT * FROM ${FlockPrefixTable.NAME}
                WHERE ${FlockPrefixTable.Columns.ID} = ?"""

        const val QUERY_FLOCK_PREFIX_BY_OWNER =
            """SELECT * FROM ${FlockPrefixTable.NAME}
                WHERE ((${FlockPrefixTable.Columns.OWNER_CONTACT_ID} = ?1 AND "${Owner.Type.TYPE_ID_CONTACT}" = ?2) 
                OR (${FlockPrefixTable.Columns.OWNER_COMPANY_ID} = ?1 AND "${Owner.Type.TYPE_ID_COMPANY}" = ?2)) 
                AND ${FlockPrefixTable.Columns.REGISTRY_COMPANY_ID} = ?3"""
    }

    fun flockPrefixFromCursor(cursor: Cursor): FlockPrefix {
        val ownerContactId = cursor.getOptEntityId(FlockPrefixTable.Columns.OWNER_CONTACT_ID)
        val ownerCompanyId = cursor.getOptEntityId(FlockPrefixTable.Columns.OWNER_COMPANY_ID)
        return FlockPrefix(
            id = cursor.getEntityId(FlockPrefixTable.Columns.ID),
            name = cursor.getString(FlockPrefixTable.Columns.PREFIX),
            ownerId = when {
                ownerContactId != null -> ownerContactId
                ownerCompanyId != null -> ownerCompanyId
                else -> throw IllegalStateException("No company or contact owner id.")
            },
            ownerType = when {
                ownerContactId != null -> Owner.Type.CONTACT
                ownerCompanyId != null -> Owner.Type.COMPANY
                else -> throw IllegalStateException("No company or contact owner id.")
            },
            registryCompanyId = cursor.getEntityId(FlockPrefixTable.Columns.REGISTRY_COMPANY_ID)
        )
    }
}
