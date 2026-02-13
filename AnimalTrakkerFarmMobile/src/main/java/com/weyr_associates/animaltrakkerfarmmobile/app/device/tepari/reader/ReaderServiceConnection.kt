package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader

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
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.shareIn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

class ReaderServiceConnection(
    context: Context,
    private val coroutineScope: CoroutineScope,
    shouldBindImmediately: Boolean = true
) : ServiceConnection, ReaderDevice {

    private val appContext: Context = context.applicationContext
    private var bindingState: BindingState = BindingState.UNBOUND

    private var readerDevice = MutableStateFlow<ReaderDevice?>(null)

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

    override val connectionState: StateFlow<ConnectionState> =
        flatMapLatestFromDevice(ConnectionState.Stopped) { it.connectionState }

    @OptIn(ExperimentalCoroutinesApi::class)
    override val events: SharedFlow<ReaderEvent> = readerDevice.flatMapLatest { device ->
        when (device) { null -> { emptyFlow() } else -> { device.events }}
    }.shareIn(coroutineScope, SharingStarted.Lazily)

    override val version: StateFlow<PropState<String>> =
        flatMapLatestFromDevice(PropState(null)) { it.version }

    override val mode: StateFlow<PropState<Mode>> =
        flatMapLatestFromDevice(PropState(null)) { it.mode }

    override val lastEID: StateFlow<String?> =
        flatMapLatestFromDevice(null) { it.lastEID }

    override fun queryVersion() {
        readerDevice.value?.queryVersion()
    }

    override fun queryMode() {
        readerDevice.value?.queryMode()
    }

    override fun changeMode(mode: Mode) {
        readerDevice.value?.changeMode(mode)
    }

    override fun captureEID() {
        readerDevice.value?.captureEID()
    }

    override fun reconnect() {
        readerDevice.value?.reconnect()
    }

    override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
        readerDevice.update { service?.takeAs<ReaderDevice>() }
    }

    override fun onServiceDisconnected(name: ComponentName?) {
        readerDevice.update { null }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun <T> flatMapLatestFromDevice(default: T, mapper: (ReaderDevice) -> Flow<T>): StateFlow<T> {
        return readerDevice.flatMapLatest { device ->
            when (device) { null -> { flowOf(default) } else -> mapper(device) }
        }.stateIn(coroutineScope, SharingStarted.Lazily, default)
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
            .also { it.action = DevicesService.ACTION_BIND_READER }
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
