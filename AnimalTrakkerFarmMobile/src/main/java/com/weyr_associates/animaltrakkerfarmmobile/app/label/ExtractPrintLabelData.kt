package com.weyr_associates.animaltrakkerfarmmobile.app.label

import android.content.SharedPreferences
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.model.IdBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.mostRecentDateOnOfType

data class PrintLabelData(
    val labelText: String,
    val eidNumber: String,
    val secondaryIdInfo: IdBasicInfo? = null
)

sealed interface ExtractPrintLabelDataError
data object NoEIDFound : ExtractPrintLabelDataError

class ExtractPrintLabelData(private val preferences: SharedPreferences) {

    operator fun invoke(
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

    operator fun invoke(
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
}
