package com.weyr_associates.animaltrakkerfarmmobile.database

object CustomEvalTraitsTable : TableSpec {

    const val NAME = "custom_evaluation_traits_table"

    object Columns {
        val ID = Column.NotNull("id_customevaluationtraitsid")
        val TRAIT_ID = Column.NotNull("id_evaluationtraitid")
        val ITEM = Column.NotNull("custom_evaluation_item")
        val ORDER = Column.NotNull("custom_evaluation_order")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
