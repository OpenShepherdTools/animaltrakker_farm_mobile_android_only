package com.weyr_associates.animaltrakkerfarmmobile.app.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.Drug
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugType

interface DrugRepository {
    suspend fun queryDrugTypes(): List<DrugType>
    suspend fun queryDrugsByType(drugTypeId: Int): List<Drug>
}
