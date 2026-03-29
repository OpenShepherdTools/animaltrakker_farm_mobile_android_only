package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.evaluation.EvaluationAction
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionCheckoffBinding

class EvaluationActionViewHolder(
    private val binding: ItemAnimalActionCheckoffBinding,
    private val onActionActivated: (EvaluationAction) -> Unit,
    private val onActionMenuActivated: (EvaluationAction) -> Unit
) : AnimalActionViewHolder(binding.root) {

    fun bind(action: EvaluationAction) {
        binding.root.isEnabled = true
        binding.imageMoreOptions.isEnabled = true
        binding.imageActionIcon.isVisible = false
        binding.textActionName.text = action.configuration.savedEvaluationName
        binding.textActionDescription.isVisible = action.data != null
        binding.textActionDescription.text = action.data?.let { descriptionFor(it) } ?: ""
        binding.root.background = when {
            action.isComplete -> backgroundDrawableActive
            action.isBlocked -> backgroundDrawableBlocked
            else -> backgroundDrawableInactive
        }
        binding.imageCompleteness.setImageDrawable(
            if (action.isComplete) checkBoxDrawableChecked else checkBoxDrawableUnchecked
        )
        binding.root.setOnClickListener {
            onActionActivated.invoke(action)
        }
        binding.imageMoreOptions.setOnClickListener {
            onActionMenuActivated.invoke(action)
        }
    }

    private fun descriptionFor(data: EvaluationAction.EvaluationActionData): String {
        val evaluation = data.savedEvaluation
        val entries = data.entries
        val parts = mutableListOf<String>()
        evaluation.trait01?.let { trait ->
            entries.trait01Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait02?.let { trait ->
            entries.trait02Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait03?.let { trait ->
            entries.trait03Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait04?.let { trait ->
            entries.trait04Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait05?.let { trait ->
            entries.trait05Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait06?.let { trait ->
            entries.trait06Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait07?.let { trait ->
            entries.trait07Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait08?.let { trait ->
            entries.trait08Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait09?.let { trait ->
            entries.trait09Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait10?.let { trait ->
            entries.trait10Score?.let { parts.add("${trait.name}: $it") }
        }
        evaluation.trait11?.let { trait ->
            entries.trait11Score?.let { parts.add("${trait.name}: $it ${trait.units.abbreviation}") }
        }
        evaluation.trait12?.let { trait ->
            entries.trait12Score?.let { parts.add("${trait.name}: $it ${trait.units.abbreviation}") }
        }
        evaluation.trait13?.let { trait ->
            entries.trait13Score?.let { parts.add("${trait.name}: $it ${trait.units.abbreviation}") }
        }
        evaluation.trait14?.let { trait ->
            entries.trait14Score?.let { parts.add("${trait.name}: $it ${trait.units.abbreviation}") }
        }
        evaluation.trait15?.let { trait ->
            entries.trait15Score?.let { parts.add("${trait.name}: $it ${trait.units.abbreviation}") }
        }
        evaluation.trait16?.let { trait ->
            entries.trait16OptionId?.let { optionId ->
                trait.options.firstOrNull { it.id == optionId }
                    ?.let { parts.add("${trait.name}: ${it.name}") }
            }
        }
        evaluation.trait17?.let { trait ->
            entries.trait17OptionId?.let { optionId ->
                trait.options.firstOrNull { it.id == optionId }
                    ?.let { parts.add("${trait.name}: ${it.name}") }
            }
        }
        evaluation.trait18?.let { trait ->
            entries.trait18OptionId?.let { optionId ->
                trait.options.firstOrNull { it.id == optionId }
                    ?.let { parts.add("${trait.name}: ${it.name}") }
            }
        }
        evaluation.trait19?.let { trait ->
            entries.trait19OptionId?.let { optionId ->
                trait.options.firstOrNull { it.id == optionId }
                    ?.let { parts.add("${trait.name}: ${it.name}") }
            }
        }
        evaluation.trait20?.let { trait ->
            entries.trait20OptionId?.let { optionId ->
                trait.options.firstOrNull { it.id == optionId }
                    ?.let { parts.add("${trait.name}: ${it.name}") }
            }
        }
        return parts.joinToString(", ")
    }
}
