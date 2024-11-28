package com.weyr_associates.animaltrakkerfarmmobile.database

object AnimalLocationHistoryTable : TableSpec {

    const val NAME = "animal_location_history_table"

    object Columns {
        const val ID = "id_animalhistorylocationid"
        const val ANIMAL_ID = "id_animalid"
        const val MOVEMENT_DATE = "movement_date"
        const val FROM_PREMISE_ID = "from_id_premiseid"
        const val TO_PREMISE_ID = "to_id_premiseid"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }

    object Sql {
        const val QUERY_ANIMAL_CURRENT_LOCATION_PREMISE_ID =
            """SELECT ${Columns.TO_PREMISE_ID} FROM ${AnimalLocationHistoryTable.NAME}
                WHERE ${Columns.ANIMAL_ID} = ?
                ORDER BY ${Columns.MOVEMENT_DATE} DESC
                LIMIT 1"""
    }

    override val name: String = NAME
    override val primaryKeyColumnName: String = Columns.ID
}
