package com.weyr_associates.animaltrakkerfarmmobile.app.animal.details.edit

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.FragmentResultListener
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.ConfirmationDialogs
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.observeOneTimeEventsOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.hideKeyboard
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.selectedItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.TopButtonBar.Companion.UI_ACTION_UPDATE_DATABASE
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.TopButtonBar.Companion.UI_CLEAR_DATA
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.AnimalRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.DefaultSettingsRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.OwnerRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.SexRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectBreedDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectBreedDialogFragment.Companion.REQUEST_KEY_SELECT_BREED
import com.weyr_associates.animaltrakkerfarmmobile.app.select.animal.SelectAnimal
import com.weyr_associates.animaltrakkerfarmmobile.app.select.animal.SelectAnimalParams
import com.weyr_associates.animaltrakkerfarmmobile.app.select.breederSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.dateSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.ownerSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.sexSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.ActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseManager
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityEditAnimalDetailsBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemBreedEntryBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.Breed
import com.weyr_associates.animaltrakkerfarmmobile.model.Breeder
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import kotlinx.coroutines.flow.combine
import java.time.LocalDate

class EditAnimalDetailsActivity : AppCompatActivity() {

    companion object {
        private const val EXTRA_REPLACING_BREED_ROW_ID = "EXTRA_REPLACING_BREED_ROW_ID"
        private const val TAG_FRAGMENT_SELECT_BREED = "TAG_FRAGMENT_SELECT_BREED"

        @JvmStatic
        fun newIntent(context: Context, animalId: EntityId) =
            Intent(context, EditAnimalDetailsActivity::class.java).apply {
                putExtra(EditAnimalDetails.EXTRA_ANIMAL_ID, animalId)
            }
    }

    private val binding: ActivityEditAnimalDetailsBinding by lazy {
        ActivityEditAnimalDetailsBinding.inflate(layoutInflater)
    }

    private val viewModel: EditAnimalDetailsViewModel by viewModels {
        EditAnimalDetailsViewModelFactory(this@EditAnimalDetailsActivity)
    }

    // Presenters held as members for lifecycle safety
    private lateinit var birthDatePresenter: ItemSelectionPresenter<LocalDate>
    private lateinit var ownerPresenter: ItemSelectionPresenter<Owner>
    private lateinit var breederPresenter: ItemSelectionPresenter<Breeder>
    private var sexPresenter: ItemSelectionPresenter<Sex>? = null

    // Activity result launchers for parent selection
    private lateinit var selectSireLauncher: ActivityResultLauncher<SelectAnimalParams.ParentSelection>
    private lateinit var selectDamLauncher: ActivityResultLauncher<SelectAnimalParams.ParentSelection>

    private lateinit var breedAdapter: BreedEntryAdapter

    private val onBreedSelected = FragmentResultListener { _, result ->
        val selectedBreed: Breed = result.selectedItem()
        val associatedData: Bundle? = result.getBundle(SelectItem.EXTRA_ASSOCIATED_DATA)
        if (associatedData == null) {
            viewModel.addBreedEntry(selectedBreed.id, selectedBreed.name, 0f)
        } else {
            val rowId = associatedData.getLong(EXTRA_REPLACING_BREED_ROW_ID)
            viewModel.replaceBreedEntry(rowId, selectedBreed.id, selectedBreed.name)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        supportActionBar?.apply {
            setTitle(R.string.title_edit_animal_details)
            setDisplayHomeAsUpEnabled(true)
        }

        setupTopButtonBar()
        setupSelectionLaunchers()
        setupNameInput()
        setupBirthDatePresenter()
        setupOwnerPresenter()
        setupBreederPresenter()
        setupBreedSection()
        setupSireButton()
        setupDamButton()
        observeState()
        observeOneTimeEventsOnStart(viewModel.events, ::handleEvent)

        supportFragmentManager.setFragmentResultListener(
            REQUEST_KEY_SELECT_BREED, this, onBreedSelected
        )
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressedDispatcher.onBackPressed()
        }
        return super.onOptionsItemSelected(item)
    }

    // region Setup

    private fun setupTopButtonBar() {
        with(binding.buttonPanelTop) {
            show(UI_CLEAR_DATA or UI_ACTION_UPDATE_DATABASE)
            mainActionButton.setOnClickListener { viewModel.save() }
            clearDataButton.setOnClickListener {
                ConfirmationDialogs.confirmClearData(this@EditAnimalDetailsActivity) {
                    viewModel.discardEdits()
                }
            }
        }
        collectLatestOnStart(viewModel.canSave) { canSave ->
            binding.buttonPanelTop.mainActionButton.isEnabled = canSave
        }
        collectLatestOnStart(viewModel.isDirty) { dirty ->
            binding.buttonPanelTop.clearDataButton.isEnabled = dirty
        }
    }

