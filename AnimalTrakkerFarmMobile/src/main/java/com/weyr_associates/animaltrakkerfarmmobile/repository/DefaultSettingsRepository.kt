package com.weyr_associates.animaltrakkerfarmmobile.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.DefaultSettings

interface DefaultSettingsRepository {
    fun queryDefaultSettings(): DefaultSettings
}
