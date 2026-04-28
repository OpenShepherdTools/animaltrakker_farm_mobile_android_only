package com.weyr_associates.animaltrakkerfarmmobile.app.repository.database

import com.weyr_associates.animaltrakkerfarmmobile.app.repository.BreederRepository
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readAllItems
import com.weyr_associates.animaltrakkerfarmmobile.database.core.readFirstItem
import com.weyr_associates.animaltrakkerfarmmobile.database.sql.BreederUnion
import com.weyr_associates.animaltrakkerfarmmobile.model.Breeder
import com.weyr_associates.animaltrakkerfarmmobile.model.BreederId
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId

class BreederRepositoryImpl(private val databaseHandler: DatabaseHandler) : BreederRepository {

    override fun queryBreeders(): List<Breeder> {
        return databaseHandler.readableDatabase.rawQuery(BreederUnion.Sql.SQL_QUERY_ALL_BREEDERS, null)
            .use { it.readAllItems(BreederUnion::breederFromCursor) }
    }

    override fun queryBreeder(breederId: EntityId, typeId: Int): Breeder? {
        return databaseHandler.readableDatabase.rawQuery(
            BreederUnion.Sql.SQL_QUERY_BREEDER_BY_ID_AND_TYPE,
            arrayOf(breederId.toString(), typeId.toString())
        ).use { it.readFirstItem(BreederUnion::breederFromCursor) }
    }

    override fun queryBreeder(breederId: BreederId): Breeder? {
        return queryBreeder(breederId.id, breederId.type.code)
    }
}
