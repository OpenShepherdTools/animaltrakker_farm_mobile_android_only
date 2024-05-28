package com.weyr_associates.animaltrakkerfarmmobile.repository.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.getBoolean
import com.weyr_associates.animaltrakkerfarmmobile.database.getFloat
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.model.DefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.model.ItemEntry
import com.weyr_associates.animaltrakkerfarmmobile.repository.DefaultSettingsRepository

class DefaultSettingsRepositoryImpl(private val databaseHandler: DatabaseHandler) : DefaultSettingsRepository {

    companion object {
        const val SQL_QUERY_DEFAULT_SETTINGS_ENTRIES =
            """SELECT ${DefaultSettingsTable.Columns.ID},
                    ${DefaultSettingsTable.Columns.NAME}
               FROM ${DefaultSettingsTable.NAME}
               ORDER BY ${DefaultSettingsTable.Columns.NAME}"""

        const val SQL_QUERY_DEFAULT_SETTINGS =
            """SELECT * FROM ${DefaultSettingsTable.NAME}"""
    }

    override fun queryDefaultSettingsEntries(): List<ItemEntry> {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_DEFAULT_SETTINGS_ENTRIES, null
        )?.use { cursor ->
            cursor.readAllItems(DefaultSettingsTable::defaultSettingsEntryFromCursor)
        } ?: emptyList()
    }

    override fun queryDefaultSettings(): DefaultSettings {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_DEFAULT_SETTINGS, null
        )?.use { cursor ->
            if (cursor.moveToFirst()) {
                DefaultSettingsTable.defaultSettingsFromCursor(cursor)
            } else {
                throw IllegalStateException("No default settings records found.")
            }
        } ?: throw IllegalStateException("No cursor result for default settings query.")
    }
}
