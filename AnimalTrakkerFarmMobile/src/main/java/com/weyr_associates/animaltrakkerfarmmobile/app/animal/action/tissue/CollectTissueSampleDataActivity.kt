package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.tissue

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.ScannerButtonPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.observeOneTimeEventsOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.baacode.BaacodeReaderConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.select.optionalDateSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityCollectTissueSampleDataBinding
import java.time.LocalDate

class CollectTissueSampleDataActivity : AppCompatActivity() {

    companion object {
        fun newIntent(context: Context, request: CollectTissueSampleData.Request) =
            Intent(context, CollectTissueSampleDataActivity::class.java).apply {
                putExtra(CollectTissueSampleData.EXTRA_REQUEST, request)
            }
    }

    private val binding by lazy {
        ActivityCollectTissueSampleDataBinding.inflate(layoutInflater)
    }

    private val viewModel: CollectTissueSampleDataViewModel by viewModels()

    private val requestExtra: CollectTissueSampleData.Request by lazy {
        requireNotNull(intent?.getParcelableExtra(CollectTissueSampleData.EXTRA_REQUEST))
    }

    private lateinit var containerExpirationDatePresenter: ItemSelectionPresenter<LocalDate>

    private lateinit var baaCodeReaderConnection: BaacodeReaderConnection
    private lateinit var baaCodeReaderStatePresenter: DeviceConnectionStatePresenter
    private val baacodeScannerButtonPresenter by lazy {
        ScannerButtonPresenter(binding.btnScanSampleContainer).apply {
            buttonText = getString(R.string.scan_sample_container_btn)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        baaCodeReaderStatePresenter = DeviceConnectionStatePresenter(
            this, binding.imageBaacodeReaderStatus
        )
        containerExpirationDatePresenter = optionalDateSelectionPresenter(
            binding.containerExpDate
        ) { sampleExpirationDate ->
            viewModel.selectContainerExpirationDate(sampleExpirationDate)
        }.also {
            it.bindToFlow(this, lifecycleScope, viewModel.selectedSampleContainerExpirationDate)
        }
        baaCodeReaderConnection = BaacodeReaderConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        collectLatestOnStart(baaCodeReaderConnection.deviceConnectionState) { connectionState ->
            baaCodeReaderStatePresenter.connectionState = connectionState
        }
        collectLatestOnStart(baaCodeReaderConnection.isScanningForBaacode) { isScanning ->
            baacodeScannerButtonPresenter.isScanning = isScanning
        }
        collectLatestOnStart(viewModel.containerIdRequired) { isRequired ->
            binding.sampleContainerIdLblRequired.isVisible = isRequired
        }
        collectLatestOnStart(viewModel.containerExpDateRequired) { isRequired ->
            binding.containerExpDateLblRequired.isVisible = isRequired
        }
        collectLatestOnStart(viewModel.canSaveData) { canSave ->
            binding.buttonSave.isEnabled = canSave
        }
        observeOneTimeEventsOnStart(baaCodeReaderConnection.onBaacodeScanned, viewModel::onBaaCodeScanned)
        observeOneTimeEventsOnStart(viewModel.events, ::handleEvent)
        binding.sampleContainerId.addTextChangedListener { viewModel.containerId = it.toString() }
        binding.buttonSave.setOnClickListener { saveCollectedData() }
        binding.btnScanSampleContainer.btnScan.setOnClickListener { baaCodeReaderConnection.toggleScanningBaacode() }
        viewModel.updateContainerIdRequired(requestExtra.requireContainerId)
        viewModel.updateContainerExpDateRequired(requestExtra.requireContainerExpDate)
        when (val sampleCollection = requestExtra.sampleCollection) {
            is TissueSampleAction.NotCollected -> {
                viewModel.updateContainerId("")
                viewModel.selectContainerExpirationDate(null)
            }
            is TissueSampleAction.Collected -> {
                viewModel.updateContainerId(sampleCollection.containerId ?: "")
                viewModel.selectContainerExpirationDate(sampleCollection.expirationDate)
            }
        }
    }

    private fun handleEvent(event: CollectTissueSampleDataViewModel.Event) {
        when (event) {
            is CollectTissueSampleDataViewModel.ContainerIdChanged -> {
                binding.sampleContainerId.setText(viewModel.containerId)
            }
        }
    }

    private fun saveCollectedData() {
        if (!viewModel.canSaveData.value) {
            return
        }
        val result = CollectTissueSampleData.Result(
            actionId = requestExtra.actionId,
            sampleCollection = TissueSampleAction.Collected(
                containerId = viewModel.containerId.takeIf { it.isNotBlank() },
                expirationDate = viewModel.selectedSampleContainerExpirationDate.value
            )
        )
        setResult(RESULT_OK, Intent().apply {
            putExtra(CollectTissueSampleData.EXTRA_RESULT, result)
        })
        finish()
    }
}
