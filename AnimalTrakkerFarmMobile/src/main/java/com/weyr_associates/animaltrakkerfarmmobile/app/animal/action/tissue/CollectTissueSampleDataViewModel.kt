package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

class CollectTissueSampleDataViewModel : ViewModel() {

    sealed interface Event

    data object ContainerIdChanged : Event

    private val _containerIdRequired = MutableStateFlow(false)
    val containerIdRequired = _containerIdRequired.asStateFlow()

    private val _containerExpDateRequired = MutableStateFlow(false)
    val containerExpDateRequired = _containerExpDateRequired.asStateFlow()

    private val _containerId = MutableStateFlow("")
    var containerId: String
        get() = _containerId.value
        set(value) { _containerId.update { value } }

    private val _selectedSampleContainerExpirationDate = MutableStateFlow<LocalDate?>(null)
    val selectedSampleContainerExpirationDate = _selectedSampleContainerExpirationDate.asStateFlow()

    val canSaveData = combine(
        _containerIdRequired,
        _containerId,
        _containerExpDateRequired,
        _selectedSampleContainerExpirationDate
    ) { containerIdRequired, containerId, containerExpDateRequired, containerExpDate ->
        (!containerIdRequired || containerId.isNotBlank()) && (!containerExpDateRequired || containerExpDate != null)
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val _eventChannel = Channel<Event>()
    val events = _eventChannel.receiveAsFlow()

    fun updateContainerIdRequired(isRequired: Boolean) {
        _containerIdRequired.update { isRequired }
    }

    fun updateContainerExpDateRequired(isRequired: Boolean) {
        _containerExpDateRequired.update { isRequired }
    }

    fun onBaaCodeScanned(baaCode: String) {
        updateContainerId(baaCode)
    }

    fun updateContainerId(containerId: String) {
        this.containerId = containerId
        viewModelScope.launch {
            _eventChannel.send(ContainerIdChanged)
        }
    }

    fun selectContainerExpirationDate(containerExpirationDate: LocalDate?) {
        _selectedSampleContainerExpirationDate.update { containerExpirationDate }
    }
}
