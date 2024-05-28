package com.weyr_associates.animaltrakkerfarmmobile.repository

import com.weyr_associates.animaltrakkerfarmmobile.model.DefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.model.ItemEntry

interface DefaultSettingsRepository {
    fun queryDefaultSettingsEntries(): List<ItemEntry>
    fun queryDefaultSettings(): DefaultSettings
}
