package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase
import com.weyr_associates.animaltrakkerfarmmobile.database.ContactTable
import com.weyr_associates.animaltrakkerfarmmobile.database.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.model.Contact

class ContactRepositoryImpl(private val systemDatabase: SystemDatabase) :
    com.weyr_associates.animaltrakkerfarmmobile.app.repository.ContactRepository {

    companion object {
        private const val SQL_QUERY_CONTACTS =
            """SELECT * FROM ${ContactTable.NAME}
                ORDER BY ${ContactTable.Columns.LAST_NAME} ASC"""

        private const val SQL_QUERY_CONTACT_BY_ID =
            """SELECT * FROM ${ContactTable.NAME}
                WHERE ${ContactTable.Columns.ID} = ?"""
    }
    override fun queryContacts(): List<Contact> {
        return systemDatabase.readableDatabase.rawQuery(SQL_QUERY_CONTACTS, null)
            ?.use { it.readAllItems(ContactTable::contactFromCursor) } ?: emptyList()
    }

    override fun queryContact(id: Int): Contact? {
        return systemDatabase.readableDatabase.rawQuery(SQL_QUERY_CONTACT_BY_ID, arrayOf(id.toString()))
            ?.use { it.readFirstItem(ContactTable::contactFromCursor) }
    }
}
