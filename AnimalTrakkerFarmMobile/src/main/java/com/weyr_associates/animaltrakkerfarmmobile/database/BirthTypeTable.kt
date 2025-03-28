package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.BirthType
import com.weyr_associates.animaltrakkerfarmmobile.model.RearType

object BirthTypeTable : TableSpec {

    const val NAME = "birth_type_table"

    fun birthTypeFromCursor(cursor: Cursor): BirthType {
        return BirthType(
            id = cursor.getEntityId(BirthTypeTable.Columns.ID),
            name = cursor.getString(BirthTypeTable.Columns.NAME),
            abbreviation = cursor.getString(BirthTypeTable.Columns.ABBREVIATION),
            order = cursor.getInt(BirthTypeTable.Columns.ORDER)
        )
    }

    fun rearTypeFromCursor(cursor: Cursor): RearType {
        return RearType(
            id = cursor.getEntityId(BirthTypeTable.Columns.ID),
            name = cursor.getString(BirthTypeTable.Columns.NAME),
            abbreviation = cursor.getString(BirthTypeTable.Columns.ABBREVIATION),
            order = cursor.getInt(BirthTypeTable.Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_birthtypeid")
        val NAME = Column.NotNull("birth_type")
        val ABBREVIATION = Column.NotNull("birth_type_abbrev")
        val ORDER = Column.NotNull("birth_type_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")

        val REAR_TYPE_NAME = Column.NotNull("rear_type_name")
    }

    object Sql {
        val QUERY_ALL_BIRTH_TYPES get() =
            """SELECT * FROM ${BirthTypeTable.NAME}
                ORDER BY ${BirthTypeTable.Columns.ORDER}"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
