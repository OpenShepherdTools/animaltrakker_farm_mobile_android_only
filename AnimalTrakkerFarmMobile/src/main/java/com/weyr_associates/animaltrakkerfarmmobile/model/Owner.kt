package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Owner(
    val id: Int,
    val type: Type,
    val name: String,
    val order: Int
) : Parcelable {
    enum class Type(val id: Int) {
        CONTACT(0),
        COMPANY(1);

        companion object {
            fun fromId(id: Int): Type = when(id) {
                CONTACT.id -> CONTACT
                COMPANY.id -> COMPANY
                else -> throw IllegalArgumentException(
                    "$id is not a valid code for ${Type::class.simpleName}."
                )
            }
        }
    }
}
