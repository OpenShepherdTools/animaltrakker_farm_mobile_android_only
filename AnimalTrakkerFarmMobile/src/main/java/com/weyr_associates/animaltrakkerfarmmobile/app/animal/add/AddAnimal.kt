package com.weyr_associates.animaltrakkerfarmmobile.app.animal.add

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract

object AddAnimal {

    const val ACTION_ADD_AND_SELECT = "ACTION_ADD_AND_SELECT"

    const val EXTRA_PRIMARY_ID_TYPE_ID = "EXTRA_PRIMARY_ID_TYPE_ID"
    const val EXTRA_PRIMARY_ID_NUMBER = "EXTRA_PRIMARY_ID_NUMBER"

    const val EXTRA_RESULTING_ANIMAL_NAME = "EXTRA_RESULTING_ANIMAL_NAME"
    const val EXTRA_RESULTING_ANIMAL_ID = "EXTRA_RESULTING_ANIMAL_ID"

    data class Request(
        val idTypeId: Int,
        val idNumber: String
    )

    data class Result(
        val animalId: Int,
        val animalName: String
    )

    class Contract : ActivityResultContract<Request, Result?>() {
        override fun createIntent(context: Context, input: Request): Intent {
            return SimpleAddAnimalActivity.newIntentToAddAndSelect(
                context,
                input.idTypeId,
                input.idNumber
            )
        }

        override fun getSynchronousResult(
            context: Context,
            input: Request
        ): SynchronousResult<Result?>? = null

        override fun parseResult(resultCode: Int, intent: Intent?): Result? {
            return intent?.let {
                val animalId = intent.getIntExtra(EXTRA_RESULTING_ANIMAL_ID, -1)
                animalId.takeIf { it != -1 }?.let {
                    Result(animalId, intent.getStringExtra(EXTRA_RESULTING_ANIMAL_NAME) ?: "")
                }
            }
        }
    }
}
