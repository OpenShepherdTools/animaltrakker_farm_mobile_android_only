package com.weyr_associates.animaltrakkerfarmmobile.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import java.time.LocalDate
import java.time.LocalDateTime

interface AnimalRepository {
    suspend fun searchAnimalsByIdType(
        partialId: String,
        idTypeId: Int,
        speciesId: Int,
        sexStandard: SexStandard? = null
    ): List<AnimalBasicInfo>

    suspend fun searchAnimalsByName(
        partialName: String,
        speciesId: Int,
        sexStandard: SexStandard? = null
    ): List<AnimalBasicInfo>

    suspend fun queryAnimalByAnimalId(animalId: Int): AnimalBasicInfo?

    suspend fun queryAnimalByEID(eidNumber: String): AnimalBasicInfo?

    suspend fun queryEIDExistence(eidNumber: String): Boolean
    suspend fun queryEIDExistenceForUpdate(idToUpdate: Int, eidNumber: String): Boolean

    suspend fun addAnimal(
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
    ): Long

    suspend fun addNotesToAnimal(
        animalId: Int,
        customNote: String?,
        predefinedNoteIds: List<Int>,
        timeStamp: LocalDateTime
    )

    suspend fun addIdToAnimal(
        animalId: Long,
        idTypeId: Int,
        idColorId: Int,
        idLocationId: Int,
        idNumber: String,
        isOfficial: Boolean,
        timeStampOn: LocalDateTime
    ): Long

    suspend fun updateIdOnAnimal(
        id: Int,
        typeId: Int,
        colorId: Int,
        locationId: Int,
        number: String,
        timeStamp: LocalDateTime
    ): Boolean

    suspend fun removeIdFromAnimal(
        id: Int,
        removeReasonId: Int,
        timeStamp: LocalDateTime
    ): Boolean

    suspend fun addTissueTestForAnimal(
        animalId: Int,
        tissueSampleTypeId: Int,
        tissueSampleContainerTypeId: Int,
        tissueSampleContainerId: String,
        tissueSampleContainerExpDate: String,
        tissueTestId: Int,
        laboratoryCompanyId: Int,
        timeStampOn: LocalDateTime
    ): Long
}
