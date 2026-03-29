package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.evaluation

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.CompoundButton
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.observeOneTimeEventsOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.updateCheckedState
import com.weyr_associates.animaltrakkerfarmmobile.app.select.evaluationItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityConfigureEvaluationActionBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.ItemEntry
import java.util.UUID

class ConfigureEvaluationActionActivity : AppCompatActivity() {

    companion object {
        fun newIntentToConfigure(context: Context) =
            Intent(context, ConfigureEvaluationActionActivity::class.java).apply {
                action = ConfigureEvaluationAction.ACTION_CONFIGURE
            }

        fun newIntentToEditConfiguration(
            context: Context,
            actionId: UUID,
            configuration: EvaluationAction.Configuration
        ) = Intent(context, ConfigureEvaluationActionActivity::class.java).apply {
            action = ConfigureEvaluationAction.ACTION_EDIT
            putExtra(ConfigureEvaluationAction.EXTRA_ACTION_ID, actionId)
            putExtra(ConfigureEvaluationAction.EXTRA_CONFIGURATION, configuration)
        }
    }

    private val binding by lazy {
        ActivityConfigureEvaluationActionBinding.inflate(layoutInflater)
    }

    private val viewModel by viewModels<ConfigureEvaluationActionViewModel>()

    private val actionIdExtra: UUID by lazy {
        requireNotNull(intent?.getSerializableExtra(ConfigureEvaluationAction.EXTRA_ACTION_ID) as? UUID)
    }

    private val configurationExtra: EvaluationAction.Configuration by lazy {
        requireNotNull(intent?.getParcelableExtra(ConfigureEvaluationAction.EXTRA_CONFIGURATION))
    }

    private lateinit var evaluationSelectionPresenter: ItemSelectionPresenter<ItemEntry>

    private val onRequiredCheckChanged = CompoundButton.OnCheckedChangeListener { _, isChecked ->
        viewModel.updateIsRequired(isChecked)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        evaluationSelectionPresenter = evaluationItemSelectionPresenter(
            binding.spinnerEvaluationSelection
        ) { evaluationItem ->
            viewModel.selectEvaluation(evaluationItem)
        }.also {
            it.bindToFlow(this, lifecycleScope, viewModel.selectedEvaluation)
        }

        collectLatestOnStart(viewModel.isRequired) { isRequired ->
            binding.checkboxRequired.updateCheckedState(isRequired, onRequiredCheckChanged)
        }

        collectLatestOnStart(viewModel.canSaveConfiguration) { canSave ->
            binding.buttonConfigure.isEnabled = canSave
        }

        observeOneTimeEventsOnStart(viewModel.events, ::handleEvent)

        if (intent.action == ConfigureEvaluationAction.ACTION_EDIT) {
            viewModel.selectEvaluation(
                ItemEntry(
                    id = configurationExtra.savedEvaluationId,
                    name = configurationExtra.savedEvaluationName
                )
            )
            viewModel.updateIsRequired(configurationExtra.isRequired)
        }

        binding.buttonConfigure.setOnClickListener { viewModel.saveConfiguration() }
    }

    private fun handleEvent(event: ConfigureEvaluationActionViewModel.Event) {
        when (event) {
            is ConfigureEvaluationActionViewModel.OnSaveConfiguration -> {
                setResult(event.configuration)
                finish()
            }
        }
    }

    private fun setResult(configuration: EvaluationAction.Configuration) {
        when (intent.action) {
            ConfigureEvaluationAction.ACTION_CONFIGURE -> {
                setResult(RESULT_OK, Intent().apply {
                    putExtra(ConfigureEvaluationAction.EXTRA_CONFIGURATION, configuration)
                })
            }
            ConfigureEvaluationAction.ACTION_EDIT -> {
                setResult(RESULT_OK, Intent().apply {
                    putExtra(ConfigureEvaluationAction.EXTRA_ACTION_ID, actionIdExtra)
                    putExtra(ConfigureEvaluationAction.EXTRA_CONFIGURATION, configuration)
                })
            }
        }
    }
}
