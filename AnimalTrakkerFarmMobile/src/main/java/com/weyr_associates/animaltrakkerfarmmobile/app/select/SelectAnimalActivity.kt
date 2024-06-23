package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.Context
import android.content.Intent
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.os.Bundle
import android.os.Parcelable
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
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
import androidx.recyclerview.widget.RecyclerView.ItemDecoration
import com.weyr_associates.animaltrakkerfarmmobile.BluetoothWatcher
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.RequiredPermissions
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.main.MainActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.ActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.LoadActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivitySelectAnimalBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalBasicInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalBasicInfoIdBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.AnimalRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.DefaultSettingsRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdTypeRepositoryImpl
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SelectAnimalActivity : AppCompatActivity() {

    companion object {
        @JvmStatic
        @JvmOverloads
        fun newIntent(context: Context, sexStandard: SexStandard? = null) =
            Intent(context, SelectAnimalActivity::class.java).apply {
                if (sexStandard != null) {
                    putExtra(
                        SelectAnimal.EXTRA_SEX_STANDARD,
                        sexStandard as Parcelable
                    )
                }
            }
    }

    private val viewModel: SelectAnimalViewModel
        by viewModels<SelectAnimalViewModel> {
            ViewModelProviderFactory(
                this@SelectAnimalActivity,
                intent?.extras?.getParcelable(SelectAnimal.EXTRA_SEX_STANDARD)
            )
        }

    private val binding: ActivitySelectAnimalBinding by lazy {
        ActivitySelectAnimalBinding.inflate(layoutInflater)
    }

    private lateinit var idTypeSelectionPresenter: ItemSelectionPresenter<IdType>
    private lateinit var animalInfoAdapter: AnimalBasicInfoAdapter

    private val bluetoothWatcher = BluetoothWatcher(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            binding.inputAnimalSearch.requestFocus()
        }
        supportActionBar?.apply {
            setTitle(R.string.title_select_animal)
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
                AnimalBasicInfoDividerDecoration(this@SelectAnimalActivity)
            )
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.viewStateFlow.collectLatest(::renderViewState)
            }
        }
    }

    public override fun onResume() {
        super.onResume()
        checkRequiredPermissions()
        bluetoothWatcher.startWatching()
    }

    override fun onPause() {
        super.onPause()
        bluetoothWatcher.stopWatching()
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

    private fun renderViewState(viewState: SelectAnimalViewModel.ViewState) {
        binding.progressSpinnerLoading.isVisible = viewState.isLoading
        idTypeSelectionPresenter.displaySelectedItem(viewState.idType)
        animalInfoAdapter.submitList(viewState.animalInfo) {
            binding.recyclerAnimals.isGone = viewState.animalInfo.isNullOrEmpty()
            binding.textNoResults.isVisible = viewState.animalInfo?.isEmpty() == true
        }
    }

    private fun checkRequiredPermissions(): Boolean {
        if (!RequiredPermissions.areFulfilled(this)) {
            MainActivity.returnFrom(this)
            return false
        }
        return true
    }
}

