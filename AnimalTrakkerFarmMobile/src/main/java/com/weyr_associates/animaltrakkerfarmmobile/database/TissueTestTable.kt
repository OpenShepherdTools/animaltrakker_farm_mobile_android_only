package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTest

object TissueTestTable : TableSpec {

    const val NAME = "tissue_test_table"

    fun tissueTestFrom(cursor: Cursor): TissueTest {
        return TissueTest(
            id = cursor.getEntityId(Columns.ID),
            name = cursor.getString(Columns.NAME),
            abbreviation = cursor.getString(Columns.ABBREVIATION),
            order = cursor.getInt(Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_tissuetestid")
        val NAME = Column.NotNull("tissue_test_name")
        val ABBREVIATION = Column.NotNull("tissue_test_abbrev")
        val ORDER = Column.NotNull("tissue_test_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val SQL_QUERY_TISSUE_TESTS get() =
            """SELECT * FROM ${TissueTestTable.NAME}
                ORDER BY ${TissueTestTable.Columns.ORDER}"""

        val SQL_QUERY_TISSUE_TEST_BY_ID get() =
            """SELECT * FROM ${TissueTestTable.NAME}
                WHERE ${TissueTestTable.Columns.ID} = ?"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
