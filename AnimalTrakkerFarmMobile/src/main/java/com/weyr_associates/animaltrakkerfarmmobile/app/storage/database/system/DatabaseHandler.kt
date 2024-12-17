package com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.weyr_associates.animaltrakkerfarmmobile.database.Sql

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

    fun queryAnimalTrakkerDBVersion(): String {
        readableDatabase.rawQuery(Sql.QUERY_ANIMALTRAKKER_DB_VERSION, arrayOf()).use { cursor ->
            return if (cursor.moveToFirst()) cursor.getString(0) else ""
        }
    }

    companion object {

        private const val DATABASE_VERSION = 5

        fun create(context: Context, databaseName: String): DatabaseHandler {
            return DatabaseHandler(context, databaseName)
        }
    }
}
