package com.weyr_associates.animaltrakkerfarmmobile.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.model.Breed

object BreedTable : TableSpec {

    const val NAME = "breed_table"

    @JvmStatic
    fun breedFromCursor(cursor: Cursor): Breed {
        return Breed(
            id = cursor.getEntityId(Columns.ID),
            name = cursor.getString(Columns.NAME),
            abbreviation = cursor.getString(Columns.ABBREVIATION),
            order = cursor.getInt(Columns.ORDER),
            speciesId = cursor.getEntityId(Columns.SPECIES_ID)
        )
    }

    object Columns {
        const val ID = "id_breedid"
        const val NAME = "breed_name"
        const val ABBREVIATION = "breed_abbrev"
        const val ORDER = "breed_display_order"
        const val SPECIES_ID = "id_speciesid"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }

    override val name: String = NAME
    override val primaryKeyColumnName: String = Columns.ID
}
