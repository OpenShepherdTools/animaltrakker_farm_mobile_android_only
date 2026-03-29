package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.evaluation

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.AnimalDialogs
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEditorPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEntries
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationFieldId
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.observeOneTimeEventsOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.device.scale.ScaleDeviceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.device.scale.ScaleScanResult
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.EvaluationRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseManager
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityCollectEvaluationDataBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import java.util.UUID

class CollectEvaluationDataActivity : AppCompatActivity() {

    private val actionIdExtra: UUID by lazy {
        requireNotNull(intent?.getSerializableExtra(CollectEvaluationData.EXTRA_ACTION_ID) as? UUID)
    }

    private val savedEvaluationId: EntityId by lazy {
        requireNotNull(intent?.getParcelableExtra(CollectEvaluationData.EXTRA_SAVED_EVALUATION_ID))
    }

    private val existingEntries: EvaluationEntries? by lazy {
        intent?.getParcelableExtra(CollectEvaluationData.EXTRA_EXISTING_ENTRIES)
    }

    private val viewModel: CollectEvaluationDataViewModel by viewModels {
        ViewModelFactory(this, savedEvaluationId, existingEntries)
    }

    private val binding by lazy {
        ActivityCollectEvaluationDataBinding.inflate(layoutInflater)
    }

    private lateinit var scaleDeviceConnection: ScaleDeviceConnection

    private val evaluationEditorPresenter by lazy {
        EvaluationEditorPresenter(this, binding.evaluationEditor).also {
            it.onScanWeightForTrait = { evaluationFieldId ->
                scaleDeviceConnection.scanWeight(evaluationFieldId.name)
            }
            it.onEditWeightForTrait = { evaluationFieldId, currentWeight ->
                AnimalDialogs.manuallyEnterAnimalWeight(this, currentWeight) { newWeight ->
                    applyWeightToEvaluationField(evaluationFieldId, newWeight)
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        scaleDeviceConnection = ScaleDeviceConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        evaluationEditorPresenter.bindToEditor(viewModel.evaluationEditor)

        observeOneTimeEventsOnStart(scaleDeviceConnection.onWeightScanned, ::onWeightScanned)
        observeOneTimeEventsOnStart(viewModel.events, ::handleEvent)

        collectLatestOnStart(viewModel.evaluationName) { name ->
            if (name != null) title = name
        }
        collectLatestOnStart(viewModel.isEvaluationComplete) { isComplete ->
            binding.buttonDone.isEnabled = isComplete
        }

        binding.buttonDone.setOnClickListener { viewModel.done() }
    }

    private fun handleEvent(event: CollectEvaluationDataViewModel.Event) {
        when (event) {
            is CollectEvaluationDataViewModel.OnDone -> {
                setResult(RESULT_OK, Intent().apply {
                    putExtra(CollectEvaluationData.EXTRA_ACTION_ID, actionIdExtra)
                    putExtra(CollectEvaluationData.EXTRA_RESULT_DATA, event.data)
                })
                finish()
            }
        }
    }

    private fun onWeightScanned(scanResult: ScaleScanResult) {
        val evaluationFieldId = EvaluationFieldId.optValueOf(scanResult.reason)
        if (evaluationFieldId != null) {
            applyWeightToEvaluationField(evaluationFieldId, scanResult.weight)
        }
    }

    private fun applyWeightToEvaluationField(evaluationFieldId: EvaluationFieldId, weight: Float?) {
        when (evaluationFieldId) {
            EvaluationFieldId.TRAIT_11 -> viewModel.evaluationEditor.setTrait11(weight)
            EvaluationFieldId.TRAIT_12 -> viewModel.evaluationEditor.setTrait12(weight)
            EvaluationFieldId.TRAIT_13 -> viewModel.evaluationEditor.setTrait13(weight)
            EvaluationFieldId.TRAIT_14 -> viewModel.evaluationEditor.setTrait14(weight)
            EvaluationFieldId.TRAIT_15 -> viewModel.evaluationEditor.setTrait15(weight)
            else -> Unit
        }
    }
}

private class ViewModelFactory(
    context: android.content.Context,
    private val savedEvaluationId: EntityId,
    private val existingEntries: EvaluationEntries?
) : ViewModelProvider.Factory {

    private val appContext = context.applicationContext

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when (modelClass) {
            CollectEvaluationDataViewModel::class.java -> {
                val databaseHandler = DatabaseManager.getInstance(appContext)
                    .createDatabaseHandler()
                @Suppress("UNCHECKED_CAST")
                CollectEvaluationDataViewModel(
                    savedEvaluationId = savedEvaluationId,
                    existingEntries = existingEntries,
                    evaluationRepo = EvaluationRepositoryImpl(databaseHandler)
                ) as T
            }
            else -> throw IllegalStateException("${modelClass.simpleName} is not supported.")
        }
    }
}
