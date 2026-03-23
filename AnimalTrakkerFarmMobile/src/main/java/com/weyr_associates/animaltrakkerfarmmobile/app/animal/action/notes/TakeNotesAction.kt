package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.notes

import android.os.Parcelable
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.AnimalAction
import com.weyr_associates.animaltrakkerfarmmobile.model.PredefinedNote
import kotlinx.parcelize.Parcelize
import java.util.UUID

data class TakeNotesAction(
    val configuration: Configuration,
    val shouldTakeNotes: Boolean = configuration.shouldAutomaticallyTake,
    override val actionId: UUID = UUID.randomUUID(),
) : AnimalAction {

    @Parcelize
    data class Configuration(
        val customNote: String?,
        val predefinedNotes: List<PredefinedNote>,
        val shouldAutomaticallyTake: Boolean = true
    ) : Parcelable

    override val isComplete: Boolean
        get() = shouldTakeNotes

    fun reset(): TakeNotesAction {
        return copy(shouldTakeNotes = configuration.shouldAutomaticallyTake)
    }
}
