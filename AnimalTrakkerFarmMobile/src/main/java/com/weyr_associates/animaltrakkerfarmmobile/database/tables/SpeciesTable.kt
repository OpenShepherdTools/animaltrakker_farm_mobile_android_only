package com.weyr_associates.animaltrakkerfarmmobile.database.tables

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.database.core.Column
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.SpeciesTable.Columns
import com.weyr_associates.animaltrakkerfarmmobile.database.core.TableSpec
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getEntityId
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.core.getString
import com.weyr_associates.animaltrakkerfarmmobile.model.Species

object SpeciesTable : TableSpec<Columns> {

    const val NAME = "species_table"

    fun speciesFromCursor(cursor: Cursor): Species {
        return Species(
            id = cursor.getEntityId(Columns.ID),
            commonName = cursor.getString(Columns.COMMON_NAME),
            genericName = cursor.getString(Columns.GENERIC_NAME),
            earlyFemaleBreedingAgeDays = cursor.getInt(Columns.EARLY_FEMALE_BREEDING_AGE_IN_DAYS),
            earlyGestationLengthDays = cursor.getInt(Columns.EARLY_GESTATION_LENGTH_DAYS),
            lateGestationLengthDays = cursor.getInt(Columns.LATE_GESTATION_LENGTH_DAYS),
            typicalGestationLengthDays = cursor.getInt(Columns.TYPICAL_GESTATION_LENGTH_DAYS)
        )
    }

    object Columns {
        val ID = Column.NotNull("id_speciesid")
        val COMMON_NAME = Column.NotNull("species_common_name")
        val GENERIC_NAME = Column.NotNull("species_generic_name")
        val SCIENTIFIC_FAMILY = Column.NotNull("species_scientific_family")
        val SCIENTIFIC_SUBFAMILY = Column.Nullable("species_scientific_sub_family")
        val SCIENTIFIC_NAME = Column.NotNull("species_scientific_name")
        val EARLY_MALE_BREEDING_AGE_IN_DAYS = Column.NotNull("early_male_breeding_age_days")
        val EARLY_FEMALE_BREEDING_AGE_IN_DAYS = Column.NotNull("early_female_breeding_age_days")
        val EARLY_GESTATION_LENGTH_DAYS = Column.NotNull("early_gestation_length_days")
        val LATE_GESTATION_LENGTH_DAYS = Column.NotNull("late_gestation_length_days")
        val TYPICAL_GESTATION_LENGTH_DAYS = Column.NotNull("typical_gestation_length_days")
        val CREATED = Column.NotNull("created")
        val MODIFIED = Column.NotNull("modified")
    }

    object Sql {
        val SQL_QUERY_ALL_SPECIES get() =
            """SELECT * FROM ${NAME}
                ORDER BY ${SpeciesTable.Columns.COMMON_NAME}"""

        val SQL_QUERY_SPECIES_BY_ID get() =
            """SELECT * FROM ${NAME}
                WHERE ${SpeciesTable.Columns.ID} = ?"""
    }

    override val name: String = NAME
    override val columns: Columns = Columns
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
