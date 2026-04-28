package com.weyr_associates.animaltrakkerfarmmobile.database.tables

import com.weyr_associates.animaltrakkerfarmmobile.database.core.Column
import com.weyr_associates.animaltrakkerfarmmobile.database.core.TableSpec
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.RegistryInfoTable.Columns

object RegistryInfoTable : TableSpec<Columns> {

    const val NAME = "registry_info_table"

    object Columns {
        val ID = Column.NotNull("id_registryinfoid")
        val COMPANY_ID = Column.NotNull("id_companyid")
        val BREED_ID = Column.NotNull("id_breedid")
        val REGISTRY_FOUNDED_DATE = Column.NotNull("registry_founded_date")
        val REGISTRY_CLOSED_DATE = Column.Nullable("registry_closed_date")
        val REGISTRY_ABBREV = Column.NotNull("registry_abbrev")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val columns: Columns = Columns
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
