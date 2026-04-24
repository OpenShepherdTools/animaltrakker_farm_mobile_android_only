package com.weyr_associates.animaltrakkerfarmmobile.app.animal.details.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.AnimalRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.OwnerRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.SexRepository
import com.weyr_associates.animaltrakkerfarmmobile.model.Animal
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBreed
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalOwnership
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalParentage
import com.weyr_associates.animaltrakkerfarmmobile.model.BreedPart
import com.weyr_associates.animaltrakkerfarmmobile.model.Breeder
import com.weyr_associates.animaltrakkerfarmmobile.model.BreederInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.OwnerId
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex
import com.weyr_associates.animaltrakkerfarmmobile.model.Species
import com.weyr_associates.animaltrakkerfarmmobile.model.TransferReason
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.time.LocalDate
import java.time.LocalDateTime

class EditAnimalDetailsViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val animalRepository: AnimalRepository,
    private val sexRepository: SexRepository,
    private val ownerRepository: OwnerRepository
) : ViewModel() {

    // region Events

    sealed interface Event
    data object SaveSucceeded : Event
    data class SaveFailed(val errors: List<String>) : Event
    data object EditsDiscarded : Event
    data class ConfirmSaveWithWarnings(val warnings: List<SaveWarning>) : Event
    data object ConfirmSaveWithBreedPropagation : Event

    sealed interface BirthDateWarning {
        data object OutsideDamGestation : BirthDateWarning
        data object OutsideDamLifetime : BirthDateWarning
        data object OutsideSireLifetime : BirthDateWarning
    }

    sealed interface SaveWarning {
        data object BreedMismatchesParents : SaveWarning
        data class BirthDate(val warning: BirthDateWarning) : SaveWarning
    }

    sealed interface ValidationWarning : Event {
        data class SireBirthDateAfterOffspring(val sireName: String) : ValidationWarning
        data class DamBirthDateAfterOffspring(val damName: String) : ValidationWarning
    }

    private val _eventsChannel = Channel<Event>()
    val events = _eventsChannel.receiveAsFlow()

    // endregion

    // region State

    data class OriginalValues(
        val details: AnimalBasicInfo,
        val breedInfo: List<AnimalBreed>,
        val breederInfo: BreederInfo?,
        val isRegistered: Boolean,
        val ownership: AnimalOwnership?,
        val sireId: EntityId?,
        val damId: EntityId?
    )

    sealed interface LoadState {
        data object Loading : LoadState
        data object NotFound : LoadState
        data class Loaded(val original: OriginalValues) : LoadState
    }

    data class BreedEntry(
        val rowId: Long,
        val breedId: EntityId,
        val breedName: String,
        val percentage: Float,
        val minimumPercentage: Float = 0f
    )

    private val _loadState = MutableStateFlow<LoadState>(LoadState.Loading)
    val loadState = _loadState.asStateFlow()

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    fun updateName(value: String) { _name.update { value } }

    private val _nameAlreadyTaken = MutableStateFlow(false)
    val nameAlreadyTaken = _nameAlreadyTaken.asStateFlow()

    private val _selectedSex = MutableStateFlow<Sex?>(null)
    val selectedSex = _selectedSex.asStateFlow()

    private val _birthDate = MutableStateFlow<LocalDate?>(null)
    val birthDate = _birthDate.asStateFlow()

    private val _sireId = MutableStateFlow<EntityId?>(null)
    val sireId = _sireId.asStateFlow()

    private val _sireName = MutableStateFlow<String?>(null)
    val sireName = _sireName.asStateFlow()

    private val _damId = MutableStateFlow<EntityId?>(null)
    val damId = _damId.asStateFlow()

    private val _damName = MutableStateFlow<String?>(null)
    val damName = _damName.asStateFlow()

    private val _breedEntries = MutableStateFlow<List<BreedEntry>>(emptyList())
    val breedEntries = _breedEntries.asStateFlow()

    private val _sireBreeds = MutableStateFlow<List<AnimalBreed>>(emptyList())
    private val _damBreeds = MutableStateFlow<List<AnimalBreed>>(emptyList())

    val inferredBreeds: StateFlow<List<AnimalBreed>> = combine(
        _sireBreeds, _damBreeds, ::deriveInferredBreeds
    ).stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val breedMismatchesParents: StateFlow<Boolean> = combine(
        _breedEntries, inferredBreeds
    ) { entries, inferred ->
        !breedEntriesMatchInferred(entries, inferred)
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val breedLocked: StateFlow<Boolean> = combine(
        _sireBreeds, _damBreeds, breedMismatchesParents
    ) { sire, dam, mismatch ->
        sire.isNotEmpty() && dam.isNotEmpty() && !mismatch
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val breedWarningVisible: StateFlow<Boolean> = combine(
        _sireBreeds, _damBreeds, breedMismatchesParents
    ) { sire, dam, mismatch ->
        (sire.isNotEmpty() || dam.isNotEmpty()) && mismatch
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val _allowedSexes = MutableStateFlow<List<Sex>>(emptyList())
    val allowedSexes = _allowedSexes.asStateFlow()

    private val _sexRestricted = MutableStateFlow(false)
    val sexRestricted = _sexRestricted.asStateFlow()

    private val _breederInfo = MutableStateFlow<BreederInfo?>(null)
    val breederInfo = _breederInfo.asStateFlow()

    val breederLockedByRegistration: StateFlow<Boolean> = _loadState.map { state ->
        (state as? LoadState.Loaded)?.original?.isRegistered == true
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val _birthDateWarnings = MutableStateFlow<Set<BirthDateWarning>>(emptySet())
    val birthDateWarnings = _birthDateWarnings.asStateFlow()

    val saveWarnings: StateFlow<List<SaveWarning>> = combine(
        breedMismatchesParents, _birthDateWarnings
    ) { breedMismatch, birthWarnings ->
        buildList {
            if (breedMismatch) add(SaveWarning.BreedMismatchesParents)
            birthWarnings.forEach { add(SaveWarning.BirthDate(it)) }
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _currentOwnership = MutableStateFlow<AnimalOwnership?>(null)
    val currentOwnership = _currentOwnership.asStateFlow()

    private val _selectedOwner = MutableStateFlow<Owner?>(null)
    val selectedOwner = _selectedOwner.asStateFlow()

    val breedPercentageOverflow: StateFlow<Boolean> = _breedEntries.map { entries ->
        entries.sumOf { it.percentage.toDouble() } > 100.0
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val basicFieldsValid = combine(
        _name, _nameAlreadyTaken, _selectedSex, _birthDate
    ) { name, nameTaken, sex, birthDate ->
        name.isNotBlank() && !nameTaken && sex != null && birthDate != null
    }

    private val basicFieldsDirty: Flow<Boolean> = combine(
        _loadState, _name, _selectedSex, _birthDate
    ) { state, name, sex, birthDate ->
        val loaded = state as? LoadState.Loaded ?: return@combine false
        val details = loaded.original.details
        name != details.name || sex?.id != details.sexId || birthDate != details.birthDate
    }

    private val parentsDirty: Flow<Boolean> = combine(
        _loadState, _sireId, _damId
    ) { state, sireId, damId ->
        val loaded = state as? LoadState.Loaded ?: return@combine false
        sireId != loaded.original.sireId || damId != loaded.original.damId
    }

    private val breedsDirty: Flow<Boolean> = combine(
        _loadState, _breedEntries
    ) { state, entries ->
        val loaded = state as? LoadState.Loaded ?: return@combine false
        !breedEntriesMatchOriginal(entries, loaded.original.breedInfo)
    }

    private val breederDirty: Flow<Boolean> = combine(
        _loadState, _breederInfo
    ) { state, info ->
        val loaded = state as? LoadState.Loaded ?: return@combine false
        info != loaded.original.breederInfo
    }

    private val ownerDirty: Flow<Boolean> = combine(
        _loadState, _selectedOwner
    ) { state, owner ->
        val loaded = state as? LoadState.Loaded ?: return@combine false
        owner != null && (
            loaded.original.ownership == null ||
                owner.id != loaded.original.ownership.ownerId ||
                owner.type != loaded.original.ownership.ownerType
            )
    }

    val isDirty: StateFlow<Boolean> = combine(
        basicFieldsDirty, parentsDirty, breedsDirty, breederDirty, ownerDirty
    ) { basic, parents, breeds, breeder, owner ->
        basic || parents || breeds || breeder || owner
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val canSave = combine(
        basicFieldsValid, isDirty, breedPercentageOverflow
    ) { fieldsValid, dirty, overflow ->
        fieldsValid && dirty && !overflow
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private var nextBreedRowId = 0L
    private var speciesInfo: Species? = null
    private var loadedOwner: Owner? = null

    val animalId: EntityId by lazy {
        requireNotNull(savedStateHandle.get<EntityId>(EditAnimalDetails.EXTRA_ANIMAL_ID))
    }

    // endregion

    init {
        loadAnimalDetails()
        observeNameUniqueness()
    }

    // region Name validation

    private fun observeNameUniqueness() {
        viewModelScope.launch {
            _name.debounce(300L).collectLatest { currentName ->
                if (currentName.isBlank()) {
                    _nameAlreadyTaken.update { false }
                    return@collectLatest
                }
                val loaded = _loadState.value as? LoadState.Loaded
                if (loaded != null && currentName == loaded.original.details.name) {
                    _nameAlreadyTaken.update { false }
                    return@collectLatest
                }
                val exists = withContext(Dispatchers.IO) {
                    animalRepository.queryAnimalNameExists(currentName, animalId)
                }
                _nameAlreadyTaken.update { exists }
            }
        }
    }

    // endregion

    // region Load

    private fun loadAnimalDetails() {
        viewModelScope.launch {
            val details = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalBasicInfoByAnimalId(animalId)
            }
            if (details == null) {
                _loadState.update { LoadState.NotFound }
                return@launch
            }

            val breedInfo = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalBreedInfo(animalId)
            }
            val breeders = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalBreeders(animalId)
            }
            val isRegistered = animalRepository.isAnimalRegistered(animalId)
            val ownership = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalCurrentOwnership(animalId)
            }
            val parentage = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalParentage(animalId)
            }

            val originalSireId = parentage?.sireInfo?.animalId
            val originalDamId = parentage?.damInfo?.animalId
            val breederInfo = breeders?.animalBreederInfo

            val original = OriginalValues(
                details = details,
                breedInfo = breedInfo,
                breederInfo = breederInfo,
                isRegistered = isRegistered,
                ownership = ownership,
                sireId = originalSireId,
                damId = originalDamId
            )

            populateFromOriginal(original, parentage)
            loadSexConstraints(details.speciesId)

            _loadState.update { LoadState.Loaded(original) }
        }
    }

    private suspend fun populateFromOriginal(
        original: OriginalValues,
        parentage: AnimalParentage?
    ) {
        val details = original.details
        _name.update { details.name }
        _birthDate.update { details.birthDate }
        _breederInfo.update { original.breederInfo }
        _currentOwnership.update { original.ownership }

        loadedOwner = original.ownership?.let { ownership ->
            withContext(Dispatchers.IO) {
                ownerRepository.queryOwner(OwnerId(ownership.ownerId, ownership.ownerType))
            }
        }
        _selectedOwner.update { loadedOwner }

        speciesInfo = withContext(Dispatchers.IO) {
            animalRepository.queryAnimalSpecies(animalId)
        }

        val sexes = withContext(Dispatchers.IO) {
            sexRepository.querySexesForSpeciesId(details.speciesId)
        }
        _selectedSex.update { sexes.firstOrNull { it.id == details.sexId } }

        parentage?.sireInfo?.let { sire ->
            _sireId.update { sire.animalId }
            _sireName.update { sire.name }
        }
        parentage?.damInfo?.let { dam ->
            _damId.update { dam.animalId }
            _damName.update { dam.name }
        }

        _breedEntries.update {
            original.breedInfo.map { breed ->
                BreedEntry(
                    rowId = nextBreedRowId++,
                    breedId = breed.breedId,
                    breedName = breed.breedName,
                    percentage = breed.percentage
                )
            }
        }

        refreshParentBreeds()
        applyInferredMinimums()
        refreshBirthDateWarnings()
    }

    private suspend fun loadSexConstraints(speciesId: EntityId) {
        val usedAsSire = withContext(Dispatchers.IO) {
            animalRepository.queryHasBeenUsedAsSire(animalId)
        }
        val usedAsDam = withContext(Dispatchers.IO) {
            animalRepository.queryHasBeenUsedAsDam(animalId)
        }
        val allSexes = withContext(Dispatchers.IO) {
            sexRepository.querySexesForSpeciesId(speciesId)
        }

        val allowed = when {
            usedAsSire -> allSexes.filter { Sex.isMale(it.id) || Sex.isCastrate(it.id) }
            usedAsDam -> allSexes.filter { Sex.isFemale(it.id) || Sex.isSpayed(it.id) }
            else -> allSexes
        }
        _allowedSexes.update { allowed }
        _sexRestricted.update { usedAsSire || usedAsDam }
    }

    // endregion

    // region Selection handlers

    fun selectSex(sex: Sex) {
        _selectedSex.update { sex }
    }

    fun selectBirthDate(date: LocalDate) {
        _birthDate.update { date }
        viewModelScope.launch { refreshBirthDateWarnings() }
    }

    fun selectSire(sireAnimalId: EntityId) {
        if (_loadState.value !is LoadState.Loaded) return
        viewModelScope.launch {
            _sireId.update { sireAnimalId }
            val name = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalName(sireAnimalId)
            }
            _sireName.update { name?.name }
            refreshParentBreeds()
            replaceEntriesWithInferred()
            refreshBirthDateWarnings()
        }
    }

    fun selectDam(damAnimalId: EntityId) {
        if (_loadState.value !is LoadState.Loaded) return
        viewModelScope.launch {
            _damId.update { damAnimalId }
            val name = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalName(damAnimalId)
            }
            _damName.update { name?.name }
            refreshParentBreeds()
            replaceEntriesWithInferred()
            refreshBirthDateWarnings()
        }
    }

    fun selectBreeder(breeder: Breeder) {
        if (breederLockedByRegistration.value) return
        _breederInfo.update {
            BreederInfo(
                animalId = animalId,
                breederId = breeder.id,
                breederType = breeder.type,
                breederName = breeder.name
            )
        }
    }

    fun selectOwner(owner: Owner) {
        _selectedOwner.update { owner }
    }

    // endregion

    // region Breed entry management

    fun addBreedEntry(breedId: EntityId, breedName: String, percentage: Float) {
        val min = inferredBreeds.value.firstOrNull { it.breedId == breedId }?.percentage ?: 0f
        _breedEntries.update { entries ->
            if (entries.any { it.breedId == breedId }) return
            entries + BreedEntry(
                rowId = nextBreedRowId++,
                breedId = breedId,
                breedName = breedName,
                percentage = maxOf(percentage, min),
                minimumPercentage = min
            )
        }
    }

    fun removeBreedEntry(rowId: Long) {
        _breedEntries.update { entries ->
            val target = entries.firstOrNull { it.rowId == rowId } ?: return@update entries
            if (target.minimumPercentage > 0f) return@update entries
            entries.filter { it.rowId != rowId }
        }
    }

    fun replaceBreedEntry(rowId: Long, breedId: EntityId, breedName: String) {
        _breedEntries.update { entries ->
            val target = entries.firstOrNull { it.rowId == rowId } ?: return@update entries
            if (target.minimumPercentage > 0f) return@update entries
            if (entries.any { it.rowId != rowId && it.breedId == breedId }) return
            entries.map { entry ->
                if (entry.rowId == rowId) entry.copy(breedId = breedId, breedName = breedName)
                else entry
            }
        }
    }

    fun updateBreedPercentage(rowId: Long, percentage: Float) {
        _breedEntries.update { entries ->
            entries.map { entry ->
                if (entry.rowId == rowId) {
                    val clamped = maxOf(percentage, entry.minimumPercentage)
                    entry.copy(percentage = clamped)
                } else entry
            }
        }
    }

    val excludedBreedIds: Set<EntityId>
        get() = _breedEntries.value.map { it.breedId }.toSet()

    // endregion

    // region Inferred breeds & lock state

    private suspend fun refreshParentBreeds() {
        val sireId = _sireId.value
        val damId = _damId.value
        val sireBreeds = if (sireId != null && !Animal.isUnknownAnimal(sireId)) {
            withContext(Dispatchers.IO) { animalRepository.queryAnimalBreedInfo(sireId) }
        } else emptyList()
        val damBreeds = if (damId != null && !Animal.isUnknownAnimal(damId)) {
            withContext(Dispatchers.IO) { animalRepository.queryAnimalBreedInfo(damId) }
        } else emptyList()
        _sireBreeds.update { sireBreeds }
        _damBreeds.update { damBreeds }
    }

    private fun deriveInferredBreeds(
        sireBreeds: List<AnimalBreed>,
        damBreeds: List<AnimalBreed>
    ): List<AnimalBreed> {
        if (sireBreeds.isEmpty() && damBreeds.isEmpty()) return emptyList()
        data class Accum(val name: String, val abbreviation: String, var percentage: Float = 0f)
        val accum = LinkedHashMap<EntityId, Accum>()
        (sireBreeds + damBreeds).forEach { b ->
            val a = accum.getOrPut(b.breedId) { Accum(b.breedName, b.breedAbbreviation) }
            a.percentage += b.percentage * 0.5f
        }
        return accum.entries
            .sortedByDescending { it.value.percentage }
            .map { (id, a) ->
                AnimalBreed(
                    id = EntityId.UNKNOWN,
                    animalId = EntityId.UNKNOWN,
                    breedId = id,
                    breedName = a.name,
                    breedAbbreviation = a.abbreviation,
                    percentage = a.percentage
                )
            }
    }

    private fun breedEntriesMatchInferred(
        entries: List<BreedEntry>,
        inferred: List<AnimalBreed>
    ): Boolean {
        if (entries.size != inferred.size) return false
        val entriesRounded = entries.associate { it.breedId to roundPercentage(it.percentage) }
        val inferredRounded = inferred.associate { it.breedId to roundPercentage(it.percentage) }
        return entriesRounded == inferredRounded
    }

    private fun replaceEntriesWithInferred() {
        val inferred = inferredBreeds.value
        _breedEntries.update {
            inferred.map { b ->
                BreedEntry(
                    rowId = nextBreedRowId++,
                    breedId = b.breedId,
                    breedName = b.breedName,
                    percentage = b.percentage,
                    minimumPercentage = b.percentage
                )
            }
        }
    }

    private fun applyInferredMinimums() {
        val minMap = inferredBreeds.value.associate { it.breedId to it.percentage }
        _breedEntries.update { entries ->
            entries.map { entry ->
                val newMin = minMap[entry.breedId] ?: 0f
                if (newMin == entry.minimumPercentage) entry
                else entry.copy(minimumPercentage = newMin)
            }
        }
    }

    fun syncBreedsToInferred() {
        replaceEntriesWithInferred()
    }

    // endregion

    // region Save

    fun save() {
        if (_loadState.value !is LoadState.Loaded) return
        if (!canSave.value) return
        val warnings = saveWarnings.value
        if (warnings.isNotEmpty()) {
            viewModelScope.launch {
                _eventsChannel.send(ConfirmSaveWithWarnings(warnings))
            }
        } else {
            proceedToPropagationCheck()
        }
    }

    fun confirmSave() {
        if (_loadState.value !is LoadState.Loaded) return
        if (!canSave.value) return
        proceedToPropagationCheck()
    }

    fun confirmSaveWithBreedPropagation() {
        if (_loadState.value !is LoadState.Loaded) return
        if (!canSave.value) return
        executeSaveFlow()
    }

    private fun proceedToPropagationCheck() {
        val loaded = _loadState.value as? LoadState.Loaded ?: return
        if (wouldPropagateBreedToDescendants(loaded.original)) {
            viewModelScope.launch {
                _eventsChannel.send(ConfirmSaveWithBreedPropagation)
            }
        } else {
            executeSaveFlow()
        }
    }

    private fun wouldPropagateBreedToDescendants(original: OriginalValues): Boolean {
        val parentChanged = _sireId.value != original.sireId || _damId.value != original.damId
        val breedChanged = hasBreedsChanged(original.breedInfo)
        return parentChanged || breedChanged
    }

    private fun executeSaveFlow() {
        val loaded = _loadState.value as? LoadState.Loaded ?: return
        viewModelScope.launch {
            val errors = executeSave(loaded.original)
            if (errors.isEmpty()) {
                _eventsChannel.send(SaveSucceeded)
            } else {
                _eventsChannel.send(SaveFailed(errors))
            }
        }
    }

    private suspend fun executeSave(original: OriginalValues): List<String> {
        val timeStamp = LocalDateTime.now()
        val errors = mutableListOf<String>()

        withContext(Dispatchers.IO) {
            // Name
            val newName = _name.value
            if (newName != original.details.name) {
                try {
                    animalRepository.updateAnimalName(animalId, newName, timeStamp)
                } catch (e: Exception) {
                    errors.add("Failed to update name: ${e.message}")
                }
            }

            // Sex
            val newSex = _selectedSex.value
            if (newSex != null && newSex.id != original.details.sexId) {
                try {
                    animalRepository.updateAnimalSex(animalId, newSex.id, timeStamp)
                } catch (e: Exception) {
                    errors.add("Failed to update sex: ${e.message}")
                }
            }

            // Birth date
            val newBirthDate = _birthDate.value
            if (newBirthDate != null && newBirthDate != original.details.birthDate) {
                try {
                    animalRepository.updateAnimalBirthDate(animalId, newBirthDate, timeStamp)
                } catch (e: Exception) {
                    errors.add("Failed to update birth date: ${e.message}")
                }
                checkParentDateWarnings(newBirthDate)
            }

            // Sire
            val newSireId = _sireId.value
            if (newSireId != null && newSireId != original.sireId) {
                try {
                    animalRepository.updateAnimalSire(animalId, newSireId, timeStamp)
                } catch (e: Exception) {
                    errors.add("Failed to update sire: ${e.message}")
                }
            }

            // Dam
            val newDamId = _damId.value
            if (newDamId != null && newDamId != original.damId) {
                try {
                    animalRepository.updateAnimalDam(animalId, newDamId, timeStamp)
                } catch (e: Exception) {
                    errors.add("Failed to update dam: ${e.message}")
                }
            }

            // Breed
            val breedChanged = hasBreedsChanged(original.breedInfo)
            if (breedChanged) {
                try {
                    val breedParts = _breedEntries.value.map {
                        BreedPart(it.breedId, it.percentage)
                    }
                    animalRepository.updateAnimalBreedInfo(animalId, breedParts, timeStamp)
                } catch (e: Exception) {
                    errors.add("Failed to update breed info: ${e.message}")
                }
            }

            // Propagate breed to descendants if breed, sire, or dam changed
            val parentChanged = newSireId != original.sireId || newDamId != original.damId
            if (breedChanged || parentChanged) {
                try {
                    animalRepository.propagateBreedThroughDescendants(animalId, timeStamp)
                } catch (e: Exception) {
                    errors.add("Failed to propagate breed to descendants: ${e.message}")
                }
            }

            // Breeder
            val newBreeder = _breederInfo.value
            if (newBreeder != null && newBreeder != original.breederInfo) {
                try {
                    animalRepository.updateAnimalBreeder(
                        animalId, newBreeder.breederId, newBreeder.breederType, timeStamp
                    )
                } catch (e: Exception) {
                    errors.add("Failed to update breeder: ${e.message}")
                }
            }

            // Owner
            val newOwner = _selectedOwner.value
            if (newOwner != null) {
                val ownerChanged = original.ownership == null ||
                    newOwner.id != original.ownership.ownerId ||
                    newOwner.type != original.ownership.ownerType
                if (ownerChanged) {
                    try {
                        animalRepository.updateAnimalOwnership(
                            animalId = animalId,
                            newOwnerId = newOwner.id,
                            ownerType = newOwner.type,
                            transferReasonId = TransferReason.ID_NATURAL_ADDITION,
                            transferDate = LocalDate.now(),
                            timeStamp = timeStamp
                        )
                    } catch (e: Exception) {
                        errors.add("Failed to transfer ownership: ${e.message}")
                    }
                }
            }
        }

        return errors
    }

    private fun hasBreedsChanged(originalBreedInfo: List<AnimalBreed>): Boolean {
        val currentEntries = _breedEntries.value
        if (currentEntries.size != originalBreedInfo.size) return true
        return currentEntries.any { entry ->
            originalBreedInfo.none { orig ->
                orig.breedId == entry.breedId && orig.percentage == entry.percentage
            }
        }
    }

    private suspend fun checkParentDateWarnings(offspringBirthDate: LocalDate) {
        val sireId = _sireId.value ?: return
        val damId = _damId.value ?: return

        if (!Animal.isUnknownAnimal(sireId)) {
            val sireInfo = animalRepository.queryAnimalBasicInfoByAnimalId(sireId)
            val sireBirthDate = sireInfo?.birthDate
            if (sireBirthDate != null && sireBirthDate.isAfter(offspringBirthDate)) {
                _eventsChannel.send(
                    ValidationWarning.SireBirthDateAfterOffspring(sireInfo.name)
                )
            }
        }

        if (!Animal.isUnknownAnimal(damId)) {
            val damInfo = animalRepository.queryAnimalBasicInfoByAnimalId(damId)
            val damBirthDate = damInfo?.birthDate
            if (damBirthDate != null && damBirthDate.isAfter(offspringBirthDate)) {
                _eventsChannel.send(
                    ValidationWarning.DamBirthDateAfterOffspring(damInfo.name)
                )
            }
        }
    }

    // endregion

    // region Discard edits

    fun discardEdits() {
        val loaded = _loadState.value as? LoadState.Loaded ?: return
        val original = loaded.original
        viewModelScope.launch {
            val details = original.details
            _name.update { details.name }
            _birthDate.update { details.birthDate }
            _breederInfo.update { original.breederInfo }
            _selectedOwner.update { loadedOwner }

            val sexes = withContext(Dispatchers.IO) {
                sexRepository.querySexesForSpeciesId(details.speciesId)
            }
            _selectedSex.update { sexes.firstOrNull { it.id == details.sexId } }

            _sireId.update { original.sireId }
            _damId.update { original.damId }
            _sireName.update {
                original.sireId?.let { id ->
                    withContext(Dispatchers.IO) { animalRepository.queryAnimalName(id) }?.name
                }
            }
            _damName.update {
                original.damId?.let { id ->
                    withContext(Dispatchers.IO) { animalRepository.queryAnimalName(id) }?.name
                }
            }

            _breedEntries.update {
                original.breedInfo.map { breed ->
                    BreedEntry(
                        rowId = nextBreedRowId++,
                        breedId = breed.breedId,
                        breedName = breed.breedName,
                        percentage = breed.percentage
                    )
                }
            }
            refreshParentBreeds()
            applyInferredMinimums()
            refreshBirthDateWarnings()
            _eventsChannel.send(EditsDiscarded)
        }
    }

    private fun breedEntriesMatchOriginal(
        entries: List<BreedEntry>,
        originals: List<AnimalBreed>
    ): Boolean {
        if (entries.size != originals.size) return false
        val entriesRounded = entries.associate { it.breedId to roundPercentage(it.percentage) }
        val originalsRounded = originals.associate { it.breedId to roundPercentage(it.percentage) }
        return entriesRounded == originalsRounded
    }

    private fun roundPercentage(value: Float): Float =
        Math.round(value * 100f) / 100f

    private suspend fun refreshBirthDateWarnings() {
        val birthDate = _birthDate.value
        val species = speciesInfo
        if (birthDate == null || species == null) {
            _birthDateWarnings.update { emptySet() }
            return
        }
        val warnings = mutableSetOf<BirthDateWarning>()

        val damId = _damId.value
        if (damId != null && !Animal.isUnknownAnimal(damId)) {
            val damLifetime = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalLifetime(damId)
            }
            val damBirth = damLifetime?.birthDate
            if (damBirth != null) {
                val damEnd = damLifetime.death?.date ?: LocalDate.now()
                if (birthDate.isBefore(damBirth) || birthDate.isAfter(damEnd)) {
                    warnings.add(BirthDateWarning.OutsideDamLifetime)
                }
                val earliestOffspring = damBirth
                    .plusDays(species.earlyFemaleBreedingAgeDays.toLong())
                    .plusDays(species.earlyGestationLengthDays.toLong())
                val latestOffspring = damEnd.plusDays(species.lateGestationLengthDays.toLong())
                if (birthDate.isBefore(earliestOffspring) || birthDate.isAfter(latestOffspring)) {
                    warnings.add(BirthDateWarning.OutsideDamGestation)
                }
            }
        }

        val sireId = _sireId.value
        if (sireId != null && !Animal.isUnknownAnimal(sireId)) {
            val sireLifetime = withContext(Dispatchers.IO) {
                animalRepository.queryAnimalLifetime(sireId)
            }
            val sireBirth = sireLifetime?.birthDate
            if (sireBirth != null) {
                val conceptionStart = birthDate.minusDays(species.lateGestationLengthDays.toLong())
                val conceptionEnd = birthDate.minusDays(species.earlyGestationLengthDays.toLong())
                val sireEnd = sireLifetime.death?.date ?: LocalDate.now()
                val overlaps = !sireBirth.isAfter(conceptionEnd) && !sireEnd.isBefore(conceptionStart)
                if (!overlaps) {
                    warnings.add(BirthDateWarning.OutsideSireLifetime)
                }
            }
        }

        _birthDateWarnings.update { warnings }
    }

    // endregion
}
