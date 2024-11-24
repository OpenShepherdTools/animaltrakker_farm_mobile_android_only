package com.weyr_associates.animaltrakkerfarmmobile.app.settings

class LoadDefaultSpecies(
    private val loadActiveDefaults: LoadActiveDefaultSettings
) {
    suspend operator fun invoke(): Int {
        return loadActiveDefaults.invoke().speciesId
    }
}
