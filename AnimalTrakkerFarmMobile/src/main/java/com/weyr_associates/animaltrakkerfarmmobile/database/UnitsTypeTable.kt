package com.weyr_associates.animaltrakkerfarmmobile.database

object UnitsTypeTable : TableSpec {

    const val NAME = "units_type_table"

    object Columns {
        val ID = Column.NotNull("id_unitstypeid")
        val NAME = Column.NotNull("unit_type_name")
        val ORDER = Column.NotNull("units_type_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
