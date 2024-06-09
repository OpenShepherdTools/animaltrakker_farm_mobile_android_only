package com.weyr_associates.animaltrakkerfarmmobile.app.select

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.RectF
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.Parcelable
import android.os.RemoteException
import android.util.Log
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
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
import com.weyr_associates.animaltrakkerfarmmobile.SimpleAddAnimalActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.coroutines.flow.observeOneTimeEvents
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.main.MainActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.ActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.LoadActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivitySelectAnimalBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalBasicInfoBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalBasicInfoIdBinding
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderService
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.model.AnimalBasicInfo
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.AnimalRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.DefaultSettingsRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdTypeRepositoryImpl
import kotlinx.coroutines.delay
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

    private val scanEIDButtonText: String by lazy {
        getString(R.string.btn_scan_eid)
    }

    private val binding: ActivitySelectAnimalBinding by lazy {
        ActivitySelectAnimalBinding.inflate(layoutInflater)
    }

    private lateinit var idTypeSelectionPresenter: ItemSelectionPresenter<IdType>
    private lateinit var animalInfoAdapter: AnimalBasicInfoAdapter

    private var mIsBound = false
    private var mService: Messenger? = null
    private val mMessenger: Messenger = Messenger(IncomingHandler(Looper.getMainLooper()))
    private val mConnection: ServiceConnection = EidServiceConnection()

    private val bluetoothWatcher = BluetoothWatcher(this)
    private lateinit var eidReaderStatePresenter: EIDReaderStatePresenter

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
        idTypeSelectionPresenter = idTypeSelectionPresenter(
            button = binding.spinnerIdType,
            onItemSelected = { idType ->
                viewModel.updateSearchIdType(idType)
            }
        )
        eidReaderStatePresenter = EIDReaderStatePresenter(
            context = this,
            view = binding.imageScannerStatus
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
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.viewEventsFlow.observeOneTimeEvents(::processViewEvents)
            }
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.scanEventsFlow.observeOneTimeEvents(::processScanEvents)
            }
        }
        binding.btnScanEid.setOnClickListener {
            lifecycleScope.launch {
                viewModel.startEIDScan()
                delay(5000)
                viewModel.onEIDScanned("SOME_EID")
            }
        }
        checkIfServiceIsRunning()
    }

    public override fun onResume() {
        super.onResume()
        if (checkRequiredPermissions()) {
            checkIfServiceIsRunning()
        }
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

    private fun onItemClicked() {
        finish()
    }

    private fun renderViewState(viewState: SelectAnimalViewModel.ViewState) {
        binding.progressSpinnerLoading.isVisible = viewState.isLoading
        idTypeSelectionPresenter.displaySelectedItem(viewState.idType)
        if (viewState.searchType == SelectAnimalViewModel.SearchType.SCANNED_EID) {
            with(binding.inputAnimalSearch) {
                setText(viewState.searchTerm)
                setSelection(text.length)
            }
        }
        with(binding.progressSpinnerScanning) {
            isVisible = viewState.isScanning
        }
        with(binding.btnScanEid) {
            setOnClickListener(
                if (viewState.isScanning) { _ -> viewModel.cancelEIDScan() }
                else { _ -> viewModel.startEIDScan() }
            )
            text = if (viewState.isScanning) "" else scanEIDButtonText
        }
        animalInfoAdapter.submitList(viewState.animalInfo)
        binding.recyclerAnimals.isGone = viewState.animalInfo.isNullOrEmpty()
        binding.textNoResults.isVisible = viewState.animalInfo?.isEmpty() == true
    }

    private fun processViewEvents(viewEvent: SelectAnimalViewModel.ViewEvent) {
        when (viewEvent) {
            is SelectAnimalViewModel.ViewEvent.AddAnimalPrompt -> {
                promptToAddAnimalWithEID(viewEvent.eidNumber)
            }
        }
    }

    private fun processScanEvents(scanEvent: SelectAnimalViewModel.ScanEvent) {
        when (scanEvent) {
            SelectAnimalViewModel.ScanEvent.StartScanning -> {
                tryToStartEIDScan()
            }
            SelectAnimalViewModel.ScanEvent.EndScanning -> {
                tryToStopEIDScan()
            }
        }
    }

    private fun promptToAddAnimalWithEID(eidNumber: String) {
        AlertDialog.Builder(this)
            .setMessage(R.string.add_bull)
            .setTitle(R.string.add_bull)
            .setPositiveButton(R.string.yes_label) { _, _ ->
                //TODO: Set this up to pass the eidNumber as an extra.
                startActivity(Intent(this, SimpleAddAnimalActivity::class.java))
            }
            .setNegativeButton(R.string.no_label) { _, _ -> /*NO-OP*/ }
            .create()
            .show()
    }

    private fun checkRequiredPermissions(): Boolean {
        if (!RequiredPermissions.areFulfilled(this)) {
            MainActivity.returnFrom(this)
            return false
        }
        return true
    }

    private fun updateEidServiceConnectionStatus(eidReaderState: String) {
        eidReaderStatePresenter.updateReaderState(eidReaderState)
    }

    private fun tryToStartEIDScan() {
        mService?.let { service ->
            try {
                //Start eidService sending tags
                val msg = Message.obtain(null, EIDReaderService.MSG_SEND_ME_TAGS)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    private fun tryToStopEIDScan() {
        mService?.let { service ->
            try {
                //Stop eidService from sending tags
                val msg = Message.obtain(null, EIDReaderService.MSG_NO_TAGS_PLEASE)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    private fun onEIDScanned(eidNumber: String) {
        viewModel.onEIDScanned(eidNumber)
    }

    private fun checkIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
        Log.i("SimpleAdd", "At eid isRunning?.")
        if (EIDReaderService.isRunning()) {
//			Log.i("SimpleAdd", " eidService is running");
            doBindEidService()
        } else {
//			Log.i("SimpleAdd", " eidService is not running, start it");
            startService(Intent(this@SelectAnimalActivity, EIDReaderService::class.java))
            doBindEidService()
        }
    }

    private fun doBindEidService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("SimpleAdd", "At doBind1.");
        bindService(Intent(this, EIDReaderService::class.java), mConnection, BIND_AUTO_CREATE)
        //		Log.i("SimpleAdd", "At doBind2.");
        mIsBound = true
        mService?.let { service ->
//			Log.i("SimpleAdd", "At doBind3.");
            try {
                //Request status update
                var msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_STATUS, 0, 0)
                msg.replyTo = mMessenger
                service.send(msg)
                //				Log.i("SimpleAdd", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_LOG_FULL, 0, 0)
                service.send(msg)
            } catch (e: RemoteException) {
                //NO-OP
            }
        }
        //		Log.i("Breeding", "At doBind5.");
    }

    private fun doUnbindEidService() {
        mService?.let { service ->
            try {
                //Stop eidService from sending tags
                val msg = Message.obtain(null, EIDReaderService.MSG_NO_TAGS_PLEASE)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsBound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            mService?.let { service ->
                try {
                    val msg = Message.obtain(null, EIDReaderService.MSG_UNREGISTER_CLIENT)
                    msg.replyTo = mMessenger
                    service.send(msg)
                } catch (e: RemoteException) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mConnection)
            mIsBound = false
        }
    }

    private inner class EidServiceConnection : ServiceConnection {
        override fun onServiceConnected(className: ComponentName, service: IBinder) {
            mService = Messenger(service)
            try {
                //Register client with service
                val msg = Message.obtain(null, EIDReaderService.MSG_REGISTER_CLIENT)
                msg.replyTo = mMessenger
                mService?.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }

        //  *** This is the eid service disconnection
        override fun onServiceDisconnected(className: ComponentName) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            Log.i("SimpleAdd", "At eid Service Disconnected.")
            mService = null
        }
    }

    private inner class IncomingHandler(looper: Looper) : Handler(looper) {
        override fun handleMessage(msg: Message) {
            val bundle = msg.data
            when (msg.what) {
                EIDReaderService.MSG_UPDATE_STATUS -> {
                    val state: String = bundle.getString("stat", EIDReaderService.STATE_STRING_NONE)
                    updateEidServiceConnectionStatus(state)
                }

                EIDReaderService.MSG_NEW_EID_FOUND -> {
                    val scannedEID = bundle.getString("info1")
                    if (scannedEID != null) {
                        onEIDScanned(scannedEID)
                    }
                    //We have a good whole EID number
                }

                EIDReaderService.MSG_UPDATE_LOG_APPEND -> {}
                EIDReaderService.MSG_UPDATE_LOG_FULL -> {}
                EIDReaderService.MSG_THREAD_SUICIDE -> {
                    //				    Log.i("BullTest", "Service informed Activity of Suicide.");
                    doUnbindEidService()
                    stopService(Intent(this@SelectAnimalActivity, EIDReaderService::class.java))
                }

                else -> super.handleMessage(msg)
            }
        }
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
    private val onItemClicked: () -> Unit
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
    private val onItemClicked: () -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    private val idInfoViewCache = mutableListOf<ItemAnimalBasicInfoIdBinding>()

    fun bind(item: AnimalBasicInfo) {
        binding.root.setOnClickListener { onItemClicked.invoke() }
        binding.textAnimalName.text = item.name
        binding.textOwnerName.text = item.ownerName
        binding.textFlockName.text = item.flockPrefix
        bindAnimalIdViews(item)
    }

    private fun bindAnimalIdViews(item: AnimalBasicInfo) {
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
