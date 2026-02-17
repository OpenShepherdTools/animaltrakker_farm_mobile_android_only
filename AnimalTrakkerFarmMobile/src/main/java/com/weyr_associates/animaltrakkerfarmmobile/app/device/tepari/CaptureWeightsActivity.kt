package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.observeOneTimeEventsOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.CaptureWeightsViewModel.Capture
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ScaleDevice
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityCaptureWeightsBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemSimpleTextBinding

class CaptureWeightsActivity : AppCompatActivity() {

    private val binding by lazy { ActivityCaptureWeightsBinding.inflate(layoutInflater) }
    private val viewModel by viewModels<CaptureWeightsViewModel>()

    private val drafterConnectionStatePresenter = DeviceConnectionStatePresenter(this)
    private val readerConnectionStatePresenter = DeviceConnectionStatePresenter(this)
    private val scaleConnectionStatePresenter = DeviceConnectionStatePresenter(this)

    private val capturesAdapter = CapturesAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        drafterConnectionStatePresenter.view = binding.imageDrafterConnectionStatus
        drafterConnectionStatePresenter.bindToFlow(this, viewModel.drafterConnectionState)

        collectLatestOnStart(viewModel.canRequestOpenGate) { canRequestOpenGate ->
            updateGateButtonState(canRequestOpenGate)
        }

        binding.imageDrafterConnectionStatus.setOnClickListener {
            openDeviceLogs(title = "Drafter Logs", deviceName = DrafterDevice.DEVICE_NAME)
        }

        readerConnectionStatePresenter.view = binding.imageReaderConnectionStatus
        readerConnectionStatePresenter.bindToFlow(this, viewModel.readerConnectionState)

        collectLatestOnStart(viewModel.canRequestEIDCapture) { canRequestCapture ->
            binding.buttonCaptureEid.isEnabled = canRequestCapture
        }

        binding.imageReaderConnectionStatus.setOnClickListener {
            openDeviceLogs(title = "Reader Logs", deviceName = ReaderDevice.DEVICE_NAME)
        }

        scaleConnectionStatePresenter.view = binding.imageScaleConnectionStatus
        scaleConnectionStatePresenter.bindToFlow(this, viewModel.scaleConnectionState)

        collectLatestOnStart(viewModel.canRequestWeightCapture) { canRequestWeight ->
            binding.buttonTakeWeight.isEnabled = canRequestWeight
        }

        collectLatestOnStart(viewModel.sessionSteps) { sessionStep ->
            updateSessionStepDisplayState(sessionStep)
        }

        observeOneTimeEventsOnStart(viewModel.events) { event ->
            handleEvents(event)
        }

        binding.imageScaleConnectionStatus.setOnClickListener {
            openDeviceLogs(title = "Scale Logs", deviceName = ScaleDevice.DEVICE_NAME)
        }

        binding.buttonTakeWeight.setOnClickListener {
            viewModel.requestCaptureWeight()
        }

        binding.buttonCaptureEid.setOnClickListener {
            viewModel.requestCaptureEID()
        }

        binding.buttonGate1.setOnClickListener {
            viewModel.requestOpenGate(1)
        }

        binding.buttonGate2.setOnClickListener {
            viewModel.requestOpenGate(2)
        }

        binding.buttonGate3.setOnClickListener {
            viewModel.requestOpenGate(3)
        }

