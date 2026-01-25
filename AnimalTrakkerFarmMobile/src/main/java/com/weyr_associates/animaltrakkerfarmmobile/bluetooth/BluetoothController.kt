package com.weyr_associates.animaltrakkerfarmmobile.bluetooth

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.content.ContextCompat
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged

interface BluetoothController {
    val isBluetoothEnabled: Flow<Boolean>
    fun hasConnectPermission(): Boolean
    fun getRemoteDevice(mac: String): BluetoothDevice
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
                context,
                Manifest.permission.BLUETOOTH_CONNECT
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    override fun getRemoteDevice(mac: String): BluetoothDevice {
        require(hasConnectPermission()) {
            "BLUETOOTH_CONNECT permission not granted"
        }

        return bluetoothAdapter?.getRemoteDevice(mac)
            ?: error("Bluetooth adapter unavailable")

    }
}
