package com.weyr_associates.animaltrakkerfarmmobile.repository.database

import android.database.Cursor
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.getBoolean
import com.weyr_associates.animaltrakkerfarmmobile.database.getFloat
import com.weyr_associates.animaltrakkerfarmmobile.database.getInt
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.model.DefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.repository.DefaultSettingsRepository

class DefaultSettingsRepositoryImpl(private val databaseHandler: DatabaseHandler) : DefaultSettingsRepository {

    companion object {
        const val SQL_QUERY_DEFAULT_SETTINGS = "SELECT * FROM animaltrakker_default_settings_table"
    }

    override fun queryDefaultSettings(): DefaultSettings {
        return databaseHandler.readableDatabase.rawQuery(
            SQL_QUERY_DEFAULT_SETTINGS, null
        )?.use { cursor ->
            if (cursor.moveToFirst()) {
                defaultSettingsFromCursor(cursor)
            } else {
                throw IllegalStateException("No default settings records found.")
            }
        } ?: throw IllegalStateException("No cursor result for default settings query.")
    }

    private fun defaultSettingsFromCursor(cursor: Cursor) = with (cursor) {
        DefaultSettings(
            id = getInt(DefaultSettingsTable.Columns.ID),
            name = getString(DefaultSettingsTable.Columns.NAME),
            ownerContactId = getInt(DefaultSettingsTable.Columns.OWNER_CONTACT_ID),
            ownerCompanyId = getInt(DefaultSettingsTable.Columns.OWNER_COMPANY_ID),
            ownerPremiseId = getInt(DefaultSettingsTable.Columns.OWNER_PREMISE_ID),
            breederContactId = getInt(DefaultSettingsTable.Columns.BREEDER_CONTACT_ID),
            breederCompanyId = getInt(DefaultSettingsTable.Columns.BREEDER_COMPANY_ID),
            breederPremiseId = getInt(DefaultSettingsTable.Columns.BREEDER_PREMISE_ID),
            vetContactId = getInt(DefaultSettingsTable.Columns.VET_CONTACT_ID),
            vetPremiseId = getInt(DefaultSettingsTable.Columns.VET_PREMISE_ID),
            labCompanyId = getInt(DefaultSettingsTable.Columns.LAB_COMPANY_ID),
            labPremiseId = getInt(DefaultSettingsTable.Columns.LAB_PREMISE_ID),
            registryCompanyId = getInt(DefaultSettingsTable.Columns.REGISTRY_COMPANY_ID),
            registryPremiseId = getInt(DefaultSettingsTable.Columns.REGISTRY_PREMISE_ID),
            stateId = getInt(DefaultSettingsTable.Columns.STATE_ID),
            countyId = getInt(DefaultSettingsTable.Columns.COUNTY_ID),
            flockPrefixId = getInt(DefaultSettingsTable.Columns.FLOCK_PREFIX_ID),
            speciesId = getInt(DefaultSettingsTable.Columns.SPECIES_ID),
            breedId = getInt(DefaultSettingsTable.Columns.BREED_ID),
            sexId = getInt(DefaultSettingsTable.Columns.SEX_ID),
            eidTypeIdPrimary = getInt(DefaultSettingsTable.Columns.EID_TYPE_ID_PRIMARY),
            eidTypeIdSecondary = getInt(DefaultSettingsTable.Columns.EID_TYPE_ID_SECONDARY),
            eidTypeIdTertiary = getInt(DefaultSettingsTable.Columns.EID_TYPE_ID_TERTIARY),
            eidKeepMaleFemaleTagColorSame = getBoolean(DefaultSettingsTable.Columns.EID_TAG_MALE_COLOR_FEMALE_COLOR_SAME),
            eidTagColorMale = getInt(DefaultSettingsTable.Columns.EID_TAG_COLOR_MALE),
            eidTagColorFemale = getInt(DefaultSettingsTable.Columns.EID_TAG_COLOR_FEMALE),
            eidTagLocation = getInt(DefaultSettingsTable.Columns.EID_TAG_LOCATION),
            farmKeepMaleFemaleTagColorSame = getBoolean(DefaultSettingsTable.Columns.FARM_TAG_MALE_COLOR_FEMALE_COLOR_SAME),
            farmTagBasedOnEidTag = getBoolean(DefaultSettingsTable.Columns.FARM_TAG_BASED_ON_EID_TAG),
            farmTagNumberDigitsFromEid = getBoolean(DefaultSettingsTable.Columns.FARM_TAG_NUMBER_DIGITS_FROM_EID),
            farmTagColorMale = getInt(DefaultSettingsTable.Columns.FARM_TAG_COLOR_MALE),
            farmTagColorFemale = getInt(DefaultSettingsTable.Columns.FARM_TAG_COLOR_FEMALE),
            farmTagLocation = getInt(DefaultSettingsTable.Columns.FARM_TAG_LOCATION),
            fedKeepMaleFemaleTagColorSame = getBoolean(DefaultSettingsTable.Columns.FED_TAG_MALE_COLOR_FEMALE_COLOR_SAME),
            fedTagColorMale = getInt(DefaultSettingsTable.Columns.FED_TAG_COLOR_MALE),
            fedTagColorFemale = getInt(DefaultSettingsTable.Columns.FED_TAG_COLOR_FEMALE),
            fedTagLocation = getInt(DefaultSettingsTable.Columns.FED_TAG_LOCATION),
            nuesMaleFemaleKeepTagColorSame = getBoolean(DefaultSettingsTable.Columns.NUES_TAG_MALE_COLOR_FEMALE_COLOR_SAME),
            nuesTagColorMale = getInt(DefaultSettingsTable.Columns.NUES_TAG_COLOR_MALE),
            nuesTagColorFemale = getInt(DefaultSettingsTable.Columns.NUES_TAG_COLOR_FEMALE),
            nuesTagLocation = getInt(DefaultSettingsTable.Columns.NUES_TAG_LOCATION),
            trichKeepMaleFemaleTagColorSame = getBoolean(DefaultSettingsTable.Columns.TRICH_TAG_MALE_COLOR_FEMALE_COLOR_SAME),
            trichTagColorMale = getInt(DefaultSettingsTable.Columns.TRICH_TAG_COLOR_MALE),
            trichTagColorFemale = getInt(DefaultSettingsTable.Columns.TRICH_TAG_COLOR_FEMALE),
            trichTagLocation = getInt(DefaultSettingsTable.Columns.TRICH_TAG_LOCATION),
            trichTagAutoIncrement = getBoolean(DefaultSettingsTable.Columns.TRICH_TAG_AUTO_INCREMENT),
            trichNextTagNumber = getInt(DefaultSettingsTable.Columns.TRICH_TAG_NEXT_TAG_NUMBER),
            bangsTagKeepMaleFemaleTagColorSame = getBoolean(DefaultSettingsTable.Columns.BANGS_TAG_MALE_COLOR_FEMALE_COLOR_SAME),
            bangsTagColorMale = getInt(DefaultSettingsTable.Columns.BANGS_TAG_COLOR_MALE),
            bangsTagColorFemale = getInt(DefaultSettingsTable.Columns.BANGS_TAG_COLOR_FEMALE),
            bangsTagLocation = getInt(DefaultSettingsTable.Columns.BANGS_TAG_LOCATION),
            saleOrderKeepMaleFemaleTagColorSame = getBoolean(DefaultSettingsTable.Columns.SALE_ORDER_TAG_MALE_COLOR_FEMALE_COLOR_SAME),
            saleOrderTagColorMale = getInt(DefaultSettingsTable.Columns.SALE_ORDER_TAG_COLOR_MALE),
            saleOrderTagColorFemale = getInt(DefaultSettingsTable.Columns.SALE_ORDER_TAG_COLOR_FEMALE),
            saleOrderTagLocation = getInt(DefaultSettingsTable.Columns.SALE_ORDER_TAG_LOCATION),
            usePaintMarks = getBoolean(DefaultSettingsTable.Columns.USE_PAINT_MARKS),
            paintMarkColor = getInt(DefaultSettingsTable.Columns.PAINT_MARK_COLOR),
            paintMarkLocation = getInt(DefaultSettingsTable.Columns.PAINT_MARK_LOCATION),
            tattooColor = getInt(DefaultSettingsTable.Columns.TATTOO_COLOR),
            tattooLocation = getInt(DefaultSettingsTable.Columns.TATTOO_LOCATION),
            freezeBrandLocation = getInt(DefaultSettingsTable.Columns.FREEZE_BRAND_LOCATION),
            removeReasonId = getInt(DefaultSettingsTable.Columns.REMOVE_REASON_ID),
            tissueSampleTypeEid = getInt(DefaultSettingsTable.Columns.TISSUE_SAMPLE_TYPE_ID),
            tissueTestId = getInt(DefaultSettingsTable.Columns.TISSUE_TEST_ID),
            tissueSampleContainerTypeId = getInt(DefaultSettingsTable.Columns.TISSUE_CONTAINER_TYPE_ID),
            birthTypeId = getInt(DefaultSettingsTable.Columns.BIRTH_TYPE),
            rearTypeId = getInt(DefaultSettingsTable.Columns.REAR_TYPE),
            minimumBirthWeight = getFloat(DefaultSettingsTable.Columns.MINIMUM_BIRTH_WEIGHT),
            maximumBirthWeight = getFloat(DefaultSettingsTable.Columns.MAXIMUM_BIRTH_WEIGHT),
            birthWeightUnitsId = getInt(DefaultSettingsTable.Columns.BIRTH_WEIGHT_UNITS_ID),
            weightUnitsId = getInt(DefaultSettingsTable.Columns.WEIGHT_UNITS_ID),
            salePriceUnitsId = getInt(DefaultSettingsTable.Columns.SALE_PRICE_UNITS_ID),
            evaluationUpdateAlert = getInt(DefaultSettingsTable.Columns.EVALUATION_UPDATE_ALERT),
            deathReasonId = getInt(DefaultSettingsTable.Columns.DEATH_REASON_ID),
            deathReasonContactId = getInt(DefaultSettingsTable.Columns.DEATH_REASON_CONTACT_ID),
            deathReasonCompanyId = getInt(DefaultSettingsTable.Columns.DEATH_REASON_COMPANY_ID),
            transferReasonId = getInt(DefaultSettingsTable.Columns.TRANSFER_REASON_ID),
            transferReasonContactId = getInt(DefaultSettingsTable.Columns.TRANSFER_REASON_CONTACT_ID),
            transferReasonCompanyId = getInt(DefaultSettingsTable.Columns.TRANSFER_REASON_COMPANY_ID),
            userSystemSerialNumber = getInt(DefaultSettingsTable.Columns.USER_SYSTEM_SERIAL_NUMBER)
        )
    }
}