        binding.buttonGate4.setOnClickListener {
            viewModel.requestOpenGate(4)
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

    private fun handleEvents(event: SessionEvent) {
        val message = when (event) {
            CaptureOccurredMidSession -> "Target captured mid capture session"
            is EarlyReleaseThroughGate -> "Target released prematurely through gate ${event.gateNumber}"
            is CaptureSessionCompleted -> "Target id and weight captured. Released through gate ${event.gateNumber}"
        }
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun updateSessionStepDisplayState(sessionStep: SessionStep) {
        when (sessionStep) {
            is CaptureTargetStep -> {
                showCaptureTargetStatusAsCaptured(false)
                binding.textCaptureTargetStatus.text = "Waiting to Capture Target"
                hideAllStepStatuses()
                binding.textLastLastEid.text = null
                binding.textWeight.text = null
            }
            is CaptureEIDStep -> {
                showCaptureTargetStatusAsCaptured(true)
                binding.textCaptureTargetStatus.text = "Target Captured -> Scan EID"
                showEIDStepStatusWithRequestState(sessionStep.captureEIDState)
                hideWeightStepStatus()
                hideGateStepStatus()
                binding.textLastLastEid.text = "..."
                binding.textWeight.text = sessionStep.weightEvent?.weight?.let { weight ->
                    String.format("%.2f", weight)
                } ?: "..."
            }
            is CaptureWeightStep -> {
                showCaptureTargetStatusAsCaptured(true)
                binding.textCaptureTargetStatus.text = "EID Scanned -> Read Weight"
                when (val requestState = sessionStep.captureEIDState) {
                    RequestState.IDLE -> showEIDStepStatusAsComplete()
                    else -> showEIDStepStatusWithRequestState(requestState)
                }
                showWeightStepStatusWithRequestState(sessionStep.captureWeightState)
                hideGateStepStatus()
                binding.textLastLastEid.text = sessionStep.eidEvent.eid
                binding.textWeight.text = sessionStep.weightEvent?.weight?.let { weight ->
                    String.format("%.2f", weight)
                } ?: "..."
            }
            is ReleaseThroughGateStep -> {
                showCaptureTargetStatusAsCaptured(true)
                binding.textCaptureTargetStatus.text = "Weight Read -> Release to Gate"
                when (val requestState = sessionStep.captureEIDState) {
                    RequestState.IDLE -> showEIDStepStatusAsComplete()
                    else -> showEIDStepStatusWithRequestState(requestState)
                }
                when (val requestState = sessionStep.captureWeightState) {
                    RequestState.IDLE -> showWeightStepStatusAsComplete()
                    else -> showWeightStepStatusWithRequestState(requestState)
                }
                showGateStepStatusWithRequestState(sessionStep.openGateState)
                binding.textLastLastEid.text = sessionStep.eidEvent.eid
                binding.textWeight.text = String.format("%.2f", sessionStep.weightEvent.weight)
            }
        }
    }

    private fun showCaptureTargetStatusAsCaptured(showAsCaptured: Boolean) {
        binding.contentCaptureTargetStatus.backgroundTintList = ColorStateList.valueOf(
            ContextCompat.getColor(this, if (showAsCaptured) R.color.status_ok else R.color.background_widget)
        )
    }

    private fun hideAllStepStatuses() {
        hideEIDStepStatus()
        hideWeightStepStatus()
        hideGateStepStatus()
    }

    private fun hideEIDStepStatus() {
        hideStepStatus(binding.imageCompletenessEid, binding.progressCaptureEid)
    }

    private fun hideWeightStepStatus() {
        hideStepStatus(binding.imageCompletenessWeight, binding.progressCaptureWeight)
    }

    private fun hideGateStepStatus() {
        hideStepStatus(binding.imageCompletenessGate, binding.progressCaptureGate)
    }

    private fun hideStepStatus(statusImage: ImageView, statusProgress: ProgressBar) {
        statusImage.visibility = View.INVISIBLE
        statusProgress.isVisible = false
    }

    private fun showEIDStepStatusAsComplete() {
        showStepStatusAsComplete(binding.imageCompletenessEid, binding.progressCaptureEid)
    }

    private fun showWeightStepStatusAsComplete() {
        showStepStatusAsComplete(binding.imageCompletenessWeight, binding.progressCaptureWeight)
    }

    private fun showStepStatusAsComplete(statusImage: ImageView, statusProgress: ProgressBar) {
        statusImage.visibility = View.VISIBLE
        statusImage.backgroundTintList = statusColorSuccess()
        statusProgress.isVisible = false
    }

    private fun showEIDStepStatusWithRequestState(requestState: RequestState) {
        showStepStatusWithRequestState(binding.imageCompletenessEid, binding.progressCaptureEid, requestState)
    }

    private fun showWeightStepStatusWithRequestState(requestState: RequestState) {
        showStepStatusWithRequestState(binding.imageCompletenessWeight, binding.progressCaptureWeight, requestState)
    }

    private fun showGateStepStatusWithRequestState(requestState: RequestState) {
        showStepStatusWithRequestState(binding.imageCompletenessGate, binding.progressCaptureGate, requestState)
    }

    private fun showStepStatusWithRequestState(statusImage: ImageView, statusProgress: ProgressBar, requestState: RequestState) {
        statusImage.visibility = if (requestState != RequestState.SENT) View.VISIBLE else View.INVISIBLE
        statusImage.backgroundTintList = when (requestState) {
            RequestState.FAIL -> statusColorError()
            else -> statusColorNeutral()
        }
        statusProgress.isVisible = requestState == RequestState.SENT
    }

    private fun statusColorSuccess(): ColorStateList {
        return ColorStateList.valueOf(
            ContextCompat.getColor(this, R.color.status_ok)
        )
    }

    private fun statusColorError(): ColorStateList {
        return ColorStateList.valueOf(
            ContextCompat.getColor(this, R.color.status_error)
        )
    }

    private fun statusColorNeutral(): ColorStateList {
        return ColorStateList.valueOf(
            ContextCompat.getColor(this, R.color.background_widget)
        )
    }

    private fun updateGateButtonState(canRequestOpenGate: Boolean) {
        binding.buttonGate1.isEnabled = canRequestOpenGate
        binding.buttonGate2.isEnabled = canRequestOpenGate
        binding.buttonGate3.isEnabled = canRequestOpenGate
        binding.buttonGate4.isEnabled = canRequestOpenGate
    }

    private fun openDeviceLogs(deviceName: String, title: String) {
        startActivity(DeviceLogsActivity.newIntent(this, title, deviceName))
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
