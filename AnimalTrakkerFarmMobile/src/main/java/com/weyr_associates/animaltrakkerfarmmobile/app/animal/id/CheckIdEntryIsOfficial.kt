package com.weyr_associates.animaltrakkerfarmmobile.app.animal.id

import com.weyr_associates.animaltrakkerfarmmobile.model.IdType

class CheckIdEntryIsOfficial {

    companion object {
        val OFFICIAL_COUNTRY_CODES = setOf(
            "840", //USA
            "124", //Canada
            "484", //Mexico
            "826", //UK
            "756", //Switzerland
        )
    }

    operator fun invoke(idEntry: IdEntry): Boolean {
        return when (idEntry.type.id) {
            IdType.ID_TYPE_ID_EID -> {
                IdFormat.isEIDFormat(idEntry.number) &&
                        OFFICIAL_COUNTRY_CODES.contains(
                            IdFormat.extractEIDCountryCode(idEntry.number)
                        )
            }
            IdType.ID_TYPE_ID_NUES -> true
            else -> false
        }
    }
}
