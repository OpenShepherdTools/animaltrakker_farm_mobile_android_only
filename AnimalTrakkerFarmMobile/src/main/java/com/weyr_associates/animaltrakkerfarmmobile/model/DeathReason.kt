package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class DeathReason(
    override val id: EntityId,
    val reason: String,
    val userId: EntityId,
    val userType: UserType,
    val order: Int
) : Parcelable, HasIdentity {
    companion object {
        const val ID_DEATH_REASON_UNKNOWN_RAW = 14L
        val ID_DEATH_REASON_UNKNOWN = EntityId(ID_DEATH_REASON_UNKNOWN_RAW)
        const val DEATH_REASON_MISSING = "Death Reason Missing"
    }
}
