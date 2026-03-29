package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.evaluation

import android.os.Parcelable
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.AnimalAction
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEntries
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.SavedEvaluation
import kotlinx.parcelize.Parcelize
import java.util.UUID

data class EvaluationAction(
    val configuration: Configuration,
    val data: EvaluationActionData? = null,
    override val actionId: UUID = UUID.randomUUID(),
) : AnimalAction {

    @Parcelize
    data class Configuration(
        val savedEvaluationId: EntityId,
        val savedEvaluationName: String,
        val isRequired: Boolean
    ) : Parcelable

    @Parcelize
    data class EvaluationActionData(
        val savedEvaluation: SavedEvaluation,
        val entries: EvaluationEntries
    ) : Parcelable

    override val isComplete: Boolean
        get() = data != null

    override val isBlocked: Boolean
        get() = configuration.isRequired && !isComplete

    fun reset(): EvaluationAction = copy(data = null)
}
