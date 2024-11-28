package com.weyr_associates.animaltrakkerfarmmobile.database

object CompanyTable : TableSpec {

    const val NAME = "company_table"

    object Columns {
        const val ID = "id_companyid"
        const val NAME = "company"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }

    override val name: String = NAME
    override val primaryKeyColumnName: String = Columns.ID
}
