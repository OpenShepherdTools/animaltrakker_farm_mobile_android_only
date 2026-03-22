package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import java.util.UUID

object ConfigureTissueSample {

    const val ACTION_CONFIGURE = "ACTION_CONFIGURE"

    const val ACTION_EDIT = "ACTION_EDIT"

    const val EXTRA_ACTION_ID = "EXTRA_ACTION_ID"

    const val EXTRA_CONFIGURATION = "EXTRA_CONFIGURATION"

    class ConfigureContract : ActivityResultContract<Unit, TissueSampleAction.Configuration?>() {

        override fun createIntent(context: Context, input: Unit): Intent {
            return ConfigureTissueSampleActivity.newIntentToConfigure(context)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): TissueSampleAction.Configuration? {
            return when (resultCode) {
                Activity.RESULT_OK -> {
                    requireNotNull(intent?.getParcelableExtra<TissueSampleAction.Configuration>(EXTRA_CONFIGURATION))
                }
                else -> null
            }
        }
    }

    data class EditConfigRequest(
        val actionId: UUID,
        val configuration: TissueSampleAction.Configuration
    )

    data class EditConfigResult(
        val actionId: UUID,
        val configuration: TissueSampleAction.Configuration
    )

    class EditConfigurationContract : ActivityResultContract<EditConfigRequest, EditConfigResult?>() {

        override fun createIntent(context: Context, input: EditConfigRequest): Intent {
            return ConfigureTissueSampleActivity.newIntentToEditConfiguration(context, input.actionId, input.configuration)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): EditConfigResult? {
            return when (resultCode) {
                Activity.RESULT_OK -> {
                    EditConfigResult(
                        actionId = requireNotNull(intent?.getSerializableExtra(EXTRA_ACTION_ID) as? UUID),
                        configuration = requireNotNull(intent.getParcelableExtra(EXTRA_CONFIGURATION))
                    )
                }
                else -> null
            }
        }
    }
}