private class ViewModelProviderFactory(
    context: Context, private val sexStandard: SexStandard?
) : ViewModelProvider.Factory {

    private val appContext = context.applicationContext

    @Suppress("UNCHECKED_CAST")
    override fun <VM : ViewModel> create(
        modelClass: Class<VM>
    ): VM = when (modelClass) {
        SelectAnimalViewModel::class.java -> {
            val databaseHandler = DatabaseHandler.create(appContext)
            SelectAnimalViewModel(
                databaseHandler,
                sexStandard,
                AnimalRepositoryImpl(databaseHandler),
                IdTypeRepositoryImpl(databaseHandler),
                LoadActiveDefaultSettings(
                    ActiveDefaultSettings(
                        PreferenceManager.getDefaultSharedPreferences(appContext)
                    ),
                    DefaultSettingsRepositoryImpl(databaseHandler)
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
) : ListAdapter<AnimalBasicInfo, ViewHolder>(AnimalBasicInfoDiff) {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemAnimalBasicInfoBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            ),
            onItemClicked
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(currentList[position])
    }
}

private class ViewHolder(
    private val binding: ItemAnimalBasicInfoBinding,
    private val onItemClicked: (AnimalBasicInfo) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    private val idInfoViewCache = mutableListOf<ItemAnimalBasicInfoIdBinding>()

    fun bind(item: AnimalBasicInfo) {
        binding.root.setOnClickListener { onItemClicked.invoke(item) }
        binding.textAnimalName.text = item.name
        binding.textOwnerName.text = item.ownerName ?: getNotApplicableString()
        binding.textFlockName.text = item.flockPrefix ?: getNotApplicableString()
        bindAnimalIdViews(item)
    }

    private fun getNotApplicableString(): String {
        return itemView.context.getString(R.string.text_not_applicable)
    }

    private fun bindAnimalIdViews(item: AnimalBasicInfo) {
        binding.textNoIdsFound.isVisible = item.ids.isEmpty()
        while (idInfoViewCache.size < item.ids.size) {
            idInfoViewCache.add(
                ItemAnimalBasicInfoIdBinding.inflate(
                    LayoutInflater.from(binding.containerAnimalIds.context),
                    binding.containerAnimalIds,
                    true
                )
            )
        }
        idInfoViewCache.forEachIndexed { index, idViewBinding ->
            val idInfo = index.takeIf { it < item.ids.size }?.let { item.ids[index] }
            with(idViewBinding) {
                textIdNumber.text = idInfo?.number ?: ""
                textIdTypeName.text = idInfo?.typeName ?: ""
                textIdColorAbbreviation.text = idInfo?.colorAbbreviation ?: ""
                textIdLocationAbbreviation.text = idInfo?.locationAbbreviation ?: ""
                root.isGone = idInfo == null
            }
        }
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

private class AnimalBasicInfoDividerDecoration(context: Context) : ItemDecoration() {
    private val inset = context.resources.getDimensionPixelOffset(R.dimen.interior_spacing_margin)
    private val insetInterior = inset / 2
    private val insetPaint = Paint().apply {
        color = ContextCompat.getColor(context, R.color.background_widget)
    }
    private val childBounds = Rect()
    private val decorationRect = RectF()

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        val itemPosition = parent.getChildAdapterPosition(view)
        when (itemPosition) {
            0 -> {
                outRect.set(inset, inset, inset, insetInterior)
            }
            state.itemCount - 1 -> {
                outRect.set(inset, insetInterior, inset, inset)
            }
            else -> {
                outRect.set(inset, insetInterior, inset, insetInterior)
            }
        }
    }

    override fun onDraw(canvas: Canvas, parent: RecyclerView, state: RecyclerView.State) {
        canvas.save()

        var left = 0
        var right = parent.width
        var top = 0
        var bottom = parent.height

        if (parent.clipToPadding) {
            left = parent.paddingLeft
            right = parent.width - parent.paddingRight
            top = parent.paddingTop
            bottom = parent.height - parent.paddingBottom
            canvas.clipRect(left, top, right, bottom)
        }

        val childCount = parent.childCount
        for (index: Int in 0 until childCount) {
            val child = parent.getChildAt(index)
            val itemPosition = parent.getChildAdapterPosition(child)
            parent.getDecoratedBoundsWithMargins(child, childBounds)
            val translationX = child.translationX
            val translationY = child.translationY

            //Draw left decoration
            decorationRect.set(
                left.toFloat(),
                childBounds.top + translationY,
                childBounds.left + translationX + inset,
                childBounds.bottom + translationY
            )
            drawCurrentDecoration(canvas)

            //Draw right decoration
            decorationRect.set(
                childBounds.right + translationX - inset,
                childBounds.top + translationY,
                right.toFloat(),
                childBounds.bottom + translationY
            )
            drawCurrentDecoration(canvas)

            //Draw top decoration
            when (itemPosition) {
                0 -> decorationRect.set(
                    left.toFloat(),
                    top.toFloat(),
                    right.toFloat(),
                    childBounds.top + translationY + inset
                )
                else -> decorationRect.set(
                    left.toFloat(),
                    childBounds.top + translationY,
                    right.toFloat(),
                    childBounds.top + translationY + insetInterior
                )
            }
            drawCurrentDecoration(canvas)

            //Draw bottom decoration
            when (itemPosition) {
                state.itemCount - 1 -> decorationRect.set(
                    left.toFloat(),
                    childBounds.bottom + translationY - inset,
                    right.toFloat(),
                    bottom.toFloat()
                )
                else -> decorationRect.set(
                    left.toFloat(),
                    childBounds.bottom + translationY - insetInterior,
                    right.toFloat(),
                    childBounds.bottom + translationY
                )
            }
            drawCurrentDecoration(canvas)
        }
        canvas.restore()
    }

    private fun drawCurrentDecoration(canvas: Canvas) {
        canvas.drawRect(
            decorationRect.left,
            decorationRect.top,
            decorationRect.right,
            decorationRect.bottom,
            insetPaint
        )
    }
}
