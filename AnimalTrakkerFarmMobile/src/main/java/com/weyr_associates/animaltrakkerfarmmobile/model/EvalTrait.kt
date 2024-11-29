package com.weyr_associates.animaltrakkerfarmmobile.model

sealed interface EvalTrait {
    val id: EntityId
    val name: String
    val typeId: EntityId
    val order: Int
    val isEmpty: Boolean
    val isOptional: Boolean
    val isDeferred: Boolean

    companion object {

        const val TRAIT_ID_LAMB_EASE_RAW = "00000000-0000-0000-0000-000000000024" //TODO: UUID CONSTANT
        const val TRAIT_ID_SUCK_REFLEX_RAW = "00000000-0000-0000-0000-000000000037" //TODO: UUID CONSTANT
        const val TRAIT_ID_RAM_LAMBS_BORN_RAW = "00000000-0000-0000-0000-000000000068" //TODO: UUID CONSTANT
        const val TRAIT_ID_WETHER_LAMBS_BORN_RAW = "00000000-0000-0000-0000-000000000069" //TODO: UUID CONSTANT
        const val TRAIT_ID_EWE_LAMBS_BORN_RAW = "00000000-0000-0000-0000-000000000070" //TODO: UUID CONSTANT
        const val TRAIT_ID_UNK_SEX_LAMBS_BORN_RAW = "00000000-0000-0000-0000-000000000071" //TODO: UUID CONSTANT
        const val TRAIT_ID_STILL_BORN_LAMBS_BORN_RAW = "00000000-0000-0000-0000-000000000072" //TODO: UUID CONSTANT
        const val TRAIT_ID_ABORTED_LAMBS_RAW = "00000000-0000-0000-0000-000000000073" //TODO: UUID CONSTANT
        const val TRAIT_ID_ADOPTED_LAMBS_RAW = "00000000-0000-0000-0000-000000000074" //TODO: UUID CONSTANT
        const val UNIT_TRAIT_ID_SCROTAL_CIRCUMFERENCE_RAW = "00000000-0000-0000-0000-000000000015" //TODO: UUID CONSTANT
        const val UNIT_TRAIT_ID_WEIGHT_RAW = "00000000-0000-0000-0000-000000000016" //TODO: UUID CONSTANT
        const val UNIT_TRAIT_ID_BODY_CONDITION_SCORE_RAW = "00000000-0000-0000-0000-000000000051" //TODO: UUID CONSTANT
        const val OPTION_TRAIT_ID_SIMPLE_SORT_RAW = "00000000-0000-0000-0000-000000000054" //TODO: UUID CONSTANT
        const val OPTION_TRAIT_ID_CUSTOM_SCROTAL_PALPATION_RAW = "00000000-0000-0000-0000-000000000080" //TODO: UUID CONSTANT

        val TRAIT_ID_LAMB_EASE = EntityId(TRAIT_ID_LAMB_EASE_RAW)
        val TRAIT_ID_SUCK_REFLEX = EntityId(TRAIT_ID_SUCK_REFLEX_RAW)
        val TRAIT_ID_RAM_LAMBS_BORN = EntityId(TRAIT_ID_RAM_LAMBS_BORN_RAW)
        val TRAIT_ID_WETHER_LAMBS_BORN = EntityId(TRAIT_ID_WETHER_LAMBS_BORN_RAW)
        val TRAIT_ID_EWE_LAMBS_BORN = EntityId(TRAIT_ID_EWE_LAMBS_BORN_RAW)
        val TRAIT_ID_UNK_SEX_LAMBS_BORN = EntityId(TRAIT_ID_UNK_SEX_LAMBS_BORN_RAW)
        val TRAIT_ID_STILL_BORN_LAMBS_BORN = EntityId(TRAIT_ID_STILL_BORN_LAMBS_BORN_RAW)
        val TRAIT_ID_ABORTED_LAMBS = EntityId(TRAIT_ID_ABORTED_LAMBS_RAW)
        val TRAIT_ID_ADOPTED_LAMBS = EntityId(TRAIT_ID_ADOPTED_LAMBS_RAW)
        val UNIT_TRAIT_ID_SCROTAL_CIRCUMFERENCE = EntityId(UNIT_TRAIT_ID_SCROTAL_CIRCUMFERENCE_RAW)
        val UNIT_TRAIT_ID_WEIGHT = EntityId(UNIT_TRAIT_ID_WEIGHT_RAW)
        val UNIT_TRAIT_ID_BODY_CONDITION_SCORE = EntityId(UNIT_TRAIT_ID_BODY_CONDITION_SCORE_RAW)
        val OPTION_TRAIT_ID_SIMPLE_SORT = EntityId(OPTION_TRAIT_ID_SIMPLE_SORT_RAW)
        val OPTION_TRAIT_ID_CUSTOM_SCROTAL_PALPATION = EntityId(OPTION_TRAIT_ID_CUSTOM_SCROTAL_PALPATION_RAW)
    }
}

data class BasicEvalTrait(
    override val id: EntityId,
    override val name: String,
    override val typeId: EntityId,
    override val isOptional: Boolean,
    override val isDeferred: Boolean,
    override val isEmpty: Boolean = false,
    override val order: Int = Int.MAX_VALUE,
) : EvalTrait {
    companion object {
        val EMPTY = BasicEvalTrait(
            id = EntityId.UNKNOWN,
            name = "N/A",
            typeId = EvalTraitType.ID_SCORED_1_TO_5,
            isEmpty = true,
            isOptional = false,
            isDeferred = false
        )
    }
}

data class UnitsEvalTrait(
    override val id: EntityId,
    override val name: String,
    override val typeId: EntityId,
    override val isOptional: Boolean,
    override val isDeferred: Boolean,
    val units: UnitOfMeasure,
    override val isEmpty: Boolean = false,
    override val order: Int = Int.MAX_VALUE,
) : EvalTrait {
    companion object {
        val EMPTY = UnitsEvalTrait(
            id = EntityId.UNKNOWN,
            name = "N/A",
            typeId = EvalTraitType.ID_SCORED_1_TO_5,
            isEmpty = true,
            isOptional = false,
            isDeferred = false,
            units = UnitOfMeasure.NONE
        )
    }
}

data class CustomEvalTrait(
    override val id: EntityId,
    override val name: String,
    override val typeId: EntityId,
    override val isOptional: Boolean,
    override val isDeferred: Boolean,
    val options: List<EvalTraitOption>,
    override val isEmpty: Boolean = false,
    override val order: Int = Int.MAX_VALUE
) : EvalTrait {
    companion object {

        val EMPTY = CustomEvalTrait(
            id = EntityId.UNKNOWN,
            name = "N/A",
            typeId = EvalTraitType.ID_SCORED_1_TO_5,
            isEmpty = true,
            isOptional = false,
            isDeferred = false,
            options = emptyList()
        )
    }
}
