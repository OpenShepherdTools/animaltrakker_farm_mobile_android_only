package com.weyr_associates.animaltrakkerfarmmobile.app.core.select

fun interface ItemDataSource<T> {
    suspend fun queryItems(filter: String): List<T>
}
