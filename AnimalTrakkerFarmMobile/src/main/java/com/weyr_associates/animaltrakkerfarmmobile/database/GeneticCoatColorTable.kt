package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.GeneticCoatColor

object GeneticCoatColorTable : TableSpec {

    const val NAME = "genetic_coat_color_table"

    fun geneticCoatColorFromCursor(cursor: Cursor): GeneticCoatColor {
        return GeneticCoatColor(
            id = cursor.getEntityId(GeneticCoatColorTable.Columns.ID),
            registryCompanyId = cursor.getEntityId(GeneticCoatColorTable.Columns.REGISTRY_COMPANY_ID),
            color = cursor.getString(GeneticCoatColorTable.Columns.COLOR),
            colorAbbreviation = cursor.getString(GeneticCoatColorTable.Columns.ABBREVIATION),
            order = cursor.getInt(GeneticCoatColorTable.Columns.ORDER)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_geneticcoatcolorid")
        val REGISTRY_COMPANY_ID = Column.NotNull("id_registry_id_companyid")
        val COLOR = Column.NotNull("coat_color")
        val ABBREVIATION = Column.NotNull("coat_color_abbrev")
        val ORDER = Column.NotNull("coat_color_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val QUERY_COAT_COLORS_BY_REGISTRY_COMPANY_ID get() =
            """SELECT * FROM ${GeneticCoatColorTable.NAME}
                WHERE ${GeneticCoatColorTable.Columns.REGISTRY_COMPANY_ID} = ?
                ORDER BY ${GeneticCoatColorTable.Columns.ORDER}"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
