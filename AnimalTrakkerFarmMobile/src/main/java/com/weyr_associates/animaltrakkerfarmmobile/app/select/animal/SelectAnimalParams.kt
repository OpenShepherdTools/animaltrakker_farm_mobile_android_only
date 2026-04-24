package com.weyr_associates.animaltrakkerfarmmobile.app.select.animal

import android.os.Parcelable
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import kotlinx.parcelize.Parcelize

sealed interface SelectAnimalParams : Parcelable {

    @Parcelize
    data class Default(
        val sexStandard: SexStandard? = null
    ) : SelectAnimalParams

    @Parcelize
    data class ParentSelection(
        val speciesId: EntityId,
        val sexStandard: SexStandard
    ) : SelectAnimalParams
}
