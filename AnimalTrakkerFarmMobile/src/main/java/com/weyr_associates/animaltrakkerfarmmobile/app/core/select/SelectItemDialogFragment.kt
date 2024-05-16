package com.weyr_associates.animaltrakkerfarmmobile.app.core.select

import android.app.Dialog
import android.os.Bundle
import android.os.Parcelable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.annotation.StringRes
import androidx.fragment.app.setFragmentResult
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.core.FullScreenBottomSheetDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.requireAs
import com.weyr_associates.animaltrakkerfarmmobile.app.core.makeFullScreenModal
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectStateBottomSheetFragment
import com.weyr_associates.animaltrakkerfarmmobile.databinding.DialogFragmentSelectItemBinding
import com.weyr_associates.animaltrakkerfarmmobile.app.core.viewBinding

abstract class SelectItemDialogFragment<T>(
    itemType: Class<T>,
    @StringRes private val titleResId: Int,
) : FullScreenBottomSheetDialogFragment(R.layout.dialog_fragment_select_item) {

    private val binding: DialogFragmentSelectItemBinding by viewBinding()
    private val resultType: ResultType

    private enum class ResultType {
        INT,
        STRING,
        PARCELABLE
    }

    init {
        resultType = when {
            itemType == Int::class.java -> ResultType.INT
            itemType == String::class.java -> ResultType.STRING
            Parcelable::class.java.isAssignableFrom(itemType) -> ResultType.PARCELABLE
            else -> throw IllegalArgumentException("Only Ints, String, and Parcelables can be selected.")
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        with(binding.toolbar) {
            setTitle(titleResId)
            setNavigationIcon(R.drawable.ic_close)
            setNavigationOnClickListener { dismiss() }
        }
        with(binding.recyclerView) {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.VERTICAL,
                false
            )
            adapter = SelectItemAdapter(queryItems(), ::textForItem) {
                dismissWithSelection(it)
            }
        }
    }

    //TODO: Make this suspending, tie to filter, and debounce filter text.
    abstract fun queryItems(): List<T>
    abstract fun textForItem(item: T): String

    private fun dismissWithSelection(item: T) {
        val resultKey = SelectItem.EXTRA_SELECTED_ITEM
        setFragmentResult(
            requireArguments().getString(SelectItem.EXTRA_REQUEST_KEY, SelectStateBottomSheetFragment.REQUEST_KEY_SELECT_STATE),
            Bundle().apply {
                when (resultType) {
                    ResultType.INT -> putInt(resultKey, item as Int)
                    ResultType.STRING -> putString(resultKey, item as String)
                    ResultType.PARCELABLE -> putParcelable(resultKey, item as Parcelable)
                }
            }
        )
        dismiss()
    }
}

class SelectItemAdapter<T>(
    private val items: List<T>,
    private val itemTextGenerator: (T) -> String,
    private val onSelected: (T) -> Unit
) : RecyclerView.Adapter<SelectItemViewHolder<T>>() {
    override fun getItemCount(): Int {
        return items.size
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SelectItemViewHolder<T> {
        return LayoutInflater.from(parent.context).inflate(R.layout.item_simple_selection, parent, false).let {
            SelectItemViewHolder(it, itemTextGenerator, onSelected)
        }
    }

    override fun onBindViewHolder(holder: SelectItemViewHolder<T>, position: Int) {
        holder.bind(items[position])
    }
}

class SelectItemViewHolder<T>(
    itemView: View,
    private val itemTextGenerator: (T) -> String,
    private val onSelected: (T) -> Unit
) : RecyclerView.ViewHolder(itemView) {
    fun bind(item: T) {
        (itemView as TextView).text = itemTextGenerator.invoke(item)
        itemView.setOnClickListener {
            onSelected.invoke(item)
        }
    }
}
