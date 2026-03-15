package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.alert

import android.os.Parcelable
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.AnimalAction
import kotlinx.parcelize.Parcelize
import java.util.UUID

data class AddAlertAction(
    val configuration: Configuration,
    val shouldAddAlert: Boolean = configuration.shouldAutomaticallyAdd,
    override val actionId: UUID = UUID.randomUUID(),
) : AnimalAction {
    @Parcelize
    data class Configuration(
        val alertText: String,
        val shouldAutomaticallyAdd: Boolean = true
    ) : Parcelable

    override val isComplete: Boolean
        get() = shouldAddAlert

    fun reset(): AddAlertAction {
        return copy(shouldAddAlert = configuration.shouldAutomaticallyAdd)
    }
}
