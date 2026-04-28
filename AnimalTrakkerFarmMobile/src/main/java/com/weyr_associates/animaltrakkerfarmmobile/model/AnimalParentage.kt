package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class AnimalParentage(
    val sireInfo: ParentInfo?,
    val damInfo: ParentInfo?
) : Parcelable

@Parcelize
data class ParentInfo(
    val animalId: EntityId,
    val name: String,
    val owner: Owner?,
    val flockPrefix: ItemEntry?
) : Parcelable {
    companion object {
        fun from(
            animalId: EntityId?,
            name: String?,
            ownerType: Owner.Type?,
            ownerId: EntityId?,
            ownerName: String?,
            flockPrefixId: EntityId?,
            flockPrefix: String?,
        ): ParentInfo? {
            return if (
                animalId == null ||
                name == null
            ) {
                null
            } else {
                ParentInfo(
                    animalId = animalId,
                    name = name,
                    owner = Owner.from(ownerId, ownerType, ownerName),
                    flockPrefix = ItemEntry.from(flockPrefixId, flockPrefix)
                )
            }
        }
    }
}
