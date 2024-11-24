package com.weyr_associates.animaltrakkerfarmmobile.app.settings

class LoadDefaultSpeciesId(
    private val loadActiveDefaults: LoadActiveDefaultSettings
) {
    suspend operator fun invoke(): Int {
        return loadActiveDefaults.invoke().speciesId
    }
}
