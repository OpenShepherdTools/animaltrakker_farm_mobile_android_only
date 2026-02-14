package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.takeAs
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterEvent
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderEvent
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ScaleEvent
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ScaleServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.files.AppDirectories
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.database.core.Sql
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.merge
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.scan
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.time.LocalDate
import java.time.LocalDateTime

sealed interface SessionStep {
    val sessionId: Int

    companion object {
        fun initialStepFrom(step: SessionStep): SessionStep {
            return CaptureTargetStep(sessionId = step.sessionId + 1)
        }
    }
}

enum class CaptureState {
    WAIT,
    SENT,
    FAIL
}

data class CaptureTargetStep(override val sessionId: Int = 0) : SessionStep

data class CaptureEIDStep(
    override val sessionId: Int,
    val captureState: CaptureState
) : SessionStep

data class CaptureWeightStep(
    override val sessionId: Int,
    val eidEvent: ReaderEvent.CapturedEID,
    val captureState: CaptureState
) : SessionStep

data class ReleaseThroughGateStep(
    override val sessionId: Int,
    val eidEvent: ReaderEvent.CapturedEID,
    val weightEvent: ScaleEvent.CapturedWeight,
    val captureState: CaptureState
) : SessionStep

sealed interface SessionAction

data object RequestEID : SessionAction
data object RequestWeight : SessionAction
data class RequestOpenGate(val gateNumber: Int) : SessionAction

sealed interface SessionEvent

data class EarlyReleaseThroughGate(val gateNumber: Int) : SessionEvent
data object CaptureOccurredMidSession : SessionEvent
data class CaptureSessionCompleted(val gateNumber: Int) : SessionEvent

class CaptureWeightsViewModel(application: Application) : AndroidViewModel(application) {

    private val drafterConnection = DrafterServiceConnection(application, viewModelScope)
    private val readerConnection = ReaderServiceConnection(application, viewModelScope)
    private val scaleConnection = ScaleServiceConnection(application, viewModelScope)

    private val logFileName = "weight-capture_${Sql.formatDate(LocalDate.now())}.log"
    private val logDispatcher = Dispatchers.IO.limitedParallelism(1)

    private val sessionActions = MutableSharedFlow<SessionAction>()

    private val eventChannel = Channel<SessionEvent>()
    val events: SharedFlow<SessionEvent> = eventChannel.receiveAsFlow()
        .shareIn(viewModelScope, SharingStarted.Lazily)

    private val sessionInputs = merge(
        drafterConnection.events,
        readerConnection.events,
        scaleConnection.events,
        sessionActions
    )

    val sessionSteps = sessionInputs.scan<Any, SessionStep>(CaptureTargetStep()) { currentStep, event ->
        reduceCaptureWeightStep(currentStep, event)
    }.stateIn(viewModelScope, SharingStarted.Lazily, CaptureTargetStep())

    val drafterConnectionState: StateFlow<DeviceConnectionState> = drafterConnection.connectionState.toDeviceConnectionState()
        .stateIn(viewModelScope, SharingStarted.Lazily, DeviceConnectionState.NONE)

    val readerConnectionState: StateFlow<DeviceConnectionState> = readerConnection.connectionState.toDeviceConnectionState()
        .stateIn(viewModelScope, SharingStarted.Lazily, DeviceConnectionState.NONE)

    val scaleConnectionState: StateFlow<DeviceConnectionState> = scaleConnection.connectionState.toDeviceConnectionState()
        .stateIn(viewModelScope, SharingStarted.Lazily, DeviceConnectionState.NONE)

