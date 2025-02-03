package com.weyr_associates.animaltrakkerfarmmobile.app.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalAlert
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBreeders
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalDetails
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalDrugEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalEvaluation
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalGeneticCharacteristics
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalLifetime
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalName
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalNote
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalParentage
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalRearing
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalWeight
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugWithdrawal
import com.weyr_associates.animaltrakkerfarmmobile.model.EvaluationSummary
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.FemaleBreedingHistoryEntry
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTestEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.UnitOfMeasure
import java.time.LocalDate
import java.time.LocalDateTime

interface AnimalRepository {
    suspend fun searchAnimalsByIdType(
        partialId: String,
        idTypeId: EntityId,
        speciesId: EntityId,
        sexStandard: SexStandard? = null
    ): List<AnimalBasicInfo>

    suspend fun searchAnimalsByName(
        partialName: String,
        speciesId: EntityId,
        sexStandard: SexStandard? = null
    ): List<AnimalBasicInfo>

    suspend fun queryAnimalName(animalId: EntityId): AnimalName?

    suspend fun queryAnimalBasicInfoByAnimalId(animalId: EntityId): AnimalBasicInfo?

    suspend fun queryAnimalBasicInfoByEID(eidNumber: String): AnimalBasicInfo?

    suspend fun queryAnimalDetailsByAnimalId(animalId: EntityId): AnimalDetails?

    suspend fun queryAnimalSpecies(animalId: EntityId): EntityId?

    suspend fun queryEIDExistence(eidNumber: String): Boolean

    suspend fun queryEIDExistenceForUpdate(idToUpdate: EntityId, eidNumber: String): Boolean

    suspend fun queryAnimalCurrentPremise(animalId: EntityId): EntityId

    suspend fun queryAnimalLifetime(animalId: EntityId): AnimalLifetime?

    suspend fun queryAnimalRearing(animalId: EntityId): AnimalRearing?

    suspend fun queryAnimalParentage(animalId: EntityId): AnimalParentage?

    suspend fun queryAnimalBreeders(animalId: EntityId): AnimalBreeders?

    suspend fun queryAnimalLastEvaluationWeight(animalId: EntityId): AnimalWeight?

    suspend fun queryAnimalNoteHistory(animalId: EntityId): List<AnimalNote>

    suspend fun queryAnimalDrugHistory(animalId: EntityId): List<AnimalDrugEvent>

    suspend fun queryAnimalTissueSampleHistory(animalId: EntityId): List<TissueSampleEvent>

    suspend fun queryAnimalTissueTestHistory(animalId: EntityId): List<TissueTestEvent>

    suspend fun queryAnimalEvaluationHistory(animalId: EntityId): List<AnimalEvaluation>

    suspend fun queryAnimalAlerts(animalId: EntityId): List<AnimalAlert>

    suspend fun queryGeneticCharacteristics(animalId: EntityId): AnimalGeneticCharacteristics

    suspend fun queryFemaleBreedingHistory(animalId: EntityId): List<FemaleBreedingHistoryEntry>

    suspend fun addAnimal(
        animalName: String,
        breedId: EntityId,
        sexId: EntityId,
        birthDate: LocalDate,
        birthTypeId: EntityId,
        rearTypeId: EntityId,
        ownerId: EntityId,
        ownerType: Owner.Type,
        ownerPremiseId: EntityId,
        breederId: EntityId,
        breederTypeCode: Int,
        timeStampOn: LocalDateTime
    ): EntityId

    suspend fun addNotesToAnimal(
        animalId: EntityId,
        customNote: String?,
        predefinedNoteIds: List<EntityId>,
        timeStamp: LocalDateTime
    )

    suspend fun addAlertForAnimal(
        animalId: EntityId,
        alert: String,
        timeStamp: LocalDateTime
    )

    suspend fun addDrugWithdrawalAlertForAnimal(
        animalId: EntityId,
        drugWithdrawal: DrugWithdrawal,
        timeStamp: LocalDateTime
    )

    suspend fun addEvaluationSummaryAlertForAnimal(
        animalId: EntityId,
        evaluationSummary: EvaluationSummary,
        timeStamp: LocalDateTime
    )

    suspend fun addIdToAnimal(
        animalId: EntityId,
        idTypeId: EntityId,
        idColorId: EntityId,
        idLocationId: EntityId,
        idNumber: String,
        isOfficial: Boolean,
        timeStampOn: LocalDateTime
    ): EntityId

    suspend fun updateIdOnAnimal(
        id: EntityId,
        typeId: EntityId,
        colorId: EntityId,
        locationId: EntityId,
        number: String,
        timeStamp: LocalDateTime
    ): Boolean

    suspend fun removeIdFromAnimal(
        id: EntityId,
        removeReasonId: EntityId,
        timeStamp: LocalDateTime
    ): Boolean

    suspend fun addEvaluationForAnimal(
        animalId: EntityId,
        ageInDays: Long,
        timeStamp: LocalDateTime,
        trait01Id: EntityId,
        trait01Score: Int,
        trait02Id: EntityId,
        trait02Score: Int,
        trait03Id: EntityId,
        trait03Score: Int,
        trait04Id: EntityId,
        trait04Score: Int,
        trait05Id: EntityId,
        trait05Score: Int,
        trait06Id: EntityId,
        trait06Score: Int,
        trait07Id: EntityId,
        trait07Score: Int,
        trait08Id: EntityId,
        trait08Score: Int,
        trait09Id: EntityId,
        trait09Score: Int,
        trait10Id: EntityId,
        trait10Score: Int,
        trait11Id: EntityId,
        trait11Score: Float,
        trait11UnitsId: EntityId,
        trait12Id: EntityId,
        trait12Score: Float,
        trait12UnitsId: EntityId,
        trait13Id: EntityId,
        trait13Score: Float,
        trait13UnitsId: EntityId,
        trait14Id: EntityId,
        trait14Score: Float,
        trait14UnitsId: EntityId,
        trait15Id: EntityId,
        trait15Score: Float,
        trait15UnitsId: EntityId,
        trait16Id: EntityId,
        trait16OptionId: EntityId,
        trait17Id: EntityId,
        trait17OptionId: EntityId,
        trait18Id: EntityId,
        trait18OptionId: EntityId,
        trait19Id: EntityId,
        trait19OptionId: EntityId,
        trait20Id: EntityId,
        trait20OptionId: EntityId
    ): EntityId

    suspend fun addTissueTestForAnimal(
        animalId: EntityId,
        tissueSampleTypeId: EntityId,
        tissueSampleContainerTypeId: EntityId,
        tissueSampleContainerId: String,
        tissueSampleContainerExpDate: String,
        tissueTestId: EntityId,
        laboratoryId: EntityId,
        timeStampOn: LocalDateTime
    ): EntityId

    suspend fun markAnimalDeceased(
        animalId: EntityId,
        deathReasonId: EntityId,
        deathDate: LocalDate,
        timeStamp: LocalDateTime
    )

    suspend fun recordAnimalWeight(
        animalId: EntityId,
        weight: Float,
        weightUnits: UnitOfMeasure,
        ageInDays: Long,
        timeStamp: LocalDateTime
    )

    suspend fun recordDrugAdministeredToAnimal(
        animalId: EntityId,
        drugLotId: EntityId,
        drugLocationId: EntityId,
        drugDosage: String,
        offLabelDrugDoseId: EntityId?,
        timeStamp: LocalDateTime
    )

    suspend fun recordAnimalWeaned(
        animalId: EntityId,
        timeStamp: LocalDateTime
    )
}
