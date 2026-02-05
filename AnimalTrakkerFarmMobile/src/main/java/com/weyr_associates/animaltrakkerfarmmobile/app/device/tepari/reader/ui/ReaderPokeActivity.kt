package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ui

import android.database.Cursor
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.recyclerview.CursorRecyclerViewAdapter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogDatabaseHelper
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.LogType
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.Mode
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.reader.ReaderServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.DisconnectReason
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityReaderPokeBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewLogEntryBinding
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class ReaderPokeActivity : AppCompatActivity() {
    private val binding by lazy { ActivityReaderPokeBinding.inflate(layoutInflater) }

    private lateinit var readerConnection: ReaderServiceConnection
    private val deviceConnectionStatePresenter = DeviceConnectionStatePresenter(this)

    private val logEntryAdapter = LogEntryAdapter()
    private val logRepository = DeviceLogRepositoryImpl.getInstance(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        with(binding.recyclerLogs) {
            adapter = logEntryAdapter
            layoutManager = LinearLayoutManager(
                this@ReaderPokeActivity,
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

        readerConnection = ReaderServiceConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        deviceConnectionStatePresenter.view = binding.imageConnectionStatus
        deviceConnectionStatePresenter.bindToFlow(
            this,
            lifecycleScope,
            readerConnection.connectionState.map { connectionState ->
                when (connectionState) {
                    is ConnectionState.Stopped -> DeviceConnectionState.NONE
                    is ConnectionState.Disconnected -> DeviceConnectionState.NONE
                    is ConnectionState.Connected -> DeviceConnectionState.CONNECTED
                    is ConnectionState.Connecting -> DeviceConnectionState.CONNECTING
                }
            }
        )

        collectLatestOnStart(readerConnection.connectionState) { connectionState ->
            val isConnected = connectionState is ConnectionState.Connected
            with(binding) {

                buttonReconnect.isEnabled = isConnected
                buttonModeMaster.isEnabled = isConnected
                buttonModeSlave.isEnabled = isConnected

                textConnectionStatus.text = when (connectionState) {
                    is ConnectionState.Stopped -> "Stopped"
                    is ConnectionState.Disconnected -> "Disconnected - " + when (connectionState.reason) {
                        DisconnectReason.MissingPermission -> "Missing Permission"
                        DisconnectReason.BluetoothDisabled -> "Bluetooth Disabled"
                        DisconnectReason.ConnectionFailed -> "Connection Failed"
                        DisconnectReason.NoMacAddress -> "Device Unconfigured"
                        DisconnectReason.ConfigurationChange -> "Changing Configurations"
                        DisconnectReason.ReconnectRequested -> "Reconnect Requested"
                    }
                    is ConnectionState.Connected -> "Connected -> ${connectionState.connection.macAddress}"
                    is ConnectionState.Connecting -> "Connecting -> ${connectionState.macAddress}"
                }
            }
        }

        collectLatestOnStart(readerConnection.version) { version ->
            binding.textFirmwareVersion.text = version.prop ?: "???"
        }

        collectLatestOnStart(readerConnection.mode) { mode ->
            binding.textReaderMode.text = mode.prop?.let {
                when (it) {
                    Mode.MASTER -> "Master"
                    Mode.SLAVE_CONTINUOUS -> "Slave Continuous"
                    Mode.SLAVE_REQUEST -> "Slave Request"
                }
            } ?: "???"
        }

        val connectedFlow = readerConnection.connectionState.map { it is ConnectionState.Connected }

        collectLatestOnStart(connectedFlow) { connected ->
            binding.buttonReconnect.isEnabled = connected
        }

        binding.buttonReconnect.setOnClickListener {
            readerConnection.reconnect()
        }

        val canQueryVersion = combine(
            connectedFlow, readerConnection.canQueryVersion
        ) { connected, canChange -> connected && canChange }

        collectLatestOnStart(connectedFlow) { canQuery ->
            binding.buttonQueryVersion.isEnabled = canQuery
        }

        binding.buttonQueryVersion.setOnClickListener {
            readerConnection.queryVersion()
        }

        val canQueryMode = combine(
            connectedFlow, readerConnection.canQueryMode
        ) { connected, canQuery -> connected && canQuery }

        collectLatestOnStart(connectedFlow) { canQuery ->
            binding.buttonQueryMode.isEnabled = canQuery
        }

        binding.buttonQueryMode.setOnClickListener {
            readerConnection.queryMode()
        }

        val canChangeMode = combine(
            connectedFlow, readerConnection.canChangeMode
        ) { connected, canChange -> connected && canChange }

        collectLatestOnStart(connectedFlow) { canChange ->
            binding.buttonModeMaster.isEnabled = canChange
            binding.buttonModeSlave.isEnabled = canChange
        }

        binding.buttonModeMaster.setOnClickListener {
            readerConnection.changeMode(Mode.MASTER)
        }

        binding.buttonModeSlave.setOnClickListener {
            readerConnection.changeMode(Mode.SLAVE_REQUEST)
        }

        collectLatestOnStart(readerConnection.lastEID) { eid ->
            binding.textLastLastEid.text = eid
        }

        binding.buttonCaptureEid.setOnClickListener {
            readerConnection.captureEID()
        }

        collectLatestOnStart(logRepository.allLogs(ReaderDevice.DEVICE_NAME)) { cursor ->
            logEntryAdapter.swapCursor(cursor)?.close()
        }
    }

    class LogEntryViewHolder(private val binding: ViewLogEntryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(id: Long, logType: LogType, message: String, timestamp: String) {
            binding.textLogType.text = logType.name
            binding.textLogMessage.text = message
            binding.textLogTimestamp.text = timestamp
        }
    }

    private class LogEntryAdapter : CursorRecyclerViewAdapter<LogEntryViewHolder>(null) {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LogEntryViewHolder {
            return LogEntryViewHolder(
                ViewLogEntryBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }

        override fun onBindViewHolder(holder: LogEntryViewHolder, cursor: Cursor) {
            val idIndex = cursor.getColumnIndexOrThrow(DeviceLogDatabaseHelper.COLUMN_ID)
            val typeIndex = cursor.getColumnIndexOrThrow(DeviceLogDatabaseHelper.COLUMN_TYPE)
            val messageIndex = cursor.getColumnIndex(DeviceLogDatabaseHelper.COLUMN_MESSAGE)
            val timestampIndex = cursor.getColumnIndex(DeviceLogDatabaseHelper.COLUMN_TIMESTAMP)
            holder.bind(
                cursor.getLong(idIndex),
                LogType.fromCode(cursor.getString(typeIndex)),
                cursor.getString(messageIndex),
                cursor.getString(timestampIndex)
            )
        }
    }
}