    val canRequestEIDCapture: StateFlow<Boolean> = combine(readerConnectionState, sessionSteps) { connectionState, sessionStep ->
        connectionState == DeviceConnectionState.CONNECTED && (sessionStep.takeAs<CaptureEIDStep>()
            ?.let { it.captureState == CaptureState.WAIT || it.captureState == CaptureState.FAIL } ?: false)
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val canRequestWeightCapture: StateFlow<Boolean> = combine(scaleConnectionState, sessionSteps) { connectionState, sessionStep ->
        connectionState == DeviceConnectionState.CONNECTED && (sessionStep.takeAs<CaptureWeightStep>()
            ?.let { it.captureState == CaptureState.WAIT || it.captureState == CaptureState.FAIL } ?: false)
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val canRequestOpenGate: StateFlow<Boolean> = combine(drafterConnectionState, sessionSteps) { connectionState, sessionStep ->
        connectionState == DeviceConnectionState.CONNECTED && (sessionStep.takeAs<ReleaseThroughGateStep>()
            ?.let { it.captureState == CaptureState.WAIT || it.captureState == CaptureState.FAIL } ?: false)
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    private val _captures = MutableStateFlow<List<Capture>>(emptyList())
    val captures = _captures.asStateFlow()

    fun requestCaptureEID() {
        if (canRequestEIDCapture.value) {
            viewModelScope.launch {
                sessionActions.emit(RequestEID)
            }
        }
    }

    fun requestCaptureWeight() {
        if (canRequestWeightCapture.value) {
            viewModelScope.launch {
                sessionActions.emit(RequestWeight)
            }
        }
    }

    fun requestOpenGate(gateNumber: Int) {
        if (canRequestOpenGate.value) {
            viewModelScope.launch {
                sessionActions.emit(RequestOpenGate(gateNumber))
            }
        }
    }

    private fun Flow<ConnectionState>.toDeviceConnectionState() = map { connectionState ->
        when (connectionState) {
            is ConnectionState.Stopped -> DeviceConnectionState.NONE
            is ConnectionState.Disconnected -> DeviceConnectionState.NONE
            is ConnectionState.Connected -> DeviceConnectionState.CONNECTED
            is ConnectionState.Connecting -> DeviceConnectionState.CONNECTING
        }
    }

    private fun captureWeight(timeStamp: LocalDateTime, eid: String, weight: Float, gate: Int) {
        val capture = Capture(timeStamp, eid, String.format("%.2f", weight), gate.toString())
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

    private suspend fun reduceCaptureWeightStep(currentStep: SessionStep, event: Any): SessionStep {
        return when (event) {
            is DrafterEvent -> reduceStepForDrafterEvent(currentStep, event)
            is ReaderEvent -> reduceStepForReaderEvent(currentStep, event)
            is ScaleEvent -> reduceStepForScaleEvent(currentStep, event)
            is SessionAction -> reduceStepForSessionAction(currentStep, event)
            else -> currentStep
        }
    }

    private suspend fun reduceStepForDrafterEvent(currentStep: SessionStep, event: DrafterEvent): SessionStep {
        return when (event) {
            is DrafterEvent.Released -> {
                when (currentStep) {
                    is ReleaseThroughGateStep -> {
                        captureWeight(
                            LocalDateTime.now(),
                            currentStep.eidEvent.eid,
                            currentStep.weightEvent.weight,
                            event.gateNumber
                        )
                        eventChannel.send(CaptureSessionCompleted(event.gateNumber))
                        SessionStep.initialStepFrom(currentStep)
                    }
                    else -> {
                        eventChannel.send(EarlyReleaseThroughGate(event.gateNumber))
                        SessionStep.initialStepFrom(currentStep)
                    }
                }
            }
            is DrafterEvent.Captured -> {
                when (currentStep) {
                    is CaptureTargetStep -> {
                        readerConnection.captureEID()
                        CaptureEIDStep(
                            sessionId = currentStep.sessionId,
                            captureState = CaptureState.SENT
                        )
                    }
                    else -> {
                        eventChannel.send(CaptureOccurredMidSession)
                        SessionStep.initialStepFrom(currentStep)
                    }
                }
            }
        }
    }

    private suspend fun reduceStepForReaderEvent(currentStep: SessionStep, event: ReaderEvent): SessionStep {
        return when (event) {
            is ReaderEvent.CapturedEID -> {
                when (currentStep) {
                    is CaptureEIDStep -> {
                        scaleConnection.sendEID(event.prefix, event.idNumber)
                        CaptureWeightStep(
                            sessionId = currentStep.sessionId,
                            eidEvent = event,
                            captureState = CaptureState.SENT
                        )
                    }
                    else -> currentStep
                }
            }
            is ReaderEvent.CaptureEIDFailed -> {
                when (currentStep) {
                    is CaptureEIDStep -> {
                        currentStep.copy(captureState = CaptureState.FAIL)
                    }
                    else -> currentStep
                }
            }
        }
    }

    private suspend fun reduceStepForScaleEvent(currentStep: SessionStep, event: ScaleEvent): SessionStep {
        return when (event) {
            is ScaleEvent.CapturedWeight -> {
                when (currentStep) {
                    is CaptureWeightStep -> {
                        ReleaseThroughGateStep(
                            sessionId = currentStep.sessionId,
                            eidEvent = currentStep.eidEvent,
                            weightEvent = event,
                            captureState = CaptureState.WAIT
                        )
                    }
                    else -> currentStep
                }
            }
        }
    }

    private suspend fun reduceStepForSessionAction(currentStep: SessionStep, action: SessionAction): SessionStep {
        return when (action) {
            is RequestEID -> {
                when (currentStep) {
                    is CaptureEIDStep if currentStep.captureState != CaptureState.SENT &&
                            readerConnectionState.value == DeviceConnectionState.CONNECTED-> {
                        readerConnection.captureEID()
                        currentStep.copy(captureState = CaptureState.SENT)
                    }
                    else -> currentStep
                }
            }
            is RequestWeight -> {
                when (currentStep) {
                    is CaptureWeightStep if currentStep.captureState != CaptureState.SENT &&
                        scaleConnectionState.value == DeviceConnectionState.CONNECTED -> {
                        scaleConnection.sendEID(currentStep.eidEvent.prefix, currentStep.eidEvent.idNumber)
                        currentStep.copy(captureState = CaptureState.SENT)
                    }
                    else -> currentStep
                }
            }
            is RequestOpenGate -> {
                when (currentStep) {
                    is ReleaseThroughGateStep if currentStep.captureState != CaptureState.SENT &&
                        drafterConnectionState.value == DeviceConnectionState.CONNECTED -> {
                        drafterConnection.sendOpenGateCommand(action.gateNumber)
                        currentStep.copy(captureState = CaptureState.SENT)
                    }
                    else -> currentStep
                }
            }
        }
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
