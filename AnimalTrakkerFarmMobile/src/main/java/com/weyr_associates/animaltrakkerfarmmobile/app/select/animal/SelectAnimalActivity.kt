package com.weyr_associates.animaltrakkerfarmmobile.app.select.animal

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Parcelable
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.preference.PreferenceManager
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.info.AnimalBasicInfoPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.recyclerview.OutlineDividerDecoration
import com.weyr_associates.animaltrakkerfarmmobile.app.permissions.RequiredPermissionsWatcher
import com.weyr_associates.animaltrakkerfarmmobile.app.reporting.errors.observeErrorReports
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.AnimalRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.DefaultSettingsRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.IdTypeRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.SexRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.select.idTypeSelectionForSearchPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.ActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.LoadActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseManager
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivitySelectAnimalBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalBasicInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemUnknownAnimalBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.Animal
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SelectAnimalActivity : AppCompatActivity() {

    companion object {
        @JvmStatic
        fun newIntent(context: Context, params: SelectAnimalParams) =
            Intent(context, SelectAnimalActivity::class.java).apply {
                putExtra(SelectAnimal.EXTRA_PARAMS, params as Parcelable)
            }
    }

    private val viewModel: SelectAnimalViewModel
        by viewModels<SelectAnimalViewModel> {
            ViewModelProviderFactory(
                this@SelectAnimalActivity,
                intent?.extras?.getParcelable(SelectAnimal.EXTRA_PARAMS)
                    ?: SelectAnimalParams.Default()
            )
        }

    private val binding: ActivitySelectAnimalBinding by lazy {
        ActivitySelectAnimalBinding.inflate(layoutInflater)
    }

    private lateinit var idTypeSelectionPresenter: ItemSelectionPresenter<IdType>
    private lateinit var animalInfoAdapter: AnimalBasicInfoAdapter

    private val requiredPermissionsWatcher = RequiredPermissionsWatcher(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            binding.inputAnimalSearch.requestFocus()
        }
        supportActionBar?.apply {
            setTitle(titleResIdForParams())
            setDisplayHomeAsUpEnabled(true)
        }
        idTypeSelectionPresenter = idTypeSelectionForSearchPresenter(
            button = binding.spinnerIdType,
            onItemSelected = { idType ->
                viewModel.updateSearchIdType(idType)
            }
        )
        binding.inputAnimalSearch.addTextChangedListener {
            viewModel.updateSearchTerm(it.toString())
        }
        with(binding.recyclerAnimals) {
            adapter = AnimalBasicInfoAdapter(::onItemClicked).also { animalInfoAdapter = it }
            layoutManager = LinearLayoutManager(
                this@SelectAnimalActivity,
                RecyclerView.VERTICAL,
                false
            )
            itemAnimator = null
            addItemDecoration(
                OutlineDividerDecoration(this@SelectAnimalActivity)
            )
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.viewStateFlow.collectLatest(::renderViewState)
            }
        }
        observeErrorReports(viewModel.errorReportFlow)
        lifecycle.addObserver(requiredPermissionsWatcher)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            onBackPressed()
        }
        return super.onOptionsItemSelected(item)
    }

    private fun onItemClicked(item: AnimalBasicInfo) {
        val data = Intent().putExtra(SelectAnimal.EXTRA_SELECTED_ANIMAL_ID, item.id)
        setResult(RESULT_OK, data)
        finish()
    }

    private fun titleResIdForParams(): Int {
        return when (val params = intent?.extras?.getParcelable<SelectAnimalParams>(SelectAnimal.EXTRA_PARAMS)) {
            is SelectAnimalParams.ParentSelection -> when (params.sexStandard) {
                SexStandard.MALE -> R.string.title_select_sire
                SexStandard.FEMALE -> R.string.title_select_dam
                else -> R.string.title_select_animal
            }
            else -> R.string.title_select_animal
        }
    }

    private fun renderViewState(viewState: SelectAnimalViewModel.ViewState) {
        binding.progressSpinnerLoading.isVisible = viewState.isLoading
        binding.spinnerIdType.isGone = !viewState.showIdTypeFilter
        if (viewState.showIdTypeFilter) {
            idTypeSelectionPresenter.displaySelectedItem(viewState.idType)
        }
        animalInfoAdapter.submitList(viewState.animalInfo) {
            binding.recyclerAnimals.isGone = viewState.animalInfo.isNullOrEmpty()
            binding.textNoResults.isVisible = viewState.animalInfo?.isEmpty() == true
        }
    }
}

