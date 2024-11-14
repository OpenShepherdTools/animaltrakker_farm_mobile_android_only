package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import android.content.ContentValues
import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.ActionSet
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.coroutines.awaitAll
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.AnimalRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalAlertTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalBreedTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalDrugTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalEvaluationTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalFemaleBreedingTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalFlockPrefixTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalGeneticCharacteristicTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalIdInfoTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalLastEvaluationOfTrait
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalLocationHistoryTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalNoteTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalOwnershipHistoryTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalRegistrationTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalTissueSampleTakenTable
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalTissueTestRequestTable
import com.weyr_associates.animaltrakkerfarmmobile.database.BirthTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.BreedTable
import com.weyr_associates.animaltrakkerfarmmobile.database.CompanyLaboratoryTable
import com.weyr_associates.animaltrakkerfarmmobile.database.CompanyTable
import com.weyr_associates.animaltrakkerfarmmobile.database.ContactTable
import com.weyr_associates.animaltrakkerfarmmobile.database.CustomEvalTraitsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DeathReasonTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DrugTable
import com.weyr_associates.animaltrakkerfarmmobile.database.EvalTraitTable
import com.weyr_associates.animaltrakkerfarmmobile.database.FlockPrefixTable
import com.weyr_associates.animaltrakkerfarmmobile.database.GeneticCharacteristicCalculationMethodTable
import com.weyr_associates.animaltrakkerfarmmobile.database.GeneticCharacteristicTable
import com.weyr_associates.animaltrakkerfarmmobile.database.GeneticCoatColorTable
import com.weyr_associates.animaltrakkerfarmmobile.database.GeneticCodonTable
import com.weyr_associates.animaltrakkerfarmmobile.database.GeneticHornTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.IdColorTable
import com.weyr_associates.animaltrakkerfarmmobile.database.IdLocationTable
import com.weyr_associates.animaltrakkerfarmmobile.database.IdTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.OwnerUnion
import com.weyr_associates.animaltrakkerfarmmobile.database.PredefinedNoteTable
import com.weyr_associates.animaltrakkerfarmmobile.database.SexTable
import com.weyr_associates.animaltrakkerfarmmobile.database.SpeciesTable
import com.weyr_associates.animaltrakkerfarmmobile.database.Sql
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueSampleTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.TissueTestTable
import com.weyr_associates.animaltrakkerfarmmobile.database.UnitsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.getBoolean
import com.weyr_associates.animaltrakkerfarmmobile.database.getFloat
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getLocalDate
import com.weyr_associates.animaltrakkerfarmmobile.database.getLocalTime
import com.weyr_associates.animaltrakkerfarmmobile.database.getOptInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getOptLocalDate
import com.weyr_associates.animaltrakkerfarmmobile.database.getOptString
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.isNull
import com.weyr_associates.animaltrakkerfarmmobile.database.putOrNullish
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.database.readItem
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalAlert
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBreeders
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalDeath
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalDetails
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalDrugEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalEvaluation
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalGeneticCharacteristic
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalGeneticCharacteristics
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalLifetime
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalNote
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalParentage
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalRearing
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalWeight
import com.weyr_associates.animaltrakkerfarmmobile.model.BirthType
import com.weyr_associates.animaltrakkerfarmmobile.model.Breeder
import com.weyr_associates.animaltrakkerfarmmobile.model.CoatColorCharacteristic
import com.weyr_associates.animaltrakkerfarmmobile.model.Codon
import com.weyr_associates.animaltrakkerfarmmobile.model.CodonCharacteristic
import com.weyr_associates.animaltrakkerfarmmobile.model.DeathReason
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugWithdrawal
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugWithdrawalAlert
import com.weyr_associates.animaltrakkerfarmmobile.model.EvalTrait
import com.weyr_associates.animaltrakkerfarmmobile.model.EvaluationSummary
import com.weyr_associates.animaltrakkerfarmmobile.model.EvaluationSummaryAlert
import com.weyr_associates.animaltrakkerfarmmobile.model.GeneticCharacteristic
import com.weyr_associates.animaltrakkerfarmmobile.model.Hoof
import com.weyr_associates.animaltrakkerfarmmobile.model.Hooves
import com.weyr_associates.animaltrakkerfarmmobile.model.Horn
import com.weyr_associates.animaltrakkerfarmmobile.model.HornTypeCharacteristic
import com.weyr_associates.animaltrakkerfarmmobile.model.Horns
import com.weyr_associates.animaltrakkerfarmmobile.model.IdBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdRemoveReason
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.PredefinedNote
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import com.weyr_associates.animaltrakkerfarmmobile.model.Species
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTestEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.TransferReason
import com.weyr_associates.animaltrakkerfarmmobile.model.UnitOfMeasure
import com.weyr_associates.animaltrakkerfarmmobile.model.UserDefinedAlert
import com.weyr_associates.animaltrakkerfarmmobile.model.hasAll
import com.weyr_associates.animaltrakkerfarmmobile.model.hasNone
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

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

    override suspend fun queryEIDExistence(eidNumber: String): Boolean {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_EXISTENCE_OF_EID,
                arrayOf(eidNumber)
            )?.use { cursor ->
                cursor.moveToFirst() && cursor.getBoolean(COLUMN_NAME_EID_EXISTS)
            } ?: false
        }
    }

    override suspend fun queryEIDExistenceForUpdate(idToUpdate: Int, eidNumber: String): Boolean {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_EXISTENCE_OF_EID_EXCEPT_FOR_ID,
                arrayOf(eidNumber, idToUpdate.toString())
            )?.use { cursor ->
                cursor.moveToFirst() && cursor.getBoolean(COLUMN_NAME_EID_EXISTS)
            } ?: false
        }
    }

    override suspend fun queryAnimalCurrentPremise(animalId: Int): Int {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                AnimalLocationHistoryTable.Sql.QUERY_ANIMAL_CURRENT_LOCATION_PREMISE_ID,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.takeIf { it.moveToFirst() }?.getInt(
                    AnimalLocationHistoryTable.Columns.TO_PREMISE_ID
                ) ?: 0
            } ?: 0
        }
    }

    override suspend fun queryAnimalBasicInfoByAnimalId(animalId: Int): AnimalBasicInfo? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_BASIC_INFO_BY_ANIMAL_ID,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readFirstItem(::animalBasicInfoFrom)
            }
        }
    }

    override suspend fun queryAnimalBasicInfoByEID(eidNumber: String): AnimalBasicInfo? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_BASIC_INFO_BY_EID,
                arrayOf(eidNumber)
            )?.use { cursor ->
                cursor.readFirstItem(::animalBasicInfoFrom)
            }
        }
    }

    override suspend fun queryAnimalDetailsByAnimalId(animalId: Int): AnimalDetails? {
        return withContext(Dispatchers.IO) {
            val basicInfoDeferred = async { queryAnimalBasicInfoByAnimalId(animalId) }
            val lifetimeDeferred = async { queryAnimalLifetime(animalId) }
            val rearingDeferred = async { queryAnimalRearing(animalId) }
            val parentageDeferred = async { queryAnimalParentage(animalId) }
            val breedersDeferred = async { queryAnimalBreeders(animalId) }
            val weightDeferred = async { queryAnimalLastEvaluationWeight(animalId) }
            awaitAll(
                basicInfoDeferred,
                lifetimeDeferred,
                rearingDeferred,
                parentageDeferred,
                breedersDeferred,
                weightDeferred
            ) { basicInfo, lifetime, rearing, parentage, breeders, weight ->
                when {
                    basicInfo != null && lifetime != null && rearing != null && parentage != null && breeders != null -> {
                        AnimalDetails(basicInfo, lifetime, rearing, parentage, breeders, weight)
                    }
                    else -> null
                }
            }
        }
    }

    override suspend fun queryAnimalLifetime(animalId: Int): AnimalLifetime? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_LIFETIME,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readFirstItem(::animalLifetimeFromCursor)
            }
        }
    }

    override suspend fun queryAnimalRearing(animalId: Int): AnimalRearing? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_REARING,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readFirstItem(::animalRearingFromCursor)
            }
        }
    }

    override suspend fun queryAnimalParentage(animalId: Int): AnimalParentage? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_PARENTAGE,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readFirstItem(::animalParentageFromCursor)
            }
        }
    }

    override suspend fun queryAnimalBreeders(animalId: Int): AnimalBreeders? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_BREEDERS,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readFirstItem(::animalBreedersFromCursor)
            }
        }
    }

    override suspend fun queryAnimalLastEvaluationWeight(animalId: Int): AnimalWeight? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                AnimalLastEvaluationOfTrait.SQL_QUERY_ANIMAL_LAST_EVALUATION_OF_UNIT_TRAIT,
                arrayOf(animalId.toString(), EvalTrait.UNIT_TRAIT_ID_WEIGHT.toString())
            )?.use { cursor ->
                cursor.takeIf { it.moveToFirst() }?.readFirstItem(::animalWeightFromCursor)
            }
        }
    }

    override suspend fun queryAnimalNoteHistory(animalId: Int): List<AnimalNote> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_NOTE_HISTORY,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readAllItems(::animalNoteFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryAnimalDrugHistory(animalId: Int): List<AnimalDrugEvent> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_DRUG_HISTORY,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readAllItems(::animalDrugEventFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryAnimalTissueSampleHistory(animalId: Int): List<TissueSampleEvent> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_TISSUE_SAMPLE_HISTORY,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readAllItems(::tissueSampleEventFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryAnimalTissueTestHistory(animalId: Int): List<TissueTestEvent> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_TISSUE_TEST_HISTORY,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readAllItems(::tissueTestEventFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryAnimalEvaluationHistory(animalId: Int): List<AnimalEvaluation> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_EVALUATIONS,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readAllItems(::animalEvaluationFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryAnimalAlerts(animalId: Int): List<AnimalAlert> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_ANIMAL_ALERTS,
                arrayOf(animalId.toString())
            )?.use { cursor ->
                cursor.readAllItems(::animalAlertFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryGeneticCharacteristics(animalId: Int): AnimalGeneticCharacteristics {
        return withContext(Dispatchers.IO) {
            val geneticCharacteristics = databaseHandler.readableDatabase.rawQuery(
                SQL_QUERY_GENETIC_CHARACTERISTICS,
                arrayOf(animalId.toString())
            ).use { cursor ->
                cursor.readAllItems(::animalCharacteristicFromCursor)
            }.filterNotNull()
            AnimalGeneticCharacteristics(animalId, geneticCharacteristics)
        }
    }

    override suspend fun addAnimal(
        animalName: String,
        breedId: Int,
        sexId: Int,
        birthDate: LocalDate,
        birthTypeId: Int,
        rearTypeId: Int,
        ownerId: Int,
        ownerType: Owner.Type,
        ownerPremiseId: Int,
        breederId: Int,
        breederTypeId: Int,
        timeStampOn: LocalDateTime
    ): Long {
        return databaseHandler.writableDatabase.run {
            val createdAtDateTimeString = Sql.formatDateTime(timeStampOn)
            val birthDateString = Sql.formatDate(birthDate)
            beginTransaction()
            try {
                val animalId = insertOrThrow(
                    AnimalTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalTable.Columns.NAME, animalName)
                        put(AnimalTable.Columns.SEX_ID, sexId)
                        put(AnimalTable.Columns.BIRTH_DATE, birthDateString)
                        put(AnimalTable.Columns.BIRTH_TIME, "08:00:00")
                        put(AnimalTable.Columns.BIRTH_TYPE_ID, birthTypeId)
                        put(AnimalTable.Columns.BIRTH_WEIGHT, Sql.NULLISH)
                        put(AnimalTable.Columns.BIRTH_WEIGH_UNITS_ID, Sql.NULLISH)
                        put(AnimalTable.Columns.BIRTH_ORDER, 0)
                        put(AnimalTable.Columns.REAR_TYPE_ID, rearTypeId)
                        put(AnimalTable.Columns.WEANED_DATE, Sql.NULLISH)
                        put(AnimalTable.Columns.DEATH_DATE, Sql.NULLISH)
                        put(AnimalTable.Columns.DEATH_REASON_ID, 0)
                        put(
                            AnimalTable.Columns.SIRE_ID,
                            Species.unknownSireIdForSpecies(
                                Sex.speciesIdFromSexId(sexId)
                            )
                        )
                        put(
                            AnimalTable.Columns.DAM_ID,
                            Species.unknownDamIdForSpecies(
                                Sex.speciesIdFromSexId(sexId)
                            )
                        )
                        put(AnimalTable.Columns.FOSTER_DAM_ID, Sql.NULLISH)
                        put(AnimalTable.Columns.SURROGATE_DAM_ID, Sql.NULLISH)
                        put(AnimalTable.Columns.IS_HAND_REARED, Sql.NULLISH)
                        put(AnimalTable.Columns.MANAGEMENT_GROUP_ID, Sql.NULLISH)
                        put(AnimalTable.Columns.ALERT, Sql.NULLISH)
                        put(AnimalTable.Columns.CREATED, createdAtDateTimeString)
                        put(AnimalTable.Columns.MODIFIED, createdAtDateTimeString)
                    }
                )
                insertOrThrow(
                    AnimalOwnershipHistoryTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalOwnershipHistoryTable.Columns.ANIMAL_ID, animalId)
                        put(AnimalOwnershipHistoryTable.Columns.TRANSFER_DATE, birthDateString)
                        put(AnimalOwnershipHistoryTable.Columns.FROM_CONTACT_ID, Sql.NULLISH)
                        put(AnimalOwnershipHistoryTable.Columns.FROM_COMPANY_ID, Sql.NULLISH)
                        putOrNullish(
                            AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID,
                            ownerId,
                            shouldPutValue = ownerType.isContact
                        )
                        putOrNullish(
                            AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID,
                            ownerId,
                            shouldPutValue = ownerType.isCompany)
                        put(
                            AnimalOwnershipHistoryTable.Columns.TRANSFER_REASON_ID,
                            TransferReason.ID_NATURAL_ADDITION
                        )
                        put(AnimalOwnershipHistoryTable.Columns.SELL_PRICE, 0)
                        put(
                            AnimalOwnershipHistoryTable.Columns.SELL_PRICE_UNITS_ID,
                            UnitOfMeasure.SALE_PRICE_US_DOLLARS
                        )
                        put(
                            AnimalOwnershipHistoryTable.Columns.CREATED,
                            createdAtDateTimeString
                        )
                        put(
                            AnimalOwnershipHistoryTable.Columns.MODIFIED,
                            createdAtDateTimeString
                        )
                    }
                )
                insertOrThrow(
                    AnimalLocationHistoryTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalLocationHistoryTable.Columns.ANIMAL_ID, animalId)
                        put(AnimalLocationHistoryTable.Columns.FROM_PREMISE_ID, Sql.NULLISH)
                        put(AnimalLocationHistoryTable.Columns.TO_PREMISE_ID, ownerPremiseId)
                        put(AnimalLocationHistoryTable.Columns.MOVEMENT_DATE, birthDateString)
                        put(AnimalLocationHistoryTable.Columns.CREATED, createdAtDateTimeString)
                        put(AnimalLocationHistoryTable.Columns.MODIFIED, createdAtDateTimeString)
                    }
                )
                insertOrThrow(
                    AnimalBreedTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalBreedTable.Columns.ANIMAL_ID, animalId)
                        put(AnimalBreedTable.Columns.BREED_ID, breedId)
                        //TODO (Post-Wool-Growers) this is currently a single breed. Structure in database in place to handle breed percentages but not implemented yet
                        put(AnimalBreedTable.Columns.BREED_PERCENTAGE, 100)
                        put(AnimalBreedTable.Columns.CREATED, createdAtDateTimeString)
                        put(AnimalBreedTable.Columns.MODIFIED, createdAtDateTimeString)
                    }
                )
                insertOrThrow(
                    AnimalRegistrationTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalRegistrationTable.Columns.ANIMAL_ID, animalId)
                        put(AnimalRegistrationTable.Columns.ANIMAL_NAME, animalName)
                        put(AnimalRegistrationTable.Columns.REGISTRATION_NUMBER, Sql.NULLISH)
                        put(AnimalRegistrationTable.Columns.ID_REGISTRY_COMPANY_ID, 700)
                        put(AnimalRegistrationTable.Columns.ANIMAL_REGISTRATION_TYPE_ID, 0)
                        put(AnimalRegistrationTable.Columns.FLOCK_BOOK_ID, 0)
                        put(AnimalRegistrationTable.Columns.REGISTRATION_DATE, Sql.NULLISH)
                        put(AnimalRegistrationTable.Columns.REGISTRATION_DESCRIPTION, Sql.NULLISH)
                        putOrNullish(
                            AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID,
                            breederId,
                            shouldPutValue = breederTypeId == Breeder.Type.CONTACT.id
                        )
                        putOrNullish(
                            AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID,
                            breederId,
                            shouldPutValue = breederTypeId == Breeder.Type.COMPANY.id
                        )
                        put(AnimalRegistrationTable.Columns.CREATED, createdAtDateTimeString)
                        put(AnimalRegistrationTable.Columns.MODIFIED, createdAtDateTimeString)
                    }
                )
                setTransactionSuccessful()
                animalId
            } finally {
                endTransaction()
            }
        }
    }

    override suspend fun addNotesToAnimal(
        animalId: Int,
        customNote: String?,
        predefinedNoteIds: List<Int>,
        timeStamp: LocalDateTime
    ) {
        return databaseHandler.writableDatabase.run {
            val createdAtDateTimeString = Sql.formatDateTime(timeStamp)
            beginTransaction()
            try {
                predefinedNoteIds.forEach { predefinedNoteId ->
                    insertOrThrow(
                        AnimalNoteTable.NAME,
                        null,
                        ContentValues().apply {
                            put(AnimalNoteTable.Columns.ANIMAL_ID, animalId)
                            put(AnimalNoteTable.Columns.NOTE_TEXT, Sql.NULLISH)
                            put(AnimalNoteTable.Columns.PREDEFINED_NOTE_ID, predefinedNoteId)
                            put(AnimalNoteTable.Columns.NOTE_DATE, Sql.formatDate(timeStamp))
                            put(AnimalNoteTable.Columns.NOTE_TIME, Sql.formatTime(timeStamp))
                            put(AnimalNoteTable.Columns.CREATED, createdAtDateTimeString)
                            put(AnimalNoteTable.Columns.MODIFIED, createdAtDateTimeString)
                        }
                    )
                }
                if (!customNote.isNullOrBlank()) {
                    insertOrThrow(
                        AnimalNoteTable.NAME,
                        null,
                        ContentValues().apply {
                            put(AnimalNoteTable.Columns.ANIMAL_ID, animalId)
                            put(AnimalNoteTable.Columns.NOTE_TEXT, customNote)
                            put(AnimalNoteTable.Columns.PREDEFINED_NOTE_ID, Sql.NULLISH)
                            put(AnimalNoteTable.Columns.NOTE_DATE, Sql.formatDate(timeStamp))
                            put(AnimalNoteTable.Columns.NOTE_TIME, Sql.formatTime(timeStamp))
                            put(AnimalNoteTable.Columns.CREATED, createdAtDateTimeString)
                            put(AnimalNoteTable.Columns.MODIFIED, createdAtDateTimeString)
                        }
                    )
                }
                setTransactionSuccessful()
            } finally {
                endTransaction()
            }
        }
    }

    override suspend fun addAlertForAnimal(
        animalId: Int,
        alert: String,
        timeStamp: LocalDateTime
    ) {
        return databaseHandler.writableDatabase.run {
            insert(
                AnimalAlertTable.NAME,
                null,
                ContentValues().apply {
                    put(AnimalAlertTable.Columns.ANIMAL_ID, animalId)
                    put(AnimalAlertTable.Columns.ALERT_TYPE_ID, AnimalAlert.Type.USER_DEFINED.typeId)
                    put(AnimalAlertTable.Columns.ALERT_CONTENT, alert)
                    put(AnimalAlertTable.Columns.ALERT_DATE, Sql.formatDate(timeStamp))
                    put(AnimalAlertTable.Columns.ALERT_TIME, Sql.formatTime(timeStamp))
                    put(AnimalAlertTable.Columns.CREATED, Sql.formatDateTime(timeStamp))
                    put(AnimalAlertTable.Columns.MODIFIED, Sql.formatDateTime(timeStamp))
                }
            )
        }
    }

    override suspend fun addDrugWithdrawalForAnimal(
        animalId: Int,
        drugWithdrawal: DrugWithdrawal,
        timeStamp: LocalDateTime
    ) {
        return databaseHandler.writableDatabase.run {
            insert(
                AnimalAlertTable.NAME,
                null,
                ContentValues().apply {
                    put(AnimalAlertTable.Columns.ANIMAL_ID, animalId)
                    put(AnimalAlertTable.Columns.ALERT_TYPE_ID, AnimalAlert.Type.DRUG_WITHDRAWAL.typeId)
                    put(AnimalAlertTable.Columns.ALERT_CONTENT, Json.encodeToString(drugWithdrawal))
                    put(AnimalAlertTable.Columns.ALERT_DATE, Sql.formatDate(timeStamp))
                    put(AnimalAlertTable.Columns.ALERT_TIME, Sql.formatTime(timeStamp))
                    put(AnimalAlertTable.Columns.CREATED, Sql.formatDateTime(timeStamp))
                    put(AnimalAlertTable.Columns.MODIFIED, Sql.formatDateTime(timeStamp))
                }
            )
        }
    }

    override suspend fun addEvaluationSummaryForAnimal(
        animalId: Int,
        evaluationSummary: EvaluationSummary,
        timeStamp: LocalDateTime
    ) {
        return databaseHandler.writableDatabase.run {
            insert(
                AnimalAlertTable.NAME,
                null,
                ContentValues().apply {
                    put(AnimalAlertTable.Columns.ANIMAL_ID, animalId)
                    put(AnimalAlertTable.Columns.ALERT_TYPE_ID, AnimalAlert.Type.EVALUATION_SUMMARY.typeId)
                    put(AnimalAlertTable.Columns.ALERT_CONTENT, Json.encodeToString(evaluationSummary))
                    put(AnimalAlertTable.Columns.ALERT_DATE, Sql.formatDate(timeStamp))
                    put(AnimalAlertTable.Columns.ALERT_TIME, Sql.formatTime(timeStamp))
                    put(AnimalAlertTable.Columns.CREATED, Sql.formatDateTime(timeStamp))
                    put(AnimalAlertTable.Columns.MODIFIED, Sql.formatDateTime(timeStamp))
                }
            )
        }
    }

    override suspend fun addIdToAnimal(
        animalId: Long,
        idTypeId: Int,
        idColorId: Int,
        idLocationId: Int,
        idNumber: String,
        isOfficial: Boolean,
        timeStampOn: LocalDateTime
    ): Long {
        return databaseHandler.writableDatabase.run {
            val createdAtDateTimeString = Sql.formatDateTime(timeStampOn)
            insertOrThrow(
                AnimalIdInfoTable.NAME,
                null,
                ContentValues().apply {
                    put(AnimalIdInfoTable.Columns.ANIMAL_ID, animalId)
                    put(AnimalIdInfoTable.Columns.ID_TYPE_ID, idTypeId)
                    put(AnimalIdInfoTable.Columns.MALE_ID_COLOR_ID, idColorId)
                    put(AnimalIdInfoTable.Columns.FEMALE_ID_COLOR_ID, idColorId)
                    put(AnimalIdInfoTable.Columns.ID_LOCATION_ID, idLocationId)
                    put(AnimalIdInfoTable.Columns.NUMBER, idNumber)
                    put(AnimalIdInfoTable.Columns.IS_OFFICIAL_ID, Sql.booleanValue(isOfficial))
                    put(AnimalIdInfoTable.Columns.DATE_ON, Sql.formatDate(timeStampOn))
                    put(AnimalIdInfoTable.Columns.TIME_ON, Sql.formatTime(timeStampOn))
                    put(AnimalIdInfoTable.Columns.DATE_OFF, Sql.NULLISH)
                    put(AnimalIdInfoTable.Columns.TIME_OFF, Sql.NULLISH)
                    put(AnimalIdInfoTable.Columns.REMOVE_REASON_ID, Sql.NULLISH)
                    put(AnimalIdInfoTable.Columns.SCRAPIE_FLOCK_ID, Sql.NULLISH)
                    put(AnimalIdInfoTable.Columns.CREATED, createdAtDateTimeString)
                    put(AnimalIdInfoTable.Columns.MODIFIED, createdAtDateTimeString)
                }
            )
        }
    }

    override suspend fun updateIdOnAnimal(
        id: Int,
        typeId: Int,
        colorId: Int,
        locationId: Int,
        number: String,
        timeStamp: LocalDateTime
    ): Boolean {
        return 0 < databaseHandler.writableDatabase.update(
            AnimalIdInfoTable.NAME,
            ContentValues().apply {
                put(AnimalIdInfoTable.Columns.ID_TYPE_ID, typeId)
                put(AnimalIdInfoTable.Columns.MALE_ID_COLOR_ID, colorId)
                put(AnimalIdInfoTable.Columns.FEMALE_ID_COLOR_ID, colorId)
                put(AnimalIdInfoTable.Columns.ID_LOCATION_ID, locationId)
                put(AnimalIdInfoTable.Columns.NUMBER, number)
                put(AnimalIdInfoTable.Columns.REMOVE_REASON_ID, IdRemoveReason.ID_CORRECT_TAG_DATA)
                put(AnimalIdInfoTable.Columns.MODIFIED, Sql.formatDateTime(timeStamp))
            },
            "${AnimalIdInfoTable.Columns.ID} = ?",
            arrayOf(id.toString())
        )
    }

    override suspend fun removeIdFromAnimal(
        id: Int,
        removeReasonId: Int,
        timeStamp: LocalDateTime
    ): Boolean {
        return 0 < databaseHandler.writableDatabase.update(
            AnimalIdInfoTable.NAME,
            ContentValues().apply {
                put(AnimalIdInfoTable.Columns.REMOVE_REASON_ID, removeReasonId)
                put(AnimalIdInfoTable.Columns.DATE_OFF, Sql.formatDate(timeStamp))
                put(AnimalIdInfoTable.Columns.TIME_OFF, Sql.formatTime(timeStamp))
                put(AnimalIdInfoTable.Columns.MODIFIED, Sql.formatDateTime(timeStamp))
            },
            "${AnimalIdInfoTable.Columns.ID} = ?",
            arrayOf(id.toString())
        )
    }

    override suspend fun addEvaluationForAnimal(
        animalId: Int,
        ageInDays: Long,
        timeStamp: LocalDateTime,
        trait01Id: Int,
        trait01Score: Int,
        trait02Id: Int,
        trait02Score: Int,
        trait03Id: Int,
        trait03Score: Int,
        trait04Id: Int,
        trait04Score: Int,
        trait05Id: Int,
        trait05Score: Int,
        trait06Id: Int,
        trait06Score: Int,
        trait07Id: Int,
        trait07Score: Int,
        trait08Id: Int,
        trait08Score: Int,
        trait09Id: Int,
        trait09Score: Int,
        trait10Id: Int,
        trait10Score: Int,
        trait11Id: Int,
        trait11Score: Float,
        trait11UnitsId: Int,
        trait12Id: Int,
        trait12Score: Float,
        trait12UnitsId: Int,
        trait13Id: Int,
        trait13Score: Float,
        trait13UnitsId: Int,
        trait14Id: Int,
        trait14Score: Float,
        trait14UnitsId: Int,
        trait15Id: Int,
        trait15Score: Float,
        trait15UnitsId: Int,
        trait16Id: Int,
        trait16OptionId: Int,
        trait17Id: Int,
        trait17OptionId: Int,
        trait18Id: Int,
        trait18OptionId: Int,
        trait19Id: Int,
        trait19OptionId: Int,
        trait20Id: Int,
        trait20OptionId: Int
    ): Long {
        return databaseHandler.writableDatabase.run {
            val createdAtDateTimeString = Sql.formatDateTime(timeStamp)
            insertOrThrow(
                AnimalEvaluationTable.NAME,
                null,
                ContentValues().apply {
                    put(AnimalEvaluationTable.Columns.ANIMAL_ID, animalId)
                    put(AnimalEvaluationTable.Columns.AGE_IN_DAYS, ageInDays)
                    put(AnimalEvaluationTable.Columns.ANIMAL_RANK, Sql.NULLISH)
                    put(AnimalEvaluationTable.Columns.NUMBER_RANKED, Sql.NULLISH)
                    put(AnimalEvaluationTable.Columns.EVAL_DATE, Sql.formatDate(timeStamp))
                    put(AnimalEvaluationTable.Columns.EVAL_TIME, Sql.formatTime(timeStamp))
                    put(AnimalEvaluationTable.Columns.CREATED, createdAtDateTimeString)
                    put(AnimalEvaluationTable.Columns.MODIFIED, createdAtDateTimeString)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_01, trait01Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_02, trait02Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_03, trait03Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_04, trait04Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_05, trait05Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_06, trait06Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_07, trait07Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_08, trait08Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_09, trait09Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_10, trait10Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_11, trait11Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_12, trait12Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_13, trait13Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_14, trait14Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_15, trait15Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_16, trait16Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_17, trait17Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_18, trait18Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_19, trait19Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_ID_20, trait20Id)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_01, trait01Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_02, trait02Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_03, trait03Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_04, trait04Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_05, trait05Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_06, trait06Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_07, trait07Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_08, trait08Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_09, trait09Score)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_10, trait10Score)
                    put(
                        AnimalEvaluationTable.Columns.TRAIT_SCORE_11,
                        Sql.floatForUnitEvalTrait(trait11Score)
                    )
                    put(
                        AnimalEvaluationTable.Columns.TRAIT_SCORE_12,
                        Sql.floatForUnitEvalTrait(trait12Score)
                    )
                    put(
                        AnimalEvaluationTable.Columns.TRAIT_SCORE_13,
                        Sql.floatForUnitEvalTrait(trait13Score)
                    )
                    put(
                        AnimalEvaluationTable.Columns.TRAIT_SCORE_14,
                        Sql.floatForUnitEvalTrait(trait14Score)
                    )
                    put(
                        AnimalEvaluationTable.Columns.TRAIT_SCORE_15,
                        Sql.floatForUnitEvalTrait(trait15Score)
                    )
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_16, trait16OptionId)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_17, trait17OptionId)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_18, trait18OptionId)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_19, trait19OptionId)
                    put(AnimalEvaluationTable.Columns.TRAIT_SCORE_20, trait20OptionId)
                    put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_11, trait11UnitsId)
                    put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_12, trait12UnitsId)
                    put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_13, trait13UnitsId)
                    put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_14, trait14UnitsId)
                    put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_15, trait15UnitsId)
                }
            )
        }
    }

    override suspend fun addTissueTestForAnimal(
        animalId: Int,
        tissueSampleTypeId: Int,
        tissueSampleContainerTypeId: Int,
        tissueSampleContainerId: String,
        tissueSampleContainerExpDate: String,
        tissueTestId: Int,
        laboratoryId: Int,
        timeStampOn: LocalDateTime
    ): Long {
        return databaseHandler.writableDatabase.run {
            val createdAtDateTimeString = Sql.formatDateTime(timeStampOn)
            beginTransaction()
            try {
                val tissueSampleTakenId = insertOrThrow(
                    AnimalTissueSampleTakenTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalTissueSampleTakenTable.Columns.ANIMAL_ID, animalId)
                        put(AnimalTissueSampleTakenTable.Columns.SAMPLE_TYPE_ID, tissueSampleTypeId)
                        put(AnimalTissueSampleTakenTable.Columns.SAMPLE_DATE, Sql.formatDate(timeStampOn))
                        put(AnimalTissueSampleTakenTable.Columns.SAMPLE_TIME, Sql.formatTime(timeStampOn))
                        put(AnimalTissueSampleTakenTable.Columns.CONTAINER_TYPE_ID, tissueSampleContainerTypeId)
                        put(AnimalTissueSampleTakenTable.Columns.CONTAINER_ID, tissueSampleContainerId)
                        put(AnimalTissueSampleTakenTable.Columns.CONTAINER_EXP_DATE, tissueSampleContainerExpDate)
                        put(AnimalTissueSampleTakenTable.Columns.CREATED, createdAtDateTimeString)
                        put(AnimalTissueSampleTakenTable.Columns.MODIFIED, createdAtDateTimeString)
                    }
                )
                insertOrThrow(
                    AnimalTissueTestRequestTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalTissueTestRequestTable.Columns.SAMPLE_TAKEN_ID, tissueSampleTakenId)
                        put(AnimalTissueTestRequestTable.Columns.TEST_ID, tissueTestId)
                        put(AnimalTissueTestRequestTable.Columns.LABORATORY_ID, laboratoryId)
                        put(AnimalTissueTestRequestTable.Columns.LABORATORY_ACCESSION_ID, Sql.NULLISH)
                        put(AnimalTissueTestRequestTable.Columns.TEST_RESULTS, Sql.NULLISH)
                        put(AnimalTissueTestRequestTable.Columns.TEST_RESULTS_DATE, Sql.NULLISH)
                        put(AnimalTissueTestRequestTable.Columns.TEST_RESULTS_TIME, Sql.NULLISH)
                        put(AnimalTissueTestRequestTable.Columns.ANIMAL_EXTERNAL_FILE_ID, -1)
                        put(AnimalTissueTestRequestTable.Columns.CREATED, createdAtDateTimeString)
                        put(AnimalTissueTestRequestTable.Columns.MODIFIED, createdAtDateTimeString)
                    }
                ).also { setTransactionSuccessful() }
            } finally {
                endTransaction()
            }
        }
    }

    override suspend fun markAnimalDeceased(
        animalId: Int,
        deathReasonId: Int,
        deathDate: LocalDate,
        timeStamp: LocalDateTime
    ) {
        val animalLastPremiseId = queryAnimalCurrentPremise(animalId)
        val deathDateString = Sql.formatDate(deathDate)
        val timeStampString = Sql.formatDateTime(timeStamp)
        with(databaseHandler.writableDatabase) {
            beginTransaction()
            try {
                update(
                    AnimalTable.NAME,
                    ContentValues().apply {
                        put(AnimalTable.Columns.DEATH_REASON_ID, deathReasonId)
                        put(AnimalTable.Columns.DEATH_DATE, deathDateString)
                        put(AnimalTable.Columns.ALERT, "")
                        put(AnimalTable.Columns.MODIFIED, timeStampString)
                    },
                    "${AnimalTable.Columns.ID} = ?",
                    arrayOf(animalId.toString())
                )
                insert(
                    AnimalLocationHistoryTable.NAME,
                    null,
                    ContentValues().apply {
                        put(AnimalLocationHistoryTable.Columns.ANIMAL_ID, animalId)
                        put(AnimalLocationHistoryTable.Columns.MOVEMENT_DATE, deathDateString)
                        put(AnimalLocationHistoryTable.Columns.FROM_PREMISE_ID, animalLastPremiseId)
                        put(AnimalLocationHistoryTable.Columns.TO_PREMISE_ID, 0)
                        put(AnimalLocationHistoryTable.Columns.CREATED, timeStampString)
                        put(AnimalLocationHistoryTable.Columns.MODIFIED, timeStampString)
                    }
                )
                delete(
                    AnimalAlertTable.NAME,
                    "${AnimalAlertTable.Columns.ANIMAL_ID} = ?",
                    arrayOf(animalId.toString())
                )
                setTransactionSuccessful()
            } finally {
                endTransaction()
            }
        }
    }

    override suspend fun trackActionsForAnimal(
        animalId: Int,
        ageInDays: Long,
        actions: ActionSet,
        timeStamp: LocalDateTime
    ) {
        val timeStampString = Sql.formatDateTime(timeStamp)
        val dateString = Sql.formatDate(timeStamp)
        val timeString = Sql.formatTime(timeStamp)

        val completedDrugActions = actions.vaccines.filter { it.isComplete } +
                actions.dewormers.filter { it.isComplete } +
                actions.otherDrugs.filter { it.isComplete }

        val weightAction = actions.weight
        val hoovesAction = actions.hoofCheck
        val hornsAction = actions.hornCheck
        val shoeAction = actions.shoeing
        val shearAction = actions.shearing
        val weanAction = actions.weaning

        val hasCompletedActions = completedDrugActions.isNotEmpty() ||
                weightAction?.isComplete ?: false ||
                hoovesAction?.isComplete ?: false ||
                hornsAction?.isComplete ?: false ||
                shoeAction?.isComplete ?: false ||
                shearAction?.isComplete ?: false ||
                weanAction?.isComplete ?: false

        if (hasCompletedActions) {
            with(databaseHandler.writableDatabase) {
                beginTransaction()
                try {
                    if (completedDrugActions.isNotEmpty()) {
                        val drugWithdrawals = mutableListOf<DrugWithdrawal>()
                        completedDrugActions.forEach { drugAction ->
                            val drug = drugAction.configuration.drug
                            if (0 < drugAction.configuration.drug.userMeatWithdrawal) {
                                val withdrawalDate = computeWithdrawalDate(
                                    timeStamp = timeStamp,
                                    withdrawal = drug.userMeatWithdrawal,
                                    withdrawalTimeUnitsId = drug.meatWithdrawalUnitsId
                                )
                                drugWithdrawals.add(
                                    DrugWithdrawal(
                                        type = DrugWithdrawal.Type.MEAT,
                                        drugId = drug.id,
                                        drugName = drug.name,
                                        drugLot = drug.lot,
                                        withdrawalDate = resolveMinWithdrawalDate(timeStamp, withdrawalDate),
                                        withdrawalUnitsId = drug.meatWithdrawalUnitsId
                                    )
                                )
                            }
                            if (0 < drugAction.configuration.drug.userMilkWithdrawal) {
                                val withdrawalDate = computeWithdrawalDate(
                                    timeStamp = timeStamp,
                                    withdrawal = drug.userMilkWithdrawal,
                                    withdrawalTimeUnitsId = drug.milkWithdrawalUnitsId
                                )
                                drugWithdrawals.add(
                                    DrugWithdrawal(
                                        type = DrugWithdrawal.Type.MILK,
                                        drugId = drug.id,
                                        drugName = drug.name,
                                        drugLot = drug.lot,
                                        withdrawalDate = resolveMinWithdrawalDate(timeStamp, withdrawalDate),
                                        withdrawalUnitsId = drug.milkWithdrawalUnitsId
                                    )
                                )
                            }
                            insertOrThrow(
                                AnimalDrugTable.NAME,
                                null,
                                ContentValues().apply {
                                    put(AnimalDrugTable.Columns.ANIMAL_ID, animalId)
                                    put(AnimalDrugTable.Columns.DRUG_ID, drugAction.configuration.drug.id)
                                    put(AnimalDrugTable.Columns.LOCATION_ID, drugAction.configuration.location.id)
                                    put(AnimalDrugTable.Columns.DOSAGE, drugAction.configuration.drug.userDrugDosage)
                                    put(AnimalDrugTable.Columns.DATE_ON, dateString)
                                    put(AnimalDrugTable.Columns.TIME_ON, timeString)
                                    put(AnimalDrugTable.Columns.DATE_OFF, Sql.NULLISH)
                                    put(AnimalDrugTable.Columns.TIME_OFF, Sql.NULLISH)
                                    put(AnimalDrugTable.Columns.CREATED, timeStampString)
                                    put(AnimalDrugTable.Columns.MODIFIED, timeStampString)
                                }
                            )
                        }
                        drugWithdrawals.forEach { drugWithdrawal ->
                            addDrugWithdrawalForAnimal(animalId, drugWithdrawal, timeStamp)
                        }
                    }
                    if (weightAction != null && weightAction.isComplete && weightAction.weight != null) {
                        insertOrThrow(
                            AnimalEvaluationTable.NAME,
                            null,
                            ContentValues().apply {
                                put(AnimalEvaluationTable.Columns.ANIMAL_ID, animalId)
                                put(AnimalEvaluationTable.Columns.AGE_IN_DAYS, ageInDays)
                                put(AnimalEvaluationTable.Columns.ANIMAL_RANK, Sql.NULLISH)
                                put(AnimalEvaluationTable.Columns.NUMBER_RANKED, Sql.NULLISH)
                                put(AnimalEvaluationTable.Columns.EVAL_DATE, dateString)
                                put(AnimalEvaluationTable.Columns.EVAL_TIME, timeString)
                                put(AnimalEvaluationTable.Columns.CREATED, timeStampString)
                                put(AnimalEvaluationTable.Columns.MODIFIED, timeStampString)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_01, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_02, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_03, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_04, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_05, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_06, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_07, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_08, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_09, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_10, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_11, EvalTrait.UNIT_TRAIT_ID_WEIGHT)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_12, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_13, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_14, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_15, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_16, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_17, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_18, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_19, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_ID_20, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_01, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_02, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_03, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_04, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_05, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_06, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_07, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_08, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_09, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_10, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_11,
                                    Sql.floatForUnitEvalTrait(weightAction.weight)
                                )
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_12, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_13, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_14, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_15, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_16, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_17, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_18, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_19, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_SCORE_20, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_11, weightAction.units.id)
                                put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_12, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_13, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_14, 0)
                                put(AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_15, 0)
                            }
                        )
                    }
                    if (hoovesAction != null && hoovesAction.isComplete && hoovesAction.hoofCheck != null) {
                        val hoofTrimmingNotes = hoovesAction.hoofCheck.trimmed.mapToTrimmingNotes()
                        val hoofRotNotes = hoovesAction.hoofCheck.withFootRotObserved.mapToFootRotNotes()
                        val hoofScaldNotes = hoovesAction.hoofCheck.withFootScaldObserved.mapToFootScaldNotes()
                        val allHoofNotes = hoofTrimmingNotes + hoofRotNotes + hoofScaldNotes
                        if (allHoofNotes.isNotEmpty()) {
                            addNotesToAnimal(animalId, customNote = null, allHoofNotes, timeStamp)
                        }
                    }
                    if (hornsAction != null && hornsAction.isComplete && hornsAction.hornCheck != null) {
                        val hornQualityNotes = hornsAction.hornCheck.badHorns.mapToHornQualityNotes()
                        val hornSawNotes = hornsAction.hornCheck.sawedHorns.mapToHornSawedNotes()
                        val allHornNotes = hornQualityNotes + hornSawNotes
                        if (allHornNotes.isNotEmpty()) {
                            addNotesToAnimal(animalId, customNote = null, allHornNotes, timeStamp)
                        }
                    }
                    if (shoeAction != null && shoeAction.isComplete) {
                        addNotesToAnimal(animalId, customNote = null, listOf(PredefinedNote.ID_SHOD), timeStamp)
                    }
                    if (shearAction != null && shearAction.isComplete) {
                        addNotesToAnimal(animalId, customNote = null, listOf(PredefinedNote.ID_SHORN), timeStamp)
                    }
                    if (weanAction != null && weanAction.isActionable && weanAction.isComplete) {
                        addNotesToAnimal(animalId, customNote = null, listOf(PredefinedNote.ID_WEANED), timeStamp)
                        update(
                            AnimalTable.NAME,
                            ContentValues().apply {
                                put(AnimalTable.Columns.WEANED_DATE, dateString)
                                put(AnimalTable.Columns.MODIFIED, timeStampString)
                            },
                            "${AnimalTable.Columns.ID} = ?",
                            arrayOf(animalId.toString())
                        )
                        val weanedDamId = rawQuery(
                            SQL_QUERY_DAM_ID_FOR_WEANING,
                            arrayOf(animalId.toString())
                        ).use { cursor ->
                            cursor.readFirstItem(::weanFromDamIdFromCursor)
                        }
                        if (weanedDamId != null && weanedDamId != 0 && !Species.isUnknownAnimal(weanedDamId)) {
                            val femaleBreedingExists = rawQuery(
                                SQL_QUERY_EXISTENCE_OF_FEMALE_BREEDING,
                                arrayOf(weanedDamId.toString())
                            ).use { it.moveToFirst() && it.getBoolean(COLUMN_FEMALE_BREEDING_EXISTS) }
                            if (!femaleBreedingExists) {
                                insert(
                                    AnimalFemaleBreedingTable.NAME,
                                    null,
                                    ContentValues().apply {
                                        put(AnimalFemaleBreedingTable.Columns.ANIMAL_ID, weanedDamId)
                                        put(AnimalFemaleBreedingTable.Columns.MALE_BREEDING_ID, Sql.ID_NULL)
                                        put(AnimalFemaleBreedingTable.Columns.BIRTHING_NOTES, Sql.NULLISH)
                                        put(AnimalFemaleBreedingTable.Columns.BIRTHING_DATE, Sql.NULLISH)
                                        put(AnimalFemaleBreedingTable.Columns.BIRTHING_TIME, Sql.NULLISH)
                                        put(AnimalFemaleBreedingTable.Columns.GESTATION_LENGTH, Sql.NULLISH)
                                        put(AnimalFemaleBreedingTable.Columns.NUMBER_ANIMALS_BORN, Sql.NULLISH)
                                        put(AnimalFemaleBreedingTable.Columns.NUMBER_ANIMALS_WEANED, 0)
                                        put(AnimalFemaleBreedingTable.Columns.CREATED, timeStampString)
                                        put(AnimalFemaleBreedingTable.Columns.MODIFIED, timeStampString)
                                    }
                                )
                            }
                            execSQL(
                                SQL_INCREMENT_FEMALE_BREEDING_NUMBER_WEANED,
                                arrayOf(weanedDamId.toString(), timeStampString)
                            )
                        }
                    }
                    setTransactionSuccessful()
                } finally {
                    endTransaction()
                }
            }
        }
    }

    private fun appendOptionalSexStandardParam(arguments: Array<String>, sexStandard: SexStandard?): Array<String> {
        return sexStandard?.let {
            buildList{ addAll(arguments); add(it.code) }.toTypedArray()
        } ?: arguments
    }

    private fun computeWithdrawalDate(timeStamp: LocalDateTime, withdrawal: Int, withdrawalTimeUnitsId: Int): LocalDate? {
        return when (withdrawalTimeUnitsId) {
            UnitOfMeasure.TIME_UNIT_YEARS -> timeStamp.plusDays(365L * withdrawal.toLong()).toLocalDate()
            UnitOfMeasure.TIME_UNIT_MONTHS -> timeStamp.plusDays(30L * withdrawal.toLong()).toLocalDate()
            UnitOfMeasure.TIME_UNIT_WEEKS -> timeStamp.plusDays(7L * withdrawal.toLong()).toLocalDate()
            UnitOfMeasure.TIME_UNIT_DAYS -> timeStamp.plusDays(withdrawal.toLong()).toLocalDate()
            UnitOfMeasure.TIME_UNIT_HOURS -> timeStamp.plusHours(withdrawal.toLong()).toLocalDate()
            UnitOfMeasure.TIME_UNIT_SECONDS -> timeStamp.plusSeconds(withdrawal.toLong()).toLocalDate()
            else -> null
        }
    }

    private fun resolveMinWithdrawalDate(timeStamp: LocalDateTime, withdrawalDate: LocalDate?): LocalDate {
        val timeStampDate = timeStamp.toLocalDate()
        if (withdrawalDate == null) {
            return timeStampDate.plusDays(1)
        }
        val days = ChronoUnit.DAYS.between(timeStampDate, withdrawalDate)
        if (days < 0) {
            return timeStampDate.plusDays(1)
        }
        return withdrawalDate
    }

    private fun Hooves.mapToTrimmingNotes(): List<Int> {
        return when {
            hasNone() -> emptyList()
            hasAll() -> listOf(PredefinedNote.ID_TRIMMED_HOOVES_ALL)
            else -> map { it.mapToTrimmingNote() }
        }
    }

    private fun Hoof.mapToTrimmingNote(): Int {
        return when (this) {
            Hoof.FRONT_LEFT -> PredefinedNote.ID_TRIMMED_HOOF_FRONT_LEFT
            Hoof.FRONT_RIGHT -> PredefinedNote.ID_TRIMMED_HOOF_FRONT_RIGHT
            Hoof.BACK_LEFT -> PredefinedNote.ID_TRIMMED_HOOF_HIND_LEFT
            Hoof.BACK_RIGHT -> PredefinedNote.ID_TRIMMED_HOOF_HIND_RIGHT
        }
    }

    private fun Hooves.mapToFootRotNotes(): List<Int> {
        return when {
            hasNone() -> emptyList()
            hasAll() -> listOf(PredefinedNote.ID_FOOT_ROT_HOOVES_ALL)
            else -> map { it.mapToFootRotNote() }
        }
    }

    private fun Hoof.mapToFootRotNote(): Int {
        return when (this) {
            Hoof.FRONT_LEFT -> PredefinedNote.ID_FOOT_ROT_HOOF_FRONT_LEFT
            Hoof.FRONT_RIGHT -> PredefinedNote.ID_FOOT_ROT_HOOF_FRONT_RIGHT
            Hoof.BACK_LEFT -> PredefinedNote.ID_FOOT_ROT_HOOF_HIND_LEFT
            Hoof.BACK_RIGHT -> PredefinedNote.ID_FOOT_ROT_HOOF_HIND_RIGHT
        }
    }

    private fun Hooves.mapToFootScaldNotes(): List<Int> {
        return when {
            hasNone() -> emptyList()
            hasAll() -> listOf(PredefinedNote.ID_FOOT_SCALD_HOOVES_ALL)
            else -> map { it.mapToFootScaldNote() }
        }
    }

    private fun Hoof.mapToFootScaldNote(): Int {
        return when (this) {
            Hoof.FRONT_LEFT -> PredefinedNote.ID_FOOT_SCALD_HOOF_FRONT_LEFT
            Hoof.FRONT_RIGHT -> PredefinedNote.ID_FOOT_SCALD_HOOF_FRONT_RIGHT
            Hoof.BACK_LEFT -> PredefinedNote.ID_FOOT_SCALD_HOOF_HIND_LEFT
            Hoof.BACK_RIGHT -> PredefinedNote.ID_FOOT_SCALD_HOOF_HIND_RIGHT
        }
    }

    private fun Horns.mapToHornQualityNotes(): List<Int> {
        return when {
            hasNone() -> listOf(PredefinedNote.ID_HORN_QUALITY_GOOD_ALL)
            hasAll() -> listOf(PredefinedNote.ID_HORN_QUALITY_BAD_ALL)
            else -> map { it.mapToHornQualityNote() }
        }
    }

    private fun Horn.mapToHornQualityNote(): Int {
        return when(this) {
            Horn.LEFT -> PredefinedNote.ID_HORN_QUALITY_BAD_LEFT
            Horn.RIGHT -> PredefinedNote.ID_HORN_QUALITY_BAD_RIGHT
        }
    }

    private fun Horns.mapToHornSawedNotes(): List<Int> {
        return when {
            hasNone() -> emptyList()
            hasAll() -> listOf(
                PredefinedNote.ID_HORN_SAWED_LEFT,
                PredefinedNote.ID_HORN_SAWED_RIGHT
            )
            else -> map { it.mapToHornSawedNote() }
        }
    }

    private fun Horn.mapToHornSawedNote(): Int {
        return when(this) {
            Horn.LEFT -> PredefinedNote.ID_HORN_SAWED_LEFT
            Horn.RIGHT -> PredefinedNote.ID_HORN_SAWED_RIGHT
        }
    }

    private fun animalCharacteristicFromCursor(cursor: Cursor): AnimalGeneticCharacteristic? {
        val animalGeneticCharacteristicId = cursor.getInt(AnimalGeneticCharacteristicTable.Columns.ID)
        val characteristicId = cursor.getInt(AnimalGeneticCharacteristicTable.Columns.TABLE_ID)
        val characteristicName = cursor.getString(GeneticCharacteristicTable.Columns.TABLE_DISPLAY_NAME)
        val characteristicValueId = cursor.getInt(AnimalGeneticCharacteristicTable.Columns.VALUE_ID)
        val calculationMethodId = cursor.getInt(GeneticCharacteristicCalculationMethodTable.Columns.ID)
        val calculationMethodName = cursor.getString(GeneticCharacteristicCalculationMethodTable.Columns.NAME)
        val date = cursor.getLocalDate(AnimalGeneticCharacteristicTable.Columns.DATE)
        val time = cursor.getLocalTime(AnimalGeneticCharacteristicTable.Columns.TIME)
        val codonFromId = Codon.fromId(characteristicId)
        val characteristic: GeneticCharacteristic? = when {
            codonFromId != null -> {
                queryCodonCharacteristic(codonFromId, characteristicValueId, characteristicName)
            }
            characteristicId == GeneticCharacteristic.ID_COAT_COLOR -> {
                queryCoatColorCharacteristic(characteristicValueId, characteristicName)
            }
            characteristicId == GeneticCharacteristic.ID_HORN_TYPE -> {
                queryHornTypeCharacteristic(characteristicValueId, characteristicName)
            }
            else -> null
        }
        return characteristic?.let {
            AnimalGeneticCharacteristic(
                id = animalGeneticCharacteristicId,
                geneticCharacteristicId = characteristicId,
                geneticCharacteristicValueId = characteristicValueId,
                geneticCharacteristic = it,
                calculationMethod = GeneticCharacteristic.CalculationMethod(
                    id = calculationMethodId,
                    name = calculationMethodName
                ),
                date = date,
                time = time
            )
        }
    }

    private fun queryCodonCharacteristic(codon: Codon, id: Int, name: String): CodonCharacteristic? {
        val codonTable = GeneticCodonTable.from(codon)
        return databaseHandler.readableDatabase.rawQuery(
            sqlQueryForCodonCharacteristic(codonTable),
            arrayOf(id.toString())
        ).use { cursor ->
            cursor.readFirstItem {
                CodonCharacteristic(
                    id = cursor.getInt(codonTable.Columns.ID),
                    name = name,
                    codon = codon,
                    alleles = cursor.getString(codonTable.Columns.ALLELES)
                )
            }
        }
    }

    private fun queryCoatColorCharacteristic(id: Int, name: String): CoatColorCharacteristic? {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_COAT_COLOR_CHARACTERISTIC,
            arrayOf(id.toString())
        ).use { cursor ->
            cursor.readFirstItem {
                CoatColorCharacteristic(
                    id = cursor.getInt(GeneticCoatColorTable.Columns.ID),
                    name = name,
                    coatColor = cursor.getString(GeneticCoatColorTable.Columns.COLOR),
                    coatColorAbbreviation = cursor.getString(GeneticCoatColorTable.Columns.ABBREVIATION)
                )
            }
        }
    }

    private fun queryHornTypeCharacteristic(id: Int, name: String): HornTypeCharacteristic? {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_HORN_TYPE_CHARACTERISTIC,
            arrayOf(id.toString())
        ).use { cursor ->
            cursor.readFirstItem {
                HornTypeCharacteristic(
                    id = cursor.getInt(GeneticHornTypeTable.Columns.ID),
                    name = name,
                    hornType = cursor.getString(GeneticHornTypeTable.Columns.HORN_TYPE),
                    hornTypeAbbreviation = cursor.getString(GeneticHornTypeTable.Columns.HORN_TYPE_ABBREVIATION)
                )
            }
        }
    }

    companion object {

        private const val COLUMN_NAME_EID_EXISTS = "eid_exists"
        private const val COLUMN_FEMALE_BREEDING_EXISTS = "female_breeding_exists"

        private const val SQL_QUERY_EXISTENCE_OF_EID =
            """SELECT EXISTS (
                SELECT 1 FROM ${AnimalIdInfoTable.NAME}
                WHERE ${AnimalIdInfoTable.Columns.ID_TYPE_ID} = ${IdType.ID_TYPE_ID_EID}
                    AND ${AnimalIdInfoTable.Columns.NUMBER} = ?
                ) AS ${COLUMN_NAME_EID_EXISTS}"""

        private const val SQL_QUERY_EXISTENCE_OF_EID_EXCEPT_FOR_ID =
            """SELECT EXISTS (
                SELECT 1 FROM ${AnimalIdInfoTable.NAME}
                WHERE ${AnimalIdInfoTable.Columns.ID_TYPE_ID} = ${IdType.ID_TYPE_ID_EID}
                    AND ${AnimalIdInfoTable.Columns.NUMBER} = ?
                    AND ${AnimalIdInfoTable.Columns.ID} != ?
                ) AS ${COLUMN_NAME_EID_EXISTS}"""

        private const val SQL_QUERY_EXISTENCE_OF_FEMALE_BREEDING =
            """SELECT EXISTS (
                SELECT 1 FROM ${AnimalFemaleBreedingTable.NAME}
                WHERE ${AnimalFemaleBreedingTable.Columns.ANIMAL_ID} = ?)
                AS ${COLUMN_FEMALE_BREEDING_EXISTS}"""

        private const val SQL_INCREMENT_FEMALE_BREEDING_NUMBER_WEANED =
            """UPDATE ${AnimalFemaleBreedingTable.NAME}
                SET ${AnimalFemaleBreedingTable.Columns.NUMBER_ANIMALS_WEANED} =
                ${AnimalFemaleBreedingTable.Columns.NUMBER_ANIMALS_WEANED} + 1,
                ${AnimalFemaleBreedingTable.Columns.MODIFIED} = ?2
                WHERE ${AnimalFemaleBreedingTable.Columns.ANIMAL_ID} = ?1"""

        private const val SQL_QUERY_DAM_ID_FOR_WEANING =
            """SELECT
                COALESCE(
                    CASE
                        WHEN ${AnimalTable.Columns.FOSTER_DAM_ID} = 0 THEN NULL
                        WHEN ${AnimalTable.Columns.FOSTER_DAM_ID} = '' THEN NULL
                        WHEN ${AnimalTable.Columns.FOSTER_DAM_ID} = ' ' THEN NULL
                        ELSE ${AnimalTable.Columns.FOSTER_DAM_ID}
                    END,
                    CASE
                        WHEN ${AnimalTable.Columns.SURROGATE_DAM_ID} = 0 THEN NULL
                        WHEN ${AnimalTable.Columns.SURROGATE_DAM_ID} = '' THEN NULL
                        WHEN ${AnimalTable.Columns.SURROGATE_DAM_ID} = ' ' THEN NULL
                        ELSE ${AnimalTable.Columns.SURROGATE_DAM_ID}
                    END,
                    CASE
                        WHEN ${AnimalTable.Columns.DAM_ID} = 0 THEN NULL
                        WHEN ${AnimalTable.Columns.DAM_ID} = '' THEN NULL
                        WHEN ${AnimalTable.Columns.DAM_ID} = ' ' THEN NULL
                        ELSE ${AnimalTable.Columns.DAM_ID}
                    END,
                    0
                ) AS ${AnimalTable.Columns.DAM_ID}
                FROM ${AnimalTable.NAME}
                WHERE ${AnimalTable.Columns.ID} = ?"""

        private const val SQL_QUERY_ANIMAL_NOTE_HISTORY =
            """SELECT
                ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.ID},
                ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.ANIMAL_ID},
                ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.NOTE_TEXT},
                ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.NOTE_DATE},
                ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.NOTE_TIME},
                ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.PREDEFINED_NOTE_ID},
                ${PredefinedNoteTable.NAME}.${PredefinedNoteTable.Columns.NOTE_TEXT}
                FROM ${AnimalNoteTable.NAME}
                LEFT OUTER JOIN ${PredefinedNoteTable.NAME}
                ON ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.PREDEFINED_NOTE_ID} =
                    ${PredefinedNoteTable.NAME}.${PredefinedNoteTable.Columns.ID}
                WHERE ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.ANIMAL_ID} = ?
                ORDER BY ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.NOTE_DATE} DESC,
                    ${AnimalNoteTable.NAME}.${AnimalNoteTable.Columns.NOTE_TIME} DESC"""

        private const val SQL_QUERY_ANIMAL_DRUG_HISTORY =
            """SELECT
                ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.ID},
                ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.ANIMAL_ID},
                ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.DRUG_ID},
                ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.DATE_ON},
                ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.TIME_ON},
                COALESCE(${DrugTable.NAME}.${DrugTable.Columns.OFFICIAL_NAME}, "Unknown Drug")
                    AS ${DrugTable.Columns.OFFICIAL_NAME},
                COALESCE(${DrugTable.NAME}.${DrugTable.Columns.LOT}, "Unknown Lot")
                    AS ${DrugTable.Columns.LOT}
                FROM ${AnimalDrugTable.NAME}
                LEFT OUTER JOIN ${DrugTable.NAME}
                ON ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.DRUG_ID} =
                    ${DrugTable.NAME}.${DrugTable.Columns.ID}
                WHERE ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.ANIMAL_ID} = ?
                ORDER BY ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.DATE_ON} DESC,
                    ${AnimalDrugTable.NAME}.${AnimalDrugTable.Columns.TIME_ON} DESC"""

        private const val SQL_QUERY_ANIMAL_TISSUE_SAMPLE_HISTORY =
            """SELECT
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.ID},
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.ANIMAL_ID},
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_TYPE_ID},
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_DATE},
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_TIME},
                COALESCE(${TissueSampleTypeTable.NAME}.${TissueSampleTypeTable.Columns.NAME}, "Unknown Tissue Sample Type") 
                    AS ${TissueSampleTypeTable.Columns.NAME}
                FROM ${AnimalTissueSampleTakenTable.NAME}
                LEFT OUTER JOIN ${TissueSampleTypeTable.NAME}
                ON ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_TYPE_ID} =
                    ${TissueSampleTypeTable.NAME}.${TissueSampleTypeTable.Columns.ID}
                WHERE ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.ANIMAL_ID} = ?
                ORDER BY ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_DATE} DESC,
                    ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_TIME} DESC"""

        private const val SQL_QUERY_ANIMAL_TISSUE_TEST_HISTORY =
            """SELECT
                ${AnimalTissueTestRequestTable.NAME}.${AnimalTissueTestRequestTable.Columns.ID},
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.ANIMAL_ID},
                ${AnimalTissueTestRequestTable.NAME}.${AnimalTissueTestRequestTable.Columns.TEST_ID},
                COALESCE(${CompanyTable.NAME}.${CompanyTable.Columns.NAME}, "Unknown Laboratory")
                    AS ${CompanyTable.Columns.NAME},
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_DATE},
                ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_TIME},
                COALESCE(${TissueTestTable.NAME}.${TissueTestTable.Columns.NAME}, "Unknown Tissue Test")
                    AS ${TissueTestTable.Columns.NAME}
                FROM ${AnimalTissueTestRequestTable.NAME}
                JOIN ${AnimalTissueSampleTakenTable.NAME}
                ON ${AnimalTissueTestRequestTable.NAME}.${AnimalTissueTestRequestTable.Columns.SAMPLE_TAKEN_ID} =
                    ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.ID}
                LEFT OUTER JOIN ${TissueTestTable.NAME} 
                ON ${AnimalTissueTestRequestTable.NAME}.${AnimalTissueTestRequestTable.Columns.TEST_ID} =
                    ${TissueTestTable.NAME}.${TissueTestTable.Columns.ID}
                LEFT OUTER JOIN ${CompanyLaboratoryTable.NAME}
                ON ${AnimalTissueTestRequestTable.NAME}.${AnimalTissueTestRequestTable.Columns.LABORATORY_ID} =
                    ${CompanyLaboratoryTable.NAME}.${CompanyLaboratoryTable.Columns.ID}
                LEFT OUTER JOIN ${CompanyTable.NAME}
                ON ${CompanyLaboratoryTable.NAME}.${CompanyLaboratoryTable.Columns.COMPANY_ID} =
                    ${CompanyTable.NAME}.${CompanyTable.Columns.ID}
                WHERE ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.ANIMAL_ID} = ?
                ORDER BY ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_DATE} DESC,
                    ${AnimalTissueSampleTakenTable.NAME}.${AnimalTissueSampleTakenTable.Columns.SAMPLE_TIME} DESC"""

        private const val SQL_QUERY_ANIMAL_PARENTAGE =
            """WITH
                cte_animal_trait_ids AS (
                    SELECT 
                        ${AnimalTable.Columns.SIRE_ID}, 
                        ${AnimalTable.Columns.DAM_ID}, 
                        ${SexTable.Columns.SPECIES_ID}
                    FROM ${AnimalTable.NAME}
                    JOIN ${SexTable.NAME} ON ${AnimalTable.NAME}.${AnimalTable.Columns.SEX_ID} = 
                        ${SexTable.NAME}.${SexTable.Columns.ID}
                    WHERE ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ? 
                    LIMIT 1
                ),
                cte_animal_default_parent_ids AS (
                    SELECT 
                    CASE
                        WHEN ${SexTable.Columns.SPECIES_ID} == 1 THEN 14754
                        WHEN ${SexTable.Columns.SPECIES_ID} == 2 THEN 14854
                        WHEN ${SexTable.Columns.SPECIES_ID} == 3 THEN 14856
                        WHEN ${SexTable.Columns.SPECIES_ID} == 4 THEN 14858
                        WHEN ${SexTable.Columns.SPECIES_ID} == 5 THEN 14860
                        WHEN ${SexTable.Columns.SPECIES_ID} == 6 THEN 14862
                        ELSE 0
                    END AS _DEFAULT_${AnimalTable.Columns.SIRE_ID},
                    CASE
                        WHEN ${SexTable.Columns.SPECIES_ID} == 1 THEN 14755
                        WHEN ${SexTable.Columns.SPECIES_ID} == 2 THEN 14855
                        WHEN ${SexTable.Columns.SPECIES_ID} == 3 THEN 14857
                        WHEN ${SexTable.Columns.SPECIES_ID} == 4 THEN 14859
                        WHEN ${SexTable.Columns.SPECIES_ID} == 5 THEN 14861
                        WHEN ${SexTable.Columns.SPECIES_ID} == 6 THEN 14863
                        ELSE 0
                    END	AS _DEFAULT_${AnimalTable.Columns.DAM_ID}
                    FROM cte_animal_trait_ids
                    LIMIT 1
                ),
                cte_lookup_parent_ids AS (
                    SELECT
                        CASE 
                            WHEN ${AnimalTable.Columns.SIRE_ID} == 0 OR ${AnimalTable.Columns.SIRE_ID} == '' 
                                THEN (SELECT _DEFAULT_${AnimalTable.Columns.SIRE_ID} FROM cte_animal_default_parent_ids)
                            ELSE ${AnimalTable.Columns.SIRE_ID}
                        END AS _LOOKUP_${AnimalTable.Columns.SIRE_ID},
                        CASE
                            WHEN ${AnimalTable.Columns.DAM_ID} == 0 OR ${AnimalTable.Columns.DAM_ID} == ''
                                THEN (SELECT _DEFAULT_${AnimalTable.Columns.DAM_ID} FROM cte_animal_default_parent_ids)
                            ELSE ${AnimalTable.Columns.DAM_ID}
                        END AS _LOOKUP_${AnimalTable.Columns.DAM_ID}
                    FROM cte_animal_trait_ids
                    LIMIT 1
                ),
                cte_sire_flock_info AS (
                    SELECT
                        ${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.ID} AS _SIRE_${FlockPrefixTable.Columns.ID}, 
                        ${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.PREFIX} AS _SIRE_${FlockPrefixTable.Columns.PREFIX}
                    FROM ${FlockPrefixTable.NAME}
                    JOIN ${AnimalFlockPrefixTable.NAME}
                    ON ${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.ID} = 
                        ${AnimalFlockPrefixTable.NAME}.${AnimalFlockPrefixTable.Columns.FLOCK_PREFIX_ID}
                    WHERE ${AnimalFlockPrefixTable.NAME}.${AnimalFlockPrefixTable.Columns.ANIMAL_ID} = 
                        (SELECT ${AnimalTable.Columns.SIRE_ID} FROM cte_animal_trait_ids)
                    LIMIT 1
                ),
                cte_dam_flock_info AS (
                    SELECT
                        ${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.ID} AS _DAM_${FlockPrefixTable.Columns.ID}, 
                        ${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.PREFIX} AS _DAM_${FlockPrefixTable.Columns.PREFIX}
                    FROM ${FlockPrefixTable.NAME}
                    JOIN ${AnimalFlockPrefixTable.NAME}
                    ON ${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.ID} =
                        ${AnimalFlockPrefixTable.NAME}.${AnimalFlockPrefixTable.Columns.FLOCK_PREFIX_ID}
                    WHERE ${AnimalFlockPrefixTable.NAME}.${AnimalFlockPrefixTable.Columns.ANIMAL_ID} = 
                        (SELECT ${AnimalTable.Columns.DAM_ID} FROM cte_animal_trait_ids)
                    LIMIT 1
                ),
                cte_sire_owner_ids AS (
                    SELECT
                        ${AnimalOwnershipHistoryTable.Columns.ID},
                        CASE
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != ''
                            THEN ${Owner.Type.TYPE_ID_CONTACT}
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != ''
                            THEN ${Owner.Type.TYPE_ID_COMPANY}
                            ELSE -1
                        END AS _SIRE_${OwnerUnion.Columns.TYPE},
                        CASE
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != ''
                            THEN ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID}
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != ''
                            THEN ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID}
                            ELSE -1
                        END AS _SIRE_${OwnerUnion.Columns.ID}
                    FROM ${AnimalOwnershipHistoryTable.NAME} 
                    WHERE ${AnimalOwnershipHistoryTable.Columns.ANIMAL_ID} = 
                        (SELECT ${AnimalTable.Columns.SIRE_ID} FROM cte_animal_trait_ids) 
                    ORDER BY ${AnimalOwnershipHistoryTable.Columns.TRANSFER_DATE} DESC
                    LIMIT 1
                ),
                cte_dam_owner_ids AS (
                    SELECT
                        ${AnimalOwnershipHistoryTable.Columns.ID},
                        CASE
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != ''
                            THEN ${Owner.Type.TYPE_ID_CONTACT}
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != ''
                            THEN ${Owner.Type.TYPE_ID_COMPANY}
                            ELSE -1
                        END AS _DAM_${OwnerUnion.Columns.TYPE},
                        CASE
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID} != ''
                            THEN ${AnimalOwnershipHistoryTable.Columns.TO_CONTACT_ID}
                            WHEN ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != 0
                                AND ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID} != ''
                            THEN ${AnimalOwnershipHistoryTable.Columns.TO_COMPANY_ID}
                            ELSE -1
                        END AS _DAM_${OwnerUnion.Columns.ID}
                    FROM ${AnimalOwnershipHistoryTable.NAME} 
                    WHERE ${AnimalOwnershipHistoryTable.Columns.ANIMAL_ID} = 
                        (SELECT ${AnimalTable.Columns.DAM_ID} FROM cte_animal_trait_ids) 
                    ORDER BY ${AnimalOwnershipHistoryTable.Columns.TRANSFER_DATE} DESC
                    LIMIT 1
                )
                SELECT
                    ${AnimalTable.Columns.SIRE_ID},
                    ${AnimalTable.Columns.DAM_ID},
                    _LOOKUP_${AnimalTable.Columns.SIRE_ID},
                    _LOOKUP_${AnimalTable.Columns.DAM_ID},
                    COALESCE(
                        (
                            SELECT ${AnimalTable.Columns.NAME}
                            FROM ${AnimalTable.NAME}
                            WHERE ${AnimalTable.Columns.ID} =
                                (SELECT _LOOKUP_${AnimalTable.Columns.SIRE_ID}
                                    FROM cte_lookup_parent_ids)
                        ),
                        CASE
                            WHEN ${AnimalTable.Columns.SIRE_ID} != 0
                                AND ${AnimalTable.Columns.SIRE_ID} != ''
                            THEN 'Missing Sire (' || ${AnimalTable.Columns.SIRE_ID} || ')'
                            ELSE 'Unspecified Sire'
                        END
                    ) AS _SIRE_${AnimalTable.Columns.NAME},
                    COALESCE(
                        (
                            SELECT ${AnimalTable.Columns.NAME}
                            FROM ${AnimalTable.NAME}
                            WHERE ${AnimalTable.Columns.ID} = 
                                (SELECT _LOOKUP_${AnimalTable.Columns.DAM_ID} 
                                    FROM cte_lookup_parent_ids)
                        ),
                        CASE 
                            WHEN ${AnimalTable.Columns.DAM_ID} != 0
                                AND ${AnimalTable.Columns.DAM_ID} != '' 
                            THEN 'Missing Dam (' || ${AnimalTable.Columns.DAM_ID} || ')' 
                            ELSE 'Unspecified Dam' 
                        END
                    ) AS _DAM_${AnimalTable.Columns.NAME},
                    _SIRE_${OwnerUnion.Columns.TYPE},
                    _SIRE_${OwnerUnion.Columns.ID},
                    CASE
                        WHEN _SIRE_${OwnerUnion.Columns.TYPE} == 0 
                        THEN (
                            SELECT ${ContactTable.Columns.FIRST_NAME} || ' ' || ${ContactTable.Columns.LAST_NAME}
                                AS _SIRE_${OwnerUnion.Columns.NAME}
                            FROM ${ContactTable.NAME} 
                            WHERE ${ContactTable.Columns.ID} = _SIRE_${OwnerUnion.Columns.ID}
                        )
                        WHEN _SIRE_${OwnerUnion.Columns.TYPE} == 1
                        THEN (
                            SELECT ${CompanyTable.Columns.NAME} 
                            FROM ${CompanyTable.NAME} 
                            WHERE ${CompanyTable.Columns.ID} = _SIRE_${OwnerUnion.Columns.ID})
                        ELSE 'Unknown Sire Owner'
                    END AS _SIRE_${OwnerUnion.Columns.NAME},
                    _DAM_${OwnerUnion.Columns.TYPE},
                    _DAM_${OwnerUnion.Columns.ID},
                    CASE 
                        WHEN _DAM_${OwnerUnion.Columns.TYPE} == 0 
                        THEN (
                            SELECT ${ContactTable.Columns.FIRST_NAME} || ' ' || ${ContactTable.Columns.LAST_NAME} 
                            FROM ${ContactTable.NAME} 
                            WHERE ${ContactTable.Columns.ID} = _DAM_${OwnerUnion.Columns.ID})
                        WHEN _DAM_${OwnerUnion.Columns.TYPE} == 1 
                        THEN (
                            SELECT ${CompanyTable.Columns.NAME}
                            FROM ${CompanyTable.NAME} 
                            WHERE ${CompanyTable.Columns.ID} = _DAM_${OwnerUnion.Columns.ID})
                        ELSE 'Unknown Dam Owner'
                    END AS _DAM_${OwnerUnion.Columns.NAME},
                    _SIRE_${FlockPrefixTable.Columns.ID},
                    _SIRE_${FlockPrefixTable.Columns.PREFIX},
                    _DAM_${FlockPrefixTable.Columns.ID},
                    _DAM_${FlockPrefixTable.Columns.PREFIX}
                    FROM cte_animal_trait_ids
                    JOIN cte_lookup_parent_ids 
                    JOIN cte_sire_flock_info
                    JOIN cte_dam_flock_info
                    JOIN cte_sire_owner_ids
                    JOIN cte_dam_owner_ids"""

        private const val SQL_QUERY_ANIMAL_BREEDERS =
            """WITH
                cte_animal_trait_ids AS (
                    SELECT
                        ${AnimalTable.Columns.ID},
                        ${AnimalTable.Columns.SIRE_ID}, 
                        ${AnimalTable.Columns.DAM_ID}, 
                        ${SexTable.Columns.SPECIES_ID}
                    FROM ${AnimalTable.NAME}
                    JOIN ${SexTable.NAME} ON ${AnimalTable.NAME}.${AnimalTable.Columns.SEX_ID} = 
                        ${SexTable.NAME}.${SexTable.Columns.ID}
                    WHERE ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ? 
                    LIMIT 1
                ),
                cte_animal_default_parent_ids AS (
                    SELECT 
                    CASE
                        WHEN ${SexTable.Columns.SPECIES_ID} == 1 THEN 14754
                        WHEN ${SexTable.Columns.SPECIES_ID} == 2 THEN 14854
                        WHEN ${SexTable.Columns.SPECIES_ID} == 3 THEN 14856
                        WHEN ${SexTable.Columns.SPECIES_ID} == 4 THEN 14858
                        WHEN ${SexTable.Columns.SPECIES_ID} == 5 THEN 14860
                        WHEN ${SexTable.Columns.SPECIES_ID} == 6 THEN 14862
                        ELSE 0
                    END AS _DEFAULT_${AnimalTable.Columns.SIRE_ID},
                    CASE
                        WHEN ${SexTable.Columns.SPECIES_ID} == 1 THEN 14755
                        WHEN ${SexTable.Columns.SPECIES_ID} == 2 THEN 14855
                        WHEN ${SexTable.Columns.SPECIES_ID} == 3 THEN 14857
                        WHEN ${SexTable.Columns.SPECIES_ID} == 4 THEN 14859
                        WHEN ${SexTable.Columns.SPECIES_ID} == 5 THEN 14861
                        WHEN ${SexTable.Columns.SPECIES_ID} == 6 THEN 14863
                        ELSE 0
                    END	AS _DEFAULT_${AnimalTable.Columns.DAM_ID}
                    FROM cte_animal_trait_ids
                    LIMIT 1
                ),
                cte_lookup_parent_ids AS (
                    SELECT
                        CASE 
                            WHEN ${AnimalTable.Columns.SIRE_ID} == 0 OR ${AnimalTable.Columns.SIRE_ID} == '' 
                                THEN (SELECT _DEFAULT_${AnimalTable.Columns.SIRE_ID} FROM cte_animal_default_parent_ids)
                            ELSE ${AnimalTable.Columns.SIRE_ID}
                        END AS _LOOKUP_${AnimalTable.Columns.SIRE_ID},
                        CASE
                            WHEN ${AnimalTable.Columns.DAM_ID} == 0 OR ${AnimalTable.Columns.DAM_ID} == ''
                                THEN (SELECT _DEFAULT_${AnimalTable.Columns.DAM_ID} FROM cte_animal_default_parent_ids)
                            ELSE ${AnimalTable.Columns.DAM_ID}
                        END AS _LOOKUP_${AnimalTable.Columns.DAM_ID}
                    FROM cte_animal_trait_ids
                    LIMIT 1
                ),
                cte_animal_breeder_ids AS (
                    SELECT
                        ${AnimalRegistrationTable.Columns.ID},
                        CASE
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                            THEN ${Breeder.TYPE_ID_CONTACT}
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''
                            THEN ${Breeder.TYPE_ID_COMPANY}
                            ELSE -1
                        END AS ${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID},
                        CASE
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                            THEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID}
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''
                            THEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID}
                            ELSE -1
                        END AS ${AnimalRegistrationTable.Columns.BREEDER_ID}
                    FROM ${AnimalRegistrationTable.NAME} 
                    WHERE ${AnimalRegistrationTable.Columns.ANIMAL_ID} = 
                        (SELECT ${AnimalTable.Columns.ID} FROM cte_animal_trait_ids)
                            AND (
                                    (
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} IS NOT NULL AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0 AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                                    )
                                    OR
                                    (
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} IS NOT NULL AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0 AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''                                
                                    )
                                )
                    ORDER BY ${AnimalRegistrationTable.Columns.REGISTRATION_DATE} DESC
                    LIMIT 1
                ),
                cte_sire_breeder_ids AS (
                    SELECT
                        ${AnimalRegistrationTable.Columns.ID},
                        CASE
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                            THEN ${Breeder.TYPE_ID_CONTACT}
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''
                            THEN ${Breeder.TYPE_ID_COMPANY}
                            ELSE -1
                        END AS _SIRE_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID},
                        CASE
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                            THEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID}
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''
                            THEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID}
                            ELSE -1
                        END AS _SIRE_${AnimalRegistrationTable.Columns.BREEDER_ID}
                    FROM ${AnimalRegistrationTable.NAME} 
                    WHERE ${AnimalRegistrationTable.Columns.ANIMAL_ID} = 
                        (SELECT ${AnimalTable.Columns.SIRE_ID} FROM cte_animal_trait_ids)
                            AND (
                                    (
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} IS NOT NULL AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0 AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                                    )
                                    OR
                                    (
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} IS NOT NULL AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0 AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''                                
                                    )
                                )
                    ORDER BY ${AnimalRegistrationTable.Columns.REGISTRATION_DATE} DESC
                    LIMIT 1
                ),
                cte_dam_breeder_ids AS (
                    SELECT
                        ${AnimalRegistrationTable.Columns.ID},
                        CASE
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                            THEN ${Breeder.TYPE_ID_CONTACT}
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''
                            THEN ${Breeder.TYPE_ID_COMPANY}
                            ELSE -1
                        END AS _DAM_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID},
                        CASE
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                            THEN ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID}
                            WHEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0
                                AND ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''
                            THEN ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID}
                            ELSE -1
                        END AS _DAM_${AnimalRegistrationTable.Columns.BREEDER_ID}
                    FROM ${AnimalRegistrationTable.NAME} 
                    WHERE ${AnimalRegistrationTable.Columns.ANIMAL_ID} = 
                        (SELECT ${AnimalTable.Columns.DAM_ID} FROM cte_animal_trait_ids)
                            AND (
                                    (
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} IS NOT NULL AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != 0 AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_CONTACT_ID} != ''
                                    )
                                    OR
                                    (
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} IS NOT NULL AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != 0 AND
                                        ${AnimalRegistrationTable.Columns.BREEDER_COMPANY_ID} != ''                                
                                    )
                                )
                    ORDER BY ${AnimalRegistrationTable.Columns.REGISTRATION_DATE} DESC
                    LIMIT 1
                )
                SELECT
                    ${AnimalTable.Columns.ID},
                    ${AnimalTable.Columns.SIRE_ID},
                    ${AnimalTable.Columns.DAM_ID},
                    _LOOKUP_${AnimalTable.Columns.SIRE_ID},
                    _LOOKUP_${AnimalTable.Columns.DAM_ID},
                    ${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID},
                    ${AnimalRegistrationTable.Columns.BREEDER_ID},
                    CASE
                        WHEN ${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID} == 0 
                        THEN (
                            SELECT ${ContactTable.Columns.FIRST_NAME} || ' ' || ${ContactTable.Columns.LAST_NAME}
                            FROM ${ContactTable.NAME} 
                            WHERE ${ContactTable.Columns.ID} = ${AnimalRegistrationTable.Columns.BREEDER_ID}
                        )
                        WHEN ${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID} == 1
                        THEN (
                            SELECT ${CompanyTable.Columns.NAME} 
                            FROM ${CompanyTable.NAME} 
                            WHERE ${CompanyTable.Columns.ID} = ${AnimalRegistrationTable.Columns.BREEDER_ID})
                        ELSE 'Unknown Breeder'
                    END AS ${AnimalRegistrationTable.Columns.BREEDER_NAME},
                    _SIRE_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID},
                    _SIRE_${AnimalRegistrationTable.Columns.BREEDER_ID},
                    CASE
                        WHEN _SIRE_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID} == 0 
                        THEN (
                            SELECT ${ContactTable.Columns.FIRST_NAME} || ' ' || ${ContactTable.Columns.LAST_NAME}
                            FROM ${ContactTable.NAME} 
                            WHERE ${ContactTable.Columns.ID} = _SIRE_${AnimalRegistrationTable.Columns.BREEDER_ID}
                        )
                        WHEN _SIRE_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID} == 1
                        THEN (
                            SELECT ${CompanyTable.Columns.NAME} 
                            FROM ${CompanyTable.NAME} 
                            WHERE ${CompanyTable.Columns.ID} = _SIRE_${AnimalRegistrationTable.Columns.BREEDER_ID})
                        ELSE 'Unknown Sire Breeder'
                    END AS _SIRE_${AnimalRegistrationTable.Columns.BREEDER_NAME},
                    _DAM_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID},
                    _DAM_${AnimalRegistrationTable.Columns.BREEDER_ID},
                    CASE 
                        WHEN _DAM_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID} == 0 
                        THEN (
                            SELECT ${ContactTable.Columns.FIRST_NAME} || ' ' || ${ContactTable.Columns.LAST_NAME} 
                            FROM ${ContactTable.NAME} 
                            WHERE ${ContactTable.Columns.ID} = _DAM_${AnimalRegistrationTable.Columns.BREEDER_ID})
                        WHEN _DAM_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID} == 1 
                        THEN (
                            SELECT ${CompanyTable.Columns.NAME}
                            FROM ${CompanyTable.NAME} 
                            WHERE ${CompanyTable.Columns.ID} = _DAM_${AnimalRegistrationTable.Columns.BREEDER_ID})
                        ELSE 'Unknown Dam Breeder'
                    END AS _DAM_${AnimalRegistrationTable.Columns.BREEDER_NAME}
                    FROM cte_animal_trait_ids
                    JOIN cte_lookup_parent_ids
                    JOIN cte_animal_breeder_ids
                    JOIN cte_sire_breeder_ids
                    JOIN cte_dam_breeder_ids"""

        const val SQL_QUERY_ANIMAL_ALERTS =
            """SELECT * FROM ${AnimalAlertTable.NAME}
                WHERE ${AnimalAlertTable.Columns.ANIMAL_ID} = ?
                ORDER BY ${AnimalAlertTable.Columns.ALERT_DATE} DESC,
                    ${AnimalAlertTable.Columns.ALERT_TIME} DESC"""

        const val SQL_QUERY_GENETIC_CHARACTERISTICS =
            """SELECT * FROM ${AnimalGeneticCharacteristicTable.NAME}
                JOIN ${GeneticCharacteristicCalculationMethodTable.NAME}
                ON ${AnimalGeneticCharacteristicTable.NAME}.${AnimalGeneticCharacteristicTable.Columns.CALCULATION_ID} =
                    ${GeneticCharacteristicCalculationMethodTable.NAME}.${GeneticCharacteristicCalculationMethodTable.Columns.ID}
                JOIN ${GeneticCharacteristicTable.NAME}
                ON ${AnimalGeneticCharacteristicTable.NAME}.${AnimalGeneticCharacteristicTable.Columns.TABLE_ID} =
                    ${GeneticCharacteristicTable.NAME}.${GeneticCharacteristicTable.Columns.ID}
                WHERE ${AnimalGeneticCharacteristicTable.Columns.ANIMAL_ID} = ?
                ORDER BY ${AnimalGeneticCharacteristicTable.Columns.TABLE_ID},
                ${AnimalGeneticCharacteristicTable.Columns.DATE} DESC,
                ${AnimalGeneticCharacteristicTable.Columns.TIME} DESC"""

        private fun sqlQueryForCodonCharacteristic(codonTable: GeneticCodonTable): String {
            return """SELECT * FROM ${codonTable.NAME}
                WHERE ${codonTable.Columns.ID} = ?"""
        }

        private const val SQL_QUERY_HORN_TYPE_CHARACTERISTIC =
            """SELECT * FROM ${GeneticHornTypeTable.NAME}
                WHERE ${GeneticHornTypeTable.Columns.ID} = ?"""

        private const val SQL_QUERY_COAT_COLOR_CHARACTERISTIC =
            """SELECT * FROM ${GeneticCoatColorTable.NAME}
                WHERE ${GeneticCoatColorTable.Columns.ID} = ?"""

        /**
         * Uses of this base query for animal basic info MUST
         * include [QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS]
         * in their WHERE clause to filter out animal_table
         * records that do not represent real animal data but
         * exists as marker objects/entities.  These marker
         * "animals" do not adhere to the data contract
         * for animal data.
         */
        private const val SQL_QUERY_ANIMAL_BASIC_INFO =
            """SELECT ${AnimalTable.NAME}.${AnimalTable.Columns.ID},
                    ${AnimalTable.NAME}.${AnimalTable.Columns.NAME},
                    ${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_DATE},
                    ${AnimalTable.NAME}.${AnimalTable.Columns.WEANED_DATE},
                    ${AnimalTable.NAME}.${AnimalTable.Columns.DEATH_DATE},
				    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.NUMBER}, 
    				${FlockPrefixTable.NAME}.${FlockPrefixTable.Columns.PREFIX},
				    ${CompanyTable.NAME}.${CompanyTable.Columns.NAME},
				    ${ContactTable.Columns.FIRST_NAME} || ' ' || ${ContactTable.Columns.LAST_NAME} 
                        AS ${ContactTable.Columns.FULL_NAME_ALIAS},
                    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.ID},
                    ${IdTypeTable.NAME}.${IdTypeTable.Columns.ID},
				    ${IdTypeTable.NAME}.${IdTypeTable.Columns.NAME},
                    ${IdTypeTable.NAME}.${IdTypeTable.Columns.ABBREVIATION},
                    ${IdColorTable.NAME}.${IdColorTable.Columns.ID},
                    ${IdColorTable.NAME}.${IdColorTable.Columns.NAME},
                    ${IdColorTable.NAME}.${IdColorTable.Columns.ABBREVIATION},
                    ${IdLocationTable.NAME}.${IdLocationTable.Columns.ID},
                    ${IdLocationTable.NAME}.${IdLocationTable.Columns.NAME},
                    ${IdLocationTable.NAME}.${IdLocationTable.Columns.ABBREVIATION},
                    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.IS_OFFICIAL_ID},
                    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.DATE_ON},
                    ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.TIME_ON},
                    ${SpeciesTable.NAME}.${SpeciesTable.Columns.ID},
                    ${SpeciesTable.NAME}.${SpeciesTable.Columns.COMMON_NAME},
                    ${BreedTable.NAME}.${BreedTable.Columns.ID},
                    ${BreedTable.NAME}.${BreedTable.Columns.NAME},
                    ${BreedTable.NAME}.${BreedTable.Columns.ABBREVIATION},
                    ${SexTable.NAME}.${SexTable.Columns.ID},
                    ${SexTable.NAME}.${SexTable.Columns.NAME},
                    ${SexTable.NAME}.${SexTable.Columns.ABBREVIATION},
                    ${SexTable.NAME}.${SexTable.Columns.STANDARD},
                    ${SexTable.NAME}.${SexTable.Columns.STANDARD_ABBREVIATION}
                FROM ${AnimalTable.NAME}
                LEFT OUTER JOIN (
                    SELECT * FROM ${AnimalIdInfoTable.NAME}
                    WHERE (
                        ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.DATE_OFF} IS NULL
                        OR ${AnimalIdInfoTable.NAME}.${AnimalIdInfoTable.Columns.DATE_OFF} = ''
                    )
                ) AS ${AnimalIdInfoTable.NAME}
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
                INNER JOIN ${SpeciesTable.NAME}
                    ON ${SexTable.NAME}.${SexTable.Columns.SPECIES_ID} = ${SpeciesTable.NAME}.${SpeciesTable.Columns.ID}
                INNER JOIN (
                    SELECT
                        ${AnimalBreedTable.Columns.ANIMAL_ID},
                        ${AnimalBreedTable.Columns.BREED_ID},
                        MAX(${AnimalBreedTable.Columns.BREED_PERCENTAGE}) AS ${AnimalBreedTable.Columns.BREED_PERCENTAGE}
                    FROM ${AnimalBreedTable.NAME}
                    GROUP BY ${AnimalBreedTable.Columns.ANIMAL_ID}
                ) AS ${AnimalBreedTable.NAME}
                    ON ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ${AnimalBreedTable.NAME}.${AnimalBreedTable.Columns.ANIMAL_ID}
                INNER JOIN ${BreedTable.NAME}
                    ON ${AnimalBreedTable.NAME}.${AnimalBreedTable.Columns.BREED_ID} = ${BreedTable.NAME}.${BreedTable.Columns.ID}"""

        private const val ORDER_BY_FOR_ANIMAL_BASIC_INFO =
            """ORDER BY
                ${AnimalTable.NAME}.${AnimalTable.Columns.NAME} ASC,
                ${AnimalTable.NAME}.${AnimalTable.Columns.ID} ASC,
                ${IdTypeTable.NAME}.${IdTypeTable.Columns.NAME} ASC"""

        /**
         * This qualifier is required for all animal basic info queries to
         * filter about animal_table entries that do not adhere to the normal
         * data contract for real animals (animal entries used to track unknown
         * sires, dams, or other marker "objects" in genealogy trees, etc).
         */
        private const val QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS =
            """${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_DATE} IS NOT NULL AND
               ${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_DATE} != ''"""

        private const val QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_SPECIES =
            """${SexTable.NAME}.${SexTable.Columns.SPECIES_ID} = ?1"""

        private const val QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ID_TYPE =
            """${AnimalTable.NAME}.${AnimalTable.Columns.ID} IN (
                    SELECT ${AnimalIdInfoTable.Columns.ANIMAL_ID}
                    FROM ${AnimalIdInfoTable.NAME}
                    WHERE ${AnimalIdInfoTable.Columns.ID_TYPE_ID} = ?2
                    AND ${AnimalIdInfoTable.Columns.NUMBER}
                        LIKE '%' || ?3 || '%' ${Sql.ESCAPE_CLAUSE}
                )"""

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_ID_TYPE =
            """${SQL_QUERY_ANIMAL_BASIC_INFO}
                WHERE ${QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS} 
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_SPECIES}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ID_TYPE}
                ${ORDER_BY_FOR_ANIMAL_BASIC_INFO}"""

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_ID_TYPE_AND_SEX_STANDARD =
            """${SQL_QUERY_ANIMAL_BASIC_INFO}
                WHERE ${QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS} 
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_SPECIES}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ID_TYPE}
                AND ${SexTable.Columns.STANDARD_ABBREVIATION} = ?4
                ${ORDER_BY_FOR_ANIMAL_BASIC_INFO}"""

        private const val QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_NAME =
            """${AnimalTable.Columns.NAME}
                LIKE '%' || ?2 || '%' ${Sql.ESCAPE_CLAUSE}"""

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_NAME =
            """${SQL_QUERY_ANIMAL_BASIC_INFO}
                WHERE ${QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_SPECIES}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_NAME}
                ${ORDER_BY_FOR_ANIMAL_BASIC_INFO}"""

        private const val SQL_SEARCH_ANIMAL_BASIC_INFO_BY_NAME_AND_SEX_STANDARD =
            """${SQL_QUERY_ANIMAL_BASIC_INFO}
                WHERE ${QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_SPECIES}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_NAME}
                AND ${SexTable.Columns.STANDARD_ABBREVIATION} = ?3
                ${ORDER_BY_FOR_ANIMAL_BASIC_INFO}"""

        private const val QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ANIMAL_ID =
            """${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ?"""

        private const val SQL_QUERY_ANIMAL_BASIC_INFO_BY_ANIMAL_ID =
            """${SQL_QUERY_ANIMAL_BASIC_INFO}
                WHERE ${QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_ANIMAL_ID}
                ${ORDER_BY_FOR_ANIMAL_BASIC_INFO}"""

        private const val QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_EID =
            """${AnimalTable.NAME}.${AnimalTable.Columns.ID} IN (
                    SELECT ${AnimalIdInfoTable.Columns.ANIMAL_ID}
                    FROM ${AnimalIdInfoTable.NAME}
                    WHERE ${AnimalIdInfoTable.Columns.ID_TYPE_ID} = ${IdType.ID_TYPE_ID_EID}
                    AND ${AnimalIdInfoTable.Columns.NUMBER} = ?
                )"""

        private const val SQL_QUERY_ANIMAL_BASIC_INFO_BY_EID =
            """${SQL_QUERY_ANIMAL_BASIC_INFO}
                WHERE ${QUALIFIER_TO_FILTER_SPECIAL_MARKER_ANIMALS}
                AND ${QUALIFIER_FOR_ANIMAL_BASIC_INFO_BY_EID}
                ${ORDER_BY_FOR_ANIMAL_BASIC_INFO}"""

        private const val SQL_QUERY_ANIMAL_LIFETIME =
            """SELECT
                ${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_DATE},
                ${AnimalTable.NAME}.${AnimalTable.Columns.DEATH_DATE},
                ${AnimalTable.NAME}.${AnimalTable.Columns.DEATH_REASON_ID},
                COALESCE(${DeathReasonTable.NAME}.${DeathReasonTable.Columns.REASON}, '${DeathReason.DEATH_REASON_MISSING}')
                    AS ${DeathReasonTable.Columns.REASON}
                FROM ${AnimalTable.NAME}
                LEFT OUTER JOIN ${DeathReasonTable.NAME}
                ON CASE WHEN ${AnimalTable.NAME}.${AnimalTable.Columns.DEATH_DATE} != ''
                            AND ${AnimalTable.NAME}.${AnimalTable.Columns.DEATH_REASON_ID} == ''
                        THEN ${DeathReason.ID_DEATH_REASON_UNKNOWN}
                        ELSE ${AnimalTable.NAME}.${AnimalTable.Columns.DEATH_REASON_ID}
                        END = ${DeathReasonTable.NAME}.${DeathReasonTable.Columns.ID}
                WHERE ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ?"""

        private const val SQL_QUERY_ANIMAL_REARING =
            """SELECT
                ${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_ORDER},
                ${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_TYPE_ID},
                COALESCE(TABLE_BIRTH_TYPE.${BirthTypeTable.Columns.NAME}, '${BirthType.BIRTH_TYPE_MISSING}')
                    AS ${BirthTypeTable.Columns.NAME},
                ${AnimalTable.NAME}.${AnimalTable.Columns.REAR_TYPE_ID},
                COALESCE(TABLE_REAR_TYPE.${BirthTypeTable.Columns.NAME}, '${BirthType.REAR_TYPE_MISSING}')
                    AS ${BirthTypeTable.Columns.REAR_TYPE_NAME}
                FROM ${AnimalTable.NAME}
                LEFT OUTER JOIN ${BirthTypeTable.NAME} AS TABLE_BIRTH_TYPE
                    ON CASE WHEN ${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_TYPE_ID} != 0
                        THEN ${AnimalTable.NAME}.${AnimalTable.Columns.BIRTH_TYPE_ID}
                        ELSE ${BirthType.ID_UNKNOWN}
                        END = TABLE_BIRTH_TYPE.${BirthTypeTable.Columns.ID}
                LEFT OUTER JOIN ${BirthTypeTable.NAME} AS TABLE_REAR_TYPE
                    ON CASE WHEN ${AnimalTable.NAME}.${AnimalTable.Columns.REAR_TYPE_ID} != 0
                        THEN ${AnimalTable.NAME}.${AnimalTable.Columns.REAR_TYPE_ID}
                        ELSE ${BirthType.ID_UNKNOWN}
                        END = TABLE_REAR_TYPE.${BirthTypeTable.Columns.ID}
                WHERE ${AnimalTable.NAME}.${AnimalTable.Columns.ID} = ?"""

        private const val SQL_QUERY_ANIMAL_EVALUATIONS = """
            SELECT
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.ID},
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.ANIMAL_ID},
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.ANIMAL_RANK},
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.NUMBER_RANKED},
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.EVAL_DATE},
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.EVAL_TIME},
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_01} AS trait_1_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_01} AS trait_1_score,
                trait_1_name_table.${EvalTraitTable.Columns.NAME} AS trait_1_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_02} AS trait_2_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_02} AS trait_2_score,
                trait_2_name_table.${EvalTraitTable.Columns.NAME} AS trait_2_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_03} AS trait_3_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_03} AS trait_3_score,
                trait_3_name_table.${EvalTraitTable.Columns.NAME} AS trait_3_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_04} AS trait_4_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_04} AS trait_4_score,
                trait_4_name_table.${EvalTraitTable.Columns.NAME} AS trait_4_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_05} AS trait_5_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_05} AS trait_5_score,
                trait_5_name_table.${EvalTraitTable.Columns.NAME} AS trait_5_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_06} AS trait_6_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_06} AS trait_6_score,
                trait_6_name_table.${EvalTraitTable.Columns.NAME} AS trait_6_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_07} AS trait_7_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_07} AS trait_7_score,
                trait_7_name_table.${EvalTraitTable.Columns.NAME} AS trait_7_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_08} AS trait_8_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_08} AS trait_8_score,
                trait_8_name_table.${EvalTraitTable.Columns.NAME} AS trait_8_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_09} AS trait_9_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_09} AS trait_9_score,
                trait_9_name_table.${EvalTraitTable.Columns.NAME} AS trait_9_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_10} AS trait_10_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_10} AS trait_10_score,
                trait_10_name_table.${EvalTraitTable.Columns.NAME} AS trait_10_name, 
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_11} AS trait_11_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_11} AS trait_11_score,
                trait_11_name_table.${EvalTraitTable.Columns.NAME} AS trait_11_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_11} AS trait_11_units_id,
                trait_11_units_table.${UnitsTable.Columns.ABBREVIATION} AS trait_11_units_abbrev,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_12} AS trait_12_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_12} AS trait_12_score,
                trait_12_name_table.${EvalTraitTable.Columns.NAME} AS trait_12_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_12} AS trait_12_units_id,
                trait_12_units_table.${UnitsTable.Columns.ABBREVIATION} AS trait_12_units_abbrev,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_13} AS trait_13_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_13} AS trait_13_score,
                trait_13_name_table.${EvalTraitTable.Columns.NAME} AS trait_13_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_13} AS trait_13_units_id,
                trait_13_units_table.${UnitsTable.Columns.ABBREVIATION} AS trait_13_units_abbrev,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_14} AS trait_14_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_14} AS trait_14_score,
                trait_14_name_table.${EvalTraitTable.Columns.NAME} AS trait_14_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_14} AS trait_14_units_id,
                trait_14_units_table.${UnitsTable.Columns.ABBREVIATION} AS trait_14_units_abbrev,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_15} AS trait_15_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_15} AS trait_15_score,
                trait_15_name_table.${EvalTraitTable.Columns.NAME} AS trait_15_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_15} AS trait_15_units_id,
                trait_15_units_table.${UnitsTable.Columns.ABBREVIATION} AS trait_15_units_abbrev,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_16} AS trait_16_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_16} AS trait_16_option_id,
                trait_16_name_table.${EvalTraitTable.Columns.NAME} AS trait_16_name,
                trait_16_option_table.${CustomEvalTraitsTable.Columns.ITEM} AS trait_16_option_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_17} AS trait_17_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_17} AS trait_17_option_id,
                trait_17_name_table.${EvalTraitTable.Columns.NAME} AS trait_17_name,
                trait_17_option_table.${CustomEvalTraitsTable.Columns.ITEM} AS trait_17_option_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_18} AS trait_18_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_18} AS trait_18_option_id,
                trait_18_name_table.${EvalTraitTable.Columns.NAME} AS trait_18_name,
                trait_18_option_table.${CustomEvalTraitsTable.Columns.ITEM} AS trait_18_option_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_19} AS trait_19_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_19} AS trait_19_option_id,
                trait_19_name_table.${EvalTraitTable.Columns.NAME} AS trait_19_name,
                trait_19_option_table.${CustomEvalTraitsTable.Columns.ITEM} AS trait_19_option_name,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_20} AS trait_20_id,
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_20} AS trait_20_option_id,
                trait_20_name_table.${EvalTraitTable.Columns.NAME} AS trait_20_name,
                trait_20_option_table.${CustomEvalTraitsTable.Columns.ITEM} AS trait_20_option_name
            FROM ${AnimalEvaluationTable.NAME}
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_1_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_01} = trait_1_name_table.${EvalTraitTable.Columns.ID}
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_2_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_02} = trait_2_name_table.${EvalTraitTable.Columns.ID}     
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_3_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_03} = trait_3_name_table.${EvalTraitTable.Columns.ID}     
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_4_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_04} = trait_4_name_table.${EvalTraitTable.Columns.ID}
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_5_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_05} = trait_5_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_6_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_06} = trait_6_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_7_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_07} = trait_7_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_8_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_08} = trait_8_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_9_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_09} = trait_9_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_10_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_10} = trait_10_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_11_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_11} = trait_11_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${UnitsTable.NAME} AS trait_11_units_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_11} = trait_11_units_table.${UnitsTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_12_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_12} = trait_12_name_table.${EvalTraitTable.Columns.ID}       
            LEFT OUTER JOIN ${UnitsTable.NAME} AS trait_12_units_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_12} = trait_12_units_table.${UnitsTable.Columns.ID}       
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_13_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_13} = trait_13_name_table.${EvalTraitTable.Columns.ID}       
            LEFT OUTER JOIN ${UnitsTable.NAME} AS trait_13_units_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_13} = trait_13_units_table.${UnitsTable.Columns.ID}       
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_14_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_14} = trait_14_name_table.${EvalTraitTable.Columns.ID}       
            LEFT OUTER JOIN ${UnitsTable.NAME} AS trait_14_units_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_14} = trait_14_units_table.${UnitsTable.Columns.ID}       
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_15_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_15} = trait_15_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${UnitsTable.NAME} AS trait_15_units_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_UNITS_ID_15} = trait_15_units_table.${UnitsTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_16_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_16} = trait_16_name_table.${EvalTraitTable.Columns.ID}               
            LEFT OUTER JOIN ${CustomEvalTraitsTable.NAME} AS trait_16_option_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_16} = trait_16_option_table.${CustomEvalTraitsTable.Columns.ID}       
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_17_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_17} = trait_17_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${CustomEvalTraitsTable.NAME} AS trait_17_option_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_17} = trait_17_option_table.${CustomEvalTraitsTable.Columns.ID}
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_18_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_18} = trait_18_name_table.${EvalTraitTable.Columns.ID}              
            LEFT OUTER JOIN ${CustomEvalTraitsTable.NAME} AS trait_18_option_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_18} = trait_18_option_table.${CustomEvalTraitsTable.Columns.ID}        
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_19_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_19} = trait_19_name_table.${EvalTraitTable.Columns.ID}             
            LEFT OUTER JOIN ${CustomEvalTraitsTable.NAME} AS trait_19_option_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_19} = trait_19_option_table.${CustomEvalTraitsTable.Columns.ID}       
            LEFT OUTER JOIN ${EvalTraitTable.NAME} AS trait_20_name_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_ID_20} = trait_20_name_table.${EvalTraitTable.Columns.ID}        
            LEFT OUTER JOIN ${CustomEvalTraitsTable.NAME} AS trait_20_option_table
            ON ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.TRAIT_SCORE_20} = trait_20_option_table.${CustomEvalTraitsTable.Columns.ID}        
            WHERE ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.ANIMAL_ID} = ?
            ORDER BY ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.EVAL_DATE} DESC, 
                ${AnimalEvaluationTable.NAME}.${AnimalEvaluationTable.Columns.EVAL_TIME} DESC"""
        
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
                },
                speciesId = cursor.getInt(SpeciesTable.Columns.ID),
                speciesCommonName = cursor.getString(SpeciesTable.Columns.COMMON_NAME),
                breedId = cursor.getInt(BreedTable.Columns.ID),
                breedName = cursor.getString(BreedTable.Columns.NAME),
                breedAbbreviation = cursor.getString(BreedTable.Columns.ABBREVIATION),
                sexId = cursor.getInt(SexTable.Columns.ID),
                sexName = cursor.getString(SexTable.Columns.NAME),
                sexAbbreviation = cursor.getString(SexTable.Columns.ABBREVIATION),
                sexStandardName = cursor.getString(SexTable.Columns.STANDARD),
                sexStandardAbbreviation = cursor.getString(SexTable.Columns.STANDARD_ABBREVIATION),
                birthDate = cursor.getLocalDate(AnimalTable.Columns.BIRTH_DATE),
                deathDate = cursor.getOptLocalDate(AnimalTable.Columns.DEATH_DATE),
                weanedDate = cursor.getOptLocalDate(AnimalTable.Columns.WEANED_DATE)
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
                        if (hasIdBasicInfoIn(
                                cursor
                            )
                        ) {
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
                typeId = cursor.getInt(IdTypeTable.Columns.ID),
                typeName = cursor.getString(IdTypeTable.Columns.NAME),
                typeAbbreviation = cursor.getString(IdTypeTable.Columns.ABBREVIATION),
                colorId = cursor.getInt(IdColorTable.Columns.ID),
                colorName = cursor.getString(IdColorTable.Columns.NAME),
                colorAbbreviation = cursor.getString(IdColorTable.Columns.ABBREVIATION),
                locationId = cursor.getInt(IdLocationTable.Columns.ID),
                locationName = cursor.getString(IdLocationTable.Columns.NAME),
                locationAbbreviation = cursor.getString(IdLocationTable.Columns.ABBREVIATION),
                isOfficial = cursor.getBoolean(AnimalIdInfoTable.Columns.IS_OFFICIAL_ID),
                dateOn = cursor.getLocalDate(AnimalIdInfoTable.Columns.DATE_ON),
                timeOn = cursor.getLocalTime(AnimalIdInfoTable.Columns.TIME_ON)
            )
        }

        private fun animalWeightFromCursor(cursor: Cursor): AnimalWeight {
            return AnimalWeight(
                animalId = cursor.getInt(AnimalLastEvaluationOfTrait.Columns.ANIMAL_ID),
                weight = cursor.getFloat(AnimalLastEvaluationOfTrait.Columns.TRAIT_VALUE),
                unitsId = cursor.getInt(AnimalLastEvaluationOfTrait.Columns.TRAIT_UNITS_ID),
                unitsName = cursor.getString(AnimalLastEvaluationOfTrait.Columns.TRAIT_UNITS_NAME),
                unitsAbbreviation = cursor.getString(AnimalLastEvaluationOfTrait.Columns.TRAIT_UNITS_ABBREV),
                weighedOn = cursor.getLocalDate(AnimalLastEvaluationOfTrait.Columns.TRAIT_EVAL_DATE)
            )
        }

        private fun animalNoteFromCursor(cursor: Cursor): AnimalNote {
            val noteText = cursor.getString(AnimalNoteTable.Columns.NOTE_TEXT)
            val predefinedNoteId = cursor.getInt(AnimalNoteTable.Columns.PREDEFINED_NOTE_ID)
            val predefinedNoteText = cursor.getOptString(PredefinedNoteTable.Columns.NOTE_TEXT)
            return AnimalNote(
                id = cursor.getInt(AnimalNoteTable.Columns.ID),
                animalId = cursor.getInt(AnimalNoteTable.Columns.ANIMAL_ID),
                noteText = when {
                    predefinedNoteId != 0 && predefinedNoteText != null -> predefinedNoteText
                    else -> noteText
                },
                noteDate = cursor.getLocalDate(AnimalNoteTable.Columns.NOTE_DATE),
                noteTime = cursor.getLocalTime(AnimalNoteTable.Columns.NOTE_TIME),
                predefinedNoteId = predefinedNoteId
            )
        }

        private fun animalDrugEventFromCursor(cursor: Cursor): AnimalDrugEvent {
            return AnimalDrugEvent(
                id = cursor.getInt(AnimalDrugTable.Columns.ID),
                animalId = cursor.getInt(AnimalDrugTable.Columns.ANIMAL_ID),
                drugId = cursor.getInt(AnimalDrugTable.Columns.DRUG_ID),
                eventDate = cursor.getLocalDate(AnimalDrugTable.Columns.DATE_ON),
                eventTime = cursor.getLocalTime(AnimalDrugTable.Columns.TIME_ON),
                officialDrugName = cursor.getString(DrugTable.Columns.OFFICIAL_NAME),
                drugLot = cursor.getString(DrugTable.Columns.LOT)
            )
        }

        private fun tissueSampleEventFromCursor(cursor: Cursor): TissueSampleEvent {
            return TissueSampleEvent(
                id = cursor.getInt(AnimalTissueSampleTakenTable.Columns.ID),
                animalId = cursor.getInt(AnimalTissueSampleTakenTable.Columns.ANIMAL_ID),
                tissueSampleTypeId = cursor.getInt(AnimalTissueSampleTakenTable.Columns.SAMPLE_TYPE_ID),
                tissueSampleName = cursor.getString(TissueSampleTypeTable.Columns.NAME),
                eventDate = cursor.getLocalDate(AnimalTissueSampleTakenTable.Columns.SAMPLE_DATE),
                eventTime = cursor.getLocalTime(AnimalTissueSampleTakenTable.Columns.SAMPLE_TIME)
            )
        }

        private fun tissueTestEventFromCursor(cursor: Cursor): TissueTestEvent {
            return TissueTestEvent(
                id = cursor.getInt(AnimalTissueTestRequestTable.Columns.ID),
                animalId = cursor.getInt(AnimalTissueSampleTakenTable.Columns.ANIMAL_ID),
                tissueTestTypeId = cursor.getInt(AnimalTissueTestRequestTable.Columns.TEST_ID),
                tissueTestName = cursor.getString(TissueTestTable.Columns.NAME),
                labCompanyName = cursor.getString(CompanyTable.Columns.NAME),
                eventDate = cursor.getLocalDate(AnimalTissueSampleTakenTable.Columns.SAMPLE_DATE),
                eventTime = cursor.getLocalTime(AnimalTissueSampleTakenTable.Columns.SAMPLE_TIME)
            )
        }

        private fun animalLifetimeFromCursor(cursor: Cursor): AnimalLifetime {
            val deathDate = cursor.getOptLocalDate(AnimalTable.Columns.DEATH_DATE)
            return AnimalLifetime(
                birthDate = cursor.getLocalDate(AnimalTable.Columns.BIRTH_DATE),
                death = when (deathDate) {
                    null -> null
                    else -> AnimalDeath(
                        date = deathDate,
                        reasonId = cursor.getInt(AnimalTable.Columns.DEATH_REASON_ID),
                        reason = cursor.getString(DeathReasonTable.Columns.REASON)
                    )
                }
            )
        }

        private fun animalRearingFromCursor(cursor: Cursor): AnimalRearing {
            return AnimalRearing(
                birthOrder = cursor.getInt(AnimalTable.Columns.BIRTH_ORDER),
                birthTypeId = cursor.getInt(AnimalTable.Columns.BIRTH_TYPE_ID),
                birthType = cursor.getString(BirthTypeTable.Columns.NAME),
                rearTypeId = cursor.getInt(AnimalTable.Columns.REAR_TYPE_ID),
                rearType = cursor.getOptString(BirthTypeTable.Columns.REAR_TYPE_NAME)
            )
        }

        private fun animalParentageFromCursor(cursor: Cursor): AnimalParentage {
            return AnimalParentage(
                sireAnimalId = cursor.getInt(AnimalTable.Columns.SIRE_ID),
                sireName = cursor.getString("_SIRE_${AnimalTable.Columns.NAME}"),
                sireOwnerType = Owner.Type.fromId(cursor.getInt("_SIRE_${OwnerUnion.Columns.TYPE}")),
                sireOwnerId = cursor.getInt("_SIRE_${OwnerUnion.Columns.ID}"),
                sireOwnerName = cursor.getString("_SIRE_${OwnerUnion.Columns.NAME}"),
                sireFlockPrefixId = cursor.getInt("_SIRE_${FlockPrefixTable.Columns.ID}"),
                sireFlockPrefix = cursor.getString("_SIRE_${FlockPrefixTable.Columns.PREFIX}"),
                damAnimalId = cursor.getInt(AnimalTable.Columns.DAM_ID),
                damName = cursor.getString("_DAM_${AnimalTable.Columns.NAME}"),
                damOwnerType = Owner.Type.fromId(cursor.getInt("_DAM_${OwnerUnion.Columns.TYPE}")),
                damOwnerId = cursor.getInt("_DAM_${OwnerUnion.Columns.ID}"),
                damOwnerName = cursor.getString("_DAM_${OwnerUnion.Columns.NAME}"),
                damFlockPrefixId = cursor.getInt("_DAM_${FlockPrefixTable.Columns.ID}"),
                damFlockPrefix = cursor.getString("_DAM_${FlockPrefixTable.Columns.PREFIX}")
            )
        }

        private fun animalBreedersFromCursor(cursor: Cursor): AnimalBreeders {
            return AnimalBreeders(
                animalId = cursor.getInt(AnimalTable.Columns.ID),
                breederId = cursor.getInt(AnimalRegistrationTable.Columns.BREEDER_ID),
                breederType = Breeder.Type.fromId(cursor.getInt(AnimalRegistrationTable.Columns.BREEDER_TYPE_ID)),
                breederName = cursor.getString(AnimalRegistrationTable.Columns.BREEDER_NAME),
                sireId = cursor.getInt(AnimalTable.Columns.SIRE_ID),
                sireBreederId = cursor.getInt("_SIRE_${AnimalRegistrationTable.Columns.BREEDER_ID}"),
                sireBreederType = Breeder.Type.fromId(cursor.getInt("_SIRE_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID}")),
                sireBreederName = cursor.getString("_SIRE_${AnimalRegistrationTable.Columns.BREEDER_NAME}"),
                damId = cursor.getInt(AnimalTable.Columns.DAM_ID),
                damBreederId = cursor.getInt("_DAM_${AnimalRegistrationTable.Columns.BREEDER_ID}"),
                damBreederType = Breeder.Type.fromId(cursor.getInt("_DAM_${AnimalRegistrationTable.Columns.BREEDER_TYPE_ID}")),
                damBreederName = cursor.getString("_DAM_${AnimalRegistrationTable.Columns.BREEDER_NAME}"),
            )
        }

        private fun animalEvaluationFromCursor(cursor: Cursor): AnimalEvaluation {

            val entries = mutableListOf<AnimalEvaluation.Entry?>()

            fun captureScoredTraitFor(traitNumber: Int, cursor: Cursor): AnimalEvaluation.ScoreEntry? {
                val traitId = cursor.getInt("trait_${traitNumber}_id")
                    .takeIf { it != 0 } ?: return null
                val traitName = cursor.getOptString("trait_${traitNumber}_name")
                    ?: "Unknown Trait: $traitId"
                val traitScore = cursor.getInt("trait_${traitNumber}_score")
                return AnimalEvaluation.ScoreEntry(traitId, traitName, traitScore)
            }

            fun captureUnitsTraitFor(traitNumber: Int, cursor: Cursor): AnimalEvaluation.UnitsEntry? {
                val traitId = cursor.getInt("trait_${traitNumber}_id")
                    .takeIf { it != 0 } ?: return null
                val traitName = cursor.getOptString("trait_${traitNumber}_name")
                    ?: "Unknown Trait: $traitId"
                val traitScore = cursor.getFloat("trait_${traitNumber}_score")
                val unitsId = cursor.getInt("trait_${traitNumber}_units_id")
                val unitsAbbr = cursor.getOptString("trait_${traitNumber}_units_abbrev")
                    ?: "???:$unitsId"
                return AnimalEvaluation.UnitsEntry(traitId, traitName, traitScore, unitsId, unitsAbbr)
            }

            fun captureOptionTraitFor(traitNumber: Int, cursor: Cursor): AnimalEvaluation.OptionEntry? {
                val traitId = cursor.getInt("trait_${traitNumber}_id")
                    .takeIf { it != 0 } ?: return null
                val traitName = cursor.getOptString("trait_${traitNumber}_name")
                    ?: "Unknown Trait: $traitId"
                val optionId = cursor.getInt("trait_${traitNumber}_option_id")
                val optionName = cursor.getOptString("trait_${traitNumber}_option_name")
                    ?: "Unknown Option: $optionId"
                return AnimalEvaluation.OptionEntry(traitId, traitName, optionId, optionName)
            }

            for (traitNumber: Int in 1..10) {
                entries.add(captureScoredTraitFor(traitNumber, cursor))
            }
            for (traitNumber: Int in 11..15) {
                entries.add(captureUnitsTraitFor(traitNumber, cursor))
            }
            for (traitNumber: Int in 16..20) {
                entries.add(captureOptionTraitFor(traitNumber, cursor))
            }

            return AnimalEvaluation(
                id = cursor.getInt(AnimalEvaluationTable.Columns.ID),
                animalId = cursor.getInt(AnimalEvaluationTable.Columns.ANIMAL_ID),
                traits = entries.filterNotNull(),
                rank = cursor.getInt(AnimalEvaluationTable.Columns.ANIMAL_RANK),
                numberRanked = cursor.getInt(AnimalEvaluationTable.Columns.NUMBER_RANKED),
                evalDate = cursor.getLocalDate(AnimalEvaluationTable.Columns.EVAL_DATE),
                evalTime = cursor.getLocalTime(AnimalEvaluationTable.Columns.EVAL_TIME)
            )
        }

        private fun animalAlertFromCursor(cursor: Cursor): AnimalAlert {
            val id = cursor.getInt(AnimalAlertTable.Columns.ID)
            val animalId = cursor.getInt(AnimalAlertTable.Columns.ANIMAL_ID)
            val alertDate = cursor.getLocalDate(AnimalAlertTable.Columns.ALERT_DATE)
            val alertTime = cursor.getLocalTime(AnimalAlertTable.Columns.ALERT_TIME)
            val alertContent = cursor.getString(AnimalAlertTable.Columns.ALERT_CONTENT)
            return when (val alertTypeId = cursor.getInt(AnimalAlertTable.Columns.ALERT_TYPE_ID)) {
                AnimalAlert.Type.USER_DEFINED.typeId -> {
                    UserDefinedAlert(
                        id = id,
                        animalId = animalId,
                        eventDate = alertDate,
                        eventTime = alertTime,
                        content = alertContent
                    )
                }
                AnimalAlert.Type.DRUG_WITHDRAWAL.typeId -> {
                    DrugWithdrawalAlert(
                        id = id,
                        animalId = animalId,
                        eventDate = alertDate,
                        eventTime = alertTime,
                        drugWithdrawal = Json.decodeFromString(alertContent)
                    )
                }
                AnimalAlert.Type.EVALUATION_SUMMARY.typeId -> {
                    EvaluationSummaryAlert(
                        id = id,
                        animalId = animalId,
                        eventDate = alertDate,
                        eventTime = alertTime,
                        evaluationSummary = Json.decodeFromString(alertContent)
                    )
                }
                else -> throw IllegalStateException("Unknown alert type id: $alertTypeId")
            }
        }

        private fun weanFromDamIdFromCursor(cursor: Cursor): Int {
            return cursor.getOptInt(AnimalTable.Columns.DAM_ID) ?: 0
        }
    }
}
