package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.PredefinedNoteTable
import com.weyr_associates.animaltrakkerfarmmobile.database.PredefinedNoteTable.Sql.QUERY_PREDEFINED_NOTES_DEFAULTS_ONLY
import com.weyr_associates.animaltrakkerfarmmobile.database.PredefinedNoteTable.Sql.QUERY_PREDEFINED_NOTES_FOR_COMPANY_USER_AND_DEFAULTS
import com.weyr_associates.animaltrakkerfarmmobile.database.PredefinedNoteTable.Sql.QUERY_PREDEFINED_NOTES_FOR_CONTACT_USER_AND_DEFAULTS
import com.weyr_associates.animaltrakkerfarmmobile.database.PredefinedNoteTable.Sql.QUERY_PREDEFINED_NOTE_BY_ID
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.PredefinedNote
import com.weyr_associates.animaltrakkerfarmmobile.model.UserType
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.PredefinedNoteRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class PredefinedNoteRepositoryImpl(
    private val databaseHandler: DatabaseHandler
) : com.weyr_associates.animaltrakkerfarmmobile.app.repository.PredefinedNoteRepository {

    override suspend fun queryPredefinedNotesDefaultsOnly(): List<PredefinedNote> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                QUERY_PREDEFINED_NOTES_DEFAULTS_ONLY,
                emptyArray()
            )?.use { cursor ->
                cursor.readAllItems(PredefinedNoteTable::predefinedNoteFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryPredefinedNotes(userId: Int, userType: UserType): List<PredefinedNote> {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                queryForPredefinedNotesByUserIdForUserType(userType),
                arrayOf(userId.toString())
            )?.use { cursor ->
                cursor.readAllItems(PredefinedNoteTable::predefinedNoteFromCursor)
            } ?: emptyList()
        }
    }

    override suspend fun queryPredefinedNoteById(id: Int): PredefinedNote? {
        return withContext(Dispatchers.IO) {
            databaseHandler.readableDatabase.rawQuery(
                QUERY_PREDEFINED_NOTE_BY_ID,
                arrayOf(id.toString())
            )?.use { cursor ->
                cursor.readFirstItem(PredefinedNoteTable::predefinedNoteFromCursor)
            }
        }
    }

    private fun queryForPredefinedNotesByUserIdForUserType(userType: UserType): String {
        return when (userType) {
            UserType.CONTACT -> QUERY_PREDEFINED_NOTES_FOR_CONTACT_USER_AND_DEFAULTS
            UserType.COMPANY -> QUERY_PREDEFINED_NOTES_FOR_COMPANY_USER_AND_DEFAULTS
        }
    }
}
