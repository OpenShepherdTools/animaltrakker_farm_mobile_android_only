package com.weyr_associates.animaltrakkerfarmmobile.app.select.animal

import com.weyr_associates.animaltrakkerfarmmobile.app.repository.AnimalRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.SexRepository
import com.weyr_associates.animaltrakkerfarmmobile.model.Animal
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.BreedPart
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard

interface SearchDataSource {
    val dataSourceName: String
    val minimumSearchTermLength: Int
    val showIdTypeFilter: Boolean

    fun resolveSpeciesId(defaultSpeciesId: EntityId): EntityId

    suspend fun search(
        searchTerm: String,
        speciesId: EntityId
    ): List<AnimalBasicInfo>?
}

class DefaultSearchDataSource(
    private val sexStandard: SexStandard?,
    private val idType: IdType,
    private val animalRepository: AnimalRepository
) : SearchDataSource {

    override val dataSourceName = "general"
    override val minimumSearchTermLength = 3
    override val showIdTypeFilter = true

    override fun resolveSpeciesId(defaultSpeciesId: EntityId) = defaultSpeciesId

    override suspend fun search(
        searchTerm: String,
        speciesId: EntityId
    ): List<AnimalBasicInfo>? {
        if (searchTerm.length < minimumSearchTermLength) return null
        return when (idType.id) {
            IdType.ID_TYPE_ID_NAME -> animalRepository.searchAnimalsByName(
                partialName = searchTerm,
                speciesId = speciesId,
                sexStandard = sexStandard
            )
            else -> animalRepository.searchAnimalsByIdType(
                partialId = searchTerm,
                idTypeId = idType.id,
                speciesId = speciesId,
                sexStandard = sexStandard
            )
        }
    }

    fun withIdType(newIdType: IdType) = DefaultSearchDataSource(sexStandard, newIdType, animalRepository)
}

class ParentSelectionSearchDataSource(
    private val parentSpeciesId: EntityId,
    private val sexStandard: SexStandard,
    private val animalRepository: AnimalRepository,
    private val sexRepository: SexRepository
) : SearchDataSource {

    override val dataSourceName = "parent"
    override val minimumSearchTermLength = 0
    override val showIdTypeFilter = false

    override fun resolveSpeciesId(defaultSpeciesId: EntityId) = parentSpeciesId

    override suspend fun search(
        searchTerm: String,
        speciesId: EntityId
    ): List<AnimalBasicInfo> {
        val results = if (searchTerm.isNotBlank()) {
            animalRepository.searchAnimalsByName(
                partialName = searchTerm,
                speciesId = speciesId,
                sexStandard = sexStandard
            )
        } else {
            animalRepository.searchAnimalsByName(
                partialName = "",
                speciesId = speciesId,
                sexStandard = sexStandard
            )
        }
        val unknownEntry = buildUnknownAnimalEntry(speciesId)
        return if (unknownEntry != null) listOf(unknownEntry) + results else results
    }

    private fun buildUnknownAnimalEntry(speciesId: EntityId): AnimalBasicInfo? {
        val unknownAnimalId = when (sexStandard) {
            SexStandard.MALE -> Animal.unknownSireIdForSpecies(speciesId)
            SexStandard.FEMALE -> Animal.unknownDamIdForSpecies(speciesId)
            else -> return null
        }
        if (!unknownAnimalId.isValid) return null
        val animalName = animalRepository.queryAnimalName(unknownAnimalId) ?: return null
        val sex = sexRepository.querySexesForSpeciesId(speciesId)
            .firstOrNull { it.standardAbbreviation == sexStandard.code }
        return AnimalBasicInfo(
            id = unknownAnimalId,
            name = animalName.name,
            flockPrefix = null,
            ownerName = null,
            speciesId = speciesId,
            speciesCommonName = "",
            breedId = EntityId.UNKNOWN,
            breedName = BreedPart.BREED_NAME_UNKNOWN,
            breedAbbreviation = BreedPart.BREED_ABBREVIATION_UNKNOWN,
            breedPercentage = 100f,
            sexId = sex?.id ?: EntityId.UNKNOWN,
            sexName = sex?.name ?: "",
            sexAbbreviation = sex?.abbreviation ?: "",
            sexStandardName = sex?.standard ?: sexStandard.name,
            sexStandardAbbreviation = sex?.standardAbbreviation ?: sexStandard.code,
            birthDate = null
        )
    }
}