    private fun setupSelectionLaunchers() {
        selectSireLauncher = registerForActivityResult(SelectAnimal.ParentContract()) { sireId ->
            sireId?.let { viewModel.selectSire(it) }
        }
        selectDamLauncher = registerForActivityResult(SelectAnimal.ParentContract()) { damId ->
            damId?.let { viewModel.selectDam(it) }
        }
    }

    private fun setupNameInput() {
        binding.inputName.addTextChangedListener { viewModel.updateName(it.toString()) }
        collectLatestOnStart(viewModel.nameAlreadyTaken) { taken ->
            binding.textNameError.isVisible = taken
        }
    }

    private fun setupBirthDatePresenter() {
        birthDatePresenter = dateSelectionPresenter(
            button = binding.spinnerBirthDate,
            onItemSelected = { date -> viewModel.selectBirthDate(date) }
        )
        birthDatePresenter.bindToFlow(this, lifecycleScope, viewModel.birthDate)
        binding.buttonBirthDateWarning.setOnClickListener { showBirthDateWarningsDialog() }
        collectLatestOnStart(viewModel.birthDateWarnings) { warnings ->
            binding.buttonBirthDateWarning.isVisible = warnings.isNotEmpty()
        }
    }

    private fun showBirthDateWarningsDialog() {
        val warnings = viewModel.birthDateWarnings.value
        if (warnings.isEmpty()) return
        val message = warnings.joinToString("\n\n") { warning ->
            getString(
                when (warning) {
                    EditAnimalDetailsViewModel.BirthDateWarning.OutsideDamGestation ->
                        R.string.warning_birth_date_outside_dam_gestation
                    EditAnimalDetailsViewModel.BirthDateWarning.OutsideDamLifetime ->
                        R.string.warning_birth_date_outside_dam_lifetime
                    EditAnimalDetailsViewModel.BirthDateWarning.OutsideSireLifetime ->
                        R.string.warning_birth_date_outside_sire_lifetime
                }
            )
        }
        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_title_birth_date_warnings)
            .setMessage(message)
            .setPositiveButton(R.string.ok) { _, _ -> }
            .create()
            .show()
    }

    private fun setupOwnerPresenter() {
        ownerPresenter = ownerSelectionPresenter(
            button = binding.spinnerOwner,
            onItemSelected = { owner -> viewModel.selectOwner(owner) }
        )
        ownerPresenter.bindToFlow(this, lifecycleScope, viewModel.selectedOwner)
    }

    private fun setupBreederPresenter() {
        breederPresenter = breederSelectionPresenter(
            button = binding.spinnerBreeder,
            onItemSelected = { breeder -> viewModel.selectBreeder(breeder) }
        )
        collectLatestOnStart(viewModel.breederInfo) { info ->
            binding.spinnerBreeder.text = info?.breederName
                ?: getString(R.string.hint_select_breeder)
        }
        collectLatestOnStart(viewModel.breederLockedByRegistration) { locked ->
            binding.spinnerBreeder.isEnabled = !locked
            binding.textBreederLocked.isVisible = locked
        }
    }

    private fun setupSireButton() {
        binding.spinnerSire.setOnClickListener {
            val loaded = viewModel.loadState.value
                as? EditAnimalDetailsViewModel.LoadState.Loaded ?: return@setOnClickListener
            selectSireLauncher.launch(
                SelectAnimalParams.ParentSelection(
                    speciesId = loaded.original.details.speciesId,
                    sexStandard = SexStandard.MALE
                )
            )
        }
        collectLatestOnStart(viewModel.sireName) { name ->
            binding.spinnerSire.text = name ?: getString(R.string.hint_select_sire)
        }
    }

    private fun setupDamButton() {
        binding.spinnerDam.setOnClickListener {
            val loaded = viewModel.loadState.value
                as? EditAnimalDetailsViewModel.LoadState.Loaded ?: return@setOnClickListener
            selectDamLauncher.launch(
                SelectAnimalParams.ParentSelection(
                    speciesId = loaded.original.details.speciesId,
                    sexStandard = SexStandard.FEMALE
                )
            )
        }
        collectLatestOnStart(viewModel.damName) { name ->
            binding.spinnerDam.text = name ?: getString(R.string.hint_select_dam)
        }
    }

    private fun setupBreedSection() {
        breedAdapter = BreedEntryAdapter(
            onBreedClicked = { entry -> selectBreedToReplace(entry.rowId) },
            onPercentageChanged = { entry, percentage ->
                viewModel.updateBreedPercentage(entry.rowId, percentage)
            },
            onRemoveClicked = { entry ->
                viewModel.removeBreedEntry(entry.rowId)
            }
        )
        with(binding.recyclerBreeds) {
            adapter = breedAdapter
            layoutManager = LinearLayoutManager(
                this@EditAnimalDetailsActivity,
                RecyclerView.VERTICAL,
                false
            )
            isNestedScrollingEnabled = false
        }
        binding.buttonAddBreed.setOnClickListener { addNewBreed() }
        binding.buttonBreedWarning.setOnClickListener { showBreedMismatchDialog() }
        collectLatestOnStart(viewModel.breedEntries) { entries ->
            breedAdapter.submitList(entries)
            updateUnknownBreedPercentage(entries)
        }
        collectLatestOnStart(
            combine(viewModel.breedLocked, viewModel.breedPercentageOverflow) { locked, overflow ->
                Pair(locked, overflow)
            }
        ) { (locked, overflow) ->
            binding.textBreedLocked.isVisible = locked
            binding.textBreedPercentageError.isVisible = !locked && overflow
            binding.buttonAddBreed.isGone = locked
            binding.buttonAddBreed.isEnabled = !overflow
            breedAdapter.isLocked = locked
        }
        collectLatestOnStart(viewModel.breedWarningVisible) { visible ->
            binding.buttonBreedWarning.isVisible = visible
        }
    }

    private fun showBreedMismatchDialog() {
        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_title_breed_mismatch)
            .setMessage(R.string.dialog_message_breed_mismatch)
            .setPositiveButton(R.string.btn_update_to_match_parents) { _, _ ->
                viewModel.syncBreedsToInferred()
            }
            .setNegativeButton(R.string.btn_leave_as_is) { _, _ -> }
            .create()
            .show()
    }

    private fun addNewBreed() {
        val loaded = viewModel.loadState.value
            as? EditAnimalDetailsViewModel.LoadState.Loaded ?: return
        SelectBreedDialogFragment.newInstance(
            speciesId = loaded.original.details.speciesId,
            excludedBreedIds = viewModel.excludedBreedIds
        ).show(supportFragmentManager, TAG_FRAGMENT_SELECT_BREED)
    }

    private fun selectBreedToReplace(rowId: Long) {
        val loaded = viewModel.loadState.value
            as? EditAnimalDetailsViewModel.LoadState.Loaded ?: return
        SelectBreedDialogFragment.newInstance(
            speciesId = loaded.original.details.speciesId,
            excludedBreedIds = viewModel.excludedBreedIds,
            associatedData = Bundle().apply {
                putLong(EXTRA_REPLACING_BREED_ROW_ID, rowId)
            }
        ).show(supportFragmentManager, TAG_FRAGMENT_SELECT_BREED)
    }

    private fun updateUnknownBreedPercentage(
        entries: List<EditAnimalDetailsViewModel.BreedEntry>
    ) {
        val totalPercentage = entries.sumOf { it.percentage.toDouble() }.toFloat()
        val remainder = 100f - totalPercentage
        if (remainder > 0f) {
            binding.textUnknownBreedPercentage.text =
                getString(R.string.label_unknown_breed_percentage, remainder)
            binding.textUnknownBreedPercentage.isVisible = true
        } else {
            binding.textUnknownBreedPercentage.isVisible = false
        }
    }

    private fun onDetailsLoaded(original: EditAnimalDetailsViewModel.OriginalValues) {
        if (binding.inputName.text.isNullOrEmpty()) {
            binding.inputName.setText(viewModel.name.value)
        }

        if (sexPresenter == null) {
            val allowedStandards = viewModel.allowedSexes.value
                .map { SexStandard.entries.first { std -> std.code == it.standardAbbreviation } }
                .toSet()
            sexPresenter = sexSelectionPresenter(
                speciesId = original.details.speciesId,
                allowedSexStandards = allowedStandards,
                button = binding.spinnerSex,
                onItemSelected = { sex -> viewModel.selectSex(sex) }
            ).also {
                it.bindToFlow(this, lifecycleScope, viewModel.selectedSex)
            }
        }
        collectLatestOnStart(viewModel.sexRestricted) { restricted ->
            binding.textSexRestricted.isVisible = restricted
        }
    }

    // endregion

    // region State observation

    private fun observeState() {
        collectLatestOnStart(viewModel.loadState) { state ->
            binding.progressLoading.isVisible =
                state is EditAnimalDetailsViewModel.LoadState.Loading
            binding.scrollContent.isVisible =
                state is EditAnimalDetailsViewModel.LoadState.Loaded
            if (state is EditAnimalDetailsViewModel.LoadState.Loaded) {
                onDetailsLoaded(state.original)
            }
            if (state is EditAnimalDetailsViewModel.LoadState.NotFound) {
                finish()
            }
        }
    }

    // endregion

    // region Event handling

    private fun handleEvent(event: EditAnimalDetailsViewModel.Event) {
        when (event) {
            EditAnimalDetailsViewModel.SaveSucceeded -> {
                setResult(RESULT_OK)
                finish()
            }
            EditAnimalDetailsViewModel.EditsDiscarded -> {
                binding.inputName.setText(viewModel.name.value)
            }
            is EditAnimalDetailsViewModel.SaveFailed -> {
                val message = event.errors.joinToString("\n")
                AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_title_save_failed)
                    .setMessage(message)
                    .setPositiveButton(R.string.ok) { _, _ -> }
                    .create()
                    .show()
            }
            is EditAnimalDetailsViewModel.ValidationWarning.SireBirthDateAfterOffspring -> {
                AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_title_parent_date_warning)
                    .setMessage("Sire \"${event.sireName}\" was born after this animal")
                    .setPositiveButton(R.string.ok) { _, _ -> }
                    .create()
                    .show()
            }
            is EditAnimalDetailsViewModel.ValidationWarning.DamBirthDateAfterOffspring -> {
                AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_title_parent_date_warning)
                    .setMessage("Dam \"${event.damName}\" was born after this animal")
                    .setPositiveButton(R.string.ok) { _, _ -> }
                    .create()
                    .show()
            }
            is EditAnimalDetailsViewModel.ConfirmSaveWithWarnings -> {
                showConfirmSaveDialog(event.warnings)
            }
            EditAnimalDetailsViewModel.ConfirmSaveWithBreedPropagation -> {
                showConfirmBreedPropagationDialog()
            }
        }
    }

    private fun showConfirmBreedPropagationDialog() {
        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_title_confirm_breed_propagation)
            .setMessage(R.string.dialog_message_confirm_breed_propagation)
            .setPositiveButton(R.string.btn_continue) { _, _ ->
                viewModel.confirmSaveWithBreedPropagation()
            }
            .setNegativeButton(R.string.btn_cancel) { _, _ -> }
            .create()
            .show()
    }

    private fun showConfirmSaveDialog(warnings: List<EditAnimalDetailsViewModel.SaveWarning>) {
        val lines = warnings.map { warning ->
            val resId = when (warning) {
                EditAnimalDetailsViewModel.SaveWarning.BreedMismatchesParents ->
                    R.string.warning_breed_mismatches_parents
                is EditAnimalDetailsViewModel.SaveWarning.BirthDate -> when (warning.warning) {
                    EditAnimalDetailsViewModel.BirthDateWarning.OutsideDamGestation ->
                        R.string.warning_birth_date_outside_dam_gestation
                    EditAnimalDetailsViewModel.BirthDateWarning.OutsideDamLifetime ->
                        R.string.warning_birth_date_outside_dam_lifetime
                    EditAnimalDetailsViewModel.BirthDateWarning.OutsideSireLifetime ->
                        R.string.warning_birth_date_outside_sire_lifetime
                }
            }
            "\u2022 ${getString(resId)}"
        }
        val message = buildString {
            append(getString(R.string.dialog_message_confirm_save_with_warnings_prefix))
            append("\n\n")
            append(lines.joinToString("\n"))
            append("\n\n")
            append(getString(R.string.dialog_message_confirm_save_with_warnings_suffix))
        }
        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_title_confirm_save_with_warnings)
            .setMessage(message)
            .setPositiveButton(R.string.btn_save_anyway) { _, _ ->
                viewModel.confirmSave()
            }
            .setNegativeButton(R.string.btn_cancel) { _, _ -> }
            .create()
            .show()
    }

    // endregion
}

