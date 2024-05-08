package com.weyr_associates.animaltrakkerfarmmobile.repository.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.StatesTable
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.model.State
import com.weyr_associates.animaltrakkerfarmmobile.repository.StateRepository

class StateRepositoryImpl(private val databaseHandler: DatabaseHandler) : StateRepository {
    companion object {
        const val SQL_QUERY_STATES = "SELECT * FROM state_table"
        const val SQL_QUERY_STATE_BY_ID = "SELECT * FROM state_table where id_stateid = ?"
    }

    override fun queryStates(): List<State> {
        return databaseHandler.readableDatabase.rawQuery(SQL_QUERY_STATES, null)?.use { cursor ->
            val states = mutableListOf<State>()
            while (cursor.moveToNext()) {
                states.add(stateFromCursor(cursor))
            }
            return states
        } ?: emptyList()
    }

    override fun queryForState(id: Int): State? {
        return databaseHandler.readableDatabase.rawQuery(SQL_QUERY_STATE_BY_ID, arrayOf(id.toString()))?.use { cursor ->
            if (cursor.moveToFirst()) {
                stateFromCursor(cursor)
            } else {
                null
            }
        }
    }

    private fun stateFromCursor(cursor: Cursor): State = with (cursor) {
        State(
            id = getInt(StatesTable.Columns.ID),
            name = getString(StatesTable.Columns.NAME),
            abbreviation = getString(StatesTable.Columns.ABBREVIATION),
            countryId = getInt(StatesTable.Columns.COUNTRY_ID),
            order = getInt(StatesTable.Columns.ORDER)
        )
    }
}
