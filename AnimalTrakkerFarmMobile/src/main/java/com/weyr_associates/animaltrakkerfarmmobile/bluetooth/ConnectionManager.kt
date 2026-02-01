package com.weyr_associates.animaltrakkerfarmmobile.bluetooth

import android.bluetooth.BluetoothSocket
import android.content.Context
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.requireAs
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.takeAs
import com.weyr_associates.animaltrakkerfarmmobile.app.preferences.DevicePreferences
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.Connection.Error
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.scan
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException
import kotlin.concurrent.atomics.ExperimentalAtomicApi

sealed class ConnectionState {
    data object Stopped : ConnectionState()
    data class Connecting(val macAddress: String) : ConnectionState()
    data class Connected(val connection: Connection) : ConnectionState()
    data class Disconnected(val reason: DisconnectReason) : ConnectionState()
}

sealed interface DisconnectReason {
    data object MissingPermission : DisconnectReason
    data object BluetoothDisabled : DisconnectReason
    data object NoMacAddress : DisconnectReason
    data object ConfigurationChange : DisconnectReason
    data object ReconnectRequested : DisconnectReason
    data object ConnectionFailed : DisconnectReason
}

interface Connection {
    val macAddress: String
    suspend fun read(buffer: ByteArray): Result<Int, Error>
    suspend fun write(buffer: ByteArray): Result<Unit, Error>
    suspend fun reconnect()

    sealed interface Error {
        data object IO : Error
        data object Closed : Error
        data object Disconnected : Error
    }
}

/**
 * Manages connections to a single bluetooth device.
 *
 * Responds to changes in device configuration (macAddress),
 * Bluetooth being enabled/disabled, and connection
 * permissions bring granted by the user.
 *
 * When preconditions are met:
 * - a mac address is configured
 * - bluetooth is enabled
 * - bluetooth connect permissions are granted
 *
 * The manager will attempt to maintain a
 * connection to the bluetooth device with
 * the given mac address.  When the device
 * becomes disconnected or the client
 * requests a reconnection, the
 * manager will attempt to establish
 * a new connection with a period
 * given by the connectRetryDelayMs
 * argument.
 */
