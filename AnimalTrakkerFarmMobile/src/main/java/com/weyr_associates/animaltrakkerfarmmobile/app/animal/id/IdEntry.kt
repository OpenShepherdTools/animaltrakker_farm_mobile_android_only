package com.weyr_associates.animaltrakkerfarmmobile.app.animal.id

import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor
import com.weyr_associates.animaltrakkerfarmmobile.model.IdLocation
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType

data class IdEntry(
    val number: String,
    val type: IdType,
    val color: IdColor,
    val location: IdLocation,
    val isOfficial: Boolean = false,
)
