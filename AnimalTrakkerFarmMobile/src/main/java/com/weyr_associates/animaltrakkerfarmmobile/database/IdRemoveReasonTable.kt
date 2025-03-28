package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.IdRemoveReason

object IdRemoveReasonTable : TableSpec {

    const val NAME = "id_remove_reason_table"

    fun idRemoveReasonFrom(cursor: Cursor): IdRemoveReason {
        return IdRemoveReason(
            id = cursor.getEntityId(Columns.ID),
            text = cursor.getString(Columns.REMOVE_REASON),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_idremovereasonid")
        val REMOVE_REASON = Column.NotNull("id_remove_reason")
        val ORDER = Column.NotNull("id_remove_reason_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val QUERY_ALL_ID_REMOVE_REASONS get() =
            """SELECT * FROM ${IdRemoveReasonTable.NAME}
                WHERE ${Columns.ID} != '${IdRemoveReason.ID_CORRECT_TAG_DATA_RAW}'
                ORDER BY ${Columns.ORDER}"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
