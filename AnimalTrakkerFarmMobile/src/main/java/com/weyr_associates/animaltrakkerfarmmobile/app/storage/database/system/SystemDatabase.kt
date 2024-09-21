package com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.Sql
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt

class SystemDatabase(context: Context, dbName: String) : SQLiteOpenHelper(
    context, dbName, null, DATABASE_VERSION
) {

    override fun onCreate(db: SQLiteDatabase) {
        //NO-OP
    }

    override fun onUpgrade(sqLiteDatabase: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        //NO-OP
    }

    fun queryUserVersion(): Long {
        readableDatabase.rawQuery(Sql.QUERY_SQLITE_USER_VERSION, arrayOf()).use { cursor ->
            return if ((cursor.moveToFirst())) cursor.getLong(0) else -1
        }
    }

    fun querySerialNumber(activeDefaultsId: Long): Int {
        readableDatabase.rawQuery(
            Sql.QUERY_ATRKKR_SERIAL_NUMBER,
            arrayOf(activeDefaultsId.toString())
        ).use { cursor ->
            return if ((cursor.moveToFirst())) cursor.getInt(DefaultSettingsTable.Columns.USER_SYSTEM_SERIAL_NUMBER) else 0
        }
    }

    companion object {
        private const val DATABASE_VERSION = 5
    }
}