class ConnectionManager(
    private val macAddress: Flow<String?>,
    private val bluetoothController: BluetoothController,
    private val connectRetryDelayMs: Long,
    private val coroutineScope: CoroutineScope,
    private val containmentDispatcher: CoroutineDispatcher,
    private val ioDispatcher: CoroutineDispatcher,
) {

    companion object {

        /**
         * Quick factory method to create a
         * new manager instance supplying
         * the necessary implementations
         * of dependencies to operate
         * in a non-testing env.
         */
        fun create(
            context: Context,
            macAddress: Flow<String?>,
            coroutineScope: CoroutineScope,
            containmentDispatcher: CoroutineDispatcher
        ): ConnectionManager {
            return ConnectionManager(
                macAddress = macAddress,
                bluetoothController = AndroidBluetoothController(context),
                connectRetryDelayMs = DEFAULT_CONNECT_RETRY_WAIT_MS,
                coroutineScope = coroutineScope,
                containmentDispatcher = containmentDispatcher,
                ioDispatcher = Dispatchers.IO
            )
        }

        private const val DEFAULT_CONNECT_RETRY_WAIT_MS = 500L
    }

    /**
     * Coroutine setup to manage jobs,
     * coroutine launch and flow collection.
     */
    private var job: Job? = null

    /**
     * Reconnect trigger to signal
     * external requests to reconnect.
     */
    private val reconnectTrigger = MutableSharedFlow<TriggerType>()

    /**
     * Internal mutable state representation.
     */
    private val _state = MutableStateFlow<ConnectionState>(
        ConnectionState.Stopped
    )

    /**
     * Represents the current connection state
     * of the manager.
     */
    val state: StateFlow<ConnectionState> = _state.asStateFlow()

    /**
     * Starts the manager.
     *
     * It will begin monitoring
     * preconditions and attempting
     * to maintain a connection
     * to the configured device, if
     * any.
     */
    fun start() {
        if (job != null) {
            return
        }
        job = coroutineScope.launch(containmentDispatcher) {
            runStateMachine()
        }
    }

    /**
     * Stops the manager and cleans up
     * any existing connection.
     */
    fun stop() {
        cleanupCoroutines()
        cleanupSocketForCurrentState()
        _state.value = ConnectionState.Stopped
    }

    fun requestReconnect() {
        coroutineScope.launch(containmentDispatcher) {
            reconnectTrigger.emit(TriggerType.RECONNECTION_REQUESTED)
        }
    }

    /**
     * Creates a state machine flow and collects
     * the state transitions it emits.
     */
    @OptIn(ExperimentalCoroutinesApi::class)
    private suspend fun runStateMachine() {
        val macAddressConfigured = macAddress.map { macAddress ->
            when {
                macAddress == null -> null
                macAddress == DevicePreferences.MacAddressNotConfigured.VALUE -> null
                !bluetoothController.isMacAddressValid(macAddress) -> null
                else -> macAddress
            }
        }
        combine(
            macAddressConfigured,
            bluetoothController.isBluetoothEnabled,
            bluetoothController.monitorConnectPermission()
        ) { macAddress, bluetoothEnabled, hasConnectPermission ->
            // Combine precondition states into a single
            // value whenever any precondition state changes.
            Eligibility(
                macAddress = macAddress,
                bluetoothEnabled = bluetoothEnabled,
                permissionGranted = hasConnectPermission
            )
        }
        .distinctUntilChanged() // Don't remit preconditions if they haven't changed.
        .flatMapLatest { eligibility ->
            // This is just a hook point to restart
            // connection attempts if preconditions are currently met.
            // The reconnect loop will begin if preconditions
            // are met, and an existing connection will be
            // closed, effectively kicking off reconnection
            // of an existing connection.
            reconnectTrigger.map { triggerType -> ConnectTrigger(eligibility, triggerType) }
                .onStart { emit(ConnectTrigger(eligibility, TriggerType.CONFIGURATION)) }
        }
        .flatMapLatest { trigger ->
            // When preconditions are not met emit single entry flows
            // to indicate that we are disconnected for a reason.
            when {
                !trigger.eligibility.permissionGranted -> {
                    flowOf(ConnectionState.Disconnected(DisconnectReason.MissingPermission))
                }
                !trigger.eligibility.bluetoothEnabled -> {
                    flowOf(ConnectionState.Disconnected(DisconnectReason.BluetoothDisabled))
                }
                trigger.eligibility.macAddress == null -> {
                    flowOf(ConnectionState.Disconnected(DisconnectReason.NoMacAddress))
                }
                else -> {
                    // Otherwise, switch to a reconnection flow.
                    connectLoop(trigger.eligibility.macAddress).onStart {
                        emit(ConnectionState.Disconnected(
                            trigger.type.disconnectReason
                        ))
                    }
                }
            }
        }
        .scan<ConnectionState, ConnectionState>(ConnectionState.Stopped) { currentState, newState ->
            // If our current state is ConnectionState.Connected
            // the bluetooth socket must be cleaned up before
            // we transition to another state.
            if (currentState is ConnectionState.Connected) {
                currentState.connection.requireAs<ConnectionImpl>().close()
            }
            newState
        }
        .collect {
            // Don't update the state if not active.
            if (currentCoroutineContext().isActive) {
                _state.value = it
            }
        }
    }

    private fun connectLoop(macAddress: String): Flow<ConnectionState> = flow {
        while (currentCoroutineContext().isActive) {
            // Emitting this ConnectionState.Connecting state is crucial to cleaning up the bluetooth
            // socket from a previous connection if current state is ConnectionState.Connected.
            emit(ConnectionState.Connecting(macAddress))
            try {
                // Make sure we are still active before blocking to connect
                if (currentCoroutineContext().isActive) {
                    val socket = withContext(ioDispatcher) {
                        bluetoothController.openRfcommSocket(macAddress)
                    }
                    // Only emit if we know we are not cancelled
                    if (currentCoroutineContext().isActive) {
                        // Try to emit and clean up socket if we have been cancelled
                        // in the meantime.
                        try {
                            emit(
                                ConnectionState.Connected(
                                    ConnectionImpl(
                                        macAddress,
                                        socket,
                                        containmentDispatcher,
                                        ioDispatcher,
                                        reconnectTrigger
                                    )
                                )
                            )
                            break
                        } catch (e: CancellationException) {
                            cleanupSocket(socket)
                            // Rethrowing is a must to keep coroutine
                            // cancellation plumbing working.
                            throw e
                        }
                    } else {
                        // We are cancelled; clean up the socket
                        cleanupSocket(socket)
                    }
                }
            } catch (_: SecurityException) {
                emit(ConnectionState.Disconnected(DisconnectReason.MissingPermission))
                break
            } catch (_: IOException) {
                emit(ConnectionState.Disconnected(DisconnectReason.ConnectionFailed))
                delay(connectRetryDelayMs)
            }
        }
    }

    private fun cleanupCoroutines() {
        job?.cancel()
        job = null
    }

    private fun cleanupSocketForCurrentState() {
        _state.value.takeAs<ConnectionState.Connected>()
            ?.connection?.requireAs<ConnectionImpl>()
            ?.cleanupSocket()
    }

    private fun cleanupSocket(socket: BluetoothSocket) {
        try { socket.close() } catch (_: IOException) {}
    }

    /**
     * Represents the values
     * of state required to
     * begin establishing
     * connections.
     */
    private data class Eligibility(
        val macAddress: String?,
        val bluetoothEnabled: Boolean,
        val permissionGranted: Boolean
    )

    private enum class TriggerType {
        CONFIGURATION,
        DISCONNECT_DETECTED,
        RECONNECTION_REQUESTED;

        val disconnectReason: DisconnectReason
            get() = when (this) {
                CONFIGURATION -> DisconnectReason.ConfigurationChange
                DISCONNECT_DETECTED -> DisconnectReason.ConnectionFailed
                RECONNECTION_REQUESTED -> DisconnectReason.ConnectionFailed
            }
    }

    private data class ConnectTrigger(
        val eligibility: Eligibility,
        val type: TriggerType
    )

    @OptIn(ExperimentalAtomicApi::class)
    private class ConnectionImpl(
        override val macAddress: String,
        private val socket: BluetoothSocket,
        private val containmentDispatcher: CoroutineDispatcher,
        private val ioDispatcher: CoroutineDispatcher,
        private val reconnectTrigger: MutableSharedFlow<TriggerType>
    ) : Connection {

        private val inputStream by lazy { socket.inputStream }
        private val outputStream by lazy { socket.outputStream }

        private var isClosed: Boolean = false

        override suspend fun read(buffer: ByteArray): Result<Int, Error> {
            return withContext(containmentDispatcher) {
                if (isClosed) {
                    Result.Failure(Error.Closed)
                } else {
                    try {
                        val bytesRead = withContext(ioDispatcher) {
                            inputStream?.read(buffer) ?: -1
                        }
                        if (bytesRead == -1) {
                            handleSocketError(Error.Disconnected)
                                .let { Result.Failure(it) }
                        } else {
                            Result.Success(bytesRead)
                        }
                    } catch (_: IOException) {
                        handleSocketError(Error.IO)
                            .let { Result.Failure(it) }
                    }
                }
            }
        }

        override suspend fun write(buffer: ByteArray): Result<Unit, Error> {
            return withContext(containmentDispatcher) {
                if (isClosed) {
                    Result.Failure(Error.Closed)
                } else {
                    try {
                        withContext(ioDispatcher) {
                            outputStream?.write(buffer)
                            outputStream?.flush()
                        }
                        Result.Success(Unit)
                    } catch (_: IOException) {
                        handleSocketError(Error.IO)
                            .let { Result.Failure(it) }
                    }
                }
            }
        }

        override suspend fun reconnect() {
            attemptToTriggerReconnect(TriggerType.RECONNECTION_REQUESTED)
        }

        suspend fun close() {
            withContext(containmentDispatcher) {
                internalClose()
            }
        }

        fun cleanupSocket() {
            isClosed = true
            try { inputStream.close() } catch (_: Exception) {}
            try { outputStream.close() } catch (_: Exception) {}
            try { socket.close() } catch (_: Exception) {}
        }

        private suspend fun handleSocketError(cause: Error): Error {
            var shouldTriggerReconnect = false
            var errorOccurredWhileClosed = true
            if (!isClosed) {
                shouldTriggerReconnect = true
                errorOccurredWhileClosed = false
                internalClose()
            }
            if (shouldTriggerReconnect) {
                reconnectTrigger.emit(TriggerType.DISCONNECT_DETECTED)
            }
            return if (errorOccurredWhileClosed) Error.Closed
                else cause
        }

        private suspend fun attemptToTriggerReconnect(triggerType: TriggerType) {
            var shouldTriggerReconnect = false
            if (!isClosed) {
                shouldTriggerReconnect = true
                internalClose()
            }
            if (shouldTriggerReconnect) {
                reconnectTrigger.emit(triggerType)
            }
        }

        private fun internalClose() {
            if (!isClosed) {
                cleanupSocket()
            }
        }
    }
}
