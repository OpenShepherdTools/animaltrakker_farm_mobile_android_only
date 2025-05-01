package com.weyr_associates.animaltrakkerfarmmobile.database

object AnimalFlockPrefixTable : TableSpec {

    const val NAME = "animal_flock_prefix_table"

    object Columns {
        val ID = Column.NotNull("id_animalflockprefixid")
        val ANIMAL_ID = Column.NotNull("id_animalid")
        val FLOCK_PREFIX_ID = Column.NotNull("id_flockprefixid")
        val REGISTRY_COMPANY_ID = Column.NotNull("id_registry_id_companyid")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
