package com.weyr_associates.animaltrakkerfarmmobile.app.animal.lookup

import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import kotlinx.coroutines.flow.StateFlow

interface LookupAnimalInfo {

    sealed interface Lookup {
        data class ByAnimalId(val animalId: Int) : Lookup
        data class ByScannedEID(val eidNumber: String) : Lookup
    }

    sealed interface AnimalInfoState {
        data object Initial : AnimalInfoState

        data class Loaded(
            val animalBasicInfo: AnimalBasicInfo,
            val eidNumber: String?
        ) : AnimalInfoState

        data class NotFound(val lookup: Lookup) : AnimalInfoState
    }

    val animalInfoState: StateFlow<AnimalInfoState>

    fun lookupAnimalInfoById(animalId: Int)
    fun lookupAnimalInfoByEIDNumber(eidNumber: String)
    fun resetAnimalInfo()
}
