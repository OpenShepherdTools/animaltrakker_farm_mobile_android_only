package com.weyr_associates.animaltrakkerfarmmobile.app.settings

import android.content.Context
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

class LoadDefaultWeightUnitsId(
    private val loadActiveDefaults: LoadActiveDefaultSettings
) {
    companion object {
        fun from(context: Context, databaseHandler: DatabaseHandler): LoadDefaultWeightUnitsId {
            return LoadDefaultWeightUnitsId(
                LoadActiveDefaultSettings.from(
                    context.applicationContext,
                    databaseHandler
                )
            )
        }
    }

    suspend operator fun invoke(): EntityId {
        return loadActiveDefaults.invoke().weightUnitsId
    }
}
