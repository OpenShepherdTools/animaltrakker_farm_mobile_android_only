package com.weyr_associates.animaltrakkerfarmmobile.app.animal.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.history.AnimalDrugHistoryViewModelContract
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.history.AnimalNotesViewModelContract
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.history.AnimalTissueSampleHistoryViewModelContract
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.history.AnimalTissueTestHistoryViewModelContract
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.AnimalRepository
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalDrugEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalNote
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleEvent
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTestEvent
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn

class AnimalDetailsViewModel(
    private val animalId: Int,
    private val animalRepository: AnimalRepository
) : ViewModel(), AnimalNotesViewModelContract,
    AnimalDrugHistoryViewModelContract, AnimalTissueSampleHistoryViewModelContract,
    AnimalTissueTestHistoryViewModelContract
{
    val animalDetails = flow {
        emit(animalRepository.queryAnimalDetailsByAnimalId(animalId))
    }.stateIn(viewModelScope, SharingStarted.Lazily, null)

    override val animalNoteHistory: StateFlow<List<AnimalNote>> = animalDetails.mapLatest { animalDetails ->
        when (animalDetails) {
            null -> emptyList()
            else -> {
                animalRepository.queryAnimalNoteHistory(animalDetails.id)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    override val animalDrugHistory: StateFlow<List<AnimalDrugEvent>> = animalDetails.mapLatest { animalDetails ->
        when (animalDetails) {
            null -> emptyList()
            else -> {
                animalRepository.queryAnimalDrugHistory(animalDetails.id)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    override val tissueSampleEventHistory: StateFlow<List<TissueSampleEvent>> = animalDetails.mapLatest { animalDetails ->
        when (animalDetails) {
            null -> emptyList()
            else -> {
                animalRepository.queryAnimalTissueSampleHistory(animalDetails.id)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    override val tissueTestEventHistory: StateFlow<List<TissueTestEvent>> = animalDetails.mapLatest { animalDetails ->
        when (animalDetails) {
            null -> emptyList()
            else -> {
                animalRepository.queryAnimalTissueTestHistory(animalDetails.id)
            }
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}
