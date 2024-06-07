package com.weyr_associates.animaltrakkerfarmmobile.model

data class AnimalBasicInfo(
    override val id: Int,
    override val name: String,
): HasIdentity<Int>, HasName
