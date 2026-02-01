package com.weyr_associates.animaltrakkerfarmmobile.bluetooth

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothSocket
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import androidx.annotation.RequiresPermission
import androidx.core.content.ContextCompat
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import java.util.UUID

/**
 * Facade for interacting with the Bluetooth system service
 */
interface BluetoothController {

    companion object {
        val SERVICE_RECORD_SPP: UUID = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB")
        private const val DEFAULT_PERMISSION_CHECK_WAIT_MS = 5000L
    }

    val isBluetoothEnabled: Flow<Boolean>

    fun hasConnectPermission(): Boolean

    fun isMacAddressValid(macAddress: String): Boolean

    fun monitorConnectPermission(permissionCheckWaitMs: Long = DEFAULT_PERMISSION_CHECK_WAIT_MS): Flow<Boolean>

    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    fun openRfcommSocket(mac: String, serviceRecord: UUID = SERVICE_RECORD_SPP): BluetoothSocket
}

class AndroidBluetoothController(
    private val context: Context
) : BluetoothController {

    private val bluetoothManager: BluetoothManager =
        context.getSystemService(Context.BLUETOOTH_SERVICE) as BluetoothManager

    private val bluetoothAdapter: BluetoothAdapter? = bluetoothManager.adapter

    override val isBluetoothEnabled: Flow<Boolean> =
        callbackFlow {
            // Emit initial state
            trySend(bluetoothAdapter?.isEnabled == true)

            val receiver = object : BroadcastReceiver() {
                override fun onReceive(ctx: Context?, intent: Intent?) {
                    if (intent?.action == BluetoothAdapter.ACTION_STATE_CHANGED) {
                        val state =
                            intent.getIntExtra(
                                BluetoothAdapter.EXTRA_STATE,
                                BluetoothAdapter.ERROR
                            )

                        trySend(state == BluetoothAdapter.STATE_ON)
                    }
                }
            }

            val filter = IntentFilter(BluetoothAdapter.ACTION_STATE_CHANGED)

            ContextCompat.registerReceiver(
                context,
                receiver,
                filter,
                ContextCompat.RECEIVER_NOT_EXPORTED
            )

            awaitClose {
                context.unregisterReceiver(receiver)
            }
        }.distinctUntilChanged()

    override fun hasConnectPermission(): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            ContextCompat.checkSelfPermission(
                context, Manifest.permission.BLUETOOTH_CONNECT
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    override fun isMacAddressValid(macAddress: String): Boolean {
        return BluetoothAdapter.checkBluetoothAddress(macAddress)
    }

    override fun monitorConnectPermission(permissionCheckWaitMs: Long): Flow<Boolean> = flow {
        // Check and emit initial state of permission grant and emit it
        var hasPermission = hasConnectPermission()
        emit(hasPermission)
        // If it is not granted, wait the appropriate amount of time
        // before checking again.  Once the permission is granted
        // do not waste cycles checking for it to be revoked
        // as the process will be killed and restarted if
        // any runtime permission is revoked.
        while (!hasPermission) {
            delay(permissionCheckWaitMs)
            hasPermission = hasConnectPermission()
            emit(hasPermission)
        }
    }.distinctUntilChanged()

    override fun openRfcommSocket(mac: String, serviceRecord: UUID): BluetoothSocket {
        return getRemoteDevice(mac).createRfcommSocketToServiceRecord(serviceRecord)
            .also { it.connect() }
    }

    private fun getRemoteDevice(mac: String): BluetoothDevice {
        require(hasConnectPermission()) {
            "BLUETOOTH_CONNECT permission not granted"
        }

        return bluetoothAdapter?.getRemoteDevice(mac)
            ?: error("Bluetooth adapter unavailable")
    }
}
