package com.weyr_associates.animaltrakkerfarmmobile.app.device.drafter.db

import android.content.Context
import android.database.Cursor
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.withContext

interface DrafterLogRepository {
    fun allLogs(): Flow<Cursor>
    suspend fun insertLog(type: LogType, message: String, dispatcher: CoroutineDispatcher)
}

class DrafterLogRepositoryImpl(context: Context) : DrafterLogRepository {

    companion object {
        fun getInstance(context: Context): DrafterLogRepository {
            if (instance == null) {
                synchronized(lock) {
                    if (instance == null) {
                        instance = DrafterLogRepositoryImpl(context)
                    }
                }
            }
            return requireNotNull(instance)
        }

        private var instance: DrafterLogRepository? = null
        private val lock = Any()
    }

    private val appContext = context.applicationContext

    private val drafterLogDatabase: DrafterLogDatabaseHelper by lazy {
        DrafterLogDatabaseHelper.getInstance(appContext)
    }

    private val allLogsRequery = MutableSharedFlow<Unit>()

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun allLogs(): Flow<Cursor> {
        return allLogsRequery.mapLatest { drafterLogDatabase.getAllLogs() }
            .onStart { emit(drafterLogDatabase.getAllLogs()) }
    }

    override suspend fun insertLog(type: LogType, message: String, dispatcher: CoroutineDispatcher) {
        withContext(dispatcher) {
            drafterLogDatabase.insertLog(type.code, message)
            allLogsRequery.emit(Unit)
        }
    }
}
