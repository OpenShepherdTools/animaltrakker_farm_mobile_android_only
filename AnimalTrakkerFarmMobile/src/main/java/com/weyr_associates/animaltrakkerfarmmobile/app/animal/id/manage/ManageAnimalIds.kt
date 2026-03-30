package com.weyr_associates.animaltrakkerfarmmobile.app.animal.id.manage

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

object ManageAnimalIds {

    const val EXTRA_ANIMAL_ID = "EXTRA_ANIMAL_ID"

    data class Result(
        val animalId: EntityId,
        val idsChanged: Boolean
    )

    class Contract : ActivityResultContract<EntityId, Result?>() {
        override fun createIntent(context: Context, input: EntityId): Intent {
            return ManageAnimalIdsActivity.newIntentForAnimal(context, input)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): Result? {
            return when (resultCode) {
                Activity.RESULT_OK -> {
                    Result(
                        animalId = requireNotNull(intent?.getParcelableExtra(EXTRA_ANIMAL_ID)),
                        idsChanged = true
                    )
                }
                else -> null
            }
        }
    }
}
