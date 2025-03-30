package com.weyr_associates.animaltrakkerfarmmobile.database

object CompanyLaboratoryTable : TableSpec {

    const val NAME = "company_laboratory_table"

    object Columns {
        val ID = Column.NotNull("id_companylaboratoryid")
        val COMPANY_ID = Column.NotNull("id_companyid")
        val LICENSE_NUMBER = Column.Nullable("lab_license_number")
        val ORDER = Column.NotNull("laboratory_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
