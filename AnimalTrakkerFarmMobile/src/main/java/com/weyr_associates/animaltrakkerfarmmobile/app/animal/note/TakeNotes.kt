package com.weyr_associates.animaltrakkerfarmmobile.app.animal.note

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.notes.TakeNotesAction
import java.util.UUID

object TakeNotes {

    const val ACTION_NEW_CONFIGURATION = "ACTION_NEW_CONFIGURATION"

    const val ACTION_EDIT_CONFIGURATION = "ACTION_EDIT_CONFIGURATION"

    const val EXTRA_ANIMAL_ID = "EXTRA_ANIMAL_ID"

    const val EXTRA_ACTION_ID = "EXTRA_ACTION_ID"

    const val EXTRA_CONFIGURATION = "EXTRA_CONFIGURATION"

    class NewConfigurationContract : ActivityResultContract<Unit, TakeNotesAction.Configuration?>() {

        override fun createIntent(context: Context, input: Unit): Intent {
            return TakeNotesActivity.newIntentToConfigure(context)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): TakeNotesAction.Configuration? {
            return when (resultCode) {
                Activity.RESULT_OK -> {
                    intent?.getParcelableExtra<TakeNotesAction.Configuration>(EXTRA_CONFIGURATION)
                }
                else -> null
            }
        }
    }

    data class EditConfigRequest(
        val actionId: UUID,
        val configuration: TakeNotesAction.Configuration
    )

    data class EditConfigResult(
        val actionId: UUID,
        val configuration: TakeNotesAction.Configuration
    )

    class EditConfigurationContract : ActivityResultContract<EditConfigRequest, EditConfigResult?>() {

        override fun createIntent(context: Context, input: EditConfigRequest): Intent {
            return TakeNotesActivity.newIntentToEditConfiguration(context, input.actionId, input.configuration)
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
