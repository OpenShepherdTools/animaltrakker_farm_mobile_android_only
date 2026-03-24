package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.model.Laboratory
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleContainerType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTest
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConfigureTissueSampleViewModel() : ViewModel() {

    sealed interface Event

    data class OnSaveConfiguration(
        val configuration: TissueSampleAction.Configuration
    ) : Event

    private val _selectedLaboratory = MutableStateFlow<Laboratory?>(null)
    val selectedLaboratory = _selectedLaboratory.asStateFlow()

    private val _selectedTissueSampleType = MutableStateFlow<TissueSampleType?>(null)
    val selectedTissueSampleType = _selectedTissueSampleType.asStateFlow()

    private val _selectedTissueTestType = MutableStateFlow<TissueTest?>(null)
    val selectedTissueTestType = _selectedTissueTestType.asStateFlow()

    private val _selectedSampleContainerType = MutableStateFlow<TissueSampleContainerType?>(null)
    val selectTissueContainerType = _selectedSampleContainerType.asStateFlow()

    private val _requireContainerId = MutableStateFlow(false)
    val requireContainerId = _requireContainerId.asStateFlow()

    private val _requireContainerExpDate = MutableStateFlow(false)
    val requireContainerExpDate = _requireContainerExpDate.asStateFlow()

    private val _requirePrintedLabel = MutableStateFlow(false)
    val requirePrintedLabel = _requirePrintedLabel.asStateFlow()

    private val _autoSelectTissueSampleTaken = MutableStateFlow(false)
    val autoSelectTissueSampleTaken = _autoSelectTissueSampleTaken.asStateFlow()

    val canSaveConfiguration = combine(
        _selectedLaboratory,
        _selectedTissueSampleType,
        _selectedTissueTestType,
        _selectedSampleContainerType
    ) { laboratory, sampleType, testType, containerType ->
        laboratory != null && sampleType != null &&
        testType != null && containerType != null
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val eventsChannel = Channel<Event>()
    val events = eventsChannel.receiveAsFlow()

    init {
        viewModelScope.launch {
            launch {
                requireContainerId.collectLatest { isRequired ->
                    if (isRequired && autoSelectTissueSampleTaken.value) {
                        _autoSelectTissueSampleTaken.update { false }
                    }
                }
            }
            launch {
                _requireContainerExpDate.collectLatest { isRequired ->
                    if (isRequired && autoSelectTissueSampleTaken.value) {
                        _autoSelectTissueSampleTaken.update { false }
                    }
                }
            }
            launch {
                _autoSelectTissueSampleTaken.collectLatest { shouldAutoSelect ->
                    if (shouldAutoSelect) {
                        if (requireContainerId.value) {
                            _requireContainerId.update { false }
                        }
                        if (requireContainerExpDate.value) {
                            _requireContainerExpDate.update { false }
                        }
                    }
                }
            }
        }
    }
    fun selectLaboratory(laboratory: Laboratory) {
        _selectedLaboratory.update { laboratory }
    }

    fun selectTissueSampleType(tissueSampleType: TissueSampleType) {
        _selectedTissueSampleType.update { tissueSampleType }
    }

    fun selectTissueTestType(tissueTestType: TissueTest) {
        _selectedTissueTestType.update { tissueTestType }
    }

    fun selectTissueSampleContainerType(tissueSampleContainerType: TissueSampleContainerType) {
        _selectedSampleContainerType.update { tissueSampleContainerType }
    }

    fun updateRequireContainerId(isRequired: Boolean) {
        _requireContainerId.update { isRequired }
    }

    fun updateRequireContainerExpDate(isRequired: Boolean) {
        _requireContainerExpDate.update { isRequired }
    }

    fun updateRequirePrintedLabel(isRequired: Boolean) {
        _requirePrintedLabel.update { isRequired }
    }

    fun updateAutoSelectTissueSampleCollected(shouldAutoSelect: Boolean) {
        _autoSelectTissueSampleTaken.update { shouldAutoSelect }
    }

    fun saveConfiguration() {
        if (!canSaveConfiguration.value) {
            return
        }
        val laboratory = selectedLaboratory.value
        val sampleType = selectedTissueSampleType.value
        val testType = selectedTissueTestType.value
        val containerType = _selectedSampleContainerType.value
        val requireContainerId = _requireContainerId.value
        val requireContainerExp = _requireContainerExpDate.value
        val requirePrintedLabel = _requirePrintedLabel.value
        val autoSelectSampleCollected = _autoSelectTissueSampleTaken.value

        if (laboratory == null || sampleType == null || testType == null || containerType == null) {
            return
        }

        viewModelScope.launch {
            eventsChannel.send(
                OnSaveConfiguration(
                    TissueSampleAction.Configuration(
                        laboratory = laboratory,
                        type = sampleType,
                        test = testType,
                        container = containerType,
                        requireContainerId = requireContainerId,
                        requireContainerExpDate = requireContainerExp,
                        requirePrintedLabel = requirePrintedLabel,
                        shouldAutoMarkCollected = autoSelectSampleCollected
                    )
                )
            )
        }
    }
}
