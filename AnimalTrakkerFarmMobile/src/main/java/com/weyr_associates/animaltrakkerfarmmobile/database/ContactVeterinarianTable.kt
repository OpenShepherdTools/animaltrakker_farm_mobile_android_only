package com.weyr_associates.animaltrakkerfarmmobile.database

object ContactVeterinarianTable : TableSpec {

    const val NAME = "contact_veterinarian_table"

    object Columns {
        const val ID = "id_contactveterinarianid"
        const val CONTACT_ID = "id_contactid"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }

    override val name: String = NAME
    override val primaryKeyColumnName: String = Columns.ID
}
