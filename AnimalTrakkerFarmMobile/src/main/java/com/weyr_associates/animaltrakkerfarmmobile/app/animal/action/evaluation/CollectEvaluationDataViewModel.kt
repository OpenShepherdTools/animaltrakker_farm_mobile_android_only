package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.evaluation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEditor
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEntries
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationManager
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.EvaluationRepository
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.SavedEvaluation
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class CollectEvaluationDataViewModel(
    private val savedEvaluationId: EntityId,
    private val existingEntries: EvaluationEntries?,
    private val evaluationRepo: EvaluationRepository
) : ViewModel() {

    sealed interface Event

    data class OnDone(
        val data: EvaluationAction.EvaluationActionData
    ) : Event

    private val evaluationManager = EvaluationManager(viewModelScope)
    val evaluationEditor: EvaluationEditor = evaluationManager

    val evaluationName = evaluationManager.loadedEvaluation.map { it?.name }
    val isEvaluationComplete = evaluationManager.isEvaluationComplete

    private var loadedSavedEvaluation: SavedEvaluation? = null

    private val eventsChannel = Channel<Event>()
    val events = eventsChannel.receiveAsFlow()

    init {
        viewModelScope.launch {
            val savedEvaluation = evaluationRepo.querySavedEvaluationById(savedEvaluationId)
            if (savedEvaluation != null) {
                loadedSavedEvaluation = savedEvaluation
                evaluationManager.loadEvaluation(savedEvaluation)
                existingEntries?.let { evaluationManager.populateFromEntries(it) }
            }
        }
    }

    fun done() {
        val savedEvaluation = loadedSavedEvaluation ?: return
        val entries = evaluationManager.extractEvaluationEntry() ?: return
        viewModelScope.launch {
            eventsChannel.send(
                OnDone(
                    EvaluationAction.EvaluationActionData(
                        savedEvaluation = savedEvaluation,
                        entries = entries
                    )
                )
            )
        }
    }

}
