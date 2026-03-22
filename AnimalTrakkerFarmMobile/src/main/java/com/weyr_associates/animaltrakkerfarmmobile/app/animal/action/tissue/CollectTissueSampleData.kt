package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Parcelable
import androidx.activity.result.contract.ActivityResultContract
import kotlinx.parcelize.Parcelize
import java.util.UUID

object CollectTissueSampleData {

    const val EXTRA_REQUEST = "EXTRA_REQUEST"
    const val EXTRA_RESULT = "EXTRA_RESULT"

    @Parcelize
    data class Request(
        val actionId: UUID,
        val requireContainerId: Boolean,
        val requireContainerExpDate: Boolean,
        val sampleCollection: TissueSampleAction.SampleCollection
    ) : Parcelable

    @Parcelize
    data class Result(
        val actionId: UUID,
        val sampleCollection: TissueSampleAction.SampleCollection
    ) : Parcelable

    class CollectDataContract : ActivityResultContract<Request, Result?>() {
        override fun createIntent(context: Context, input: Request): Intent {
            return CollectTissueSampleDataActivity.newIntent(context, input)
        }

        override fun parseResult(resultCode: Int, intent: Intent?): Result? {
            return when (resultCode) {
                Activity.RESULT_OK -> {
                    requireNotNull(intent?.getParcelableExtra(EXTRA_RESULT))
                }
                else -> null
            }
        }
    }
}
