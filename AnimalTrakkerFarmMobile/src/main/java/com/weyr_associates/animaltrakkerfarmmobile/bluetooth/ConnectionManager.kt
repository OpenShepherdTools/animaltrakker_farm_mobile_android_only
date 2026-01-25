package com.weyr_associates.animaltrakkerfarmmobile.bluetooth

import android.Manifest
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothSocket
import android.content.Context
import androidx.annotation.RequiresPermission
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.util.UUID

sealed class SocketResult<out T> {
    data class Success<T>(val value: T) : SocketResult<T>()
    data class Error(val reason: ErrorReason) : SocketResult<Nothing>()
}

sealed class ErrorReason {
    data object NotConnected : ErrorReason()
    data object Connecting : ErrorReason()
    data object IoError : ErrorReason()
}

interface RfcommSocketFactory {
    fun create(device: BluetoothDevice): BluetoothSocket
}

class AndroidRfcommSocketFactory(
    private val serviceUuid: UUID = DEFAULT_SPP_UUID
) : RfcommSocketFactory {

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    override fun create(device: BluetoothDevice): BluetoothSocket {
        return device.createRfcommSocketToServiceRecord(serviceUuid)
    }

    companion object {
        /**
         * Standard Serial Port Profile (SPP) UUID.
         * Works for the vast majority of RFCOMM devices.
         */
        val DEFAULT_SPP_UUID: UUID =
            UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")
    }
}

class ConnectionManager(
    private val macFlow: Flow<String?>,
    private val bluetooth: BluetoothController,
    private val socketFactory: RfcommSocketFactory,
    private val dispatcher: CoroutineDispatcher = Dispatchers.IO
) {

    companion object {
        fun create(
            context: Context,
            macAddressFlow: Flow<String?>
        ): ConnectionManager {
            return ConnectionManager(
                macAddressFlow,
                AndroidBluetoothController(context),
                AndroidRfcommSocketFactory(UUID.randomUUID())
            )
        }
    }

    private val supervisor = SupervisorJob()
    private val scope = CoroutineScope(supervisor + dispatcher)

    private val reconnectSignal = MutableSharedFlow<Unit>(replay = 1)

    private val _state =
        MutableStateFlow<ConnectionState>(
            ConnectionState.Disconnected(DisconnectReason.NoMacAddress)
        )
    val state: StateFlow<ConnectionState> = _state.asStateFlow()

    private var socket: BluetoothSocket? = null
    private var input: InputStream? = null
    private var output: OutputStream? = null

    fun start() {
        reconnectSignal.tryEmit(Unit)
        scope.launch { stateMachine() }
    }

    fun stop() {
        supervisor.cancel()
        cleanupSocket()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private suspend fun stateMachine() {
        combine(
            macFlow,
            bluetooth.isBluetoothEnabled
        ) { mac, enabled -> mac to enabled }
            .flatMapLatest { (mac, enabled) ->
                eligibility(mac, enabled)
            }
            .flatMapLatest { mac ->
                reconnectSignal.flatMapLatest {
                    connectOnce(mac)
                }
            }
            .collect { _state.value = it }
    }

    private fun eligibility(
        mac: String?,
        enabled: Boolean
    ): Flow<String> = flow {
        cleanupSocket()

        when {
            mac == null -> {
                _state.value =
                    ConnectionState.Disconnected(DisconnectReason.NoMacAddress)
            }

            !bluetooth.hasConnectPermission() -> {
                _state.value =
                    ConnectionState.Disconnected(DisconnectReason.MissingPermission)
            }

            !enabled -> {
                _state.value =
                    ConnectionState.Disconnected(DisconnectReason.BluetoothDisabled)
            }

            else -> emit(mac)
        }
    }

    private fun connectOnce(mac: String): Flow<ConnectionState> = flow {
        emit(ConnectionState.Connecting)

        try {
            val device = bluetooth.getRemoteDevice(mac)
            val sock = socketFactory.create(device)
            sock.connect()

            socket = sock
            input = sock.inputStream
            output = sock.outputStream

            emit(ConnectionState.Connected(mac))

        } catch (_: SecurityException) {
            emit(ConnectionState.Disconnected(DisconnectReason.MissingPermission))
            reconnectSignal.emit(Unit)
        }
        catch (_: IOException) {
            emit(ConnectionState.Disconnected(DisconnectReason.ConnectionFailed))
            reconnectSignal.emit(Unit)
        }
    }

    private fun handleIoFailure() {
        cleanupSocket()
        _state.value = ConnectionState.Disconnected(DisconnectReason.IOError)
        reconnectSignal.tryEmit(Unit)
    }

    private fun cleanupSocket() {
        try {
            socket?.close()
        } catch (_: IOException) {
        }
        socket = null
        input = null
        output = null
    }
}