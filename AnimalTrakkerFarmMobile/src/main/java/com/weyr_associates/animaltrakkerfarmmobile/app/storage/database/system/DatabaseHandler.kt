package com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.Sql
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

class DatabaseHandler(context: Context?, dbName: String?) :
    SQLiteOpenHelper(context, dbName, null, DATABASE_VERSION) {

        override fun onCreate(db: SQLiteDatabase) {
        //NO-OP
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        //NO-OP
    }

    fun queryUserVersion(): Long {
        readableDatabase.rawQuery(Sql.QUERY_SQLITE_USER_VERSION, arrayOf()).use { cursor ->
            return if ((cursor.moveToFirst())) cursor.getLong(0) else -1
        }
    }

    fun querySerialNumber(activeDefaultsId: EntityId): Int {
        readableDatabase.rawQuery(
            Sql.QUERY_ATRKKR_SERIAL_NUMBER, arrayOf(activeDefaultsId.toString())
        ).use { cursor ->
            return if ((cursor.moveToFirst())) cursor.getInt(DefaultSettingsTable.Columns.USER_SYSTEM_SERIAL_NUMBER) else 0
        }
    }

    companion object {

        private const val DATABASE_VERSION = 5

        //TODO: There is likely a more performant check to execute here.
        private const val DB_PRESENCE_CHECK_SQL =
            "SELECT * FROM animaltrakker_default_settings_table"

        fun getDatabaseName(context: Context): String {
            //TODO: move this string out of resources to a constant.
            return context.getString(R.string.real_database_file)
        }

        fun create(context: Context): DatabaseHandler {
            return DatabaseHandler(context, getDatabaseName(context))
        }

        fun isDatabasePresent(context: Context): Boolean {
            DatabaseHandler(context, getDatabaseName(context)).use { dbh ->
                try {
                    dbh.readableDatabase.rawQuery(DB_PRESENCE_CHECK_SQL, arrayOf()).use { cursor ->
                        return cursor.moveToFirst()
                    }
                } catch (ex: Exception) {
                    return false
                }
            }
        }
    }
}
