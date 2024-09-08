package com.weyr_associates.animaltrakkerfarmmobile.app.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.UnitOfMeasure

interface UnitOfMeasureRepository {
    suspend fun queryUnitOfMeasureById(id: Int): UnitOfMeasure?
}
