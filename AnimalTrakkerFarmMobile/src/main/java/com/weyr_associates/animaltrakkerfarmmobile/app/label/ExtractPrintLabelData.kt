package com.weyr_associates.animaltrakkerfarmmobile.app.label

import android.content.SharedPreferences
import android.os.Parcelable
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEntry
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.LoadActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.LoadDefaultIdTypeIds
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.EvalTrait
import com.weyr_associates.animaltrakkerfarmmobile.model.IdBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.mostRecentDateOnOfType
import com.weyr_associates.animaltrakkerfarmmobile.model.oldestDateOnOfType
import kotlinx.parcelize.Parcelize

@Parcelize
data class PrintLabelData(
    val labelText: String,
    val eidNumber: String,
    val secondaryIdInfo: IdBasicInfo? = null
): Parcelable

sealed interface ExtractPrintLabelDataError

data object NoEIDFound : ExtractPrintLabelDataError

class ExtractPrintLabelData(
    private val preferences: SharedPreferences,
    private val loadDefaultIdTypeIds: LoadDefaultIdTypeIds
) {
    suspend fun forStandardLabel(
        idBasicInfoItems: List<IdBasicInfo>
    ): Result<PrintLabelData, ExtractPrintLabelDataError> {
        val defaultIdTypeIds = loadDefaultIdTypeIds()
        return forStandardLabel(
            defaultIdTypeIds.secondaryIdTypeId,
            idBasicInfoItems
        )
    }

    fun forStandardLabel(
        secondaryIdType: Int,
        idBasicInfoItems: List<IdBasicInfo>
    ): Result<PrintLabelData, ExtractPrintLabelDataError> {

        val eidInfo = idBasicInfoItems.mostRecentDateOnOfType(IdType.ID_TYPE_ID_EID)
            ?: return Result.Failure(NoEIDFound)

        val secondaryIdInfo = idBasicInfoItems.mostRecentDateOnOfType(secondaryIdType)

        val labelText = preferences.getString(
            PrintLabel.PREFS_KEY_PRINT_LABEL_TEXT,
            PrintLabel.DEFAULT_PRINT_LABEL_TEXT
        ) ?: PrintLabel.DEFAULT_PRINT_LABEL_TEXT

        return Result.Success(
            PrintLabelData(
                labelText = labelText,
                eidNumber = eidInfo.number,
                secondaryIdInfo = secondaryIdInfo
            )
        )
    }

    suspend fun forStandardLabel(
        eidNumber: String,
        idBasicInfoItems: List<IdBasicInfo>
    ): Result<PrintLabelData, ExtractPrintLabelDataError> {
        val defaultIdTypeIds = loadDefaultIdTypeIds()
        return forStandardLabel(
            eidNumber,
            defaultIdTypeIds.secondaryIdTypeId,
            idBasicInfoItems
        )
    }

    fun forStandardLabel(
        eidNumber: String,
        secondaryIdType: Int,
        idBasicInfoItems: List<IdBasicInfo>
    ): Result<PrintLabelData, ExtractPrintLabelDataError> {

        val secondaryIdInfo = idBasicInfoItems.mostRecentDateOnOfType(secondaryIdType)

        val labelText = preferences.getString(
            PrintLabel.PREFS_KEY_PRINT_LABEL_TEXT,
            PrintLabel.DEFAULT_PRINT_LABEL_TEXT
        ) ?: PrintLabel.DEFAULT_PRINT_LABEL_TEXT

        return Result.Success(
            PrintLabelData(
                labelText = labelText,
                eidNumber = eidNumber,
                secondaryIdInfo = secondaryIdInfo
            )
        )
    }

    suspend fun forOptimalAgRamBSETissueSamples(
        eidString: String?,
        animalBasicInfo: AnimalBasicInfo,
        evaluationEntry: EvaluationEntry
    ): Result<PrintLabelData, ExtractPrintLabelDataError> {
        val eidNumber = extractEidNumber(eidString, animalBasicInfo.ids)
            ?: return Result.Failure(NoEIDFound)
        val ageInYears = animalBasicInfo.ageInYears()
        val breedAbbr = animalBasicInfo.breedAbbreviation
        val scrotalCircScore = evaluationEntry.extractScoreForUnitTraitId(
            EvalTrait.UNIT_TRAIT_ID_SCROTAL_CIRCUMFERENCE
        )
        val bodyConditionScore = evaluationEntry.extractScoreForUnitTraitId(
            EvalTrait.UNIT_TRAIT_ID_BODY_CONDITION_SCORE
        )
        val labelText = "${eidNumber.takeLast(3)}-${ageInYears}-${breedAbbr}-${scrotalCircScore}-${bodyConditionScore}"
        val secondaryIdInfo = with(animalBasicInfo.ids) {
            oldestDateOnOfType(IdType.ID_TYPE_ID_FED) ?:
            oldestDateOnOfType(IdType.ID_TYPE_ID_FARM)
        }
        return Result.Success(
            PrintLabelData(
                labelText = labelText,
                eidNumber = eidNumber,
                secondaryIdInfo = secondaryIdInfo
            )
        )
    }

    private fun extractEidNumber(eidString: String?, idBasicInfoItems: List<IdBasicInfo>): String? {
        return eidString ?: idBasicInfoItems.mostRecentDateOnOfType(IdType.ID_TYPE_ID_EID)?.number
    }
}
