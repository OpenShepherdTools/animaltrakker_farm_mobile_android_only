package com.weyr_associates.animaltrakkerfarmmobile.app.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.Drug

interface DrugRepository {
    suspend fun queryDrugsByType(drugTypeId: Int): List<Drug>
}
