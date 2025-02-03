package com.weyr_associates.animaltrakkerfarmmobile.app.settings

import android.content.Context
import com.weyr_associates.animaltrakkerfarmmobile.model.DefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.DefaultSettingsRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.DefaultSettingsRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LoadActiveDefaultSettings(
    private val activeDefaultSettings: ActiveDefaultSettings,
    private val defaultSettingsRepo: DefaultSettingsRepository
) {
    companion object {
        fun from(context: Context, databaseHandler: DatabaseHandler): LoadActiveDefaultSettings {
            return LoadActiveDefaultSettings(
                ActiveDefaultSettings.from(context.applicationContext),
                DefaultSettingsRepositoryImpl(databaseHandler)
            )
        }
    }

    suspend operator fun invoke(): DefaultSettings {
        val defaultSettingsId = activeDefaultSettings.loadActiveDefaultSettingsId()
        return withContext(Dispatchers.IO) {
            requireNotNull(
                defaultSettingsRepo.queryDefaultSettingsById(defaultSettingsId)
            )
        }
    }
}
