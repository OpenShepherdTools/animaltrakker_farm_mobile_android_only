package com.weyr_associates.animaltrakkerfarmmobile.database

object PremiseTable : TableSpec {

    const val NAME = "premise_table"

    object Columns {
        val ID = Column.NotNull("id_premiseid")
        val TYPE_ID = Column.NotNull("id_premisetypeid")

    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
