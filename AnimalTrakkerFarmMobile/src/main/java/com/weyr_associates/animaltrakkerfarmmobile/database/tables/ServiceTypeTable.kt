package com.weyr_associates.animaltrakkerfarmmobile.database.tables

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.database.core.Column
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getEntityId
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getString
import com.weyr_associates.animaltrakkerfarmmobile.model.ServiceType

object ServiceTypeTable {

    const val NAME = "service_type_table"

    fun serviceTypeFromCursor(cursor: Cursor): ServiceType {
        return ServiceType(
            id = cursor.getEntityId(Columns.ID),
            name = cursor.getString(Columns.NAME),
            abbreviation = cursor.getString(Columns.ABBREVIATION),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_servicetypeid")
        val NAME = Column.NotNull("service_type")
        val ABBREVIATION = Column.NotNull("service_abbrev")
        val ORDER = Column.NotNull("service_type_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val QUERY_ALL_SERVICE_TYPES get() =
            """SELECT * FROM ${NAME}
                ORDER BY ${Columns.ORDER}"""

        val QUERY_SERVICE_TYPE_BY_ID get() =
            """SELECT * FROM ${NAME}
                WHERE ${Columns.ID} = ?"""
    }
}
