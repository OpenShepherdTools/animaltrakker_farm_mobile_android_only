package com.weyr_associates.animaltrakkerfarmmobile.app.reporting.errors

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.weyr_associates.animaltrakkerfarmmobile.app.core.ErrorReport
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityErrorReportBinding

class ErrorReportActivity : AppCompatActivity() {

    // This is a simple activity, and so we will avoid a view model for now.

    companion object {
        fun newIntent(context: Context, errorReport: ErrorReport) =
            Intent(context, ErrorReportActivity::class.java).apply {
                putExtra(EXTRA_ERROR_REPORT, errorReport)
            }
        private const val EXTRA_ERROR_REPORT = "EXTRA_ERROR_REPORT"
    }

    private val binding by lazy {
        ActivityErrorReportBinding.inflate(layoutInflater)
    }

    private val errorReport by lazy {
        requireNotNull(intent?.getParcelableExtra<ErrorReport>(EXTRA_ERROR_REPORT)) {
            "ErrorReport must be provided as an intent extra."
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.textAction.text = errorReport.action
        binding.textSummary.text = errorReport.summary

        val error = errorReport.error
        binding.containerStackTrace.isVisible = error != null
        binding.textNoStackTraceAvailable.isVisible = error == null
        binding.textStackTrace.text = error?.stackTraceToString() ?: ""
    }
}
