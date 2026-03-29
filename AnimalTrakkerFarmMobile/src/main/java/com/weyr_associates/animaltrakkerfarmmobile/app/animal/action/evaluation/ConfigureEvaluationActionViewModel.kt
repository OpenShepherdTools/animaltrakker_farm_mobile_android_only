package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.evaluation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.model.ItemEntry
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ConfigureEvaluationActionViewModel : ViewModel() {

    sealed interface Event

    data class OnSaveConfiguration(
        val configuration: EvaluationAction.Configuration
    ) : Event

    private val _selectedEvaluation = MutableStateFlow<ItemEntry?>(null)
    val selectedEvaluation = _selectedEvaluation.asStateFlow()

    private val _isRequired = MutableStateFlow(false)
    val isRequired = _isRequired.asStateFlow()

    val canSaveConfiguration = _selectedEvaluation.map { it != null }
        .stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val eventsChannel = Channel<Event>()
    val events = eventsChannel.receiveAsFlow()

    fun selectEvaluation(evaluation: ItemEntry) {
        _selectedEvaluation.update { evaluation }
    }

    fun updateIsRequired(isRequired: Boolean) {
        _isRequired.update { isRequired }
    }

    fun saveConfiguration() {
        if (!canSaveConfiguration.value) return
        val evaluation = _selectedEvaluation.value ?: return
        viewModelScope.launch {
            eventsChannel.send(
                OnSaveConfiguration(
                    EvaluationAction.Configuration(
                        savedEvaluationId = evaluation.id,
                        savedEvaluationName = evaluation.name,
                        isRequired = _isRequired.value
                    )
                )
            )
        }
    }
}
