package com.weyr_associates.animaltrakkerfarmmobile.app.device.tepari

import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.recyclerview.CursorRecyclerViewAdapter
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogDatabaseHelper
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.DeviceLogRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.device.common.logging.LogType
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityDeviceLogsBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ViewLogEntryBinding

class DeviceLogsActivity : AppCompatActivity() {

    companion object {
        fun newIntent(context: Context, title: String, deviceName: String) = Intent(
            context, DeviceLogsActivity::class.java
        ).putExtra("title", title)
            .putExtra("device_name", deviceName)
    }

    private val binding by lazy { ActivityDeviceLogsBinding.inflate(layoutInflater) }

    private val logEntryAdapter = LogEntryAdapter()
    private val logRepository = DeviceLogRepositoryImpl.getInstance(this)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        title = requireNotNull(intent?.extras).getString("title")
        with(binding.recyclerLogs) {
            adapter = logEntryAdapter
            layoutManager = LinearLayoutManager(
                this@DeviceLogsActivity,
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
        val deviceName = requireNotNull(intent?.extras?.getString("device_name"))
        collectLatestOnStart(logRepository.allLogs(deviceName)) { cursor ->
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
