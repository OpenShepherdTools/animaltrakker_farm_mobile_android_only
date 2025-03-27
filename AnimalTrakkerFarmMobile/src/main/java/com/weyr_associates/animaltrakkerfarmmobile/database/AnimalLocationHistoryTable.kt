package com.weyr_associates.animaltrakkerfarmmobile.database

object AnimalLocationHistoryTable : TableSpec {

    const val NAME = "animal_location_history_table"

    object Columns {
        val ID = Column.NotNull("id_animalhistorylocationid")
        val ANIMAL_ID = Column.NotNull("id_animalid")
        val MOVEMENT_DATE = Column.NotNull("movement_date")
        val FROM_PREMISE_ID = Column.Nullable("from_id_premiseid")
        val TO_PREMISE_ID = Column.Nullable("to_id_premiseid")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val QUERY_ANIMAL_CURRENT_LOCATION_PREMISE_ID get() =
            """SELECT ${Columns.TO_PREMISE_ID} FROM ${AnimalLocationHistoryTable.NAME}
                WHERE ${Columns.ANIMAL_ID} = ?
                ORDER BY ${Columns.MOVEMENT_DATE} DESC
                LIMIT 1"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
