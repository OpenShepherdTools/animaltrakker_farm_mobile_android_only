package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import android.content.ContentValues
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.tables.DefaultSettingsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.core.Sql
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.DefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.model.ItemEntry
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.DefaultSettingsRepository
import com.weyr_associates.animaltrakkerfarmmobile.database.core.put
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import java.time.LocalDateTime

class DefaultSettingsRepositoryImpl(private val databaseHandler: DatabaseHandler) : DefaultSettingsRepository {

    companion object {
        val SQL_QUERY_DEFAULT_SETTINGS_ENTRIES get() =
            """SELECT ${DefaultSettingsTable.Columns.ID},
                    ${DefaultSettingsTable.Columns.NAME}
               FROM ${DefaultSettingsTable.NAME}
               ORDER BY ${DefaultSettingsTable.Columns.NAME}"""

        val SQL_QUERY_DEFAULT_SETTINGS_ENTRY_BY_ID get() =
            """SELECT ${DefaultSettingsTable.Columns.ID},
                    ${DefaultSettingsTable.Columns.NAME}
               FROM ${DefaultSettingsTable.NAME}
               WHERE ${DefaultSettingsTable.Columns.ID} = ?"""

        val SQL_QUERY_DEFAULT_SETTINGS_BY_ID get() =
            """SELECT * FROM ${DefaultSettingsTable.NAME}
                WHERE ${DefaultSettingsTable.Columns.ID} = ?"""
    }

    override fun queryDefaultSettingsEntries(): List<ItemEntry> {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_DEFAULT_SETTINGS_ENTRIES, null
        ).use { cursor ->
            cursor.readAllItems(DefaultSettingsTable::defaultSettingsEntryFromCursor)
        }
    }

    override fun queryDefaultSettingsEntryById(id: EntityId): ItemEntry? {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_DEFAULT_SETTINGS_ENTRY_BY_ID, arrayOf(id.toString())
        ).use { cursor ->
            cursor.readFirstItem(DefaultSettingsTable::defaultSettingsEntryFromCursor)
        }
    }

    override fun queryStandardDefaultSettings(): DefaultSettings {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_DEFAULT_SETTINGS_BY_ID,
            arrayOf(DefaultSettings.SETTINGS_ID_DEFAULT.toString())
        ).use { cursor ->
            cursor.readFirstItem(DefaultSettingsTable::defaultSettingsFromCursor)
                ?: throw IllegalStateException("Standard default settings records found.")
        }
    }

    override fun queryDefaultSettingsById(id: EntityId): DefaultSettings? {
        val args = arrayOf(id.toString())
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_DEFAULT_SETTINGS_BY_ID, arrayOf(id.toString())
        ).use { cursor ->
            cursor.readFirstItem(DefaultSettingsTable::defaultSettingsFromCursor)
        }
    }

    override fun updateNextTrichIdNumber(id: EntityId, nextTrichId: Int): Int {
        return databaseHandler.writableDatabase.update(
            DefaultSettingsTable.NAME,
            ContentValues().apply {
                put(DefaultSettingsTable.Columns.TRICH_TAG_NEXT_TAG_NUMBER, nextTrichId)
                put(DefaultSettingsTable.Columns.MODIFIED, Sql.formatDateTime(LocalDateTime.now()))
            },
            "${DefaultSettingsTable.Columns.ID} = ?",
            arrayOf(id.toString())
        )
    }
}
