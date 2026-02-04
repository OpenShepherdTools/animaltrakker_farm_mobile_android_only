package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ui

import android.annotation.SuppressLint
import android.database.Cursor
import android.os.Bundle
import android.text.InputFilter
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.children
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.hideKeyboard
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.recyclerview.CursorRecyclerViewAdapter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.app.device.DeviceConnectionStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogDatabaseHelper
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.LogType
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.Protocol
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ScaleDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ScaleServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ui.ScalePokeActivity.CommandEnvelope.ANGLES
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ui.ScalePokeActivity.CommandEnvelope.BRACES
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ui.ScalePokeActivity.CommandEnvelope.BRACKETS
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.scale.ui.ScalePokeActivity.CommandEnvelope.NONE
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.DisconnectReason
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityScalePokeBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewLogEntryBinding
import kotlinx.coroutines.flow.map
import kotlin.sequences.forEach

class ScalePokeActivity : AppCompatActivity() {

    private val binding by lazy { ActivityScalePokeBinding.inflate(layoutInflater) }

    private lateinit var scaleConnection: ScaleServiceConnection
    private val deviceConnectionStatePresenter = DeviceConnectionStatePresenter(this)

    private enum class CommandEnvelope {
        NONE,
        ANGLES,
        BRACES,
        BRACKETS,
    }

    private var selectedCommandEnvelope: CommandEnvelope = NONE

    private val logEntryAdapter = LogEntryAdapter()
    private val logRepository = DeviceLogRepositoryImpl.getInstance(this)

    @SuppressLint("DefaultLocale")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.inputSendMessage.addTextChangedListener {
            binding.buttonSendMessage.isEnabled = it?.isNotEmpty() ?: false
        }

        binding.inputSendMessage.filters = arrayOf(
            InputFilter { source, start, end, dest, dstart, dend ->
                //ASCII ONLY
                source.slice(start until end).filter { it.code <= 127 }
            }
        )

        binding.inputSendMessage.setOnEditorActionListener { _, actionId, event ->
            when {
                actionId == EditorInfo.IME_ACTION_SEND &&
                        (event == null || event.action == KeyEvent.ACTION_UP) -> {
                    val command = binding.inputSendMessage.text.toString()
                    sendCommand(command)
                    if (command.isNotEmpty()) {
                        hideKeyboard()
                    }
                    true
                }
                else -> false
            }
        }

        binding.radiosCommandEnvelope.setOnCheckedChangeListener { _, id ->
            selectedCommandEnvelope = when (id) {
                R.id.radio_no_envelope -> NONE
                R.id.radio_angles_envelope -> ANGLES
                R.id.radio_braces_envelope -> BRACES
                R.id.radio_brackets_envelope -> BRACKETS
                else -> NONE
            }
        }

        binding.buttonSendMessage.setOnClickListener {
            val command = binding.inputSendMessage.text.toString()
            sendCommand(command)
        }

        binding.buttonTakeWeight.setOnClickListener {
            scaleConnection.sendCommand(Protocol.Messages.WEIGHT_QUERY_LOCKED)
        }

        binding.buttonReconnect.setOnClickListener {
            scaleConnection.reconnect()
        }

        with(binding.recyclerLogs) {
            adapter = logEntryAdapter
            layoutManager = LinearLayoutManager(
                this@ScalePokeActivity,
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

        scaleConnection = ScaleServiceConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        deviceConnectionStatePresenter.view = binding.imageConnectionStatus
        deviceConnectionStatePresenter.bindToFlow(
            this,
            lifecycleScope,
            scaleConnection.connectionState.map { connectionState ->
                when (connectionState) {
                    is ConnectionState.Stopped -> DeviceConnectionState.NONE
                    is ConnectionState.Disconnected -> DeviceConnectionState.NONE
                    is ConnectionState.Connected -> DeviceConnectionState.CONNECTED
                    is ConnectionState.Connecting -> DeviceConnectionState.CONNECTING
                }
            }
        )

        collectLatestOnStart(scaleConnection.connectionState) { connectionState ->
            val isConnected = connectionState is ConnectionState.Connected
            with(binding) {
                inputSendMessage.isEnabled = isConnected
                buttonSendMessage.isEnabled = isConnected && commandInputContainsMessage()
                buttonReconnect.isEnabled = isConnected
                radiosCommandEnvelope.children.forEach { it.isEnabled = isConnected }
                buttonTakeWeight.isEnabled = isConnected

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

        collectLatestOnStart(scaleConnection.lastLockedWeight) { weight ->
            binding.textWeight.text = weight?.let { String.format("%.2f", it) } ?: ""
        }

        collectLatestOnStart(logRepository.allLogs(ScaleDevice.DEVICE_NAME)) { cursor ->
            logEntryAdapter.swapCursor(cursor)?.close()
        }
    }

    private fun commandInputContainsMessage(): Boolean {
        return binding.inputSendMessage.text.isNotEmpty()
    }

    private fun sendCommand(command: String) {
        if (command.isNotEmpty()) {
            scaleConnection.sendCommand(
                when (selectedCommandEnvelope) {
                    NONE -> null
                    ANGLES -> Protocol.ENVELOPE_ANGLES
                    BRACES -> Protocol.ENVELOPE_BRACES
                    BRACKETS -> Protocol.ENVELOPE_BRACKETS
                }?.stuffWith(command) ?: command
            )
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
