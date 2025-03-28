package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.IdLocation

object IdLocationTable : TableSpec {

    const val NAME = "id_location_table"

    fun idLocationFromCursor(cursor: Cursor): IdLocation {
        return IdLocation(
            id = cursor.getEntityId(Columns.ID),
            name = cursor.getString(Columns.NAME),
            abbreviation = cursor.getString(Columns.ABBREVIATION),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_idlocationid")
        val NAME = Column.NotNull("id_location_name")
        val ABBREVIATION = Column.NotNull("id_location_abbrev")
        val ORDER = Column.NotNull("id_location_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
