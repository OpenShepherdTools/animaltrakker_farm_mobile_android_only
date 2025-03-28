package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleContainerType

object TissueSampleContainerTypeTable : TableSpec {

    const val NAME = "tissue_sample_container_type_table"

    fun tissueSampleContainerTypeFrom(cursor: Cursor): TissueSampleContainerType {
        return TissueSampleContainerType(
            id = cursor.getEntityId(Columns.ID),
            name = cursor.getString(Columns.NAME),
            abbreviation = cursor.getString(Columns.ABBREVIATION),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_tissuesamplecontainertypeid")
        val NAME = Column.NotNull("tissue_sample_container_name")
        val ABBREVIATION = Column.NotNull("tissue_sample_container_abbrev")
        val ORDER = Column.NotNull("tissue_sample_container_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val SQL_QUERY_TISSUE_SAMPLE_CONTAINER_TYPES get() =
            """SELECT * FROM ${TissueSampleContainerTypeTable.NAME}
                ORDER BY ${TissueSampleContainerTypeTable.Columns.ORDER}"""

        val SQL_QUERY_TISSUE_SAMPLE_CONTAINER_TYPE_BY_ID get() =
            """SELECT * FROM ${TissueSampleContainerTypeTable.NAME}
                WHERE ${TissueSampleContainerTypeTable.Columns.ID} = ?"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