private class ViewModelProviderFactory(
    context: Context,
    private val params: SelectAnimalParams
) : ViewModelProvider.Factory {

    private val appContext = context.applicationContext

    @Suppress("UNCHECKED_CAST")
    override fun <VM : ViewModel> create(
        modelClass: Class<VM>
    ): VM = when (modelClass) {
        SelectAnimalViewModel::class.java -> {
            val databaseHandler = DatabaseManager.getInstance(appContext)
                .createDatabaseHandler()
            val defaultSettingsRepo = DefaultSettingsRepositoryImpl(
                databaseHandler, ActiveDefaultSettings.from(appContext)
            )
            SelectAnimalViewModel(
                databaseHandler,
                params,
                AnimalRepositoryImpl(databaseHandler, defaultSettingsRepo),
                IdTypeRepositoryImpl(databaseHandler),
                SexRepositoryImpl(databaseHandler),
                LoadActiveDefaultSettings(
                    ActiveDefaultSettings(
                        PreferenceManager.getDefaultSharedPreferences(appContext)
                    ),
                    defaultSettingsRepo
                )
            ) as VM
        }
        else -> throw IllegalArgumentException(
            "Cannot create view model of type ${modelClass.simpleName}"
        )
    }
}

private class AnimalBasicInfoAdapter(
    private val onItemClicked: (AnimalBasicInfo) -> Unit
) : ListAdapter<AnimalBasicInfo, RecyclerView.ViewHolder>(AnimalBasicInfoDiff) {

    companion object {
        private const val VIEW_TYPE_STANDARD = 0
        private const val VIEW_TYPE_UNKNOWN = 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (Animal.isUnknownAnimal(currentList[position].id)) {
            VIEW_TYPE_UNKNOWN
        } else {
            VIEW_TYPE_STANDARD
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VIEW_TYPE_UNKNOWN -> UnknownAnimalViewHolder(
                ItemUnknownAnimalBinding.inflate(inflater, parent, false),
                onItemClicked
            )
            else -> AnimalInfoViewHolder(
                ItemAnimalBasicInfoBinding.inflate(inflater, parent, false),
                onItemClicked
            )
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = currentList[position]
        when (holder) {
            is AnimalInfoViewHolder -> holder.bind(item)
            is UnknownAnimalViewHolder -> holder.bind(item)
        }
    }
}

private class AnimalInfoViewHolder(
    private val binding: ItemAnimalBasicInfoBinding,
    private val onItemClicked: (AnimalBasicInfo) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    private val animalBasicInfoPresenter = AnimalBasicInfoPresenter(binding.animalBasicInfo).apply {
        displayManageAnimalIds = false
    }

    fun bind(item: AnimalBasicInfo) {
        binding.root.setOnClickListener { onItemClicked.invoke(item) }
        animalBasicInfoPresenter.animalBasicInfo = item
    }
}

private class UnknownAnimalViewHolder(
    private val binding: ItemUnknownAnimalBinding,
    private val onItemClicked: (AnimalBasicInfo) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(item: AnimalBasicInfo) {
        binding.textUnknownAnimalName.text = item.name
        binding.textUnknownAnimalSex.text = item.sexName
        binding.root.setOnClickListener { onItemClicked.invoke(item) }
    }
}

private object AnimalBasicInfoDiff: DiffUtil.ItemCallback<AnimalBasicInfo>() {
    override fun areItemsTheSame(oldItem: AnimalBasicInfo, newItem: AnimalBasicInfo): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: AnimalBasicInfo, newItem: AnimalBasicInfo): Boolean {
        return oldItem == newItem
    }
}
