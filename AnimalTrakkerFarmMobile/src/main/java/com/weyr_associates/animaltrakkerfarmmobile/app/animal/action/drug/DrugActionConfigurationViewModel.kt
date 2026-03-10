package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.drug

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.coroutines.channel.EventEmitter
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.DrugRepository
import com.weyr_associates.animaltrakkerfarmmobile.model.Drug
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugApplicationInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugLocation
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugType
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.OffLabelDrugDose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DrugActionConfigurationViewModel(
    private val drugTypeIdArg: EntityId?,
    private val savedStateHandle: SavedStateHandle,
    private val drugTypeRepo: DrugRepository
) : ViewModel() {

    sealed interface Event

    data class DrugActionConfigured(
        val drugActionConfiguration: DrugAction.Configuration
    ) : Event

    private val _drugTypeSelection = MutableStateFlow<DrugType?>(null)
    val drugTypeSelection = _drugTypeSelection.asStateFlow()

    val drugFilterTypeId: StateFlow<EntityId?> = drugTypeFilterFlow()
        .stateIn(viewModelScope, SharingStarted.Eagerly, null)

    private val _drugSelection = MutableStateFlow<DrugApplicationInfo?>(null)
    val drugSelection = _drugSelection.asStateFlow()

    private val _offLabelDoseSelection = MutableStateFlow<OffLabelDrugDose?>(null)
    val offLabelDrugDoseSelection = _offLabelDoseSelection.asStateFlow()

    private val _drugLocationSelection = MutableStateFlow<DrugLocation?>(null)
    val drugLocationSelection = _drugLocationSelection.asStateFlow()

    val canSelectDrugType: Boolean
        get() = drugTypeIdArg == null

    val canConfigure = combine(drugFilterTypeId, drugSelection, drugLocationSelection) { drugTypeId, drug, drugLocation ->
        drug != null && drugTypeId != null && drug.drugTypeId == drugTypeId && drugLocation != null
    }.stateIn(viewModelScope, SharingStarted.Eagerly, false)

    private val eventEmitter = EventEmitter<Event>(viewModelScope)
    val events = eventEmitter.events

    init {
        viewModelScope.launch {
            initialize()
        }
    }

    fun updateDrugTypeSelection(drugType: DrugType) {
        if (drugTypeIdArg == null) {
            _drugTypeSelection.update { oldDrugType ->
                onDrugTypeSelected(drugType, oldDrugType)
                drugType
            }
        }
    }

    fun updateDrugSelection(drug: DrugApplicationInfo) {
        if (drug.drugTypeId == drugFilterTypeId.value) {
            _drugSelection.update { oldDrug ->
                onDrugSelected(drug, oldDrug)
                drug
            }
        }
    }

    fun updateOffLabelDrugDoseSelection(offLabelDrugDose: OffLabelDrugDose?) {
        if (offLabelDrugDose == null || offLabelDrugDose.drugId == drugSelection.value?.drugId) {
            _offLabelDoseSelection.update { offLabelDrugDose }
        }
    }

    fun updateDrugLocationSelection(drugLocation: DrugLocation) {
        _drugLocationSelection.update { drugLocation }
    }

    fun configure() {
        if (canConfigure.value) {
            val drug = drugSelection.value ?: return
            val drugLocation = drugLocationSelection.value ?: return
            val offLabelDrugDose = offLabelDrugDoseSelection.value
            eventEmitter.emit(
                DrugActionConfigured(
                    DrugAction.Configuration(
                        drug,
                        drugLocation,
                        offLabelDrugDose
                    )
                )
            )
        }
    }

    private suspend fun initialize() {
        val configuration = savedStateHandle.get<DrugAction.Configuration>(
            ConfigureDrugAction.EXTRA_DRUG_ACTION_CONFIGURATION
        )
        if (drugTypeIdArg == null) {
            configuration?.drugApplicationInfo?.drugTypeId?.let { drugTypeId ->
                _drugTypeSelection.update {
                    drugTypeRepo.queryDrugTypeById(drugTypeId)
                }
            }
        }
        configuration?.let {
            _drugSelection.update { configuration.drugApplicationInfo }
            _offLabelDoseSelection.update { configuration.offLabelDrugDose }
            _drugLocationSelection.update { configuration.location }
        }
    }

    private fun drugTypeFilterFlow(): Flow<EntityId?> {
        return drugTypeIdArg?.let { flowOf<EntityId?>(it) }
            ?: drugTypeSelection.map { it?.id }
    }

    private fun onDrugTypeSelected(drugType: DrugType, oldDrugType: DrugType?) {
        if (drugType != oldDrugType) {
            _drugSelection.update { null }
            _offLabelDoseSelection.update { null }
        }
    }

    private fun onDrugSelected(drug: DrugApplicationInfo, oldDrug: DrugApplicationInfo?) {
        if (drug != oldDrug) {
            _offLabelDoseSelection.update { null }
        }
    }
}
