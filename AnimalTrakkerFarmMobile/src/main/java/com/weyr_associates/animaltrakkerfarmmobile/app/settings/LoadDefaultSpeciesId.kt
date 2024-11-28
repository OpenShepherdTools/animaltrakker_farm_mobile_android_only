package com.weyr_associates.animaltrakkerfarmmobile.app.settings

import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

class LoadDefaultSpeciesId(
    private val loadActiveDefaults: LoadActiveDefaultSettings
) {
    suspend operator fun invoke(): EntityId {
        return loadActiveDefaults.invoke().speciesId
    }
}
