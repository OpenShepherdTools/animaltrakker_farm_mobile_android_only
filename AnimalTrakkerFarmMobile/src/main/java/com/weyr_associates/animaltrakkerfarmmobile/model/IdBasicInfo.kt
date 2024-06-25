package com.weyr_associates.animaltrakkerfarmmobile.model

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime

data class IdBasicInfo(
    override val id: Int,
    val number: String,
    val typeId: Int,
    val typeName: String,
    val colorId: Int,
    val colorName: String,
    val colorAbbreviation: String,
    val locationId: Int,
    val locationName: String,
    val locationAbbreviation: String,
    val dateOn: LocalDate,
    val timeOn: LocalTime
) : HasIdentity<Int> {

    val dateTimeOn: LocalDateTime by lazy {
        LocalDateTime.of(dateOn, timeOn)
    }
}

fun List<IdBasicInfo>.mostRecentDateOnOfType(idTypeId: Int): IdBasicInfo? {
    return this.filter { it.typeId == idTypeId }.maxByOrNull { it.dateTimeOn }
}
