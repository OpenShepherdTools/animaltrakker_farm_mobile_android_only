package com.weyr_associates.animaltrakkerfarmmobile.database.core

import android.database.Cursor

data class QueryPlan(
    val query: String,
    val steps: List<Entry>
) {
    data class Entry(
        val id: String,
        val parent: String,
        val details: String
    )
}

fun queryPlanEntryFrom(cursor: Cursor): QueryPlan.Entry {
    return QueryPlan.Entry(
        id = cursor.getString(Column.NotNull("id")),
        parent = cursor.getString(Column.NotNull("parent")),
        details = cursor.getString(Column.NotNull("detail"))
    )
}
