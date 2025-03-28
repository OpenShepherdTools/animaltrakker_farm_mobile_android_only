package com.weyr_associates.animaltrakkerfarmmobile.database

import com.weyr_associates.animaltrakkerfarmmobile.model.Codon

class GeneticCodonTable private constructor(val codon: Codon) : TableSpec {

    companion object {
        fun from(codon: Codon): GeneticCodonTable = GeneticCodonTable(codon)
    }

    @Suppress("PropertyName")
    val NAME = "genetic_codon${codon.code}_table"

    @Suppress("PropertyName")
    val Columns = CodonTableColumns(codon)

    class CodonTableColumns(codon: Codon) {
        @Suppress("PropertyName")
        val ID = Column.NotNull("id_geneticcodon${codon.code}id")

        @Suppress("PropertyName")
        val ALLELES = Column.NotNull("codon${codon.code}_alleles")

        val ORDER = Column.NotNull("codon${codon.code}_display_order")

        @Suppress("PropertyName")
        val CREATED get() = Column.NotNull("created")

        @Suppress("PropertyName")
        val MODIFIED get() = Column.NotNull("modified")
    }

    override val name: String = NAME
    override val primaryKeyColumnName: Column.NotNull = Columns.ID
}
