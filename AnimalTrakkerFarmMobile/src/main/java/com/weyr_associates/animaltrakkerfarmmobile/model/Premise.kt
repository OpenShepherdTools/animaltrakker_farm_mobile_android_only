package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Premise(
    override val id: EntityId
) : Parcelable, HasIdentity {
    companion object {
        const val ID_PREMISE_UNKNOWN_RAW = "4a04fcfe-889f-4cd9-8abe-bdd59807ad07" //LEGACY ID = 82
        val ID_PREMISE_UNKNOWN = EntityId(ID_PREMISE_UNKNOWN_RAW)
    }
}
