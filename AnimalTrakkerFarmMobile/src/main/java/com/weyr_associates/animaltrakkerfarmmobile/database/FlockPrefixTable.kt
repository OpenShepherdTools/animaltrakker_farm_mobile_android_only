package com.weyr_associates.animaltrakkerfarmmobile.database

object FlockPrefixTable : TableSpec {

    const val NAME = "flock_prefix_table"

    object Columns {
        val ID = Column.NotNull("id_flockprefixid")
        val PREFIX = Column.NotNull("flock_prefix")
        val OWNER_CONTACT_ID = Column.Nullable("id_prefixowner_id_contactid")
        val OWNER_COMPANY_ID = Column.Nullable("id_prefixowner_id_companyid")
        val REGISTRY_COMPANY_ID = Column.NotNull("id_registry_id_companyid")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
