package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.CustomEvalTraitsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.EvalTraitTable
import com.weyr_associates.animaltrakkerfarmmobile.database.SavedEvaluationTable
import com.weyr_associates.animaltrakkerfarmmobile.database.UnitsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.UnitsTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.getBoolean
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.isNull
import com.weyr_associates.animaltrakkerfarmmobile.model.BasicEvalTrait
import com.weyr_associates.animaltrakkerfarmmobile.model.CustomEvalTrait
import com.weyr_associates.animaltrakkerfarmmobile.model.EvalTraitOption
import com.weyr_associates.animaltrakkerfarmmobile.model.SavedEvaluation
import com.weyr_associates.animaltrakkerfarmmobile.model.UnitOfMeasure
import com.weyr_associates.animaltrakkerfarmmobile.model.UnitsEvalTrait
import com.weyr_associates.animaltrakkerfarmmobile.model.UserType
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.EvaluationRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext

class EvaluationRepositoryImpl(private val databaseHandler: DatabaseHandler) :
    com.weyr_associates.animaltrakkerfarmmobile.app.repository.EvaluationRepository {
    override suspend fun querySavedEvaluationById(id: Int): SavedEvaluation? {
        return withContext(Dispatchers.IO) {

            val scoredTraitCursorDeferred = async {
                val scoredTraitsQuery = createQueryForSavedEvaluationScoredTraitsById()
                return@async databaseHandler.readableDatabase.rawQuery(
                    scoredTraitsQuery,
                    arrayOf(id.toString())
                )
            }

            val unitsTraitCursorDeferred = async {
                val unitsTraitsQuery = createQueryForSavedEvaluationUnitsTraitsById()
                return@async databaseHandler.readableDatabase.rawQuery(
                    unitsTraitsQuery,
                    arrayOf(id.toString())
                )
            }

            val customTraitCursorDeferred = async {
                val customTraitsQuery = createQueryForSavedEvaluationCustomTraitsById()
                return@async databaseHandler.readableDatabase.rawQuery(
                    customTraitsQuery,
                    arrayOf(id.toString())
                )
            }

            awaitAll(scoredTraitCursorDeferred, unitsTraitCursorDeferred)

            val scoredTraitCursor = scoredTraitCursorDeferred.await()
            val unitsTraitCursor = unitsTraitCursorDeferred.await()
            val customTraitCursor = customTraitCursorDeferred.await()

            scoredTraitCursor.use {
                unitsTraitCursor.use {
                    customTraitCursor.use {
                        savedEvaluationFromCursors(
                            scoredTraitCursor,
                            unitsTraitCursor,
                            customTraitCursor
                        )
                    }
                }
            }
        }
    }

    companion object {

        private const val TRAIT_ID_SCORED_TRAITS_FIRST = 1
        private const val TRAIT_ID_SCORED_TRAITS_LAST = 10

        private const val TRAIT_ID_UNITS_TRAITS_FIRST = 11
        private const val TRAIT_ID_UNITS_TRAITS_LAST = 15

        private const val TRAIT_ID_CUSTOM_TRAITS_FIRST = 16
        private const val TRAIT_ID_CUSTOM_TRAITS_LAST = 20

        private const val TRAIT_ID_FMT_SPECIFIER = "%02d"

        // Table Aliases
        private const val FMT_TABLE_TRAIT_XX = "table_trait_${TRAIT_ID_FMT_SPECIFIER}"
        private const val FMT_TABLE_TRAIT_UNITS_XX = "table_trait_units_${TRAIT_ID_FMT_SPECIFIER}"
        private const val FMT_TABLE_TRAIT_UNIT_TYPE_XX = "table_trait_unit_type_${TRAIT_ID_FMT_SPECIFIER}"
        private const val FMT_TABLE_TRAIT_OPTIONS_XX = "table_trait_options_${TRAIT_ID_FMT_SPECIFIER}"

        // Original column names
        private const val FMT_TRAIT_NAME_XX = "trait_name${TRAIT_ID_FMT_SPECIFIER}"
        private const val FMT_TRAIT_UNITS_XX = "trait_units${TRAIT_ID_FMT_SPECIFIER}"
        private const val FMT_TRAIT_NAME_XX_OPTIONAL = "trait_name${TRAIT_ID_FMT_SPECIFIER}_optional"
        private const val FMT_TRAIT_NAME_XX_DEFERRED = "trait_name${TRAIT_ID_FMT_SPECIFIER}_deferred"

        // Column aliases for dynamic query creation
        private const val FMT_TRAIT_XX_ID = "trait_${TRAIT_ID_FMT_SPECIFIER}_id"
        private const val FMT_TRAIT_XX_NAME = "trait_${TRAIT_ID_FMT_SPECIFIER}_name"
        private const val FMT_TRAIT_XX_TYPE_ID = "trait_${TRAIT_ID_FMT_SPECIFIER}_type_id"
        private const val FMT_TRAIT_XX_UNITS_ID = "trait_${TRAIT_ID_FMT_SPECIFIER}_units_id"
        private const val FMT_TRAIT_XX_UNITS_NAME = "trait_${TRAIT_ID_FMT_SPECIFIER}_units_name"
        private const val FMT_TRAIT_XX_UNITS_ABBR = "trait_${TRAIT_ID_FMT_SPECIFIER}_units_abbr"
        private const val FMT_TRAIT_XX_UNITS_TYPE_ID = "trait_${TRAIT_ID_FMT_SPECIFIER}_units_type_id"
        private const val FMT_TRAIT_XX_UNIT_TYPE_ID = "trait_${TRAIT_ID_FMT_SPECIFIER}_unit_type_id"
        private const val FMT_TRAIT_XX_UNIT_TYPE_NAME = "trait_${TRAIT_ID_FMT_SPECIFIER}_unit_type_name"
        private const val FMT_TRAIT_XX_OPTIONAL = "trait_${TRAIT_ID_FMT_SPECIFIER}_optional"
        private const val FMT_TRAIT_XX_DEFERRED = "trait_${TRAIT_ID_FMT_SPECIFIER}_deferred"
        private const val FMT_TRAIT_XX_OPTION_ID = "trait_${TRAIT_ID_FMT_SPECIFIER}_option_id"
        private const val FMT_TRAIT_XX_OPTION_NAME = "trait_${TRAIT_ID_FMT_SPECIFIER}_option_name"
        private const val FMT_TRAIT_XX_OPTION_ORDER = "trait_${TRAIT_ID_FMT_SPECIFIER}_option_order"

        //region SCORED TRAITS QUERY BUILDERS

        private fun createQueryForSavedEvaluationScoredTraitsById() = buildString {
            appendLine("SELECT")
            append(projectionForScoreTraitDataForEvaluationMainQuery())
            appendLine("FROM (")
            append(subQueryForEvaluationScoredTraitsById())
            appendLine(") AS ${SavedEvaluationTable.NAME}")
            append(savedEvaluationJoinsForScoredTraits())
        }

        private fun projectionForScoreTraitDataForEvaluationMainQuery() = buildString {
            appendLine("${SavedEvaluationTable.Columns.ID},")
            appendLine("${SavedEvaluationTable.Columns.NAME},")
            appendLine("${SavedEvaluationTable.Columns.CONTACT_ID},")
            appendLine("${SavedEvaluationTable.Columns.COMPANY_ID},")
            for (traitId: Int in TRAIT_ID_SCORED_TRAITS_FIRST .. TRAIT_ID_SCORED_TRAITS_LAST) {
                append(projectionForScoreTraitDataForEvaluationMainQuery(traitId))
                if (traitId != TRAIT_ID_SCORED_TRAITS_LAST) {
                    append(",")
                }
                appendLine()
            }
        }

        private fun projectionForScoreTraitDataForEvaluationMainQuery(traitId: Int) = buildString {
            appendLine("${FMT_TABLE_TRAIT_XX.format(traitId)}.${FMT_TRAIT_XX_ID.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_NAME.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_TYPE_ID.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_OPTIONAL.format(traitId)},")
            append(FMT_TRAIT_XX_DEFERRED.format(traitId))
        }

        private fun subQueryForEvaluationScoredTraitsById(): String {
            return subQueryForEvaluationTraitsByIdRange(
                TRAIT_ID_SCORED_TRAITS_FIRST,
                TRAIT_ID_SCORED_TRAITS_LAST
            )
        }

        private fun savedEvaluationJoinsForScoredTraits() = buildString {
            for(traitId: Int in TRAIT_ID_SCORED_TRAITS_FIRST .. TRAIT_ID_SCORED_TRAITS_LAST) {
                append(joinForScoredTrait(traitId))
            }
        }

        private fun joinForScoredTrait(traitId: Int) = buildString {
            appendLine("LEFT OUTER JOIN (")
            appendLine("SELECT")
            appendLine("${EvalTraitTable.Columns.ID} AS ${FMT_TRAIT_XX_ID.format(traitId)},")
            appendLine("${EvalTraitTable.Columns.NAME} AS ${FMT_TRAIT_XX_NAME.format(traitId)},")
            appendLine("${EvalTraitTable.Columns.TYPE_ID} AS ${FMT_TRAIT_XX_TYPE_ID.format(traitId)}")
            appendLine("FROM ${EvalTraitTable.NAME}")
            appendLine(") AS ${FMT_TABLE_TRAIT_XX.format(traitId)}")
            appendLine("ON ${SavedEvaluationTable.NAME}.${FMT_TRAIT_XX_ID.format(traitId)} =")
            appendLine("${FMT_TABLE_TRAIT_XX.format(traitId)}.${FMT_TRAIT_XX_ID.format(traitId)}")
        }

        //endregion

        //region UNITS TRAITS QUERY BUILDERS

        private fun createQueryForSavedEvaluationUnitsTraitsById() = buildString {
            appendLine("SELECT")
            append(projectionForUnitsTraitDataForEvaluationMainQuery())
            appendLine("FROM (")
            append(subQueryForEvaluationUnitsTraitsById())
            appendLine(") AS ${SavedEvaluationTable.NAME}")
            append(savedEvaluationJoinsForUnitsTraits())
        }

        private fun projectionForUnitsTraitDataForEvaluationMainQuery() = buildString {
            appendLine("${SavedEvaluationTable.Columns.ID},")
            appendLine("${SavedEvaluationTable.Columns.NAME},")
            appendLine("${SavedEvaluationTable.Columns.CONTACT_ID},")
            appendLine("${SavedEvaluationTable.Columns.COMPANY_ID},")
            for (traitId: Int in TRAIT_ID_UNITS_TRAITS_FIRST .. TRAIT_ID_UNITS_TRAITS_LAST) {
                append(projectionForUnitsTraitDataForEvaluationMainQuery(traitId))
                if (traitId != TRAIT_ID_UNITS_TRAITS_LAST) {
                    append(",")
                }
                appendLine()
            }
        }

        private fun projectionForUnitsTraitDataForEvaluationMainQuery(traitId: Int) = buildString {
            appendLine("${FMT_TABLE_TRAIT_XX.format(traitId)}.${FMT_TRAIT_XX_ID.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_NAME.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_TYPE_ID.format(traitId)},")
            appendLine("${FMT_TABLE_TRAIT_UNITS_XX.format(traitId)}.${FMT_TRAIT_XX_UNITS_ID.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_UNITS_NAME.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_UNITS_ABBR.format(traitId)},")
            appendLine("${FMT_TABLE_TRAIT_UNIT_TYPE_XX.format(traitId)}.${FMT_TRAIT_XX_UNIT_TYPE_ID.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_UNIT_TYPE_NAME.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_OPTIONAL.format(traitId)},")
            append(FMT_TRAIT_XX_DEFERRED.format(traitId))
        }

        private fun subQueryForEvaluationUnitsTraitsById(): String {
            return subQueryForEvaluationTraitsByIdRange(
                TRAIT_ID_UNITS_TRAITS_FIRST,
                TRAIT_ID_UNITS_TRAITS_LAST
            )
        }

        private fun savedEvaluationJoinsForUnitsTraits() = buildString {
            for(traitId: Int in TRAIT_ID_UNITS_TRAITS_FIRST .. TRAIT_ID_UNITS_TRAITS_LAST) {
                append(joinForUnitsTrait(traitId))
            }
        }

        private fun joinForUnitsTrait(traitId: Int) = buildString {
            appendLine("LEFT OUTER JOIN (")
            appendLine("SELECT")
            appendLine("${EvalTraitTable.Columns.ID} AS ${FMT_TRAIT_XX_ID.format(traitId)},")
            appendLine("${EvalTraitTable.Columns.NAME} AS ${FMT_TRAIT_XX_NAME.format(traitId)},")
            appendLine("${EvalTraitTable.Columns.TYPE_ID} AS ${FMT_TRAIT_XX_TYPE_ID.format(traitId)}")
            appendLine("FROM ${EvalTraitTable.NAME}")
            appendLine(") AS ${FMT_TABLE_TRAIT_XX.format(traitId)}")
            appendLine("ON ${SavedEvaluationTable.NAME}.${FMT_TRAIT_XX_ID.format(traitId)} =")
            appendLine("${FMT_TABLE_TRAIT_XX.format(traitId)}.${FMT_TRAIT_XX_ID.format(traitId)}")
            appendLine("LEFT OUTER JOIN (")
            appendLine("SELECT")
            appendLine("${UnitsTable.Columns.ID} AS ${FMT_TRAIT_XX_UNITS_ID.format(traitId)},")
            appendLine("${UnitsTable.Columns.NAME} AS ${FMT_TRAIT_XX_UNITS_NAME.format(traitId)},")
            appendLine("${UnitsTable.Columns.ABBREVIATION} AS ${FMT_TRAIT_XX_UNITS_ABBR.format(traitId)},")
            appendLine("${UnitsTable.Columns.TYPE_ID} AS ${FMT_TRAIT_XX_UNITS_TYPE_ID.format(traitId)}")
            appendLine("FROM ${UnitsTable.NAME}")
            appendLine(") AS ${FMT_TABLE_TRAIT_UNITS_XX.format(traitId)}")
            appendLine("ON ${SavedEvaluationTable.NAME}.${FMT_TRAIT_XX_UNITS_ID.format(traitId)} =")
            appendLine("${FMT_TABLE_TRAIT_UNITS_XX.format(traitId)}.${FMT_TRAIT_XX_UNITS_ID.format(traitId)}")
            appendLine("LEFT OUTER JOIN (")
            appendLine("SELECT")
            appendLine("${UnitsTypeTable.Columns.ID} AS ${FMT_TRAIT_XX_UNIT_TYPE_ID.format(traitId)},")
            appendLine("${UnitsTypeTable.Columns.NAME} AS ${FMT_TRAIT_XX_UNIT_TYPE_NAME.format(traitId)}")
            appendLine("FROM ${UnitsTypeTable.NAME}")
            appendLine(") AS ${FMT_TABLE_TRAIT_UNIT_TYPE_XX.format(traitId)}")
            appendLine("ON ${FMT_TABLE_TRAIT_UNITS_XX.format(traitId)}.${FMT_TRAIT_XX_UNITS_TYPE_ID.format(traitId)} =")
            appendLine("${FMT_TABLE_TRAIT_UNIT_TYPE_XX.format(traitId)}.${FMT_TRAIT_XX_UNIT_TYPE_ID.format(traitId)}")
        }

        //endregion

        //region CUSTOM TRAITS QUERY BUILDERS

        private fun createQueryForSavedEvaluationCustomTraitsById() = buildString {
            appendLine("SELECT")
            append(projectionForCustomTraitDataForEvaluationMainQuery())
            appendLine("FROM (")
            append(subQueryForEvaluationCustomTraitsById())
            appendLine(") AS ${SavedEvaluationTable.NAME}")
            append(savedEvaluationJoinsForCustomTraits())
        }

        private fun projectionForCustomTraitDataForEvaluationMainQuery() = buildString {
            appendLine("${SavedEvaluationTable.Columns.ID},")
            appendLine("${SavedEvaluationTable.Columns.NAME},")
            appendLine("${SavedEvaluationTable.Columns.CONTACT_ID},")
            appendLine("${SavedEvaluationTable.Columns.COMPANY_ID},")
            for (traitId: Int in TRAIT_ID_CUSTOM_TRAITS_FIRST .. TRAIT_ID_CUSTOM_TRAITS_LAST) {
                append(projectionForCustomTraitDataForEvaluationMainQuery(traitId))
                if (traitId != TRAIT_ID_CUSTOM_TRAITS_LAST) {
                    append(",")
                }
                appendLine()
            }

        }

        private fun projectionForCustomTraitDataForEvaluationMainQuery(traitId: Int) = buildString {
            appendLine("${FMT_TABLE_TRAIT_XX.format(traitId)}.${FMT_TRAIT_XX_ID.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_NAME.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_TYPE_ID.format(traitId)},")
            appendLine("${FMT_TABLE_TRAIT_OPTIONS_XX.format(traitId)}.${FMT_TRAIT_XX_OPTION_ID.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_OPTION_NAME.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_OPTION_ORDER.format(traitId)},")
            appendLine("${FMT_TRAIT_XX_OPTIONAL.format(traitId)},")
            append(FMT_TRAIT_XX_DEFERRED.format(traitId))
        }

        private fun subQueryForEvaluationCustomTraitsById(): String {
            return subQueryForEvaluationTraitsByIdRange(
                TRAIT_ID_CUSTOM_TRAITS_FIRST,
                TRAIT_ID_CUSTOM_TRAITS_LAST
            )
        }

        private fun savedEvaluationJoinsForCustomTraits() = buildString {
            for(traitId: Int in TRAIT_ID_CUSTOM_TRAITS_FIRST .. TRAIT_ID_CUSTOM_TRAITS_LAST) {
                append(joinForCustomTrait(traitId))
            }
        }

        private fun joinForCustomTrait(traitId: Int) = buildString {
            appendLine("LEFT OUTER JOIN (")
            appendLine("SELECT")
            appendLine("${EvalTraitTable.Columns.ID} AS ${FMT_TRAIT_XX_ID.format(traitId)},")
            appendLine("${EvalTraitTable.Columns.NAME} AS ${FMT_TRAIT_XX_NAME.format(traitId)},")
            appendLine("${EvalTraitTable.Columns.TYPE_ID} AS ${FMT_TRAIT_XX_TYPE_ID.format(traitId)}")
            appendLine("FROM ${EvalTraitTable.NAME}")
            appendLine(") AS ${FMT_TABLE_TRAIT_XX.format(traitId)}")
            appendLine("ON ${SavedEvaluationTable.NAME}.${FMT_TRAIT_XX_ID.format(traitId)} =")
            appendLine("${FMT_TABLE_TRAIT_XX.format(traitId)}.${FMT_TRAIT_XX_ID.format(traitId)}")
            appendLine("LEFT OUTER JOIN (")
            appendLine("SELECT")
            appendLine("${CustomEvalTraitsTable.Columns.ID} AS ${FMT_TRAIT_XX_OPTION_ID.format(traitId)},")
            appendLine("${CustomEvalTraitsTable.Columns.ITEM} AS ${FMT_TRAIT_XX_OPTION_NAME.format(traitId)},")
            appendLine("${CustomEvalTraitsTable.Columns.TRAIT_ID} AS ${FMT_TRAIT_XX_ID.format(traitId)},")
            appendLine("${CustomEvalTraitsTable.Columns.ORDER} AS ${FMT_TRAIT_XX_OPTION_ORDER.format(traitId)}")
            appendLine("FROM ${CustomEvalTraitsTable.NAME}")
            appendLine(") AS ${FMT_TABLE_TRAIT_OPTIONS_XX.format(traitId)}")
            appendLine("ON ${SavedEvaluationTable.NAME}.${FMT_TRAIT_XX_ID.format(traitId)} =")
            appendLine("${FMT_TABLE_TRAIT_OPTIONS_XX.format(traitId)}.${FMT_TRAIT_XX_ID.format(traitId)}")
        }

        //endregion

        //region QUERY BUILDER HELPERS

        private fun subQueryForEvaluationTraitsByIdRange(traitIdRangeStart: Int, traitIdRangeEnd: Int) = buildString {
            require(traitIdRangeStart in 1..traitIdRangeEnd)
            appendLine("SELECT")
            appendLine("${SavedEvaluationTable.Columns.ID},")
            appendLine("${SavedEvaluationTable.Columns.NAME},")
            appendLine("${SavedEvaluationTable.Columns.CONTACT_ID},")
            appendLine("${SavedEvaluationTable.Columns.COMPANY_ID},")
            for(traitId: Int in traitIdRangeStart .. traitIdRangeEnd) {
                append(projectionForTraitDataForEvaluationSubQuery(traitId))
                if (traitId != traitIdRangeEnd) {
                    append(",")
                }
                appendLine()
            }
            appendLine("FROM ${SavedEvaluationTable.NAME}")
            appendLine("WHERE ${SavedEvaluationTable.Columns.ID} = ?")
        }

        private fun projectionForTraitDataForEvaluationSubQuery(traitId: Int) = buildString {
            appendLine("${FMT_TRAIT_NAME_XX.format(traitId)} AS ${FMT_TRAIT_XX_ID.format(traitId)},")
            // Because there is not a units columns for each trait ID, so we gate those IDs known to have them here.
            if (traitId in TRAIT_ID_UNITS_TRAITS_FIRST .. TRAIT_ID_UNITS_TRAITS_LAST) {
                appendLine("${FMT_TRAIT_UNITS_XX.format(traitId)} AS ${FMT_TRAIT_XX_UNITS_ID.format(traitId)},")
            }
            appendLine("${FMT_TRAIT_NAME_XX_OPTIONAL.format(traitId)} AS ${FMT_TRAIT_XX_OPTIONAL.format(traitId)},")
            append("${FMT_TRAIT_NAME_XX_DEFERRED.format(traitId)} AS ${FMT_TRAIT_XX_DEFERRED.format(traitId)}")
        }

        //endregion

        //region SAVED EVALUATION AND TRAIT READERS

        private fun savedEvaluationFromCursors(
            scoredTraitCursor: Cursor,
            unitsTraitCursor: Cursor,
            customTraitCursor: Cursor
        ): SavedEvaluation? {
            scoredTraitCursor.moveToFirst()
            unitsTraitCursor.moveToFirst()
            customTraitCursor.moveToFirst()
            return if(scoredTraitCursor.isFirst) {
                val contactId = scoredTraitCursor.getInt(SavedEvaluationTable.Columns.CONTACT_ID)
                val companyId = scoredTraitCursor.getInt(SavedEvaluationTable.Columns.COMPANY_ID)
                SavedEvaluation(
                    id = scoredTraitCursor.getInt(SavedEvaluationTable.Columns.ID),
                    name = scoredTraitCursor.getString(SavedEvaluationTable.Columns.NAME),
                    userId = when {
                        contactId != 0 -> contactId
                        companyId != 0 -> companyId
                        else -> throw IllegalStateException("Unable to determine user id. Contact and company are both 0.")
                    },
                    userType = when {
                        contactId != 0 -> UserType.CONTACT
                        companyId != 0 -> UserType.COMPANY
                        else -> throw IllegalStateException("Unable to determine user type. Contact and company are both 0.")
                    },
                    trait01 = scoredTraitCursor.scoredTraitFromCursor(1),
                    trait02 = scoredTraitCursor.scoredTraitFromCursor(2),
                    trait03 = scoredTraitCursor.scoredTraitFromCursor(3),
                    trait04 = scoredTraitCursor.scoredTraitFromCursor(4),
                    trait05 = scoredTraitCursor.scoredTraitFromCursor(5),
                    trait06 = scoredTraitCursor.scoredTraitFromCursor(6),
                    trait07 = scoredTraitCursor.scoredTraitFromCursor(7),
                    trait08 = scoredTraitCursor.scoredTraitFromCursor(8),
                    trait09 = scoredTraitCursor.scoredTraitFromCursor(9),
                    trait10 = scoredTraitCursor.scoredTraitFromCursor(10),
                    trait11 = unitsTraitCursor.unitsTraitFromCursor(11),
                    trait12 = unitsTraitCursor.unitsTraitFromCursor(12),
                    trait13 = unitsTraitCursor.unitsTraitFromCursor(13),
                    trait14 = unitsTraitCursor.unitsTraitFromCursor(14),
                    trait15 = unitsTraitCursor.unitsTraitFromCursor(15),
                    trait16 = customTraitCursor.customTraitFromCursor(16),
                    trait17 = customTraitCursor.customTraitFromCursor(17),
                    trait18 = customTraitCursor.customTraitFromCursor(18),
                    trait19 = customTraitCursor.customTraitFromCursor(19),
                    trait20 = customTraitCursor.customTraitFromCursor(20),
                )
            } else { null }
        }

        private fun Cursor.scoredTraitFromCursor(traitId: Int): BasicEvalTrait {
            if (!isFirst) {
                return BasicEvalTrait.EMPTY
            }
            val idColumnName = FMT_TRAIT_XX_ID.format(traitId)
            if (isNull(idColumnName)) {
                return BasicEvalTrait.EMPTY
            }
            return BasicEvalTrait(
                id = getInt(idColumnName),
                name = getString(FMT_TRAIT_XX_NAME.format(traitId)),
                typeId = getInt(FMT_TRAIT_XX_TYPE_ID.format(traitId)),
                isOptional = getBoolean(FMT_TRAIT_XX_OPTIONAL.format(traitId)),
                isDeferred = getBoolean(FMT_TRAIT_XX_DEFERRED.format(traitId))
            )
        }

        private fun Cursor.unitsTraitFromCursor(traitId: Int): UnitsEvalTrait {
            if (isBeforeFirst || isAfterLast) {
                return UnitsEvalTrait.EMPTY
            }
            val idColumnName = FMT_TRAIT_XX_ID.format(traitId)
            val unitsIdColumnName = FMT_TRAIT_XX_UNITS_ID.format(traitId)
            val unitsTypeIdColumnName = FMT_TRAIT_XX_UNIT_TYPE_ID.format(traitId)
            if (isNull(idColumnName) || isNull(unitsIdColumnName) || isNull(unitsTypeIdColumnName)) {
                return UnitsEvalTrait.EMPTY
            }
            return UnitsEvalTrait(
                id = getInt(idColumnName),
                name = getString(FMT_TRAIT_XX_NAME.format(traitId)),
                typeId = getInt(FMT_TRAIT_XX_TYPE_ID.format(traitId)),
                units = unitOfMeasureFromCursor(traitId),
                isOptional = getBoolean(FMT_TRAIT_XX_OPTIONAL.format(traitId)),
                isDeferred = getBoolean(FMT_TRAIT_XX_DEFERRED.format(traitId))
            )
        }

        private fun Cursor.unitOfMeasureFromCursor(traitId: Int): UnitOfMeasure {
            return UnitOfMeasure(
                id = getInt(FMT_TRAIT_XX_UNITS_ID.format(traitId)),
                name = getString(FMT_TRAIT_XX_UNITS_NAME.format(traitId)),
                abbreviation = getString(FMT_TRAIT_XX_UNITS_ABBR.format(traitId)),
                type = UnitOfMeasure.Type(
                    id = getInt(FMT_TRAIT_XX_UNIT_TYPE_ID.format(traitId)),
                    name = getString(FMT_TRAIT_XX_UNIT_TYPE_NAME.format(traitId))
                )
            )
        }

        private fun Cursor.customTraitFromCursor(traitId: Int): CustomEvalTrait {
            if (isBeforeFirst || isAfterLast) {
                return CustomEvalTrait.EMPTY
            }
            val idColumnName = FMT_TRAIT_XX_ID.format(traitId)
            if (isNull(idColumnName)) {
                return CustomEvalTrait.EMPTY
            }
            val currentEvaluationId = getInt(SavedEvaluationTable.Columns.ID)
            val customEvalTrait = CustomEvalTrait(
                id = getInt(idColumnName),
                name = getString(FMT_TRAIT_XX_NAME.format(traitId)),
                typeId = getInt(FMT_TRAIT_XX_TYPE_ID.format(traitId)),
                isOptional = getBoolean(FMT_TRAIT_XX_OPTIONAL.format(traitId)),
                isDeferred = getBoolean(FMT_TRAIT_XX_DEFERRED.format(traitId)),
                options = emptyList()
            )

            val originalPosition = this.position
            val collectedOptions = mutableListOf<EvalTraitOption>()

            do {
                val optionIdColumnName = FMT_TRAIT_XX_OPTION_ID.format(traitId)
                if (!isNull(optionIdColumnName)) {
                    collectedOptions.add(
                        EvalTraitOption(
                            id = getInt(optionIdColumnName),
                            traitId = getInt(FMT_TRAIT_XX_ID.format(traitId)),
                            name = getString(FMT_TRAIT_XX_OPTION_NAME.format(traitId)),
                            order = getInt(FMT_TRAIT_XX_OPTION_ORDER.format(traitId))
                        )
                    )
                }
            } while (moveToNext() && currentEvaluationId == getInt(SavedEvaluationTable.Columns.ID))

            moveToPosition(originalPosition)

            return customEvalTrait.copy(
                options = collectedOptions.sortedBy { it.order }.toList()
            )
        }

        //endregion
    }
}
