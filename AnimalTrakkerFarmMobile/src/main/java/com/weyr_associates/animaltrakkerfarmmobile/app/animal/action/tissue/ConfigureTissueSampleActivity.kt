package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue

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
import com.weyr_associates.animaltrakkerfarmmobile.app.select.laboratorySelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.tissueSampleContainerTypeSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.tissueSampleTypeSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.tissueTestSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityConfigureTissueSampleBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.Laboratory
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleContainerType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTest
import java.util.UUID

class ConfigureTissueSampleActivity : AppCompatActivity() {

    companion object {
        fun newIntentToConfigure(context: Context) =
            Intent(context, ConfigureTissueSampleActivity::class.java).apply {
                action = ConfigureTissueSample.ACTION_CONFIGURE
            }

        fun newIntentToEditConfiguration(context: Context, actionId: UUID, configuration: TissueSampleAction.Configuration) =
            Intent(context, ConfigureTissueSampleActivity::class.java).apply {
                action = ConfigureTissueSample.ACTION_EDIT
                putExtra(ConfigureTissueSample.EXTRA_ACTION_ID, actionId)
                putExtra(ConfigureTissueSample.EXTRA_CONFIGURATION, configuration)
            }
    }

    private val binding by lazy {
        ActivityConfigureTissueSampleBinding.inflate(layoutInflater)
    }

    private val viewModel by viewModels<ConfigureTissueSampleViewModel>()

    private val actionIdExtra: UUID by lazy {
        requireNotNull(intent?.getSerializableExtra(ConfigureTissueSample.EXTRA_ACTION_ID) as? UUID)
    }

    private val configurationExtra: TissueSampleAction.Configuration by lazy {
        requireNotNull(intent?.getParcelableExtra(ConfigureTissueSample.EXTRA_CONFIGURATION))
    }

    private lateinit var labNameSpinnerPresenter: ItemSelectionPresenter<Laboratory>

    private lateinit var sampleContainerTypeSpinnerPresenter: ItemSelectionPresenter<TissueSampleContainerType>

    private lateinit var sampleTypeSpinnerPresenter: ItemSelectionPresenter<TissueSampleType>

    private lateinit var sampleTestSpinnerPresenter: ItemSelectionPresenter<TissueTest>

    private val onRequireContainerIdCheckChanged = CompoundButton.OnCheckedChangeListener { _, isChecked ->
        viewModel.updateRequireContainerId(isChecked)
    }

    private val onRequireContainerExpDateChanged = CompoundButton.OnCheckedChangeListener { _, isChecked ->
        viewModel.updateRequireContainerExpDate(isChecked)
    }

    private val onRequirePrintedLabelChanged = CompoundButton.OnCheckedChangeListener { _, isChecked ->
        viewModel.updateRequirePrintedLabel(isChecked)
    }

    private val onAutoSelectTissueSampleCollectedChanged = CompoundButton.OnCheckedChangeListener { _, isChecked ->
        viewModel.updateAutoSelectTissueSampleCollected(isChecked)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        labNameSpinnerPresenter = laboratorySelectionPresenter(
            binding.labNameSpinner
        ) {
            viewModel.selectLaboratory(it)
        }.also {
            it.bindToFlow(this, lifecycleScope, viewModel.selectedLaboratory)
        }

        sampleTypeSpinnerPresenter = tissueSampleTypeSelectionPresenter(
            binding.sampleTypeSpinner
        ) {
            viewModel.selectTissueSampleType(it)
        }.also {
            it.bindToFlow(this, lifecycleScope, viewModel.selectedTissueSampleType)
        }

        sampleTestSpinnerPresenter = tissueTestSelectionPresenter(
            binding.sampleTestSpinner
        ) {
            viewModel.selectTissueTestType(it)
        }.also {
            it.bindToFlow(this, lifecycleScope, viewModel.selectedTissueTestType)
        }

        sampleContainerTypeSpinnerPresenter = tissueSampleContainerTypeSelectionPresenter(
            binding.sampleContainerTypeSpinner
        ) {
            viewModel.selectTissueSampleContainerType(it)
        }.also {
            it.bindToFlow(this, lifecycleScope, viewModel.selectTissueContainerType)
        }

        collectLatestOnStart(viewModel.requireContainerId) { isRequired ->
            binding.checkboxRequireContainerId.updateCheckedState(isRequired, onRequireContainerIdCheckChanged)
        }

        collectLatestOnStart(viewModel.requireContainerExpDate) { isRequired ->
            binding.checkboxRequireContainerExpDate.updateCheckedState(isRequired, onRequireContainerExpDateChanged)
        }

        collectLatestOnStart(viewModel.requirePrintedLabel) { isRequired ->
            binding.checkboxRequirePrintedLabel.updateCheckedState(isRequired, onRequirePrintedLabelChanged)
        }

        collectLatestOnStart(viewModel.autoSelectTissueSampleTaken) { shouldAutoSelect ->
            binding.checkboxAutoSelect.updateCheckedState(shouldAutoSelect, onAutoSelectTissueSampleCollectedChanged)
        }

        collectLatestOnStart(viewModel.canSaveConfiguration) { canSave ->
            binding.buttonConfigure.isEnabled = canSave
        }

        observeOneTimeEventsOnStart(viewModel.events, ::handleEvent)

        if (intent.action == ConfigureTissueSample.ACTION_EDIT) {
            viewModel.selectLaboratory(configurationExtra.laboratory)
            viewModel.selectTissueSampleType(configurationExtra.type)
            viewModel.selectTissueTestType(configurationExtra.test)
            viewModel.selectTissueSampleContainerType(configurationExtra.container)
            viewModel.updateRequirePrintedLabel(configurationExtra.requirePrintedLabel)
            viewModel.updateRequireContainerId(configurationExtra.requireContainerId)
            viewModel.updateRequireContainerExpDate(configurationExtra.requireContainerExpDate)
            viewModel.updateAutoSelectTissueSampleCollected(configurationExtra.shouldAutoMarkCollected)
        }

        binding.buttonConfigure.setOnClickListener { saveConfiguration() }
    }

    private fun saveConfiguration() {
        viewModel.saveConfiguration()
    }

    private fun handleEvent(event: ConfigureTissueSampleViewModel.Event) {
        when (event) {
            is ConfigureTissueSampleViewModel.OnSaveConfiguration -> {
                setResult(event.configuration)
                finish()
            }
        }
    }

    private fun setResult(configuration: TissueSampleAction.Configuration) {
        when (intent.action) {
            ConfigureTissueSample.ACTION_CONFIGURE -> {
                setResult(RESULT_OK, Intent().apply {
                    putExtra(ConfigureTissueSample.EXTRA_CONFIGURATION, configuration)
                })
            }
            ConfigureTissueSample.ACTION_EDIT -> {
                setResult(RESULT_OK, Intent().apply {
                    putExtra(ConfigureTissueSample.EXTRA_ACTION_ID, actionIdExtra)
                    putExtra(ConfigureTissueSample.EXTRA_CONFIGURATION, configuration)
                })
            }
        }
    }
}
