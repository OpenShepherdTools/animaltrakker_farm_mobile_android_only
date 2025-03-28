package com.weyr_associates.animaltrakkerfarmmobile.database

object GeneticCharacteristicCalculationMethodTable : TableSpec {

    const val NAME = "genetic_characteristic_calculation_method_table"

    object Columns {
        val ID = Column.NotNull("id_geneticcharacteristiccalculationmethodid")
        val NAME = Column.NotNull("genetic_characteristic_calculation_method")
        val ORDER = Column.NotNull("genetic_characteristic_calculation_method_display_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
