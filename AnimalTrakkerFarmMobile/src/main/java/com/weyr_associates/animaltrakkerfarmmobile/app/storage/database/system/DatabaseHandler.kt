package com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHandler(context: Context?, dbName: String?) :
    SQLiteOpenHelper(context, dbName, null, DATABASE_VERSION) {

    init {
        setOpenParams(
            SQLiteDatabase.OpenParams.Builder()
                .setJournalMode("DELETE")
                .build()
        )
    }

    override fun onCreate(db: SQLiteDatabase) {
        //NO-OP
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        //NO-OP
    }

    override fun onConfigure(db: SQLiteDatabase) {
        super.onConfigure(db)
        db.setForeignKeyConstraintsEnabled(true)
        // 0x10002 is the bitmask to indicate
        // that ANALYZE commands should be issued
        // to collect statistics about tables
        // and indices for the query plan
        // optimizer and that those commands
        // should be issued for any pertinent
        // table regardless if they have been
        // accessed by the connection yet.
        db.execSQL("PRAGMA optimize=0x10002;")
    }

    companion object {

        private const val DATABASE_VERSION = 5

        fun create(context: Context, databaseName: String): DatabaseHandler {
            return DatabaseHandler(context, databaseName)
        }
    }
}
