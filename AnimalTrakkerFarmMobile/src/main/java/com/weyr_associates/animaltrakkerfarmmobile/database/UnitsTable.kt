package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.UnitOfMeasure

object UnitsTable : TableSpec {

    const val NAME = "units_table"

    fun unitOfMeasureFromCursor(cursor: Cursor): UnitOfMeasure {
        return UnitOfMeasure(
            id = cursor.getEntityId(Columns.ID),
            name = cursor.getString(Columns.NAME),
            abbreviation = cursor.getString(Columns.ABBREVIATION),
            type = UnitOfMeasure.Type(
                id = cursor.getEntityId(UnitsTypeTable.Columns.ID),
                name = cursor.getString(UnitsTypeTable.Columns.NAME)
            ),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_unitsid")
        val NAME = Column.NotNull("units_name")
        val ABBREVIATION = Column.NotNull("units_abbrev")
        val TYPE_ID = Column.NotNull("id_unitstypeid")
        val ORDER = Column.NotNull("units_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val QUERY_UNITS_OF_MEASURE get() =
            """SELECT * FROM ${UnitsTable.NAME}
                JOIN ${UnitsTypeTable.NAME} ON
                    ${UnitsTypeTable.NAME}.${UnitsTypeTable.Columns.ID} =
                    ${UnitsTable.NAME}.${UnitsTable.Columns.TYPE_ID}
                ORDER BY ${Columns.ORDER}"""

        val QUERY_UNITS_OF_MEASURE_BY_TYPE get() =
            """SELECT * FROM ${UnitsTable.NAME}
                JOIN ${UnitsTypeTable.NAME} ON
                    ${UnitsTypeTable.NAME}.${UnitsTypeTable.Columns.ID} =
                    ${UnitsTable.NAME}.${UnitsTable.Columns.TYPE_ID}
                WHERE ${UnitsTable.NAME}.${UnitsTable.Columns.TYPE_ID} = ?
                ORDER BY ${Columns.ORDER}"""

        val QUERY_UNIT_OF_MEASURE_BY_ID get() =
            """SELECT * FROM ${UnitsTable.NAME}
                JOIN ${UnitsTypeTable.NAME} ON
                    ${UnitsTypeTable.NAME}.${UnitsTypeTable.Columns.ID} =
                    ${UnitsTable.NAME}.${UnitsTable.Columns.TYPE_ID}
                WHERE ${UnitsTable.Columns.ID} = ?"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
