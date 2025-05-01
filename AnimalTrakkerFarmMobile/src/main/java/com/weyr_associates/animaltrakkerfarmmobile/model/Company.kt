package com.weyr_associates.animaltrakkerfarmmobile.model

object Company {
    const val ID_GENERIC_RAW = 700L
    val ID_GENERIC = EntityId(ID_GENERIC_RAW)

    val ID_REGISTRY_COMPANY_AMERICAN_BLACK_WELSH_MOUNTAIN_SHEEP_ASSOCIATION = EntityId(25)
    val ID_REGISTRY_COMPANY_AMERICAN_CHOCOLATE_WELSH_MOUNTAIN_SHEEP_ASSOCIATION = EntityId(54)
    val ID_REGISTRY_COMPANY_AMERICAN_WHITE_WELSH_MOUNTAIN_SHEEP_ASSOCIATION = EntityId(55)

    fun registryCompanyUsesBreedingDateToDetermineFlockPrefix(registryCompanyId: EntityId): Boolean {
        return when (registryCompanyId) {
            ID_REGISTRY_COMPANY_AMERICAN_BLACK_WELSH_MOUNTAIN_SHEEP_ASSOCIATION,
            ID_REGISTRY_COMPANY_AMERICAN_CHOCOLATE_WELSH_MOUNTAIN_SHEEP_ASSOCIATION,
            ID_REGISTRY_COMPANY_AMERICAN_WHITE_WELSH_MOUNTAIN_SHEEP_ASSOCIATION -> true
            else -> false
        }
    }
}
