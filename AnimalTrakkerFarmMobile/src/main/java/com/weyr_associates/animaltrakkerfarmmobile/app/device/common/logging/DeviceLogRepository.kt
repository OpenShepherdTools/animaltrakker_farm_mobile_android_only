package com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging

import android.content.Context
import android.database.Cursor
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.transformLatest
import kotlinx.coroutines.withContext

interface DrafterLogRepository {
    fun allLogs(device: String, debounceMs: Long = DEFAULT_LOG_QUERY_DEBOUNCE): Flow<Cursor>
    suspend fun insertLog(device: String, type: LogType, message: String, dispatcher: CoroutineDispatcher)

    companion object {
        const val DEFAULT_LOG_QUERY_DEBOUNCE = 250L
    }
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

    private val drafterLogDatabase: DeviceLogDatabaseHelper by lazy {
        DeviceLogDatabaseHelper.getInstance(appContext)
    }

    private val allLogsRequery = MutableSharedFlow<String>()

    @OptIn(ExperimentalCoroutinesApi::class)
    override fun allLogs(device: String, debounceMs: Long): Flow<Cursor> {
        return allLogsRequery.filter { it == device }
            .debounce(debounceMs)
            .transformLatest {
                val cursor = drafterLogDatabase.getAllLogs(device)
                try { emit(cursor) }
                catch(e: CancellationException) {
                    cursor.close()
                    throw e
                }
            }
            .onStart { emit(drafterLogDatabase.getAllLogs(device)) }
    }

    override suspend fun insertLog(device: String, type: LogType, message: String, dispatcher: CoroutineDispatcher) {
        withContext(dispatcher) {
            drafterLogDatabase.insertLog(device, type.code, message)
            allLogsRequery.emit(device)
        }
    }
}
