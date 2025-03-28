package com.weyr_associates.animaltrakkerfarmmobile.model

data class SavedEvaluation(
    override val id: EntityId,
    override val name: String,
    val userId: EntityId,
    val userType: UserType,
    val summarizeInAlert: Boolean = false,
    val trait01: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait02: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait03: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait04: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait05: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait06: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait07: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait08: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait09: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait10: BasicEvalTrait = BasicEvalTrait.EMPTY,
    val trait11: UnitsEvalTrait = UnitsEvalTrait.EMPTY,
    val trait12: UnitsEvalTrait = UnitsEvalTrait.EMPTY,
    val trait13: UnitsEvalTrait = UnitsEvalTrait.EMPTY,
    val trait14: UnitsEvalTrait = UnitsEvalTrait.EMPTY,
    val trait15: UnitsEvalTrait = UnitsEvalTrait.EMPTY,
    val trait16: CustomEvalTrait = CustomEvalTrait.EMPTY,
    val trait17: CustomEvalTrait = CustomEvalTrait.EMPTY,
    val trait18: CustomEvalTrait = CustomEvalTrait.EMPTY,
    val trait19: CustomEvalTrait = CustomEvalTrait.EMPTY,
    val trait20: CustomEvalTrait = CustomEvalTrait.EMPTY,
): HasIdentity, HasName {
    companion object {

        const val ID_SIMPLE_LAMBING_RAW = "f5efab5f-d4e1-48dc-b122-5e2ef7fc36f9" //LEGACY ID = 1
        const val ID_SIMPLE_SORT_RAW = "01040d27-4019-4e30-8149-dc22c070980e" //LEGACY ID = 2
        const val ID_OPTIMAL_AG_RAM_TEST_RAW = "e709cb74-f72f-45ff-9dcb-7abaf2bd66b3" //LEGACY ID = 4
        const val ID_OPTIMAL_LIVESTOCK_EWE_ULTRASOUND_RAW = "129b3b03-2de2-4200-8480-b5df6f3cc8ff" //LEGACY ID = 5
        const val ID_SUCK_REFLEX_RAW = "a42e39e3-c892-4783-b5bc-2665f1cc8d2c" //LEGACY ID = 6
        const val ID_SIMPLE_BIRTHS_RAW = "2402f686-9be9-4247-b925-e37c36906007" //LEGACY ID = 7

        val ID_SIMPLE_LAMBING = EntityId(ID_SIMPLE_LAMBING_RAW)
        val ID_SIMPLE_SORT = EntityId(ID_SIMPLE_SORT_RAW)
        val ID_OPTIMAL_AG_RAM_TEST = EntityId(ID_OPTIMAL_AG_RAM_TEST_RAW)
        val ID_OPTIMAL_LIVESTOCK_EWE_ULTRASOUND = EntityId(ID_OPTIMAL_LIVESTOCK_EWE_ULTRASOUND_RAW)
        val ID_SUCK_REFLEX = EntityId(ID_SUCK_REFLEX_RAW)
        val ID_SIMPLE_BIRTHS = EntityId(ID_SIMPLE_BIRTHS_RAW)
    }
}
