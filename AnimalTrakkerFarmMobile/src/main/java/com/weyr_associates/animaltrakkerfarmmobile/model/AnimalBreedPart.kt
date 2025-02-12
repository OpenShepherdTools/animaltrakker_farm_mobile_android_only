package com.weyr_associates.animaltrakkerfarmmobile.model

data class AnimalBreed(
    val id: EntityId,
    val animalId: EntityId,
    val breedId: EntityId,
    val breedName: String,
    val percentage: Float
)
