package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.application
import androidx.lifecycle.viewModelScope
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

interface StepCanCaptureEID {
    val canRequestEID: Boolean
        get() = captureEIDState != RequestState.SENT
    val captureEIDState: RequestState
}

interface StepCanCaptureWeight {
    val canRequestWeight: Boolean
        get() = captureWeightState != RequestState.SENT
    val captureWeightState: RequestState
}

interface StepCanOpenGate {
    val canOpenGate: Boolean
        get() = openGateState != RequestState.SENT
    val openGateState: RequestState
}
enum class RequestState {
    IDLE,
    SENT,
    FAIL
}

data class CaptureTargetStep(override val sessionId: Int = 0) : SessionStep

data class CaptureEIDStep(
    override val sessionId: Int,
    override val captureEIDState: RequestState = RequestState.IDLE,
    override val openGateState: RequestState = RequestState.IDLE,
    val weightEvent: ScaleEvent.CapturedWeight? = null
) : SessionStep, StepCanCaptureEID, StepCanOpenGate

data class CaptureWeightStep(
    override val sessionId: Int,
    val eidEvent: ReaderEvent.CapturedEID,
    val weightEvent: ScaleEvent.CapturedWeight? = null,
    override val captureEIDState: RequestState = RequestState.IDLE,
    override val captureWeightState: RequestState = RequestState.IDLE,
    override val openGateState: RequestState = RequestState.IDLE
) : SessionStep, StepCanCaptureEID, StepCanCaptureWeight, StepCanOpenGate

