package com.weyr_associates.animaltrakkerfarmmobile.repository.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalFlockPrefixTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalIdInfoTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalOwnershipHistoryTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalTable
import com.weyr_associates.animaltrakkerfarmmobile.database.CompanyTable
import com.weyr_associates.animaltrakkerfarmmobile.database.ContactTable
import com.weyr_associates.animaltrakkerfarmmobile.database.FlockPrefixTable
import com.weyr_associates.animaltrakkerfarmmobile.database.IdColorTable
import com.weyr_associates.animaltrakkerfarmmobile.database.IdLocationTable
import com.weyr_associates.animaltrakkerfarmmobile.database.IdTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.SexTable
import com.weyr_associates.animaltrakkerfarmmobile.database.Sql
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getOptString
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.isNull
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.readItem
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import com.weyr_associates.animaltrakkerfarmmobile.repository.AnimalRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class AnimalRepositoryImpl(private val databaseHandler: DatabaseHandler) : AnimalRepository {

    override suspend fun searchAnimalsByIdType(
        partialId: String,
        idTypeId: Int,
        speciesId: Int,
        sexStandard: SexStandard?
    ): List<AnimalBasicInfo> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_SEARCH_ANIMAL_BASIC_INFO_BY_ID_TYPE.takeIf { sexStandard == null }
                    ?: SQL_SEARCH_ANIMAL_BASIC_INFO_BY_ID_TYPE_AND_SEX_STANDARD,
                appendOptionalSexStandardParam(
                    arrayOf(
                        speciesId.toString(),
                        idTypeId.toString(),
                        Sql.escapeWildcards(partialId)
                    ),
                    sexStandard
                )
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
                SQL_SEARCH_ANIMAL_BASIC_INFO_BY_NAME.takeIf { sexStandard == null}
                    ?: SQL_SEARCH_ANIMAL_BASIC_INFO_BY_NAME_AND_SEX_STANDARD,
                appendOptionalSexStandardParam(
                    arrayOf(
                        speciesId.toString(),
                        Sql.escapeWildcards(partialName)
                    ),
                    sexStandard
                )
            )?.use { it.readAllItems(::animalBasicInfoFrom) } ?: emptyList()
        }
    }

    private fun appendOptionalSexStandardParam(arguments: Array<String>, sexStandard: SexStandard?): Array<String> {
        return sexStandard?.let {
            buildList{ addAll(arguments); add(it.code) }.toTypedArray()
        } ?: arguments
    }

    companion object {

        private const val SQL_QUERY_ANIMAL_BASIC_INFO =
            """SELECT ${AnimalTable.NAME}.${AnimalTable.Columns.ID},
                    ${AnimalTable.NAME}.${AnimalTable.Columns.NAME},
				    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.NUMBER}, 
    				${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.PREFIX},
				    ${CompanyTable.NAME}.${CompanyTable.Columns.NAME},
				    ${ContactTable.Columns.FULL_NAME_PROJECTION} as ${ContactTable.Columns.FULL_NAME_ALIAS},
                    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.ID},
				    ${IdTypeTable.NAME}.${IdTypeTable.Columns.NAME},
                    ${IdColorTable.NAME}.${IdColorTable.Columns.ABBREVIATION},
                    ${IdLocationTable.NAME}.${IdLocationTable.Columns.ABBREVIATION}
                FROM ${AnimalTable.NAME}
                LEFT OUTER JOIN ${AnimalIdInfoTable.NAME}
                    ON ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.ANIMAL_ID}
                LEFT OUTER JOIN ${IdColorTable.NAME} 
                    ON ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.MALE_ID_COLOR_ID} = ${IdColorTable.NAME}.${IdColorTable.Columns.ID}
                LEFT OUTER JOIN ${IdLocationTable.NAME}
                    ON ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.ID_LOCATION_ID} = ${IdLocationTable.NAME}.${IdLocationTable.Columns.ID}
                LEFT OUTER JOIN ${IdTypeTable.NAME}
                    ON ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.ID_TYPE_ID} = ${IdTypeTable.NAME}.${IdTypeTable.Columns.ID}
                LEFT OUTER JOIN ${AnimalFlockPrefixTable.NAME}
                    ON ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ${AnimalFlockPrefixTable.NAME}.${AnimalFlockPrefixTable.Columns.ANIMAL_ID}
                LEFT OUTER JOIN ${FlockPrefixTable.NAME}
                    ON ${AnimalFlockPrefixTable.NAME}.${AnimalFlockPrefixTable.Columns.FLOCK_PREFIX_ID} = ${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.ID}
                LEFT OUTER JOIN (
                    ${AnimalOwnershipHistoryTable.Sql.SQL_CURRENT_ANIMAL_OWNERSHIP}
                ) AS animal_ownership_table
                    ON ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = animal_ownership_table.${AnimalOwnershipHistoryTable.Columns.ANIMAL_ID}
                LEFT OUTER JOIN ${CompanyTable.NAME}
                    ON animal_ownership_table.${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} = ${CompanyTable.NAME}.${CompanyTable.Columns.ID}
                LEFT OUTER JOIN ${ContactTable.NAME}
                    ON animal_ownership_table.${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} = ${ContactTable.NAME}.${ContactTable.Columns.ID}
                INNER JOIN ${SexTable.NAME} 
                    ON ${AnimalTable.NAME}.${AnimalTable.Columns.SEX_ID} = ${SexTable.NAME}.${SexTable.Columns.ID}
                WHERE ${SexTable.NAME}.${SexTable.Columns.SPECIES_ID} = ?1
                AND (
                    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.DATE_OFF} IS NULL
                    OR ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.DATE_OFF} = ''
                )"""

        private const val ORDER_BY_FOR_ANIMAL_BASIC_INFO =
            """ORDER BY
                ${AnimalTable.NAME}.${AnimalTable.Columns.NAME} ASC,
                ${AnimalTable.NAME}.${AnimalTable.Columns.ID} ASC,
                ${IdTypeTable.NAME}.${IdTypeTable.Columns.NAME} ASC"""

        private const val QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ID_TYPE =
            """AND ${AnimalTable.NAME}.${AnimalTable.Columns.ID} IN (
                    SELECT ${AnimalIdInfoTable.Columns.ANIMAL_ID}
                    FROM ${AnimalIdInfoTable.NAME}
                    WHERE ${AnimalIdInfoTable.Columns.ID_TYPE_ID} = ?2
                    AND ${AnimalIdInfoTable.Columns.NUMBER}
                        LIKE '%' || ?3 || '%' ${Sql.ESCAPE_CLAUSE}
                )"""

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_ID_TYPE =
            """$SQL_QUERY_ANIMAL_BASIC_INFO
                $QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ID_TYPE
                $ORDER_BY_FOR_ANIMAL_BASIC_INFO
                """

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_ID_TYPE_AND_SEX_STANDARD =
            """$SQL_QUERY_ANIMAL_BASIC_INFO
                $QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ID_TYPE
                AND ${SexTable.Columns.STANDARD_ABBREVIATION} = ?4
                $ORDER_BY_FOR_ANIMAL_BASIC_INFO"""

        private const val QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_NAME =
            """AND ${AnimalTable.Columns.NAME}
                LIKE '%' || ?2 || '%' ${Sql.ESCAPE_CLAUSE}"""

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_NAME =
            """$SQL_QUERY_ANIMAL_BASIC_INFO 
                $QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_NAME
                $ORDER_BY_FOR_ANIMAL_BASIC_INFO"""

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_NAME_AND_SEX_STANDARD =
            """$SQL_QUERY_ANIMAL_BASIC_INFO
                $QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_NAME
                AND ${SexTable.Columns.STANDARD_ABBREVIATION} = ?3
                $ORDER_BY_FOR_ANIMAL_BASIC_INFO"""

        private fun animalBasicInfoFrom(cursor: Cursor): AnimalBasicInfo {
            val animalBasicInfo = AnimalBasicInfo(
                id = cursor.getInt(AnimalTable.Columns.ID),
                name = cursor.getString(AnimalTable.Columns.NAME),
                flockPrefix = cursor.getOptString(FlockPrefixTable.Columns.PREFIX),
                ownerName = when {
                    !cursor.isNull(CompanyTable.Columns.NAME) -> {
                        cursor.getString(CompanyTable.Columns.NAME)
                    }
                    !cursor.isNull(ContactTable.Columns.FULL_NAME_ALIAS) -> {
                        cursor.getString(ContactTable.Columns.FULL_NAME_ALIAS)
                    }
                    else -> null
                }
            )
            val ids = mutableListOf<IdBasicInfo>().also {
                if (hasIdBasicInfoIn(cursor)) {
                    it.add(cursor.readItem(::idBasicInfoFrom))
                }
                while (cursor.moveToNext()) {
                    val animalId = cursor.getInt(
                        AnimalTable.Columns.ID
                    )
                    if (animalBasicInfo.id == animalId) {
                        if (hasIdBasicInfoIn(cursor)) {
                            it.add(cursor.readItem(::idBasicInfoFrom))
                        }
                    } else {
                        cursor.moveToPrevious()
                        break;
                    }
                }
            }
            return animalBasicInfo.copy(ids = ids)
        }

        private fun hasIdBasicInfoIn(cursor: Cursor): Boolean {
            return !cursor.isNull(AnimalIdInfoTable.Columns.ID) &&
                !cursor.isNull(AnimalIdInfoTable.Columns.NUMBER) &&
                !cursor.isNull(IdTypeTable.Columns.NAME) &&
                !cursor.isNull(IdColorTable.Columns.ABBREVIATION) &&
                !cursor.isNull(IdLocationTable.Columns.ABBREVIATION)
        }

        private fun idBasicInfoFrom(cursor: Cursor): IdBasicInfo {
            return IdBasicInfo(
                id = cursor.getInt(AnimalIdInfoTable.Columns.ID),
                number = cursor.getString(AnimalIdInfoTable.Columns.NUMBER),
                typeName = cursor.getString(IdTypeTable.Columns.NAME),
                colorAbbreviation = cursor.getString(IdColorTable.Columns.ABBREVIATION),
                locationAbbreviation = cursor.getString(IdLocationTable.Columns.ABBREVIATION)
            )
        }
    }
}
