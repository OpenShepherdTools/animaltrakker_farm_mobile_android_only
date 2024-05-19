package com.weyr_associates.animaltrakkerfarmmobile.app.core.select

fun interface ItemDisplayTextProvider<in T> {
    fun displayTextForItem(item: T): String
}
