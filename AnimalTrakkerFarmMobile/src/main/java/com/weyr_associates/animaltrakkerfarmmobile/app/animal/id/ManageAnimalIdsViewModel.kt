package com.weyr_associates.animaltrakkerfarmmobile.app.animal.id

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.id.ManageAnimalIdsViewModel.AnimalInfoState.AnimalInfoLoaded
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.id.ManageAnimalIdsViewModel.ValidationError.InvalidIdCombination
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.id.ManageAnimalIdsViewModel.ValidationError.InvalidIdNumberFormat
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.takeAs
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor
import com.weyr_associates.animaltrakkerfarmmobile.model.IdLocation
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.repository.AnimalRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class ManageAnimalIdsViewModel(
    private val animalRepo: AnimalRepository,
    private val idValidations: IdValidations,
    private val autoUpdateTrichId: AutoIncrementNextTrichIdFeature
) : ViewModel() {

    sealed interface Event

    data class AnimalAlert(
        val alertText: String
    ) : Event

    data class PromptForEIDUsage(val eidNumber: String) : Event

    data object IdNumberChanged : Event
    data object IdAdditionFailed : Event
    data object IdRemovalFailed : Event

    sealed interface ValidationError : Event {
        data object IdEntryRequired : ValidationError
        data object PartialIdEntry : ValidationError

        data class InvalidIdNumberFormat(
            val idEntry: IdEntry
        ) : ValidationError

        data class InvalidIdCombination(
            val error: IdsValidationError
        ) : ValidationError
    }

    sealed interface Lookup {
        data class ByAnimalId(val animalId: Int) : Lookup
        data class ByScannedEID(val scannedEID: String) : Lookup
    }

    sealed interface AnimalInfoState {
        data object Initial : AnimalInfoState
        data class AnimalInfoLoaded(
            val animalBasicInfo: AnimalBasicInfo,
            val scannedEID: String?) : AnimalInfoState
        data class AnimalInfoNotFound(val lookup: Lookup) : AnimalInfoState
    }

    data object ResetAnimalInfo

    private val _idNumber = MutableStateFlow("")
    var idNumber: String
        get() = _idNumber.value
        set(value) {
            _idNumber.update { value }
        }

    private val _selectedIdType = MutableStateFlow<IdType?>(null)
    val selectedIdType = _selectedIdType.asStateFlow()

    private val _selectIdLocation = MutableStateFlow<IdLocation?>(null)
    val selectedIdLocation = _selectIdLocation.asStateFlow()

    private val _selectedIdColor = MutableStateFlow<IdColor?>(null)
    val selectedIdColor = _selectedIdColor.asStateFlow()

    private val onLookupAnimalChannel = Channel<Lookup>()
    private val onResetAnimalChannel = Channel<ResetAnimalInfo>()

    val animalInfoState: StateFlow<AnimalInfoState> = merge(
        onLookupAnimalChannel.receiveAsFlow(),
        onResetAnimalChannel.receiveAsFlow()
    ).mapLatest { lookup ->
        when (lookup) {
            is Lookup -> {
                val (animalInfo, scannedEID) = when (lookup) {
                    is Lookup.ByAnimalId -> {
                        Pair(animalRepo.queryAnimalByAnimalId(lookup.animalId), null)
                    }
                    is Lookup.ByScannedEID -> {
                        Pair(animalRepo.queryAnimalByEID(lookup.scannedEID), lookup.scannedEID)
                    }
                }
                animalInfo?.let {
                    AnimalInfoLoaded(
                        it,
                        scannedEID
                    )
                } ?: AnimalInfoState.AnimalInfoNotFound(lookup)
            }
            else -> AnimalInfoState.Initial
        }
    }.onEach {
        it.takeAs<AnimalInfoLoaded>()?.animalBasicInfo?.alert?.let { alertText ->
            if (alertText.isNotBlank()) { _eventChannel.send(AnimalAlert(alertText)) }
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, AnimalInfoState.Initial)

    val canClearData: StateFlow<Boolean> = combine(
        _idNumber,
        _selectedIdType,
        _selectedIdColor,
        _selectIdLocation
    ) { idNumber, idType, idColor, idLocation ->
        idNumber.isNotEmpty() || idType != null || idColor != null || idLocation != null
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val canAddId: StateFlow<Boolean> = combine(
        animalInfoState,
        _idNumber,
        _selectedIdType,
        _selectedIdColor,
        _selectIdLocation
    ) { animalInfoState, idNumber, idType, idColor, idLocation ->
        animalInfoState is AnimalInfoLoaded &&
        idValidations.checkIdInputCompleteness(
            IdInput(idNumber, idType, idColor, idLocation)
        ) == IdInputCompleteness.COMPLETE
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val _eventChannel = Channel<Event>()
    val events = _eventChannel.receiveAsFlow()

    init {
        viewModelScope.launch {
            autoUpdateTrichId.configureFromSettings()
        }
        viewModelScope.launch {
            selectedIdType.collectLatest { idType ->
                if (idType != null && autoUpdateTrichId.shouldAutoPopulateTrichNumber(idType)) {
                    idNumber = autoUpdateTrichId.nextTrichNumber.toString()
                    _eventChannel.send(IdNumberChanged)
                }
            }
        }
    }
    fun selectIdType(idType: IdType) {
        _selectedIdType.update { idType }
    }

    fun selectIdLocation(idLocation: IdLocation) {
        _selectIdLocation.update { idLocation }
    }

    fun selectIdColor(idColor: IdColor) {
        _selectedIdColor.update { idColor }
    }

    fun onAnimalSelected(animalId: Int) {
        viewModelScope.launch {
            onLookupAnimalChannel.send(Lookup.ByAnimalId(animalId))
        }
    }

    fun onEIDScanned(eidNumber: String) {
        viewModelScope.launch {
            if (animalInfoState.value is AnimalInfoLoaded) {
                _eventChannel.send(PromptForEIDUsage(eidNumber))
            } else {
                onLookupAnimalChannel.send(Lookup.ByScannedEID(eidNumber))
            }
        }
    }

    fun lookupAnimalByEID(eidNumber: String) {
        viewModelScope.launch {
            onLookupAnimalChannel.send(Lookup.ByScannedEID(eidNumber))
        }
    }

    fun setIdNumberFromEIDScan(eidNumber: String) {
        if (animalInfoState.value is AnimalInfoLoaded) {
            idNumber = eidNumber
            viewModelScope.launch {
                _eventChannel.send(IdNumberChanged)
            }
        }
    }

    fun clearData() {
        idNumber = ""
        _selectedIdType.update { null }
        _selectedIdColor.update { null }
        _selectIdLocation.update { null }
        viewModelScope.launch {
            _eventChannel.send(IdNumberChanged)
        }
    }

    fun addId() {
        if (canAddId.value) {
            viewModelScope.launch {
                executeAddId()
            }
        }
    }

    fun onIdEdited() {
        val animalInfo = animalInfoState.value
            .takeAs<AnimalInfoLoaded>()
            ?.animalBasicInfo
            ?: return
        viewModelScope.launch {
            onLookupAnimalChannel.send(Lookup.ByAnimalId(animalInfo.id))
        }
    }

    fun removeId(id: Int, removeReasonId: Int) {
        val animalInfo = animalInfoState.value
            .takeAs<AnimalInfoLoaded>()
            ?.animalBasicInfo
            ?: return
        if (animalInfo.ids.any { it.id == id }) {
            viewModelScope.launch {
                executeRemoveId(animalInfo.id, id, removeReasonId)
            }
        }
    }

    private suspend fun executeAddId() {
        val animalInfo = animalInfoState.value
            .takeAs<AnimalInfoLoaded>()
            ?.animalBasicInfo
            ?: return
        val idInput = IdInput(
            number = idNumber,
            type = selectedIdType.value,
            color = selectedIdColor.value,
            location = selectedIdLocation.value
        )

        var idEntry = idInput.toEntry()

        val formatCheck = idValidations.checkIdNumberFormat(idEntry)

        if (formatCheck is Result.Failure) {
            _eventChannel.send(InvalidIdNumberFormat(formatCheck.error.idEntry))
            return
        }

        idEntry = idEntry.copy(isOfficial = idValidations.checkIdEntryIsOfficial(idEntry))

        val idEntryDuplicateEIDCheck = idValidations.checkEIDsNotDuplicated
            .withAdditionOf(idEntry)

        if (idEntryDuplicateEIDCheck is Result.Failure) {
            _eventChannel.send(InvalidIdCombination(idEntryDuplicateEIDCheck.error))
            return
        }

        val idEntryComboCheck = idValidations.checkIdCombinationValidity
            .whenAddingIdToAnimal(idEntry, animalInfo.ids.map { it.asIdEntry() })

        if (idEntryComboCheck is Result.Failure) {
            _eventChannel.send(InvalidIdCombination(idEntryComboCheck.error))
            return
        }

        val resultingId = animalRepo.addIdToAnimal(
            animalInfo.id.toLong(),
            idEntry.type.id,
            idEntry.color.id,
            idEntry.location.id,
            idEntry.number,
            idEntry.isOfficial,
            LocalDateTime.now()
        )
        if (resultingId != -1L) {
            autoUpdateTrichId.autoIncrementIfRequired(idEntry)
            onLookupAnimalChannel.send(Lookup.ByAnimalId(animalInfo.id))
            clearData()
        } else {
            _eventChannel.send(IdAdditionFailed)
        }
    }

    private suspend fun executeRemoveId(animalId: Int, id: Int, removeReasonId: Int) {
        val success = animalRepo.removeIdFromAnimal(id, removeReasonId, LocalDateTime.now())
        if (success) {
            onLookupAnimalChannel.send(Lookup.ByAnimalId(animalId))
        } else {
            _eventChannel.send(IdRemovalFailed)
        }
    }
}
