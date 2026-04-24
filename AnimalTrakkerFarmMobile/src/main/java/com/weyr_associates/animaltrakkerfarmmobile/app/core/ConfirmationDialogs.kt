package com.weyr_associates.animaltrakkerfarmmobile.app.core

import android.content.Context
import androidx.appcompat.app.AlertDialog
import com.weyr_associates.animaltrakkerfarmmobile.R

object ConfirmationDialogs {

    fun confirmClearData(context: Context, onConfirm: () -> Unit) {
        AlertDialog.Builder(context)
            .setTitle(R.string.dialog_title_confirm_clear_data)
            .setMessage(R.string.dialog_message_confirm_clear_data)
            .setPositiveButton(R.string.btn_continue) { _, _ -> onConfirm() }
            .setNegativeButton(R.string.btn_cancel) { _, _ -> }
            .create()
            .show()
    }
}
