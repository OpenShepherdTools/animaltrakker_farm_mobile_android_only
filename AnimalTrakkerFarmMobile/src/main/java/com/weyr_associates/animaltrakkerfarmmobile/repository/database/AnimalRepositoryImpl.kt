package com.weyr_associates.animaltrakkerfarmmobile.repository.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalIdInfoTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalTable
import com.weyr_associates.animaltrakkerfarmmobile.database.SexTable
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import com.weyr_associates.animaltrakkerfarmmobile.repository.AnimalRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AnimalRepositoryImpl(private val databaseHandler: DatabaseHandler) : AnimalRepository {

    companion object {
        private const val SQL_SEARCH_ANIMALS_BY_ID_TYPE =
            """SELECT * FROM
                ${AnimalTable.NAME} LEFT JOIN ${SexTable.NAME} 
                ON ${AnimalTable.NAME}.${AnimalTable.Columns.SEX_ID} = ${SexTable.NAME}.${SexTable.Columns.ID} 
                WHERE ${AnimalTable.Columns.ID} IN (
                    SELECT ${AnimalIdInfoTable.Columns.ANIMAL_ID}
                    FROM ${AnimalIdInfoTable.NAME}
                    WHERE ${AnimalIdInfoTable.Columns.ID_TYPE_ID} = ?1
                    AND ${AnimalIdInfoTable.Columns.NUMBER} LIKE '%' || ?2 || '%'
                ) AND ${SexTable.Columns.SPECIES_ID} = ?3
            """

        private const val SQL_SEARCH_ANIMALS_BY_ID_TYPE_AND_SEX_STANDARD =
            """${SQL_SEARCH_ANIMALS_BY_ID_TYPE} AND ${SexTable.Columns.STANDARD_ABBREVIATION} = ?4"""

        private const val SQL_SEARCH_ANIMALS_BY_NAME =
            """SELECT * FROM
                ${AnimalTable.NAME} LEFT JOIN ${SexTable.NAME} 
                ON ${AnimalTable.NAME}.${AnimalTable.Columns.SEX_ID} = ${SexTable.NAME}.${SexTable.Columns.ID} 
                WHERE ${AnimalTable.Columns.NAME} LIKE '%' || ?1 || '%'
                AND ${SexTable.Columns.SPECIES_ID} = ?2
            """

        private const val SQL_SEARCH_ANIMALS_BY_NAME_AND_SEX_STANDARD =
            """${SQL_SEARCH_ANIMALS_BY_NAME} AND ${SexTable.Columns.STANDARD_ABBREVIATION} = ?3"""

        private fun animalBasicInfoFrom(cursor: Cursor): AnimalBasicInfo {
            return AnimalBasicInfo(
                id = cursor.getInt(AnimalTable.Columns.ID),
                name = cursor.getString(AnimalTable.Columns.NAME)
            )
        }
    }

    override suspend fun searchAnimalsByIdType(
        partialId: String,
        idTypeId: Int,
        speciesId: Int,
        sexStandard: SexStandard?
    ): List<AnimalBasicInfo> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_SEARCH_ANIMALS_BY_ID_TYPE.takeIf { sexStandard == null }
                    ?: SQL_SEARCH_ANIMALS_BY_ID_TYPE_AND_SEX_STANDARD,
                buildList {
                    addAll(arrayOf(idTypeId.toString(), partialId, speciesId.toString()))
                    sexStandard?.let { add(it.code) }
                }.toTypedArray()
            )?.use { it.readAllItems(::animalBasicInfoFrom) } ?: emptyList()
        }
    }

    override suspend fun searchAnimalsByName(
        partialName: String,
        speciesId: Int,
        sexStandard: SexStandard?
    ): List<AnimalBasicInfo> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_SEARCH_ANIMALS_BY_NAME.takeIf { sexStandard == null}
                    ?: SQL_SEARCH_ANIMALS_BY_NAME_AND_SEX_STANDARD,
                buildList {
                    addAll(arrayOf(partialName, speciesId.toString()))
                    sexStandard?.let { add(it.code) }
                }.toTypedArray()
            )?.use { it.readAllItems(::animalBasicInfoFrom) } ?: emptyList()
        }
    }
}
