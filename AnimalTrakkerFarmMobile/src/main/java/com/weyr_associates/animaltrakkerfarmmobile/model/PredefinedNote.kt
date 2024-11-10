package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PredefinedNote(
    override val id: Int,
    val text: String,
    val userId: Int,
    val userType: UserType,
    val order: Int
): Parcelable, HasIdentity<Int> {
    companion object {

        const val ID_TRIMMED_HOOVES_ALL = 14
        const val ID_TRIMMED_HOOF_FRONT_LEFT = 153
        const val ID_TRIMMED_HOOF_FRONT_RIGHT = 154
        const val ID_TRIMMED_HOOF_HIND_LEFT = 155
        const val ID_TRIMMED_HOOF_HIND_RIGHT = 156

        const val ID_FOOT_ROT_HOOVES_ALL = 163
        const val ID_FOOT_ROT_HOOF_FRONT_LEFT = 164
        const val ID_FOOT_ROT_HOOF_FRONT_RIGHT = 165
        const val ID_FOOT_ROT_HOOF_HIND_LEFT = 166
        const val ID_FOOT_ROT_HOOF_HIND_RIGHT = 167

        const val ID_FOOT_SCALD_HOOVES_ALL = 158
        const val ID_FOOT_SCALD_HOOF_FRONT_LEFT = 159
        const val ID_FOOT_SCALD_HOOF_FRONT_RIGHT = 160
        const val ID_FOOT_SCALD_HOOF_HIND_LEFT = 161
        const val ID_FOOT_SCALD_HOOF_HIND_RIGHT = 162

        const val ID_HORN_QUALITY_GOOD_ALL = 32
        const val ID_HORN_QUALITY_BAD_ALL = 33
        const val ID_HORN_QUALITY_BAD_LEFT = 12
        const val ID_HORN_QUALITY_BAD_RIGHT = 11

        const val ID_HORN_SAWED_LEFT = 10
        const val ID_HORN_SAWED_RIGHT = 9

        const val ID_SHORN = 23
        const val ID_SHOD = 152
        const val ID_WEANED = 157
    }
}
