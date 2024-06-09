package com.weyr_associates.animaltrakkerfarmmobile.database

object Sql {

    const val ESCAPE_CHAR = '\\'
    const val ESCAPE_CLAUSE = "ESCAPE '$ESCAPE_CHAR'"

    /**
     * Escapes SQLite LIKE wildcard characters and
     * the escape character itself.
     *
     * Use for arguments that will determine
     * the pattern for LIKE usages in Sql.
     */
    fun escapeWildcards(string: String): String {
        return string.replace(
            "$ESCAPE_CHAR",
            "$ESCAPE_CHAR$ESCAPE_CHAR"
        ).replace(
            "_",
            "${ESCAPE_CHAR}_"
        ).replace(
            "%",
            "$ESCAPE_CHAR%"
        )
    }
}
