package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale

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

class ScaleServiceConnection(
    context: Context,
    private val coroutineScope: CoroutineScope,
    shouldBindImmediately: Boolean = true
) : ServiceConnection, ScaleDevice {

    private val appContext: Context = context.applicationContext
    private var bindingState: BindingState = BindingState.UNBOUND

    private var scaleDevice = MutableStateFlow<ScaleDevice?>(null)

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
    override val connectionState: StateFlow<ConnectionState> = scaleDevice.flatMapLatest { device ->
        when (device) { null -> { emptyFlow() } else -> { device.connectionState }}
    }.stateIn(coroutineScope, SharingStarted.Lazily, ConnectionState.Stopped)

    @OptIn(ExperimentalCoroutinesApi::class)
    override val lastLockedWeight: StateFlow<Float?> = scaleDevice.flatMapLatest { device ->
        when (device) { null -> { emptyFlow() } else -> { device.lastLockedWeight } }
    }.stateIn(coroutineScope, SharingStarted.Lazily, null)

    @OptIn(ExperimentalCoroutinesApi::class)
    override val events: SharedFlow<ScaleEvent> = scaleDevice.flatMapLatest { device ->
        when (device) { null -> { emptyFlow() } else -> { device.events } }
    }.shareIn(coroutineScope, SharingStarted.Lazily)

    override fun sendEID(prefix: String, idNumber: String) {
        scaleDevice.value?.sendEID(prefix, idNumber)
    }

    override fun sendCommand(command: String) {
        scaleDevice.value?.sendCommand(command)
    }

    override fun reconnect() {
        scaleDevice.value?.reconnect()
    }

    override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
        scaleDevice.update { service?.takeAs<ScaleDevice>() }
    }

    override fun onServiceDisconnected(name: ComponentName?) {
        scaleDevice.update { null }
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
            .also { it.action = DevicesService.ACTION_BIND_SCALE }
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
