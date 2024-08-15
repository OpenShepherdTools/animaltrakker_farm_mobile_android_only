package com.weyr_associates.animaltrakkerfarmmobile.app.animal

import android.app.Activity
import android.content.Context
import androidx.appcompat.app.AlertDialog
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.add.SimpleAddAnimalActivity
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType

object AnimalDialogs {
    fun showAnimalAlert(context: Context, alertText: String) {
        AlertDialog.Builder(context)
            .setTitle(R.string.alert_warning)
            .setMessage(alertText)
            .setPositiveButton(R.string.ok) { _, _ -> /*NO-OP*/ }
            .create()
            .show()
    }

    fun promptToAddAnimalWithEID(activity: Activity, eidNumber: String, requestCode: Int) {
        android.app.AlertDialog.Builder(activity)
            .setTitle(R.string.dialog_title_add_animal_from_unknown_eid)
            .setMessage(activity.getString(R.string.dialog_message_add_animal_from_unknown_eid, eidNumber))
            .setPositiveButton(R.string.yes_label) { _, _ ->
                SimpleAddAnimalActivity.startToAddAndSelect(
                    activity,
                    IdType.ID_TYPE_ID_EID,
                    eidNumber,
                    requestCode
                )
            }
            .setNegativeButton(R.string.no_label) { _, _ -> /*NO-OP*/ }
            .create()
            .show()
    }

}
