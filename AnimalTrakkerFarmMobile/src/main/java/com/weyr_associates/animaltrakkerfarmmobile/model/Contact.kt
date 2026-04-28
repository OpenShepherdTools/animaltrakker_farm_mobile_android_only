package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class Contact(
    override val id: EntityId,
    val firstName: String,
    val middleName: String?,
    val lastName: String,
    val titleId: EntityId?
) : Parcelable, HasIdentity, HasName {

    companion object {
        const val ID_UNKNOWN_RAW = "7b8bfd81-3021-401a-a174-9ec109a36e2e"
        val ID_UNKNOWN = UUID.fromString(ID_UNKNOWN_RAW)
    }

    override val name: String
        get() = firstAndLastName

    val firstAndLastName: String
        get() = "$firstName $lastName"
}

@Parcelize
data class VetContact(
    override val id: EntityId,
    val contact: Contact
) : Parcelable, HasIdentity, HasName {
    override val name: String
        get() = contact.name
}
