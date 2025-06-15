package com.weyr_associates.animaltrakkerfarmmobile.database.core

interface TableSpec<T> {
    val name: String
    val columns: T
    val primaryKeyColumnName: Column.NotNull

    fun aliasWith(prefix: String?): String {
        return prefix?.let { Sql.applyPrefix(name, it) } ?: name
    }

    fun join(
        joinType: JoinType,
        tableQualifier: String?,
        foreignTableName: String,
        foreignColumn: Column,
        localColumn: (T.() -> Column)? = null
    ): String {
        return Sql.join(
            joinType,
            name,
            aliasWith(tableQualifier),
            localColumn?.invoke(columns)?.name
                ?: primaryKeyColumnName.name,
            foreignTableName,
            foreignColumn.name
        )
    }

    fun project(
        tableAlias: String? = null,
        colQualifier: String? = null,
        projector: T.() -> Array<Column>
    ): String {
        return buildString {
            val projection = projector(columns)
            projection.forEachIndexed { index, column ->
                append(
                    Sql.columnProjection(
                        tableIdentifier = aliasWith(tableAlias),
                        columnIdentifier = column.name,
                        columnAlias = column.qualifiedName(colQualifier)
                    )
                )
                if (index != projection.lastIndex) {
                    append(","); appendLine()
                }
            }
        }
    }
}

