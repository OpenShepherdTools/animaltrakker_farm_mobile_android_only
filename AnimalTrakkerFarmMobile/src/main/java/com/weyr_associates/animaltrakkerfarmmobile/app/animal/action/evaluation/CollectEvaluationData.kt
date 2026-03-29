package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.evaluation

import android.app.Activity
import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEntries
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import java.util.UUID

object CollectEvaluationData {

    const val EXTRA_ACTION_ID = "EXTRA_ACTION_ID"
    const val EXTRA_SAVED_EVALUATION_ID = "EXTRA_SAVED_EVALUATION_ID"
    const val EXTRA_EXISTING_ENTRIES = "EXTRA_EXISTING_ENTRIES"
    const val EXTRA_RESULT_DATA = "EXTRA_RESULT_DATA"

    data class Request(
        val actionId: UUID,
        val savedEvaluationId: EntityId,
        val existingEntries: EvaluationEntries?
    )

    data class Result(
        val actionId: UUID,
        val data: EvaluationAction.EvaluationActionData
    )

    class Contract : ActivityResultContract<Request, Result?>() {

        override fun createIntent(context: Context, input: Request): Intent {
            return Intent(context, CollectEvaluationDataActivity::class.java).apply {
                putExtra(EXTRA_ACTION_ID, input.actionId)
                putExtra(EXTRA_SAVED_EVALUATION_ID, input.savedEvaluationId)
                putExtra(EXTRA_EXISTING_ENTRIES, input.existingEntries)
            }
        }

        override fun parseResult(resultCode: Int, intent: Intent?): Result? {
            return when (resultCode) {
                Activity.RESULT_OK -> {
                    Result(
                        actionId = requireNotNull(intent?.getSerializableExtra(EXTRA_ACTION_ID) as? UUID),
                        data = requireNotNull(intent?.getParcelableExtra(EXTRA_RESULT_DATA))
                    )
                }
                else -> null
            }
        }
    }
}
