package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.takeAs
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DevicesService
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class DrafterServiceConnection(
    context: Context,
    private val coroutineScope: CoroutineScope,
    shouldBindImmediately: Boolean = true
) : ServiceConnection, DrafterDevice {

    private val appContext: Context = context.applicationContext
    private var bindingState: BindingState = BindingState.UNBOUND

    private var drafterDevice = MutableStateFlow<DrafterDevice?>(null)

    var shouldBeBound: Boolean = shouldBindImmediately
        set(value) {
            val changed = value != field
            field = value
            if (changed) {
                checkServiceIsRunning()
                assessBindingRequirement()
            }
        }

    init {
        checkServiceIsRunning()
        assessBindingRequirement()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override val connectionState: StateFlow<ConnectionState> = drafterDevice.flatMapLatest { device ->
        when (device) { null -> { emptyFlow() } else -> { device.connectionState }}
    }.stateIn(coroutineScope, SharingStarted.Lazily, ConnectionState.Stopped)

    @OptIn(ExperimentalCoroutinesApi::class)
    override val captureState: StateFlow<CaptureState> = drafterDevice.flatMapLatest { device ->
        when (device) { null -> { emptyFlow() } else -> { device.captureState }}
    }.stateIn(coroutineScope, started = SharingStarted.Lazily, CaptureState.NONE)

    @OptIn(ExperimentalCoroutinesApi::class)
    override val events: SharedFlow<DrafterEvent> = drafterDevice.flatMapLatest { device ->
        when (device) { null -> { emptyFlow() } else -> { device.events } }
    }.shareIn(coroutineScope, started = SharingStarted.Lazily)

    override fun sendOpenGateCommand(gateNumber: Int) {
        drafterDevice.value?.sendOpenGateCommand(gateNumber)
    }

    override fun sendCommand(command: String) {
        drafterDevice.value?.sendCommand(command)
    }

    override fun reconnect() {
        drafterDevice.value?.reconnect()
    }

    override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
        drafterDevice.update { service?.takeAs<DrafterDevice>() }
    }

    override fun onServiceDisconnected(name: ComponentName?) {
        drafterDevice.update { null }
    }

    private fun assessBindingRequirement() {
        if (shouldBeBound && bindingState == BindingState.UNBOUND) {
            bindToService()
        } else if (!shouldBeBound && bindingState == BindingState.BOUND) {
            unbindFromService()
        }
    }

    private fun checkServiceIsRunning() {
        if (!DevicesService.isRunning) {
            appContext.startService(Intent(appContext, DevicesService::class.java))
        }
    }

    private fun bindToService() {
        val intent = Intent(appContext, DevicesService::class.java)
            .also { it.action = DevicesService.ACTION_BIND_DRAFTER }
        if (appContext.bindService(intent, this, Context.BIND_AUTO_CREATE)) {
            bindingState = BindingState.BOUND
        } else {
            unbindFromService()
        }
    }

    private fun unbindFromService() {
        appContext.unbindService(this)
        bindingState = BindingState.UNBOUND
    }

    private enum class BindingState {
        UNBOUND,
        BOUND
    }
}
