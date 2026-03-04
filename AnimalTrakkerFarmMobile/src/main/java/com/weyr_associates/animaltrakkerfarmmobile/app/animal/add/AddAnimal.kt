package com.weyr_associates.animaltrakkerfarmmobile.app.animal.add

import android.content.Context
import android.content.Intent
import androidx.activity.result.contract.ActivityResultContract
import androidx.datastore.core.DataStore
import androidx.datastore.core.Serializer
import androidx.datastore.dataStore
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import com.weyr_associates.animaltrakkerfarmmobile.model.OwnerId
import kotlinx.coroutines.flow.Flow
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream

object AddAnimal {

    const val ACTION_ADD_AND_SELECT = "ACTION_ADD_AND_SELECT"

    const val EXTRA_PRIMARY_ID_TYPE_ID = "EXTRA_PRIMARY_ID_TYPE_ID"
    const val EXTRA_PRIMARY_ID_NUMBER = "EXTRA_PRIMARY_ID_NUMBER"

    const val EXTRA_RESULTING_ANIMAL_NAME = "EXTRA_RESULTING_ANIMAL_NAME"
    const val EXTRA_RESULTING_ANIMAL_ID = "EXTRA_RESULTING_ANIMAL_ID"

    data class Request(
        val idTypeId: EntityId,
        val idNumber: String
    )

    data class Result(
        val animalId: EntityId,
        val animalName: String
    )

    class Contract : ActivityResultContract<Request, Result?>() {
        override fun createIntent(context: Context, input: Request): Intent {
            return SimpleAddAnimalActivity.newIntentToAddAndSelect(
                context,
                input.idTypeId,
                input.idNumber
            )
        }

        override fun parseResult(resultCode: Int, intent: Intent?): Result? {
            return intent?.getParcelableExtra<EntityId>(EXTRA_RESULTING_ANIMAL_ID)?.let {
                Result(it, intent.getStringExtra(EXTRA_RESULTING_ANIMAL_NAME) ?: "")
            }
        }
    }
}

@Serializable
data class AddAnimalValues(
    val speciesId: EntityId,
    val ownerId: OwnerId?,
    val breedId: EntityId?,
    val sexId: EntityId?,
    val ageYears: Int,
    val ageMonths: Int,
    val primaryIdValues: IdValues,
    val secondaryIdValues: IdValues,
    val tertiaryIdValues: IdValues
) {
    @Serializable
    data class IdValues(
        val typeId: EntityId?,
        val colorId: EntityId?,
        val locationId: EntityId?
    )
}

object AddAnimalValuesSerializer : Serializer<AddAnimalValues?> {

    override val defaultValue: AddAnimalValues? = null

    override suspend fun readFrom(input: InputStream): AddAnimalValues? {
        return Json.decodeFromString(input.readBytes().decodeToString())
    }

    override suspend fun writeTo(t: AddAnimalValues?, output: OutputStream) {
        output.write(Json.encodeToString(t).encodeToByteArray())
    }
}

val Context.addAnimalValuesStore: DataStore<AddAnimalValues?> by dataStore(
    fileName = "add_animal_values.json",
    serializer = AddAnimalValuesSerializer
)

interface AddAnimalValuesRepository {
    val values: Flow<AddAnimalValues?>
    suspend fun putValues(values: AddAnimalValues?)
    suspend fun clear()
}

class AddAnimalValuesRepositoryImpl(
    private val store: DataStore<AddAnimalValues?>
) : AddAnimalValuesRepository {

    override val values: Flow<AddAnimalValues?> = store.data

    override suspend fun putValues(values: AddAnimalValues?) {
        store.updateData { values }
    }

    override suspend fun clear() {
        store.updateData { null }
    }
}
