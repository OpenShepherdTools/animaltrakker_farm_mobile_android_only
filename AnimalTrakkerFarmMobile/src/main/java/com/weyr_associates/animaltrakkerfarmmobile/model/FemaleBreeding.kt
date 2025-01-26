package com.weyr_associates.animaltrakkerfarmmobile.model

import java.time.LocalDate
import java.time.LocalTime

data class FemaleBreeding(
    val id: EntityId,
    val animalId: EntityId,
    val birthingDate: LocalDate,
    val birthingTime: LocalTime,
    val birthingNotes: String
)
