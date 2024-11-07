package com.weyr_associates.animaltrakkerfarmmobile.app.animal.care

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.ActionSet
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.AnimalAction
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.care.hooves.HoofCheckAction
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.care.horns.HornCheckAction
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.drug.DrugAction
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.weight.WeightAction
import com.weyr_associates.animaltrakkerfarmmobile.app.core.kt.takeAs
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionDrugBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionHoofCheckBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionHornCheckBinding
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ItemAnimalActionWeightBinding

class AnimalActionAdapter(
    private val onActionActivated: (AnimalAction) -> Unit,
    private val onActionMenuActivated: (AnimalAction) -> Unit,
) : RecyclerView.Adapter<AnimalActionViewHolder>() {

    companion object {

        private const val VIEW_TYPE_DRUG_ACTION = 0
        private const val VIEW_TYPE_WEIGHT_ACTION = 1
        private const val VIEW_TYPE_HOOF_CHECK_ACTION = 2
        private const val VIEW_TYPE_HORN_CHECK_ACTION = 3

        private val ITEM_CALLBACK = object : DiffUtil.ItemCallback<AnimalAction>() {
            override fun areItemsTheSame(oldItem: AnimalAction, newItem: AnimalAction): Boolean {
                return oldItem.actionId == newItem.actionId
            }

            @SuppressLint("DiffUtilEquals")
            override fun areContentsTheSame(oldItem: AnimalAction, newItem: AnimalAction): Boolean {
                return oldItem == newItem
            }
        }
    }

    private val asyncListDiffer = AsyncListDiffer(this, ITEM_CALLBACK)

    fun updateActionSet(actionSet: ActionSet?, callback: () -> Unit = {}) {
        val listToSubmit = actionSet?.let {
            it.vaccines + it.dewormers + it.otherDrugs +
                    it.hoofCheck + it.hornCheck + it.weight
        }?.filterNotNull() ?: emptyList()
        asyncListDiffer.submitList(listToSubmit, callback)
    }

    override fun getItemCount(): Int {
        return asyncListDiffer.currentList.size
    }

    override fun getItemViewType(position: Int): Int {
        return when (asyncListDiffer.currentList[position]) {
            is DrugAction -> VIEW_TYPE_DRUG_ACTION
            is HoofCheckAction -> VIEW_TYPE_HOOF_CHECK_ACTION
            is HornCheckAction -> VIEW_TYPE_HORN_CHECK_ACTION
            is WeightAction -> VIEW_TYPE_WEIGHT_ACTION
            else -> throw IllegalStateException("Unsupported action type.")
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnimalActionViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VIEW_TYPE_DRUG_ACTION -> DrugActionViewHolder(
                binding = ItemAnimalActionDrugBinding.inflate(layoutInflater),
                onActionActivated = onActionActivated,
                onActionMenuActivated = onActionMenuActivated
            )
            VIEW_TYPE_WEIGHT_ACTION -> WeightActionViewHolder(
                binding = ItemAnimalActionWeightBinding.inflate(layoutInflater),
                onActionActivated = onActionActivated,
                onActionMenuActivated = onActionMenuActivated
            )
            VIEW_TYPE_HOOF_CHECK_ACTION -> HoofCheckActionViewHolder(
                binding = ItemAnimalActionHoofCheckBinding.inflate(layoutInflater),
                onActionActivated = onActionActivated,
                onActionMenuActivated = onActionMenuActivated
            )
            VIEW_TYPE_HORN_CHECK_ACTION -> HornCheckActionViewHolder(
                binding = ItemAnimalActionHornCheckBinding.inflate(layoutInflater),
                onActionActivated = onActionActivated,
                onActionMenuActivated = onActionMenuActivated
            )
            else -> throw IllegalStateException("Unknown View Type")
        }
    }

    override fun onBindViewHolder(holder: AnimalActionViewHolder, position: Int) {
        when (getItemViewType(position)) {
            VIEW_TYPE_DRUG_ACTION -> holder.takeAs<DrugActionViewHolder>()?.let { drugActionVH ->
                asyncListDiffer.currentList[position].takeAs<DrugAction>()?.let { drugAction ->
                    drugActionVH.bind(drugAction)
                }
            }
            VIEW_TYPE_HOOF_CHECK_ACTION -> holder.takeAs<HoofCheckActionViewHolder>()?.let { hoofCheckActionVH ->
                asyncListDiffer.currentList[position].takeAs<HoofCheckAction>()?.let { hoofCheckAction ->
                    hoofCheckActionVH.bind(hoofCheckAction)
                }
            }
            VIEW_TYPE_HORN_CHECK_ACTION -> holder.takeAs<HornCheckActionViewHolder>()?.let { hornCheckActionVM ->
                asyncListDiffer.currentList[position].takeAs<HornCheckAction>()?.let { hornCheckAction ->
                    hornCheckActionVM.bind(hornCheckAction)
                }
            }
            VIEW_TYPE_WEIGHT_ACTION -> holder.takeAs<WeightActionViewHolder>()?.let { weightActionVH ->
                asyncListDiffer.currentList[position]?.takeAs<WeightAction>()?.let { weightAction ->
                    weightActionVH.bind(weightAction)
                }
            }
        }
    }
}
