package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari

import android.app.Application
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.doOnTextChanged
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.viewModelScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.CaptureWeightsViewModel.Capture
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.Protocol
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ScaleDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ScaleServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.files.AppDirectories
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.database.core.Sql
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityCaptureWeightsBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemSimpleTextBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.time.LocalDate
import java.time.LocalDateTime

class CaptureWeightsActivity : AppCompatActivity() {

    private val binding by lazy { ActivityCaptureWeightsBinding.inflate(layoutInflater) }
    private val viewModel by viewModels<CaptureWeightsViewModel>()

    private lateinit var drafterConnection: DrafterServiceConnection
    private val drafterConnectionStatePresenter = DeviceConnectionStatePresenter(this)

    private lateinit var readerConnection: ReaderServiceConnection
    private val readerConnectionStatePresenter = DeviceConnectionStatePresenter(this)

    private lateinit var scaleConnection: ScaleServiceConnection
    private val scaleConnectionStatePresenter = DeviceConnectionStatePresenter(this)

    private val capturesAdapter = CapturesAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        drafterConnection = DrafterServiceConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        drafterConnectionStatePresenter.view = binding.imageDrafterConnectionStatus
        drafterConnectionStatePresenter.bindToFlow(
            this,
            lifecycleScope,
            drafterConnection.connectionState.map { connectionState ->
                when (connectionState) {
                    is ConnectionState.Stopped -> DeviceConnectionState.NONE
                    is ConnectionState.Disconnected -> DeviceConnectionState.NONE
                    is ConnectionState.Connected -> DeviceConnectionState.CONNECTED
                    is ConnectionState.Connecting -> DeviceConnectionState.CONNECTING
                }
            }
        )

        collectLatestOnStart(drafterConnection.connectionState) { updateGateButtonState() }

        binding.imageDrafterConnectionStatus.setOnClickListener {
            startActivity(
                DeviceLogsActivity.newIntent(
                    context = this,
                    title = "Drafter Logs",
                    deviceName = DrafterDevice.DEVICE_NAME
                )
            )
        }

        readerConnection = ReaderServiceConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        readerConnectionStatePresenter.view = binding.imageReaderConnectionStatus
        readerConnectionStatePresenter.bindToFlow(
            this,
            lifecycleScope,
            readerConnection.connectionState.map { connectionState ->
                when (connectionState) {
                    is ConnectionState.Stopped -> DeviceConnectionState.NONE
                    is ConnectionState.Disconnected -> DeviceConnectionState.NONE
                    is ConnectionState.Connected -> DeviceConnectionState.CONNECTED
                    is ConnectionState.Connecting -> DeviceConnectionState.CONNECTING
                }
            }
        )

        collectLatestOnStart(readerConnection.connectionState) { connectionState ->
            binding.buttonCaptureEid.isEnabled = connectionState is ConnectionState.Connected
        }

        collectLatestOnStart(readerConnection.lastEID) { eid ->
            binding.textLastLastEid.text = eid
        }

        binding.imageReaderConnectionStatus.setOnClickListener {
            startActivity(
                DeviceLogsActivity.newIntent(
                    context = this,
                    title = "Reader Logs",
                    deviceName = ReaderDevice.DEVICE_NAME
                )
            )
        }

        binding.textLastLastEid.doOnTextChanged { _, _, _, _ -> updateGateButtonState() }

        scaleConnection = ScaleServiceConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        scaleConnectionStatePresenter.view = binding.imageScaleConnectionStatus
        scaleConnectionStatePresenter.bindToFlow(
            this,
            lifecycleScope,
            scaleConnection.connectionState.map { connectionState ->
                when (connectionState) {
                    is ConnectionState.Stopped -> DeviceConnectionState.NONE
                    is ConnectionState.Disconnected -> DeviceConnectionState.NONE
                    is ConnectionState.Connected -> DeviceConnectionState.CONNECTED
                    is ConnectionState.Connecting -> DeviceConnectionState.CONNECTING
                }
            }
        )

        collectLatestOnStart(scaleConnection.connectionState) { connectionState ->
            binding.buttonTakeWeight.isEnabled = connectionState is ConnectionState.Connected
        }

        collectLatestOnStart(scaleConnection.lastLockedWeight) { weight ->
            binding.textWeight.text = weight?.let { String.format("%.2f", it) } ?: ""
        }

