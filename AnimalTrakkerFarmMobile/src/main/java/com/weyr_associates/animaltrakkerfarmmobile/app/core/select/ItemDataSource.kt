package com.weyr_associates.animaltrakkerfarmmobile.app.core.select

import android.content.Context
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.SystemDatabase

interface ItemDataSource<T> : AutoCloseable {
    suspend fun queryItems(filterText: String): List<T>
    override fun close() { /*NO-OP*/ }
}

abstract class EntityItemDataSource<T>(context: Context) : ItemDataSource<T> {

    protected val systemDatabase: SystemDatabase = SystemDatabase.create(
        context.applicationContext
    )

    override fun close() {
        systemDatabase.close()
        super.close()
    }
}
