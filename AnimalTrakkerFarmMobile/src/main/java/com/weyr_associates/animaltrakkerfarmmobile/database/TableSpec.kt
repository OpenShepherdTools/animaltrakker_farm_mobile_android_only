package com.weyr_associates.animaltrakkerfarmmobile.database

interface TableSpec {
    val name: String
    val primaryKeyColumnName: Column.NotNull
}

sealed interface Column {

    val name: String

    @JvmInline
    value class NotNull(override val name: String) : Column {
        override fun toString(): String {
            return name
        }
    }

    @JvmInline
    value class Nullable(override val name: String) : Column {
        override fun toString(): String {
            return name
        }
    }
}

