package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import android.content.Context
import android.os.Bundle
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.recyclerview.widget.DiffUtil
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.SelectWorkflowOptionDialogFragment.Companion.REQUEST_KEY_SELECT_WORKFLOW_OPTION
import com.weyr_associates.animaltrakkerfarmmobile.app.core.FragmentResultListenerRegistrar
import com.weyr_associates.animaltrakkerfarmmobile.app.core.asFragmentResultListenerRegistrar
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDataSource
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDelegateFactory
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemDisplayTextProvider
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItemDialogFragment
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.itemSelectionPresenter

class SelectWorkflowOptionDialogFragment : SelectItemDialogFragment<WorkflowOption>(
    WorkflowOption::class.java,
    R.string.title_select_workflow_option,
    provideFilter = false
) {

    companion object {
        fun newInstance(requestKey: String = REQUEST_KEY_SELECT_WORKFLOW_OPTION) =
            SelectWorkflowOptionDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(SelectItem.EXTRA_REQUEST_KEY, requestKey)
                }
            }

        const val REQUEST_KEY_SELECT_WORKFLOW_OPTION = "REQUEST_KEY_SELECT_WORKFLOW_OPTION"
    }

    override fun createItemDelegateFactory(context: Context): ItemDelegateFactory<WorkflowOption> {
        return Factory(context)
    }

    private class Factory(context: Context) : ItemDelegateFactory<WorkflowOption> {
        private val appContext = context.applicationContext
        override fun createDataSource(): ItemDataSource<WorkflowOption> {
            return object : ItemDataSource<WorkflowOption> {
                override suspend fun queryItems(filterText: String): List<WorkflowOption> {
                    return WorkflowOption.entries
                }
            }
        }

        override fun createItemDiffCallback(): DiffUtil.ItemCallback<WorkflowOption> {
            return object : DiffUtil.ItemCallback<WorkflowOption>() {
                override fun areItemsTheSame(oldItem: WorkflowOption, newItem: WorkflowOption): Boolean {
                    return oldItem.ordinal == newItem.ordinal
                }
                override fun areContentsTheSame(oldItem: WorkflowOption, newItem: WorkflowOption): Boolean {
                    return oldItem.ordinal == newItem.ordinal
                }
            }
        }

        override fun createDisplayTextProvider(): ItemDisplayTextProvider<WorkflowOption> {
            return SelectWorkflowOptionDisplayTextProvider(appContext)
        }
    }
}

private class SelectWorkflowOptionDisplayTextProvider(context: Context) : ItemDisplayTextProvider<WorkflowOption> {
    private val appContext = context.applicationContext
    override fun displayTextForItem(item: WorkflowOption): String {
        return appContext.getString(
            when (item) {
                WorkflowOption.DRUG -> R.string.text_select_workflow_option_drug
                WorkflowOption.CHECK_HOOVES -> R.string.text_select_workflow_option_check_hooves
                WorkflowOption.CHECK_HORNS -> R.string.text_select_workflow_option_check_horns
                WorkflowOption.SHOE -> R.string.text_select_workflow_option_shoeing
                WorkflowOption.SHEAR -> R.string.text_select_workflow_option_shearing
                WorkflowOption.WEAN -> R.string.text_select_workflow_option_weaning
                WorkflowOption.WEIGH -> R.string.text_select_workflow_option_weighing
                WorkflowOption.NOTE -> R.string.text_select_workflow_option_take_notes
                WorkflowOption.ALERT -> R.string.text_select_workflow_option_add_alert
                WorkflowOption.TISSUE_SAMPLE -> R.string.text_select_workflow_option_tissue_sample
                WorkflowOption.EVALUATION -> R.string.text_select_workflow_option_evaluation
            }
        )
    }
}

// region Launch Helpers

fun FragmentActivity.workflowOptionSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<WorkflowOption>? = null,
    onItemSelected: (WorkflowOption) -> Unit
): ItemSelectionPresenter<WorkflowOption> {
    return workflowOptionSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

fun Fragment.workflowOptionSelectionPresenter(
    button: Button? = null,
    requestKey: String? = null,
    hintText: String? = null,
    itemDisplayTextProvider: ItemDisplayTextProvider<WorkflowOption>? = null,
    onItemSelected: (WorkflowOption) -> Unit
): ItemSelectionPresenter<WorkflowOption> {
    return workflowOptionSelectionPresenter(
        this.asFragmentResultListenerRegistrar(),
        button,
        requestKey,
        hintText,
        itemDisplayTextProvider,
        onItemSelected
    )
}

private fun workflowOptionSelectionPresenter(
    registrar: FragmentResultListenerRegistrar,
    button: Button?,
    requestKey: String?,
    hintText: String?,
    itemDisplayTextProvider: ItemDisplayTextProvider<WorkflowOption>?,
    onItemSelected: (WorkflowOption) -> Unit
): ItemSelectionPresenter<WorkflowOption> {
    val requestKeyActual = requestKey ?: REQUEST_KEY_SELECT_WORKFLOW_OPTION
    return itemSelectionPresenter(
        registrar,
        requestKeyActual,
        button,
        hintText,
        itemDisplayTextProvider ?: SelectWorkflowOptionDisplayTextProvider(registrar.context),
        onItemSelected
    ) { SelectWorkflowOptionDialogFragment.newInstance(requestKeyActual) }
}

// endregion
