package com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation

import com.weyr_associates.animaltrakkerfarmmobile.model.EvalTrait
import com.weyr_associates.animaltrakkerfarmmobile.model.EvalTraitOption

object EvaluationAlerts {
    fun simpleSort(evaluationEntry: EvaluationEntry): String {
        val sortOptionId = evaluationEntry.extractOptionIdForOptionTraitId(
            EvalTrait.OPTION_TRAIT_ID_SIMPLE_SORT
        )
        return when (sortOptionId) {
            EvalTraitOption.ID_SIMPLE_SORT_KEEP -> "Keep"
            EvalTraitOption.ID_SIMPLE_SORT_SHIP -> "Ship"
            EvalTraitOption.ID_SIMPLE_SORT_CULL -> "Cull"
            EvalTraitOption.ID_SIMPLE_SORT_OTHER -> "Other"
            else -> "Unknown Sort"
        }
    }

    fun simpleLambing(evaluationEntry: EvaluationEntry): String {
        return with(evaluationEntry) {
            val numWetherLambs = extractScoreForTraitId(EvalTrait.TRAIT_ID_WETHER_LAMBS_BORN)
            val numEweLambs = extractScoreForTraitId(EvalTrait.TRAIT_ID_EWE_LAMBS_BORN)
            val numRamLambs = extractScoreForTraitId(EvalTrait.TRAIT_ID_RAM_LAMBS_BORN)
            val numUnkSexLambs = extractScoreForTraitId(EvalTrait.TRAIT_ID_UNK_SEX_LAMBS_BORN)
            val numStillbornLambs = extractScoreForTraitId(EvalTrait.TRAIT_ID_STILL_BORN_LAMBS_BORN)
            val numAbortedLambs = extractScoreForTraitId(EvalTrait.TRAIT_ID_ABORTED_LAMBS)
            val numAdoptedLambs = extractScoreForTraitId(EvalTrait.TRAIT_ID_ADOPTED_LAMBS)

            buildString {
                appendLine("Lambed Already")
                appendLine("$numWetherLambs Wether Lambs")
                appendLine("$numEweLambs Ewe Lambs")
                appendLine("$numRamLambs Ram Lambs")
                appendLine("$numUnkSexLambs Unknown Sex Lambs")
                appendLine("$numStillbornLambs Stillborn Lambs")
                appendLine("$numAbortedLambs Aborted Lambs")
                append("$numAdoptedLambs Adopted Lambs")
            }
        }
    }
}
