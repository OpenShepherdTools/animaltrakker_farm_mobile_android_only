package com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.recyclerview

import android.database.Cursor
import androidx.recyclerview.widget.RecyclerView

/**
 * Abstract base class for RecyclerView Adapter that works with a Cursor.
 * Handles cursor management and provides methods for subclasses to bind data.
 */
abstract class CursorRecyclerViewAdapter<VH : RecyclerView.ViewHolder>(
    private var cursor: Cursor?
) : RecyclerView.Adapter<VH>() {

    private var dataValid: Boolean = cursor != null
    private var rowIdColumn: Int = if (dataValid) cursor?.getColumnIndex("id") ?: -1 else -1

    init {
        setHasStableIds(true)
    }

    /**
     * Bind data from cursor to ViewHolder. Called by onBindViewHolder.
     */
    abstract fun onBindViewHolder(holder: VH, cursor: Cursor)

    override fun onBindViewHolder(holder: VH, position: Int) {
        check(dataValid) { "Cannot bind view holder when cursor is invalid" }

        val currentCursor = cursor ?: throw IllegalStateException("Cursor is null")
        check(currentCursor.moveToPosition(position)) {
            "Couldn't move cursor to position $position"
        }

        onBindViewHolder(holder, currentCursor)
    }

    override fun getItemCount(): Int {
        return if (dataValid && cursor != null) {
            cursor?.count ?: 0
        } else {
            0
        }
    }

    override fun getItemId(position: Int): Long {
        return if (dataValid && cursor != null && cursor?.moveToPosition(position) == true) {
            cursor?.getLong(rowIdColumn) ?: RecyclerView.NO_ID
        } else {
            RecyclerView.NO_ID
        }
    }

    /**
     * Swap in a new Cursor, returning the old Cursor.
     * The returned Cursor is not closed.
     */
    fun swapCursor(newCursor: Cursor?): Cursor? {
        if (newCursor === cursor) {
            return null
        }

        val oldCursor = cursor
        cursor = newCursor

        if (newCursor != null) {
            rowIdColumn = newCursor.getColumnIndex("id")
            dataValid = true
            notifyDataSetChanged()
        } else {
            rowIdColumn = -1
            dataValid = false
            notifyDataSetChanged()
        }

        return oldCursor
    }

    /**
     * Get the current Cursor
     */
    fun getCursor(): Cursor? = cursor
}