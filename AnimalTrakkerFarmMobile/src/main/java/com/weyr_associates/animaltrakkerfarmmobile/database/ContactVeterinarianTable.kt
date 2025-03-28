package com.weyr_associates.animaltrakkerfarmmobile.database

object ContactVeterinarianTable : TableSpec {

    const val NAME = "contact_veterinarian_table"

    object Columns {
        val ID = Column.NotNull("id_contactveterinarianid")
        val CONTACT_ID = Column.NotNull("id_contactid")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
