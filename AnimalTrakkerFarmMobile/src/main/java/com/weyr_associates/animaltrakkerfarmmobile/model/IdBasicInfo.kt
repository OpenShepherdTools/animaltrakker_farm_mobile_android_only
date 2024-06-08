package com.weyr_associates.animaltrakkerfarmmobile.model

data class IdBasicInfo(
    override val id: Int,
    val typeName: String,
    val colorAbbreviation: String,
    val locationAbbreviation: String
) : HasIdentity<Int>