data class ReleaseThroughGateStep(
    override val sessionId: Int,
    val eidEvent: ReaderEvent.CapturedEID,
    val weightEvent: ScaleEvent.CapturedWeight,
    override val captureEIDState: RequestState = RequestState.IDLE,
    override val captureWeightState: RequestState = RequestState.IDLE,
    override val openGateState: RequestState = RequestState.IDLE
) : SessionStep, StepCanCaptureEID, StepCanCaptureWeight, StepCanOpenGate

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
        val isConnected = connectionState == DeviceConnectionState.CONNECTED
        val canRequest = sessionStep is StepCanCaptureEID && sessionStep.canRequestEID
        isConnected && canRequest
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val canRequestWeightCapture: StateFlow<Boolean> = combine(scaleConnectionState, sessionSteps) { connectionState, sessionStep ->
        val isConnected = connectionState == DeviceConnectionState.CONNECTED
        val canRequest = sessionStep is StepCanCaptureWeight && sessionStep.canRequestWeight
        isConnected && canRequest
    }.stateIn(viewModelScope, SharingStarted.Lazily, false)

    val canRequestOpenGate: StateFlow<Boolean> = combine(drafterConnectionState, sessionSteps) { connectionState, sessionStep ->
        val isConnected = connectionState == DeviceConnectionState.CONNECTED
        val canRequest = sessionStep is StepCanOpenGate && sessionStep.canOpenGate
        isConnected && canRequest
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

    private fun captureWeight(timeStamp: LocalDateTime, eid: String?, weight: Float?, gate: Int) {
        val capture = Capture(timeStamp, eid ?: "No EID", weight?.let { String.format("%.2f", weight) } ?: "No Weight", gate.toString())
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
                    is CaptureEIDStep -> {
                        captureWeight(
                            LocalDateTime.now(),
                            null,
                            currentStep.weightEvent?.weight,
                            event.gateNumber
                        )
                        eventChannel.send(CaptureSessionCompleted(event.gateNumber))
                        SessionStep.initialStepFrom(currentStep)
                    }
                    is CaptureWeightStep -> {
                        captureWeight(
                            LocalDateTime.now(),
                            currentStep.eidEvent.eid,
                            currentStep.weightEvent?.weight,
                            event.gateNumber
                        )
                        eventChannel.send(CaptureSessionCompleted(event.gateNumber))
                        SessionStep.initialStepFrom(currentStep)
                    }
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
                            captureEIDState = RequestState.SENT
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
                            weightEvent = currentStep.weightEvent,
                            captureEIDState = RequestState.IDLE,
                            captureWeightState = RequestState.SENT
                        )
                    }
                    is CaptureWeightStep -> {
                        scaleConnection.sendEID(event.prefix, event.idNumber)
                        currentStep.copy(
                            eidEvent = event,
                            captureEIDState = RequestState.IDLE,
                            captureWeightState = RequestState.SENT
                        )
                    }
                    is ReleaseThroughGateStep -> {
                        scaleConnection.sendEID(event.prefix, event.idNumber)
                        currentStep.copy(
                            eidEvent = event,
                            captureEIDState = RequestState.IDLE,
                            captureWeightState = RequestState.SENT
                        )
                    }
                    else -> currentStep
                }
            }
            is ReaderEvent.CaptureEIDFailed -> {
                when (currentStep) {
                    is CaptureEIDStep -> {
                        currentStep.copy(captureEIDState = RequestState.FAIL)
                    }
                    is CaptureWeightStep -> {
                        currentStep.copy(captureEIDState = RequestState.FAIL)
                    }
                    is ReleaseThroughGateStep -> {
                        currentStep.copy(captureEIDState = RequestState.FAIL)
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
                    is CaptureEIDStep -> {
                        currentStep.copy(weightEvent = event)
                    }
                    is CaptureWeightStep -> {
                        ReleaseThroughGateStep(
                            sessionId = currentStep.sessionId,
                            eidEvent = currentStep.eidEvent,
                            weightEvent = event,
                            captureWeightState = RequestState.IDLE
                        )
                    }
                    is ReleaseThroughGateStep -> {
                        currentStep.copy(
                            weightEvent = event,
                            captureWeightState = RequestState.IDLE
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
                if (readerConnectionState.value == DeviceConnectionState.CONNECTED) {
                    when (currentStep) {
                        is CaptureEIDStep if currentStep.canRequestEID -> {
                            readerConnection.captureEID()
                            currentStep.copy(captureEIDState = RequestState.SENT)
                        }
                        is CaptureWeightStep if currentStep.canRequestEID -> {
                            readerConnection.captureEID()
                            currentStep.copy(captureEIDState = RequestState.SENT)
                        }
                        is ReleaseThroughGateStep if currentStep.canRequestEID -> {
                            readerConnection.captureEID()
                            currentStep.copy(captureEIDState = RequestState.SENT)
                        }
                        else -> currentStep
                    }
                } else { currentStep }
            }
            is RequestWeight -> {
                if (scaleConnectionState.value == DeviceConnectionState.CONNECTED) {
                    when (currentStep) {
                        is CaptureWeightStep if currentStep.canRequestWeight -> {
                            scaleConnection.sendEID(
                                currentStep.eidEvent.prefix,
                                currentStep.eidEvent.idNumber
                            )
                            currentStep.copy(captureWeightState = RequestState.SENT)
                        }
                        is ReleaseThroughGateStep if currentStep.canRequestWeight -> {
                            scaleConnection.sendEID(
                                currentStep.eidEvent.prefix,
                                currentStep.eidEvent.idNumber
                            )
                            currentStep.copy(captureWeightState = RequestState.SENT)
                        }
                        else -> currentStep
                    }
                } else { currentStep }
            }
            is RequestOpenGate -> {
                if (drafterConnectionState.value == DeviceConnectionState.CONNECTED) {
                    when (currentStep) {
                        is CaptureEIDStep if currentStep.canOpenGate -> {
                            drafterConnection.sendOpenGateCommand(action.gateNumber)
                            currentStep.copy(openGateState = RequestState.SENT)
                        }
                        is CaptureWeightStep if currentStep.canOpenGate -> {
                            drafterConnection.sendOpenGateCommand(action.gateNumber)
                            currentStep.copy(openGateState = RequestState.SENT)
                        }
                        is ReleaseThroughGateStep if currentStep.canOpenGate -> {
                            drafterConnection.sendOpenGateCommand(action.gateNumber)
                            currentStep.copy(openGateState = RequestState.SENT)
                        }
                        else -> currentStep
                    }
                } else { currentStep }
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
