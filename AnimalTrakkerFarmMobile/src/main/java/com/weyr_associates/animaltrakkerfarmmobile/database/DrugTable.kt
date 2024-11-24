package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.Drug

object DrugTable {

    const val NAME = "drug_table"

    fun drugFromCursor(cursor: Cursor): Drug {
        return Drug(
            id = cursor.getInt(Columns.ID),
            typeId = cursor.getInt(Columns.TYPE_ID),
            officialName = cursor.getString(Columns.OFFICIAL_NAME),
            genericName = cursor.getString(Columns.GENERIC_NAME),
            isRemovable = cursor.getBoolean(Columns.IS_REMOVABLE),
            userTaskName = cursor.getString(Columns.USER_TASK_NAME)
        )
    }

    object Columns {
        const val ID = "id_drugid"
        const val TYPE_ID = "id_drugtypeid"
        const val OFFICIAL_NAME = "trade_drug_name"
        const val GENERIC_NAME = "generic_drug_name"
        const val IS_REMOVABLE = "drug_removable"
        const val USER_TASK_NAME = "user_task_name"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }

    object Sql {
        const val QUERY_DRUGS_BY_TYPE =
            """SELECT * FROM ${DrugTable.NAME}
                WHERE ${DrugTable.Columns.TYPE_ID} = ?
                ORDER BY ${DrugTable.Columns.GENERIC_NAME}"""
    }
}
