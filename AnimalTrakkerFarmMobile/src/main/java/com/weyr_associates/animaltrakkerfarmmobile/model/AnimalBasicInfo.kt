package com.weyr_associates.animaltrakkerfarmmobile.model

data class AnimalBasicInfo(
    override val id: Int,
    override val name: String,
    val flockPrefix: String?,
    val ownerName: String?,
    val ids: List<IdBasicInfo> = emptyList(),
    val speciesId: Int,
    val speciesCommonName: String
) : HasIdentity<Int>, HasName
