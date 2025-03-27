package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor

object IdColorTable : TableSpec {

    const val NAME = "id_color_table"

    fun idColorFromCursor(cursor: Cursor): IdColor {
        return IdColor(
            id = cursor.getEntityId(Columns.ID),
            name = cursor.getString(Columns.NAME),
            abbreviation = cursor.getString(Columns.ABBREVIATION),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_idcolorid")
        val NAME = Column.NotNull("id_color_name")
        val ABBREVIATION = Column.NotNull("id_color_abbrev")
        val ORDER = Column.NotNull("id_color_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