// region ViewModel Factory

private class EditAnimalDetailsViewModelFactory(
    context: Context
) : ViewModelProvider.Factory {

    private val appContext = context.applicationContext

    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        return when (modelClass) {
            EditAnimalDetailsViewModel::class.java -> {
                val databaseHandler = DatabaseManager.getInstance(appContext)
                    .createDatabaseHandler()
                val defSettingsRepo = DefaultSettingsRepositoryImpl(
                    databaseHandler, ActiveDefaultSettings.from(appContext)
                )
                @Suppress("UNCHECKED_CAST")
                EditAnimalDetailsViewModel(
                    extras.createSavedStateHandle(),
                    AnimalRepositoryImpl(databaseHandler, defSettingsRepo),
                    SexRepositoryImpl(databaseHandler),
                    OwnerRepositoryImpl(databaseHandler)
                ) as T
            }
            else -> throw IllegalArgumentException(
                "Cannot create view model of type ${modelClass.simpleName}"
            )
        }
    }
}

// endregion

// region Breed Entry Adapter

private class BreedEntryAdapter(
    private val onBreedClicked: (EditAnimalDetailsViewModel.BreedEntry) -> Unit,
    private val onPercentageChanged: (EditAnimalDetailsViewModel.BreedEntry, Float) -> Unit,
    private val onRemoveClicked: (EditAnimalDetailsViewModel.BreedEntry) -> Unit
) : ListAdapter<EditAnimalDetailsViewModel.BreedEntry, BreedEntryViewHolder>(BreedEntryDiff) {

    var isLocked: Boolean = false

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BreedEntryViewHolder {
        return BreedEntryViewHolder(
            ItemBreedEntryBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            ),
            onBreedClicked, onPercentageChanged, onRemoveClicked
        )
    }

    override fun onBindViewHolder(holder: BreedEntryViewHolder, position: Int) {
        holder.bind(currentList[position], isLocked)
    }
}

