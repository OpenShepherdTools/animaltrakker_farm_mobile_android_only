package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue

import android.os.Parcelable
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.AnimalAction
import com.weyr_associates.animaltrakkerfarmmobile.model.Laboratory
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleContainerType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTest
import kotlinx.parcelize.Parcelize
import java.time.LocalDate
import java.util.UUID

data class TissueSampleAction(
    val configuration: Configuration,
    val sampleCollection: SampleCollection = if (configuration.shouldAutoMarkCollected)
        Collected() else NotCollected,
    val labelPrinted: Boolean = false,
    override val actionId: UUID = UUID.randomUUID()
) : AnimalAction {

    @Parcelize
    data class Configuration(
        val type: TissueSampleType,
        val test: TissueTest,
        val container: TissueSampleContainerType,
        val laboratory: Laboratory,
        val requireContainerId: Boolean,
        val requireContainerExpDate: Boolean,
        val requirePrintedLabel: Boolean,
        val shouldAutoMarkCollected: Boolean
    ) : Parcelable {
        init {
            require(!shouldAutoMarkCollected || (!requireContainerId && !requireContainerExpDate)) {
                "shouldAutoMarkCollected cannot be true if there are container data collection requirements."
            }
        }
        val hasSampleCollectionRequirements: Boolean
            get() = requireContainerId || requireContainerExpDate
    }


    sealed interface SampleCollection : Parcelable

    @Parcelize
    data object NotCollected : SampleCollection

    @Parcelize
    data class Collected(
        val containerId: String? = null,
        val expirationDate: LocalDate? = null
    ) : SampleCollection

    override val isComplete: Boolean
        get() = sampleCollection.let {
            it is Collected && (!configuration.requireContainerId || it.containerId != null) &&
                    (!configuration.requireContainerExpDate || it.expirationDate != null)
        }

    override val isBlocked: Boolean
        get() = isComplete && configuration.requirePrintedLabel && !labelPrinted
}
