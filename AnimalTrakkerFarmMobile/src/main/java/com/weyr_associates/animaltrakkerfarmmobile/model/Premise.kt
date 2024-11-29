package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Premise(
    override val id: EntityId
) : Parcelable, HasIdentity {
    companion object {
        const val ID_PREMISE_UNKNOWN_RAW = "00000000-0000-0000-0000-000000000082" //TODO: UUID CONSTANT
        val ID_PREMISE_UNKNOWN = EntityId(ID_PREMISE_UNKNOWN_RAW)
    }
}
