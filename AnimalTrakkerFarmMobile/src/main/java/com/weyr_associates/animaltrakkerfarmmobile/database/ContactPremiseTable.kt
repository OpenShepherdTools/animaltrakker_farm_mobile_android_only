package com.weyr_associates.animaltrakkerfarmmobile.database

object ContactPremiseTable : TableSpec {

    const val NAME = "contact_premise_table"

    object Columns {
        val ID = Column.NotNull("id_contactpremiseid")
        val CONTACT_ID = Column.NotNull("id_contactid")
        val PREMISE_ID = Column.NotNull("id_premiseid")
        val USAGE_START = Column.NotNull("start_premise_use")
        val USAGE_END = Column.Nullable("end_premise_use")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
