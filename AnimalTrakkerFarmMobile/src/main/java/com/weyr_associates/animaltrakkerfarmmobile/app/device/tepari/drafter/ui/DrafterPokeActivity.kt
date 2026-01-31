package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.ui

import android.database.Cursor
import android.os.Bundle
import android.text.InputFilter
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.Button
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
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterServiceConnection
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DrafterLogRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.LogType
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.DrafterDevice
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.Protocol
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.ui.DrafterPokeActivity.CommandEnvelope.ANGLES
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.ui.DrafterPokeActivity.CommandEnvelope.BRACES
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.ui.DrafterPokeActivity.CommandEnvelope.BRACKETS
import com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari.drafter.ui.DrafterPokeActivity.CommandEnvelope.NONE
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.ConnectionState
import com.weyr_associates.animaltrakkerfarmmobile.bluetooth.DisconnectReason
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityDrafterPokeBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewLogEntryBinding
import kotlinx.coroutines.flow.map

class DrafterPokeActivity : AppCompatActivity() {

    private val binding by lazy { ActivityDrafterPokeBinding.inflate(layoutInflater) }

    private lateinit var drafterConnection: DrafterServiceConnection
    private val deviceConnectionStatePresenter = DeviceConnectionStatePresenter(this)

    private enum class CommandEnvelope {
        NONE,
        ANGLES,
        BRACES,
        BRACKETS,
    }

    private var selectedCommandEnvelope: CommandEnvelope = NONE
    private lateinit var gateButtons: List<Button>

    private val logEntryAdapter = LogEntryAdapter()
    private val logRepository = DrafterLogRepositoryImpl.getInstance(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        binding.buttonGate1.setOnClickListener { drafterConnection.sendOpenGateCommand(1) }
        binding.buttonGate2.setOnClickListener { drafterConnection.sendOpenGateCommand(2) }
        binding.buttonGate3.setOnClickListener { drafterConnection.sendOpenGateCommand(3) }
        binding.buttonGate4.setOnClickListener { drafterConnection.sendOpenGateCommand(4) }
        binding.buttonGate5.setOnClickListener { drafterConnection.sendOpenGateCommand(5) }
        binding.buttonGate6.setOnClickListener { drafterConnection.sendOpenGateCommand(6) }
        binding.buttonGate7.setOnClickListener { drafterConnection.sendOpenGateCommand(7) }
        binding.buttonGate8.setOnClickListener { drafterConnection.sendOpenGateCommand(8) }
        binding.buttonGate9.setOnClickListener { drafterConnection.sendOpenGateCommand(9) }

        gateButtons = listOf(
            binding.buttonGate1,
            binding.buttonGate2,
            binding.buttonGate3,
            binding.buttonGate4,
            binding.buttonGate5,
            binding.buttonGate6,
            binding.buttonGate7,
            binding.buttonGate8,
            binding.buttonGate9,
        )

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

        binding.buttonReconnect.setOnClickListener {
            drafterConnection.reconnect()
        }

        with(binding.recyclerLogs) {
            adapter = logEntryAdapter
            layoutManager = LinearLayoutManager(
                this@DrafterPokeActivity,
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

        drafterConnection = DrafterServiceConnection(this, lifecycle)
            .also { lifecycle.addObserver(it) }

        deviceConnectionStatePresenter.view = binding.imageConnectionStatus
        deviceConnectionStatePresenter.bindToFlow(
            this,
            lifecycleScope,
            drafterConnection.connectionState.map { connectionState ->
                when (connectionState) {
                    is ConnectionState.Stopped -> DeviceConnectionState.NONE
                    is ConnectionState.Disconnected -> DeviceConnectionState.NONE
                    is ConnectionState.Connected -> DeviceConnectionState.CONNECTED
                    is ConnectionState.Connecting -> DeviceConnectionState.CONNECTING
                }
            }
        )

        collectLatestOnStart(drafterConnection.connectionState) { connectionState ->
            val isConnected = connectionState is ConnectionState.Connected
            with(binding) {
                gateButtons.forEach { it.isEnabled = isConnected }
                inputSendMessage.isEnabled = isConnected
                buttonSendMessage.isEnabled = isConnected && commandInputContainsMessage()
                radiosCommandEnvelope.children.forEach { it.isEnabled = isConnected }
                buttonReconnect.isEnabled = isConnected

                imageConnectionStatus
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

        collectLatestOnStart(logRepository.allLogs(DrafterDevice.DEVICE_NAME)) { cursor ->
            logEntryAdapter.swapCursor(cursor)?.close()
        }
    }

    private fun commandInputContainsMessage(): Boolean {
        return binding.inputSendMessage.text.isNotEmpty()
    }

    private fun sendCommand(command: String) {
        if (command.isNotEmpty()) {
            drafterConnection.sendCommand(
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
