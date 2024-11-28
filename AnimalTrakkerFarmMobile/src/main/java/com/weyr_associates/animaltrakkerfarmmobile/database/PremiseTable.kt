package com.weyr_associates.animaltrakkerfarmmobile.database

object PremiseTable : TableSpec {

    const val NAME = "premise_table"

    object Columns {
        const val ID = "id_premiseid"
        const val TYPE_ID = "id_premisetypeid"

    }

    override val name: String = NAME
    override val primaryKeyColumnName: String = Columns.ID
}
