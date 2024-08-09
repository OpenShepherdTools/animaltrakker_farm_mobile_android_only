package com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.simple

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isGone
import androidx.core.view.isInvisible
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.weyr_associates.animaltrakkerfarmmobile.BluetoothWatcher
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.RequiredPermissions
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.AnimalBasicInfoPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.AnimalDialogs
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.SexPresentation
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.add.AddAnimal
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.evaluation.EvaluationEditorPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.note.TakeNotesActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.setupForAnimalNotFound
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.setupForAnimalWithEIDNotFound
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.setupForInitialLookup
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.observeOneTimeEventsOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.TopButtonBar
import com.weyr_associates.animaltrakkerfarmmobile.app.device.eid.EIDReaderConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.main.MainActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectAnimal
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectAnimalActivity
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivitySimpleEvaluationBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.SavedEvaluation
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.AnimalRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.EvaluationRepositoryImpl

class SimpleEvaluationActivity : AppCompatActivity() {

    companion object {

        @JvmStatic
        fun newIntent(context: Context, savedEvaluationId: Int): Intent {
            return Intent(context, SimpleEvaluationActivity::class.java).apply {
                putExtra(EXTRA_SAVED_EVALUATION_ID, savedEvaluationId)
            }
        }

        private const val EXTRA_SAVED_EVALUATION_ID = "EXTRA_SAVED_EVALUATION_ID"

        private const val REQUEST_CODE_LOOKUP_ANIMAL = 200
        private const val REQUEST_CODE_ADD_AND_SELECT_ANIMAL = 201
    }

    private val savedEvaluationId: Int by lazy {
        intent.getIntExtra(EXTRA_SAVED_EVALUATION_ID, -1).takeUnless { it == -1 }
            ?: throw IllegalStateException("Saved evaluation ID must be provided.")
    }

    private val viewModel: SimpleEvaluationViewModel by viewModels {
        ViewModelFactory(this, savedEvaluationId)
    }

    private val binding by lazy {
        ActivitySimpleEvaluationBinding.inflate(layoutInflater)
    }

    private var animalBasicInfoPresenter = AnimalBasicInfoPresenter()
    private val bluetoothWatcher = BluetoothWatcher(this)
    private lateinit var eidReaderConnection: EIDReaderConnection

    private val evaluationEditorPresenter by lazy {
        EvaluationEditorPresenter(binding.evaluationEditor)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setupTitle()

        eidReaderConnection = EIDReaderConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        with(binding.buttonPanelTop) {
            show(TopButtonBar.UI_ALL or TopButtonBar.UI_ACTION_UPDATE_DATABASE)

            scanEIDButton.setOnClickListener {
                eidReaderConnection.toggleScanningEID()
            }

            lookupAnimalButton.setOnClickListener { onLookupAnimal() }
            clearDataButton.setOnClickListener { viewModel.clearData() }
            mainActionButton.setOnClickListener { viewModel.saveToDatabase() }

            binding.buttonPanelTop.takeNoteButton.isEnabled = false
            binding.buttonPanelTop.showAlertButton.isEnabled = false
        }

        collectLatestOnStart(eidReaderConnection.isScanningForEID) {
            binding.buttonPanelTop.showScanningEID = it
        }
        collectLatestOnStart(eidReaderConnection.deviceConnectionState) {
            binding.buttonPanelTop.updateEIDReaderConnectionState(it)
        }
        observeOneTimeEventsOnStart(eidReaderConnection.onEIDScanned, ::onEIDScanned)

        animalBasicInfoPresenter.binding = binding.animalBasicInfo

        collectLatestOnStart(viewModel.canClearData) { canClear ->
            binding.buttonPanelTop.clearDataButton.isEnabled = canClear
        }

        collectLatestOnStart(viewModel.canSaveToDatabase) { canSave ->
            binding.buttonPanelTop.mainActionButton.isEnabled = canSave
        }

        observeOneTimeEventsOnStart(viewModel.events, ::handleEvent)

        collectLatestOnStart(viewModel.animalInfoState) { animalInfoState ->
            updateTopBarAnimalActions(animalInfoState)
            updateAnimalInfoDisplay(animalInfoState)
        }

        evaluationEditorPresenter.bindToEditorIn(this, viewModel.evaluationEditor)

        bluetoothWatcher.onActivationChanged = {
            onBluetoothActivationChanged()
        }
    }

