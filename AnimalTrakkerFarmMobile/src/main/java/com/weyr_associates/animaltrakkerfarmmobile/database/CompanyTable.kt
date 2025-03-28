package com.weyr_associates.animaltrakkerfarmmobile.database

object CompanyTable : TableSpec {

    const val NAME = "company_table"

    object Columns {
        val ID = Column.NotNull("id_companyid")
        val NAME = Column.NotNull("company")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