        binding.imageScaleConnectionStatus.setOnClickListener {
            startActivity(
                DeviceLogsActivity.newIntent(
                    context = this,
                    title = "Scale Logs",
                    deviceName = ScaleDevice.DEVICE_NAME
                )
            )
        }

        binding.textWeight.doOnTextChanged { _, _, _, _ -> updateGateButtonState() }

        binding.buttonTakeWeight.setOnClickListener {
            scaleConnection.sendCommand(Protocol.Messages.WEIGHT_QUERY_LOCKED)
        }

        binding.buttonCaptureEid.setOnClickListener {
            readerConnection.captureEID()
        }

        binding.buttonGate1.setOnClickListener {
            captureWeightAndReleaseThroughGate(1)
        }
        binding.buttonGate2.setOnClickListener {
            captureWeightAndReleaseThroughGate(2)
        }
        binding.buttonGate3.setOnClickListener {
            captureWeightAndReleaseThroughGate(3)
        }
        binding.buttonGate4.setOnClickListener {
            captureWeightAndReleaseThroughGate(4)
        }

        with(binding.recyclerCaptures) {
            adapter = capturesAdapter
            layoutManager = LinearLayoutManager(
                this@CaptureWeightsActivity,
                RecyclerView.VERTICAL,
                true
            )
            addItemDecoration(
                DividerItemDecoration(
                    context,
                    RecyclerView.VERTICAL
                )
            )
        }

        collectLatestOnStart(viewModel.captures) { captures ->
            capturesAdapter.captures = captures
        }
    }

    private fun updateGateButtonState() {
        val shouldEnableGateButtons = drafterConnection.connectionState.value is ConnectionState.Connected &&
            binding.textWeight.text.isNotEmpty() && binding.textLastLastEid.text.isNotEmpty()
        binding.buttonGate1.isEnabled = shouldEnableGateButtons
        binding.buttonGate2.isEnabled = shouldEnableGateButtons
        binding.buttonGate3.isEnabled = shouldEnableGateButtons
        binding.buttonGate4.isEnabled = shouldEnableGateButtons
    }

    private fun captureWeightAndReleaseThroughGate(gateNumber: Int) {
        val timeStamp = LocalDateTime.now()
        val weight = binding.textWeight.text.toString()
        val eid = binding.textLastLastEid.text.toString()
        val gate = gateNumber.toString()
        drafterConnection.sendOpenGateCommand(gateNumber)
        viewModel.captureWeight(timeStamp, eid, weight, gate)
        binding.textWeight.text = null
        binding.textLastLastEid.text = null
    }

    private class CapturesAdapter : RecyclerView.Adapter<CaptureViewHolder>() {

        var captures: List<Capture> = emptyList()
            set(value) {
                field = value
                notifyDataSetChanged()
            }

        override fun getItemCount(): Int {
            return captures.size
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CaptureViewHolder {
            return CaptureViewHolder(
                ItemSimpleTextBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }

        override fun onBindViewHolder(holder: CaptureViewHolder, position: Int) {
            holder.bind(captures[position])
        }
    }

    private class CaptureViewHolder(private val itemBinding: ItemSimpleTextBinding) : RecyclerView.ViewHolder(itemBinding.root) {
        fun bind(capture: Capture) {
            itemBinding.root.text = capture.toLogEntry()
        }
    }
}

class CaptureWeightsViewModel(application: Application) : AndroidViewModel(application) {

    private val logFileName = "weight-capture_${Sql.formatDate(LocalDate.now())}.log"
    private val logDispatcher = Dispatchers.IO.limitedParallelism(1)

    private val _captures = MutableStateFlow<List<Capture>>(emptyList())
    val captures = _captures.asStateFlow()

    fun captureWeight(timeStamp: LocalDateTime, eid: String, weight: String, gate: String) {
        val capture = Capture(timeStamp, eid, weight, gate)
        _captures.update { it.toMutableList().apply { add(0, capture)} }
        viewModelScope.launch(logDispatcher) {
            writeCaptureToLog(capture)
        }
    }

    private fun writeCaptureToLog(capture: Capture) {
        val logFile = File(
            AppDirectories.reportsDirectory(application),
            logFileName
        )
        logFile.appendText("${capture.toLogEntry()}\n")
    }

    data class Capture(
        val timeStamp: LocalDateTime,
        val eid: String,
        val weight: String,
        val gate: String
    ) {
        fun toLogEntry(): String {
            return "${Sql.formatDateTime(timeStamp)},$eid,$weight,$gate"
        }
    }
}
