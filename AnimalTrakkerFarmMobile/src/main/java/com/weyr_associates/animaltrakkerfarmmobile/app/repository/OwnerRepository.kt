package com.weyr_associates.animaltrakkerfarmmobile.app.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.OwnerId

interface OwnerRepository {
    fun queryOwners(): List<Owner>
    fun queryOwner(ownerId: EntityId, typeId: Int): Owner?
    fun queryOwner(ownerId: OwnerId): Owner?
}
