package com.weyr_associates.animaltrakkerfarmmobile.app.animal.action

import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.drug.DrugAction
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.weight.WeightAction
import com.weyr_associates.animaltrakkerfarmmobile.model.DrugType
import java.util.UUID

data class ActionSet(
    val dewormers: List<DrugAction> = emptyList(),
    val vaccines: List<DrugAction> = emptyList(),
    val weight: WeightAction
) {
    companion object {
        const val MAX_NUM_DEWORMERS = 4
        const val MAX_NUM_VACCINES = 10
    }

    fun containsDrugAction(drugAction: DrugAction): Boolean {
        return when (drugAction.configuration.drug.typeId) {
            DrugType.ID_VACCINE -> {
                vaccines.any { it.actionId == drugAction.actionId }
            }
            DrugType.ID_DEWORMER -> {
                dewormers.any { it.actionId == drugAction.actionId }
            }
            else -> false
        }
    }

    fun addDrugAction(configuration: DrugAction.Configuration): ActionSet {
        return when {
            configuration.drug.typeId == DrugType.ID_DEWORMER && canAddDewormers &&
                    !dewormers.any { it.configuration.drug.id == configuration.drug.id }-> {
                copy(
                    dewormers = dewormers.toMutableList().apply {
                        add(DrugAction(configuration))
                    }
                )
            }
            configuration.drug.typeId == DrugType.ID_VACCINE && canAddVaccines &&
                    !vaccines.any { it.configuration.drug.id == configuration.drug.id }-> {
                copy(
                    vaccines = vaccines.toMutableList().apply {
                        add(DrugAction(configuration))
                    }
                )
            }
            else -> this
        }
    }

    fun updateDrugAction(actionId: UUID, configuration: DrugAction.Configuration): ActionSet {
        return when {
            configuration.drug.typeId == DrugType.ID_VACCINE &&
                    vaccines.any { it.actionId == actionId } -> {
                copy(vaccines = updateDrugAction(vaccines, actionId, configuration))
            }
            configuration.drug.typeId == DrugType.ID_DEWORMER &&
                    dewormers.any { it.actionId == actionId } -> {
                copy(dewormers = updateDrugAction(dewormers, actionId, configuration))
            }
            else -> this
        }
    }

    private fun updateDrugAction(
        list: List<DrugAction>,
        actionId: UUID,
        configuration: DrugAction.Configuration
    ): List<DrugAction> {
        return list.toMutableList().also {
            it.replaceAll { drugAction ->
                if (drugAction.actionId != actionId) {
                    drugAction
                } else {
                    DrugAction(
                        actionId = actionId,
                        configuration = configuration,
                    )
                }
            }
        }
    }

    fun removeDrugAction(drugAction: DrugAction): ActionSet {
        return when (drugAction.configuration.drug.typeId) {
            DrugType.ID_VACCINE -> removeVaccine(drugAction)
            DrugType.ID_DEWORMER -> removeDewormer(drugAction)
            else -> this
        }
    }

    fun markDrugActionComplete(drugAction: DrugAction, complete: Boolean): ActionSet {
        return when (drugAction.configuration.drug.typeId) {
            DrugType.ID_VACCINE -> markVaccineComplete(drugAction, complete)
            DrugType.ID_DEWORMER -> markDewormerComplete(drugAction, complete)
            else -> this
        }
    }

    fun markVaccineComplete(drugAction: DrugAction, complete: Boolean): ActionSet {
        val index = vaccines.indexOfFirst { it.actionId == drugAction.actionId }
        return if (-1 < index && vaccines[index].isComplete != complete) {
            copy(vaccines = vaccines.toMutableList().apply {
                this[index] = this[index].copy(isComplete = complete)
            })
        } else this
    }

    fun markDewormerComplete(drugAction: DrugAction, complete: Boolean): ActionSet {
        val index = dewormers.indexOfFirst { it.actionId == drugAction.actionId }
        return if (-1 < index && dewormers[index].isComplete != complete) {
            copy(dewormers = dewormers.toMutableList().apply {
                this[index] = this[index].copy(isComplete = complete)
            })
        } else this
    }

    fun removeVaccine(drugAction: DrugAction): ActionSet {
        return copy(
            vaccines = vaccines.toMutableList().apply {
                removeIf { it.actionId == drugAction.actionId }
            }
        )
    }

    fun removeDewormer(drugAction: DrugAction): ActionSet {
        return copy(
            dewormers = dewormers.toMutableList().apply {
                removeIf { it.actionId == drugAction.actionId }
            }
        )
    }

    fun resetAllActions(): ActionSet {
        return copy(
            vaccines = vaccines.map { it.copy(isComplete = it.configuration.autoComplete) },
            dewormers = dewormers.map { it.copy(isComplete = it.configuration.autoComplete) },
            weight = weight.copy(weight = null)
        )
    }

    val isConfigured: Boolean
        get() = dewormers.isNotEmpty() || vaccines.isNotEmpty()

    val canAddDewormers: Boolean
        get() = dewormers.size < MAX_NUM_DEWORMERS

    val canAddVaccines: Boolean
        get() = vaccines.size < MAX_NUM_VACCINES
}
