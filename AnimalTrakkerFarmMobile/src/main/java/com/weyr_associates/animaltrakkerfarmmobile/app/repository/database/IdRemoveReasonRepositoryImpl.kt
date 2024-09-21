package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase
import com.weyr_associates.animaltrakkerfarmmobile.database.IdRemoveReasonTable
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.model.IdRemoveReason
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class IdRemoveReasonRepositoryImpl(private val systemDatabase: SystemDatabase) :
    com.weyr_associates.animaltrakkerfarmmobile.app.repository.IdRemoveReasonRepository {
    override suspend fun queryIdRemoveReasons(): List<IdRemoveReason> {
        return withContext(Dispatchers.IO) {
            systemDatabase.readableDatabase.rawQuery(
                IdRemoveReasonTable.Sql.QUERY_ALL_ID_REMOVE_REASONS, emptyArray()
            )?.use { cursor ->
                cursor.readAllItems(IdRemoveReasonTable::idRemoveReasonFrom)
            } ?: emptyList()
        }
    }
}
