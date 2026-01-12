package com.weyr_associates.animaltrakkerfarmmobile.database.core

import android.content.ContentValues
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.os.CancellationSignal
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.job
import kotlinx.coroutines.withContext

/**
 * Helper method to generate a PK value
 * to use in the actual insertion
 * into the database.
 *
 * @return The generated [EntityId] if
 * insertion is successful, or
 * [EntityId.UNKNOWN] in the case of
 * failure.
 */
fun SQLiteDatabase.insertWithPK(
    tableSpec: TableSpec<*>,
    nullColumnHack: String?,
    values: ContentValues
): EntityId = executeInsert(
    tableSpec,
    nullColumnHack,
    values,
    this::insert
)

/**
 * Helper method to generate a PK value
 * to use in the actual insertion
 * into the database.
 *
 * @return The generated [EntityId] if
 * insertion is successful, or
 * [EntityId.UNKNOWN] in the case of
 * failure.
 *
 * @throws [android.database.SQLException]
 * in the event of an error.
 */
fun SQLiteDatabase.insertWithPKOrThrow(
    tableSpec: TableSpec<*>,
    nullColumnHack: String?,
    values: ContentValues
): EntityId = executeInsert(
    tableSpec,
    nullColumnHack,
    values,
    this::insertOrThrow
)

suspend fun <T> SQLiteDatabase.rawQueryCancellable(
    sql: String,
    selectionArgs: Array<String>,
    cursorBlock: (Cursor) -> T
): T {
    return withContext(Dispatchers.IO) {
        ensureActive()
        val cancellationSignal = CancellationSignal()
        coroutineContext.job.invokeOnCompletion { cause ->
            if (cause is CancellationException) {
                cancellationSignal.cancel()
            }
        }
        rawQuery(sql, selectionArgs, cancellationSignal)
            .use { cursorBlock(it) }
    }
}

suspend fun SQLiteDatabase.explainQueryPlanFor(sql: String): QueryPlan {
    return withContext(Dispatchers.IO) {
        rawQuery("EXPLAIN QUERY PLAN $sql", emptyArray()).use {
            QueryPlan(
                sql,
                it.readAllItems(::queryPlanEntryFrom)
            )
        }
    }
}

private fun executeInsert(
    table: TableSpec<*>,
    nullColumnHack: String?,
    values: ContentValues,
    insertion: (String, String?, ContentValues) -> Long
): EntityId {
    val entityId = EntityId.generate()
    val recordId = insertion.invoke(
        table.name,
        nullColumnHack,
        values.apply {
            put(table.primaryKeyColumnName, entityId)
        }
    )
    return when (recordId) {
        -1L -> EntityId.UNKNOWN
        else -> entityId
    }
}

