package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.drug

import android.os.Parcelable
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.AnimalAction
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugLocation
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugApplicationInfo
import kotlinx.parcelize.Parcelize
import java.util.UUID

@Parcelize
data class DrugAction(
    val configuration: Configuration,
    override val actionId: UUID = UUID.randomUUID(),
    override val isComplete: Boolean = configuration.autoComplete,
    val isActionable: Boolean
) : AnimalAction, Parcelable {
    @Parcelize
    data class Configuration(
        val drugApplicationInfo: DrugApplicationInfo,
        val location: DrugLocation,
        val autoComplete: Boolean = true
    ) : Parcelable

    fun reset(): DrugAction {
        return copy(isComplete = configuration.autoComplete)
    }
}
