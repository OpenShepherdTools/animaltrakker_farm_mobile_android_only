package com.weyr_associates.animaltrakkerfarmmobile.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Premise(
    override val id: EntityId,
    val number: String?,
    val nickname: String?,
    val address: Address?,
    val geoLocation: GeoLocation?,
    val jurisdiction: PremiseJurisdiction?
) : Parcelable, HasIdentity {
    companion object {
        const val ID_PREMISE_UNKNOWN_RAW = "4a04fcfe-889f-4cd9-8abe-bdd59807ad07" //LEGACY ID = 82
        val ID_PREMISE_UNKNOWN = EntityId(ID_PREMISE_UNKNOWN_RAW)
    }
    @Parcelize
    data class Address(
        val address1: String,
        val address2: String?,
        val city: String,
        val state: String,
        val postCode: String,
        val country: String,
    ) : Parcelable {
        companion object {
            fun from(
                address1: String?,
                address2: String?,
                city: String?,
                state: String?,
                postCode: String?,
                country: String?
            ): Address? {
                return if (address1 != null &&
                    city != null &&
                    state != null &&
                    postCode != null &&
                    country != null) {
                    Address(
                        address1 = address1,
                        address2 = address2,
                        city = city,
                        state = state,
                        postCode = postCode,
                        country = country
                    )
                } else null
            }
        }
    }
    @Parcelize
    data class GeoLocation(
        val latitude: Float,
        val longitude: Float
    ) : Parcelable {
        companion object {
            fun from(latitude: Float?, longitude: Float?): GeoLocation? {
                return if (latitude != null && longitude != null) {
                    GeoLocation(latitude, longitude)
                } else null
            }
        }
    }
}
