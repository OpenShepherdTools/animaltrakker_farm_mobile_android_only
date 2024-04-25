package com.weyr_associates.animaltrakkerfarmmobile

import android.app.Activity
import android.content.Intent
import androidx.appcompat.app.AlertDialog

fun Activity.checkDatabaseIsPresentThen(onPresent: () -> Unit) {
    if (DatabaseHandler.isDatabasePresent(this)) {
        onPresent.invoke()
    } else {
        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_title_install_database)
            .setMessage(R.string.dialog_message_install_database)
            .setPositiveButton(R.string.yes_label) { _, _ ->
                this.startActivity(Intent(this, LoadAnimalList::class.java))
            }
            .setNegativeButton(R.string.no_label) { _, _ -> }
                .create().show()
    }
}