    override fun onResume() {
        super.onResume()
        checkRequiredPermissions()
        bluetoothWatcher.startWatching()
    }

    public override fun onPause() {
        super.onPause()
        bluetoothWatcher.stopWatching()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == REQUEST_CODE_LOOKUP_ANIMAL) {
            if (resultCode == RESULT_OK && data != null && data.hasExtra(SelectAnimal.EXTRA_SELECTED_ANIMAL_ID)) {
                val selectedAnimalId = data.getIntExtra(SelectAnimal.EXTRA_SELECTED_ANIMAL_ID, -1)
                if (selectedAnimalId != -1) {
                    viewModel.onAnimalSelected(selectedAnimalId)
                }
            }
        }
        else if (requestCode == REQUEST_CODE_ADD_AND_SELECT_ANIMAL) {
            if (resultCode == RESULT_OK && data != null && data.hasExtra(AddAnimal.EXTRA_RESULTING_ANIMAL_ID)) {
                val resultingAnimalId = data.getIntExtra(AddAnimal.EXTRA_RESULTING_ANIMAL_ID, -1)
                if (resultingAnimalId != -1) {
                    viewModel.onAnimalSelected(resultingAnimalId)
                }
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data)
        }
    }

    private fun setupTitle() {
        when (savedEvaluationId) {
            SavedEvaluation.ID_SIMPLE_SORT -> {
                setTitle(R.string.title_activity_simple_evaluation_sort_animal)
            }
            SavedEvaluation.ID_SIMPLE_LAMBING -> {
                setTitle(R.string.title_activity_simple_evaluation_simple_lambing)
            }
            SavedEvaluation.ID_SIMPLE_BIRTHS -> {
                setTitle(R.string.title_activity_simple_evaluation_simple_births)
            }
            else -> Unit
        }
    }

    private fun onLookupAnimal() {
        startActivityForResult(
            Intent(this, SelectAnimalActivity::class.java),
            REQUEST_CODE_LOOKUP_ANIMAL
        )
    }

    private fun checkRequiredPermissions(): Boolean {
        if (!RequiredPermissions.areFulfilled(this)) {
            MainActivity.returnFrom(this)
            return false
        }
        return true
    }

    private fun onBluetoothActivationChanged() {
        checkRequiredPermissions()
    }

    private fun updateTopBarAnimalActions(animalInfoState: SimpleEvaluationViewModel.AnimalInfoState) {
        when (animalInfoState) {
            is SimpleEvaluationViewModel.AnimalInfoState.AnimalInfoLoaded -> {
                with(binding.buttonPanelTop) {
                    with(takeNoteButton) {
                        isEnabled = true
                        setOnClickListener {
                            startActivity(
                                TakeNotesActivity.newIntent(
                                    this@SimpleEvaluationActivity,
                                    animalInfoState.animalBasicInfo.id
                                )
                            )
                        }
                    }
                    with(showAlertButton) {
                        val alertText = animalInfoState.animalBasicInfo.alert
                        when {
                            alertText.isNullOrBlank() -> {
                                isEnabled = false
                                setOnClickListener(null)
                            }
                            else -> {
                                isEnabled = true
                                setOnClickListener {
                                    AnimalDialogs.showAnimalAlert(this@SimpleEvaluationActivity, alertText)
                                }
                            }
                        }
                    }
                }
            }
            else -> {
                with(binding.buttonPanelTop) {
                    with(takeNoteButton) {
                        isEnabled = false
                        setOnClickListener(null)
                    }
                    with(showAlertButton) {
                        isEnabled = false
                        setOnClickListener(null)
                    }
                }
            }
        }
    }

    private fun updateAnimalInfoDisplay(animalInfoState: SimpleEvaluationViewModel.AnimalInfoState) {
        when (animalInfoState) {
            SimpleEvaluationViewModel.AnimalInfoState.Initial -> {
                animalBasicInfoPresenter.animalBasicInfo = null
                binding.animalBasicInfo.root.isInvisible = true
                binding.evaluationEditor.root.isGone = true
                binding.containerNoAnimal.root.isVisible = true
                binding.containerNoAnimal.setupForInitialLookup()
            }
            is SimpleEvaluationViewModel.AnimalInfoState.AnimalInfoLoaded -> {
                binding.animalBasicInfo.root.isVisible = true
                binding.containerNoAnimal.root.isGone = true
                binding.evaluationEditor.root.isVisible = true
                animalBasicInfoPresenter.animalBasicInfo = animalInfoState.animalBasicInfo
            }
            is SimpleEvaluationViewModel.AnimalInfoState.AnimalInfoNotFound -> {
                animalBasicInfoPresenter.animalBasicInfo = null
                binding.animalBasicInfo.root.isInvisible = true
                binding.evaluationEditor.root.isGone = true
                binding.containerNoAnimal.root.isVisible = true
                when (val lookup = animalInfoState.lookup) {
                    is SimpleEvaluationViewModel.Lookup.ByAnimalId -> {
                        binding.containerNoAnimal.setupForAnimalNotFound()
                    }
                    is SimpleEvaluationViewModel.Lookup.ByScannedEID -> {
                        binding.containerNoAnimal.setupForAnimalWithEIDNotFound(
                            this@SimpleEvaluationActivity,
                            lookup.scannedEID,
                            REQUEST_CODE_ADD_AND_SELECT_ANIMAL
                        )
                    }
                }
            }
        }
    }

    private fun handleEvent(event: SimpleEvaluationViewModel.Event) {
        when (event) {
            SimpleEvaluationViewModel.AnimalRequiredToBeAlive -> {
                AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_title_simple_evaluation_animal_required_alive)
                    .setMessage(R.string.dialog_message_simple_evaluation_animal_required_alive)
                    .setPositiveButton(R.string.ok) { _, _ ->
                        viewModel.resetAnimal()
                    }
                    .create()
                    .show()

            }
            is SimpleEvaluationViewModel.AnimalSexMismatch -> {
                AlertDialog.Builder(this)
                    .setTitle(
                        getString(
                            R.string.dialog_title_simple_evaluation_sex_standard_mismatch,
                            SexPresentation.sexNameFor(this, event.requiredSex)
                        )
                    )
                    .setMessage(
                        getString(
                            R.string.dialog_message_simple_evaluation_sex_standard_mismatch,
                            SexPresentation.sexNameFor(this, event.requiredSex)
                        )
                    )
                    .setPositiveButton(R.string.ok) { _, _ ->
                        viewModel.resetAnimal()
                    }
                    .create()
                    .show()
            }
            is SimpleEvaluationViewModel.AnimalSpeciesOrSexMismatch -> {
                AlertDialog.Builder(this)
                    .setTitle(
                        getString(
                            R.string.dialog_title_simple_evaluation_species_sex_mismatch,
                            SexPresentation.sexNameFor(this, event.requiredSexId)
                        )
                    )
                    .setMessage(
                        getString(
                            R.string.dialog_message_simple_evaluation_species_sex_mismatch,
                            event.speciesName,
                            event.sexName,
                            SexPresentation.sexNameFor(this, event.requiredSexId)

                        )
                    )
                    .setPositiveButton(R.string.ok) { _, _ ->
                        viewModel.resetAnimal()
                    }
                    .create()
                    .show()
            }
            SimpleEvaluationViewModel.UpdateDatabaseSuccess -> {
                Toast.makeText(
                    this,
                    R.string.toast_evaluation_saved,
                    Toast.LENGTH_LONG
                ).show()
            }
            SimpleEvaluationViewModel.UpdateDatabaseError -> {
                Toast.makeText(
                    this,
                    R.string.toast_evaluation_save_error,
                    Toast.LENGTH_LONG
                ).show()
            }
            is SimpleEvaluationViewModel.AnimalAlert -> {
                AnimalDialogs.showAnimalAlert(this, event.alertText)
            }
        }
    }

    private fun onEIDScanned(eidNumber: String) {
        viewModel.onEIDScanned(eidNumber)
    }
}

private class ViewModelFactory(context: Context, private val savedEvaluationId: Int) : ViewModelProvider.Factory {

    private val appContext = context.applicationContext

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when (modelClass) {
            SimpleEvaluationViewModel::class.java -> {
                val databaseHandler = DatabaseHandler.create(appContext)
                val animalRepo = AnimalRepositoryImpl(databaseHandler)
                @Suppress("UNCHECKED_CAST")
                SimpleEvaluationViewModel(
                    databaseHandler = databaseHandler,
                    savedEvaluationId = savedEvaluationId,
                    animalRepo = animalRepo,
                    evaluationRepo = EvaluationRepositoryImpl(databaseHandler)
                ) as T
            }
            else -> throw IllegalStateException("${modelClass.simpleName} is not supported.")
        }
    }
}
