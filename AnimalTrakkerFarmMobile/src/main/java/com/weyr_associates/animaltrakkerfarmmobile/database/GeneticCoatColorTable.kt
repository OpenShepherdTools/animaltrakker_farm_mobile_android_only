package com.weyr_associates.animaltrakkerfarmmobile.database

object GeneticCoatColorTable {

    const val NAME = "genetic_coat_color_table"

    object Columns {
        const val ID = "id_geneticcoatcolorid"
        const val REGISTRY_COMPANY_ID = "id_registry_id_companyid"
        const val COLOR = "coat_color"
        const val ABBREVIATION = "coat_color_abbrev"
        const val ORDER = "coat_color_display_order"
        const val CREATED = "created"
        const val MODIFIED = "modified"
    }
}
