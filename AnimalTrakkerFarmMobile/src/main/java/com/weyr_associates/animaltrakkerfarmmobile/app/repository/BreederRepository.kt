package com.weyr_associates.animaltrakkerfarmmobile.app.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.Breeder
import com.weyr_associates.animaltrakkerfarmmobile.model.BreederId
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

interface BreederRepository {
    fun queryBreeders(): List<Breeder>
    fun queryBreeder(breederId: EntityId, typeId: Int): Breeder?
    fun queryBreeder(breederId: BreederId): Breeder?
}
