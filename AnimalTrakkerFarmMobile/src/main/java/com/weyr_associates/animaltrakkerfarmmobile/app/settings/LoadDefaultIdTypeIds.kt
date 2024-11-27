package com.weyr_associates.animaltrakkerfarmmobile.app.settings

import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

data class DefaultIdTypeIds(
    val primaryIdTypeId: EntityId,
    val secondaryIdTypeId: EntityId,
    val tertiaryIdTypeId: EntityId
)

class LoadDefaultIdTypeIds(
    private val loadActiveDefaults: LoadActiveDefaultSettings
) {
    suspend operator fun invoke(): DefaultIdTypeIds {
        return loadActiveDefaults.invoke().let {
            DefaultIdTypeIds(
                it.idTypeIdPrimary,
                it.idTypeIdSecondary,
                it.idTypeIdTertiary
            )
        }
    }
}
