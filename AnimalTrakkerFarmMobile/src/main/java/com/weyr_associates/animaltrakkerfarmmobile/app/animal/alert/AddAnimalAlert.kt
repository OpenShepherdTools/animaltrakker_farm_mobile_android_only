package com.weyr_associates.animaltrakkerfarmmobile.app.animal.alert

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.alert.AddAlertAction
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import java.util.UUID

object AddAnimalAlert {

    const val ACTION_ADD_ALERT_FOR_ANIMAL = "ACTION_ADD_ALERT_FOR_ANIMAL"
    const val ACTION_NEW_CONFIGURATION = "ACTION_NEW_CONFIGURATION"
    const val ACTION_EDIT_CONFIGURATION = "ACTION_EDIT_CONFIGURATION"

    const val EXTRA_ANIMAL_ID = "EXTRA_ANIMAL_ID"
    const val EXTRA_ANIMAL_NAME = "EXTRA_ANIMAL_NAME"

    const val EXTRA_EDIT_ACTION_ID = "EXTRA_EDIT_ACTION_ID"

    const val EXTRA_ALERT_CONFIGURATION = "EXTRA_ALERT_CONFIGURATION"

    data class Request(
        val animalId: EntityId,
        val animalName: String
    )

    data class Result(
        val animalId: EntityId,
        val success: Boolean
    )

    class Contract : ActivityResultContract<Request, Result>() {
        override fun createIntent(context: Context, input: Request): Intent {
            return AddAnimalAlertActivity.newIntentToAddForAnimal(context, input.animalId, input.animalName)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): Result {
            val isSuccess = resultCode == Activity.RESULT_OK
            return Result(
                animalId = if (isSuccess) {
                    requireNotNull(intent).getParcelableExtra(EXTRA_ANIMAL_ID)
                        ?: EntityId.UNKNOWN
                } else EntityId.UNKNOWN,
                success = isSuccess
            )
        }
    }

    class ConfigureContract : ActivityResultContract<Unit, AddAlertAction.Configuration?>() {
        override fun createIntent(context: Context, input: Unit): Intent {
            return AddAnimalAlertActivity.newIntentToConfigure(context)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): AddAlertAction.Configuration? {
            return when (resultCode) {
                Activity.RESULT_OK -> intent?.getParcelableExtra<AddAlertAction.Configuration>(EXTRA_ALERT_CONFIGURATION)
                else -> null
            }
        }
    }

    data class EditConfigRequest(
        val actionId: UUID,
        val configuration: AddAlertAction.Configuration
    )

    data class EditConfigResult(
        val actionId: UUID,
        val configuration: AddAlertAction.Configuration
    )

    class EditConfigurationContract : ActivityResultContract<EditConfigRequest, EditConfigResult?>() {
        override fun createIntent(context: Context, input: EditConfigRequest): Intent {
            return AddAnimalAlertActivity.newIntentEditConfiguration(context, input.actionId, input.configuration)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): EditConfigResult? {
            return when (resultCode) {
                Activity.RESULT_OK -> {
                    EditConfigResult(
                        actionId = requireNotNull(intent?.getSerializableExtra(EXTRA_EDIT_ACTION_ID) as UUID),
                        configuration = requireNotNull(intent.getParcelableExtra(EXTRA_ALERT_CONFIGURATION))
                    )
                }
                else -> null
            }
        }
    }
}