private class BreedEntryViewHolder(
    private val binding: ItemBreedEntryBinding,
    private val onBreedClicked: (EditAnimalDetailsViewModel.BreedEntry) -> Unit,
    private val onPercentageChanged: (EditAnimalDetailsViewModel.BreedEntry, Float) -> Unit,
    private val onRemoveClicked: (EditAnimalDetailsViewModel.BreedEntry) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(entry: EditAnimalDetailsViewModel.BreedEntry, isLocked: Boolean) {
        binding.buttonSpinnerBreed.text = entry.breedName
        val percentageText = if (entry.percentage > 0f) {
            String.format("%.0f", entry.percentage)
        } else ""
        if (binding.inputPercentage.text.toString() != percentageText) {
            binding.inputPercentage.setText(percentageText)
        }

        val commitPercentage = {
            val typed = binding.inputPercentage.text.toString().toFloatOrNull() ?: 0f
            val clamped = maxOf(typed, entry.minimumPercentage)
            val formatted = if (clamped > 0f) String.format("%.0f", clamped) else ""
            if (binding.inputPercentage.text.toString() != formatted) {
                binding.inputPercentage.setText(formatted)
            }
            onPercentageChanged(entry, clamped)
        }
        binding.inputPercentage.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) commitPercentage()
        }
        binding.inputPercentage.setOnEditorActionListener { view, _, _ ->
            commitPercentage()
            view.clearFocus()
            view.hideKeyboard()
            true
        }

        val hasMinimum = entry.minimumPercentage > 0f
        binding.buttonSpinnerBreed.isEnabled = !isLocked && !hasMinimum
        binding.inputPercentage.isEnabled = !isLocked
        binding.buttonClearBreed.isGone = isLocked || hasMinimum

        binding.buttonSpinnerBreed.setOnClickListener { onBreedClicked(entry) }
        binding.buttonClearBreed.setOnClickListener { onRemoveClicked(entry) }
    }
}

private object BreedEntryDiff :
    DiffUtil.ItemCallback<EditAnimalDetailsViewModel.BreedEntry>() {
    override fun areItemsTheSame(
        oldItem: EditAnimalDetailsViewModel.BreedEntry,
        newItem: EditAnimalDetailsViewModel.BreedEntry
    ): Boolean = oldItem.rowId == newItem.rowId

    override fun areContentsTheSame(
        oldItem: EditAnimalDetailsViewModel.BreedEntry,
        newItem: EditAnimalDetailsViewModel.BreedEntry
    ): Boolean = oldItem == newItem
}

// endregion
