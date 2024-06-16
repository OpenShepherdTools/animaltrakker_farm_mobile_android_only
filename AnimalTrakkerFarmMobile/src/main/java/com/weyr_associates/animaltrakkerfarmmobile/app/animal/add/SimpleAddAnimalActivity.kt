package com.weyr_associates.animaltrakkerfarmmobile.app.animal.add

import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.RemoteException
import android.util.Log
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.weyr_associates.animaltrakkerfarmmobile.BluetoothWatcher
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.RequiredPermissions.areFulfilled
import com.weyr_associates.animaltrakkerfarmmobile.Utilities
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.TopButtonBar
import com.weyr_associates.animaltrakkerfarmmobile.app.main.MainActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.select.AbbreviationDisplayTextProvider
import com.weyr_associates.animaltrakkerfarmmobile.app.select.ageMonthsSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.ageYearsSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.breedSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.idColorSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.idLocationSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.idTypeSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.optionalIdColorSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.optionalIdLocationSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.optionalIdTypeSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.ownerSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.sexSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.Columns.ID_TYPE_ID_PRIMARY
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.Columns.ID_TYPE_ID_SECONDARY
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.Columns.ID_TYPE_ID_TERTIARY
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.defaultIdColorFromIdTypeId
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.defaultIdLocationFromIdTypeId
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.readAsMapFrom
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivitySimpleAddAnimalBinding
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderService
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.model.Breed
import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor
import com.weyr_associates.animaltrakkerfarmmobile.model.IdLocation
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex
import com.weyr_associates.animaltrakkerfarmmobile.repository.BreedRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdColorRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdLocationRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdTypeRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.OwnerRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.SexRepository
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.BreedRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdColorRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdLocationRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdTypeRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.OwnerRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.SexRepositoryImpl
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date

//TODO: Move data aggregation and submission to a view model and a background thread/coroutine.
class SimpleAddAnimalActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySimpleAddAnimalBinding
    private lateinit var dbh: DatabaseHandler

    private lateinit var breedRepo: BreedRepository
    private lateinit var sexRepo: SexRepository
    private lateinit var ownerRepo: OwnerRepository
    private lateinit var idTypeRepo: IdTypeRepository
    private lateinit var idColorRepo: IdColorRepository
    private lateinit var idLocationRepo: IdLocationRepository

    private lateinit var breedPresenter: ItemSelectionPresenter<Breed>
    private lateinit var ageYearsPresenter: ItemSelectionPresenter<Int>
    private lateinit var ageMonthsPresenter: ItemSelectionPresenter<Int>
    private lateinit var sexPresenter: ItemSelectionPresenter<Sex>
    private lateinit var ownerPresenter: ItemSelectionPresenter<Owner>

    private lateinit var idType1Presenter: ItemSelectionPresenter<IdType>
    private lateinit var idColor1Presenter: ItemSelectionPresenter<IdColor>
    private lateinit var idLocation1Presenter: ItemSelectionPresenter<IdLocation>

    private lateinit var idType2Presenter: ItemSelectionPresenter<IdType>
    private lateinit var idColor2Presenter: ItemSelectionPresenter<IdColor>
    private lateinit var idLocation2Presenter: ItemSelectionPresenter<IdLocation>

    private lateinit var idType3Presenter: ItemSelectionPresenter<IdType>
    private lateinit var idColor3Presenter: ItemSelectionPresenter<IdColor>
    private lateinit var idLocation3Presenter: ItemSelectionPresenter<IdLocation>

    private lateinit var eidReaderStatePresenter: EIDReaderStatePresenter

    private var selectedBreed: Breed? = null
    private var selectedAgeYears = 0
    private var selectedAgeMonths = 0
    private var selectedSex: Sex? = null
    private var selectedOwner: Owner? = null

    private var selectedIdType1: IdType? = null
    private var selectedIdColor1: IdColor? = null
    private var selectedIdLocation1: IdLocation? = null

    private var selectedIdType2: IdType? = null
    private var selectedIdColor2: IdColor? = null
    private var selectedIdLocation2: IdLocation? = null

    private var selectedIdType3: IdType? = null
    private var selectedIdColor3: IdColor? = null
    private var selectedIdLocation3: IdLocation? = null

    private var defaultSpeciesId = 0
    private lateinit var defaultSettings: Map<String, Int>

    private var LastEID: String? = null

    private var mService: Messenger? = null
    private var mIsBound = false
    private val mMessenger: Messenger = Messenger(IncomingHandler(Looper.getMainLooper()))
    private val bluetoothWatcher = BluetoothWatcher(this)
    private val mConnection: ServiceConnection = EidServiceConnection()

    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySimpleAddAnimalBinding.inflate(layoutInflater)
        setContentView(binding.getRoot())

        dbh = DatabaseHandler.create(this)
        breedRepo = BreedRepositoryImpl(dbh)
        sexRepo = SexRepositoryImpl(dbh)
        ownerRepo = OwnerRepositoryImpl(dbh)
        idTypeRepo = IdTypeRepositoryImpl(dbh)
        idColorRepo = IdColorRepositoryImpl(dbh)
        idLocationRepo = IdLocationRepositoryImpl(dbh)

        // Get the defaults and fill the defaults list for use later.
        defaultSettings = readAsMapFrom(this, dbh)
        ////////////////////////////////////
        CheckIfServiceIsRunning()
        Log.i("SimpleAdd", "back from isRunning")
        ////////////////////////////////////

        defaultSpeciesId = defaultSettings[DefaultSettingsTable.Columns.SPECIES_ID]!!

        setupBreedSpinner()
        setupAgeSpinners()
        setupSexSpinner()
        setupOwnerSpinner()
        setupIdTypeSpinners()
        setupTagLocationSpinners()
        setupTagColorSpinners()
        preselectIdLocationAndColor()

        eidReaderStatePresenter = EIDReaderStatePresenter(this, binding.buttonPanelTop.imageScannerStatus)

        Log.i("add animal", " at the end of the on create class")
        binding.buttonPanelTop.clearDataButton.setOnClickListener {
            binding.inputAnimalName.setText("")
            binding.firstNewTagNumber.setText("")
            binding.secondNewTagNumber.setText("")
            binding.thirdNewTagNumber.setText("")
        }
        binding.inputAnimalName.addTextChangedListener { updateClearDataButton() }
        binding.firstNewTagNumber.addTextChangedListener { updateClearDataButton() }
        binding.secondNewTagNumber.addTextChangedListener { updateClearDataButton() }
        binding.thirdNewTagNumber.addTextChangedListener { updateClearDataButton() }

        updateClearDataButton()

        binding.buttonPanelTop.mainActionButton.setOnClickListener { updateDatabase() }

        binding.buttonPanelTop.scanEIDButton.setOnClickListener { scanEid() }
        bluetoothWatcher.onActivationChanged = { onBluetoothActivationChanged() }

        binding.buttonPanelTop.show(
            TopButtonBar.UI_SCANNER_STATUS or
            TopButtonBar.UI_SCAN_EID or
            TopButtonBar.UI_CLEAR_DATA or
            TopButtonBar.UI_ACTION_UPDATE_DATABASE
        )
    }

    public override fun onResume() {
        super.onResume()
        Log.i("SimpleAdd", " OnResume")
        if (checkRequiredPermissions()) {
            CheckIfServiceIsRunning()
            Log.i("SimpleAdd", " OnResume after Check ")
        }
        bluetoothWatcher.startWatching()
    }

    override fun onPause() {
        super.onPause()
        bluetoothWatcher.stopWatching()
    }

    private fun setupBreedSpinner() {
        breedPresenter = breedSelectionPresenter(
            speciesId = defaultSpeciesId,
            button = binding.animalBreedSpinner,
            hintText = getString(R.string.hint_select_breed)
        ) { item ->
            selectedBreed = item
            //TODO: Remove UNIDIRECTIONAL
            breedPresenter.displaySelectedItem(item)
        }
        val defaultBreedId = defaultSettings[DefaultSettingsTable.Columns.BREED_ID]!!
        selectedBreed = breedRepo.queryBreed(defaultBreedId).also {
            breedPresenter.displaySelectedItem(it)
        }
    }

    private fun setupAgeSpinners() {
        ageYearsPresenter = ageYearsSelectionPresenter(
            button = binding.ageYearSpinner,
            hintText = getString(R.string.hint_select_age_years)
        ) { ageYears ->
            selectedAgeYears = ageYears
            //TODO: Remove UNIDIRECTIONAL
            ageYearsPresenter.displaySelectedItem(ageYears)
        }
        ageYearsPresenter.displaySelectedItem(selectedAgeYears)

        ageMonthsPresenter = ageMonthsSelectionPresenter(
            button = binding.ageMonthSpinner,
            hintText = getString(R.string.hint_select_age_months)
        ) { ageMonths ->
            selectedAgeMonths = ageMonths
            //TODO: Remove UNIDIRECTIONAL
            ageMonthsPresenter.displaySelectedItem(ageMonths)
        }
        ageMonthsPresenter.displaySelectedItem(selectedAgeMonths)
    }

    private fun setupSexSpinner() {
        sexPresenter = sexSelectionPresenter(
            speciesId = defaultSpeciesId,
            button = binding.animalSexSpinner,
            hintText = getString(R.string.hint_select_sex)
        ) { item ->
            selectedSex = item
            //TODO: Remove UNIDIRECTIONAL
            sexPresenter.displaySelectedItem(item)
        }
        val defaultSexId = defaultSettings[DefaultSettingsTable.Columns.SEX_ID]!!
        selectedSex = sexRepo.querySex(defaultSexId).also {
            sexPresenter.displaySelectedItem(it)
        }
    }

    private fun setupOwnerSpinner() {
        ownerPresenter = ownerSelectionPresenter(
            button = binding.ownerNameSpinner,
            hintText = getString(R.string.hint_select_owner)
        ) { item ->
            selectedOwner = item
            //TODO: Remove UNIDIRECTIONAL
            ownerPresenter.displaySelectedItem(item)
        }
        //TODO: Remove this !! from defaultOwnerId lookup.
        val defaultOwnerId = defaultSettings[DefaultSettingsTable.Columns.OWNER_CONTACT_ID]!!
        selectedOwner = ownerRepo.queryOwner(defaultOwnerId, Owner.Type.CONTACT.id).also {
            ownerPresenter.displaySelectedItem(it)
        }
    }

    private fun setupIdTypeSpinners() {
        idType1Presenter = idTypeSelectionPresenter(
            button = binding.firstTagTypeSpinner,
            requestKey = REQUEST_SELECT_ID_TYPE_1
        ) { item ->
            selectedIdType1 = item
            //TODO: Remove UNIDIRECTIONAL
            idType1Presenter.displaySelectedItem(item)
        }

        idType2Presenter = optionalIdTypeSelectionPresenter(
            button = binding.secondTagTypeSpinner,
            requestKey = REQUEST_SELECT_ID_TYPE_2
        ) { item ->
            selectedIdType2 = item
            //TODO: Remove UNIDIRECTIONAL
            idType2Presenter.displaySelectedItem(item)
        }

        idType3Presenter = optionalIdTypeSelectionPresenter(
            button = binding.thirdTagTypeSpinner,
            requestKey = REQUEST_SELECT_ID_TYPE_3
        ) { item ->
            selectedIdType3 = item
            //TODO: Remove UNIDIRECTIONAL
            idType3Presenter.displaySelectedItem(item)
        }

        //Read from default settings but defer back to EID, FARM, and PAINT
        //as the original defaults in case, for whatever reason, the DB lookups fail.
        selectedIdType1 = idTypeRepo.queryForIdType(
            defaultSettings[ID_TYPE_ID_PRIMARY] ?: DEFAULT_ID_TYPE_1
        ).also { idType1Presenter.displaySelectedItem(it) }

        selectedIdType2 = idTypeRepo.queryForIdType(
            defaultSettings[ID_TYPE_ID_SECONDARY] ?: DEFAULT_ID_TYPE_2
        ).also { idType2Presenter.displaySelectedItem(it) }

        selectedIdType3 = idTypeRepo.queryForIdType(
            defaultSettings[ID_TYPE_ID_TERTIARY] ?: DEFAULT_ID_TYPE_3
        ).also { idType3Presenter.displaySelectedItem(it) }
    }

    private fun setupTagLocationSpinners() {
        idLocation1Presenter = idLocationSelectionPresenter(
            button = binding.firstTagLocationSpinner,
            requestKey = REQUEST_SELECT_ID_LOCATION_1,
            itemDisplayTextProvider = AbbreviationDisplayTextProvider
        ) { item ->
            selectedIdLocation1 = item
            //TODO: Remove UNIDIRECTIONAL
            idLocation1Presenter.displaySelectedItem(item)
        }
        idLocation2Presenter = optionalIdLocationSelectionPresenter(
            button = binding.secondTagLocationSpinner,
            requestKey = REQUEST_SELECT_ID_LOCATION_2,
            itemDisplayTextProvider = AbbreviationDisplayTextProvider
        ) { item ->
            selectedIdLocation2 = item
            //TODO: Remove UNIDIRECTIONAL
            idLocation2Presenter.displaySelectedItem(item)
        }
        idLocation3Presenter = optionalIdLocationSelectionPresenter(
            button = binding.thirdTagLocationSpinner,
            requestKey = REQUEST_SELECT_ID_LOCATION_3,
            itemDisplayTextProvider = AbbreviationDisplayTextProvider
        ) { item ->
            selectedIdLocation3 = item
            //TODO: Remove UNIDIRECTIONAL
            idLocation3Presenter.displaySelectedItem(item)
        }
    }

    private fun setupTagColorSpinners() {
        idColor1Presenter = idColorSelectionPresenter(
            button = binding.firstTagColorSpinner,
            requestKey = REQUEST_SELECT_ID_COLOR_1,
            itemDisplayTextProvider = AbbreviationDisplayTextProvider
        ) { item ->
            selectedIdColor1 = item
            //TODO: Remove UNIDIRECTIONAL
            idColor1Presenter.displaySelectedItem(item)
        }
        idColor2Presenter = optionalIdColorSelectionPresenter(
            button = binding.secondTagColorSpinner,
            requestKey = REQUEST_SELECT_ID_COLOR_2,
            itemDisplayTextProvider = AbbreviationDisplayTextProvider
        ) { item ->
            selectedIdColor2 = item
            //TODO: Remove UNIDIRECTIONAL
            idColor2Presenter.displaySelectedItem(item)
        }
        idColor3Presenter = optionalIdColorSelectionPresenter(
            button = binding.thirdTagColorSpinner,
            requestKey = REQUEST_SELECT_ID_COLOR_3,
            itemDisplayTextProvider = AbbreviationDisplayTextProvider
        ) { item ->
            selectedIdColor3 = item
            //TODO: Remove UNIDIRECTIONAL
            idColor3Presenter.displaySelectedItem(item)
        }
    }

    private fun preselectIdLocationAndColor() {
        val firstTagType = selectedIdType1?.id ?: DEFAULT_ID_TYPE_1
        val secondTagType = selectedIdType2?.id ?: DEFAULT_ID_TYPE_2
        val thirdTagType = selectedIdType3?.id ?: DEFAULT_ID_TYPE_3
        selectedIdLocation1 = idLocationRepo.queryIdLocation(
            defaultIdLocationFromIdTypeId(defaultSettings, firstTagType)
        ).also { idLocation1Presenter.displaySelectedItem(it) }
        selectedIdLocation2 = idLocationRepo.queryIdLocation(
            defaultIdLocationFromIdTypeId(defaultSettings, secondTagType)
        ).also { idLocation2Presenter.displaySelectedItem(it) }
        selectedIdLocation3 = idLocationRepo.queryIdLocation(
            defaultIdLocationFromIdTypeId(defaultSettings, thirdTagType)
        ).also { idLocation3Presenter.displaySelectedItem(it) }
        selectedIdColor1 = idColorRepo.queryIdColor(
            defaultIdColorFromIdTypeId(defaultSettings, firstTagType)
        ).also { idColor1Presenter.displaySelectedItem(it) }
        selectedIdColor2 = idColorRepo.queryIdColor(
            defaultIdColorFromIdTypeId(defaultSettings, secondTagType)
        ).also { idColor2Presenter.displaySelectedItem(it) }
        selectedIdColor3 = idColorRepo.queryIdColor(
            defaultIdColorFromIdTypeId(defaultSettings, thirdTagType)
        ).also { idColor3Presenter.displaySelectedItem(it) }
    }

    // use EID reader to look up an animal
    private fun gotEID(scannedEID: String) {
        LastEID = scannedEID
        binding.firstNewTagNumber.setText(scannedEID)
        binding.inputAnimalName.setText(scannedEID.substring(16 - 5))
        Log.i("in gotEID ", "with LastEID of $LastEID")
    }

    private fun updateClearDataButton() {
        binding.buttonPanelTop.clearDataButton.isEnabled =
            binding.inputAnimalName.text.isNotBlank() ||
            binding.firstNewTagNumber.text.isNotBlank() ||
            binding.secondNewTagNumber.text.isNotBlank() ||
            binding.thirdNewTagNumber.text.isNotBlank()
    }

    private fun updateDatabase() {

        val animalName = binding.inputAnimalName.text.toString()
        val capturedEID = LastEID

        //Can't proceed if basic information is not filled out.
        if (animalName.isBlank() || selectedBreed == null || selectedSex == null || selectedOwner == null) {
            return
        }

        val firstTagNumber = binding.firstNewTagNumber.text.toString()
            .takeIf { it.isNotBlank() }
        val firstTagTypeId = selectedIdType1?.id
        val firstTagColorId = selectedIdColor1?.id
        val firstTagLocationId = selectedIdLocation1?.id

        if (firstTagNumber == null || firstTagTypeId == null || firstTagColorId == null || firstTagLocationId == null) {
            showIdEntryIsRequiredError()
            return
        }

        val secondTagNumber = binding.secondNewTagNumber.text.toString()
            .takeIf { it.isNotBlank() }
        val secondTagTypeId = selectedIdType2?.id
        val secondTagColorId = selectedIdColor2?.id
        val secondTagLocationId = selectedIdLocation2?.id

        val hasSecondId = secondTagNumber != null &&
                secondTagTypeId != null &&
                secondTagColorId != null &&
                secondTagLocationId != null

        val hasNoSecondId = secondTagNumber == null &&
                secondTagTypeId == null &&
                secondTagColorId == null &&
                secondTagLocationId == null

        if (!hasSecondId && !hasNoSecondId) {
            showPartialIdEntryError()
            return
        }

        val thirdTagNumber = binding.thirdNewTagNumber.text.toString()
            .takeIf { it.isNotBlank() }
        val thirdTagTypeId = selectedIdType3?.id
        val thirdTagColorId = selectedIdColor3?.id
        val thirdTagLocationId = selectedIdLocation3?.id

        val hasThirdId = thirdTagNumber != null &&
                thirdTagTypeId != null &&
                thirdTagColorId != null &&
                thirdTagLocationId != null

        val hasNoThirdId = thirdTagNumber == null &&
                thirdTagTypeId == null &&
                thirdTagColorId == null &&
                thirdTagLocationId == null

        if (!hasThirdId && !hasNoThirdId) {
            showPartialIdEntryError()
            return
        }

        Log.i("SimpleAdd", " ready to start the updateDatabase in SimpleAddAnimal code")

        val tagCountryCode = capturedEID?.substring(0, 3)
        var firstTagOfficialId = 0
        val secondTagOfficialId = 0
        val thirdTagOfficialId = 0
        Log.i("SimpleAdd", " tag_country_code is $tagCountryCode")
        if (tagCountryCode == "840") { // USA code
            firstTagOfficialId = 1
            Log.i("SimpleAdd", " 840 official_id $firstTagOfficialId")
        }
        if (tagCountryCode == "124") { // Canada code
            firstTagOfficialId = 1
            Log.i("SimpleAdd", " 124 official_id $firstTagOfficialId")
        }
        if (tagCountryCode == "484") { // Mexico code
            firstTagOfficialId = 1
            Log.i("SimpleAdd", " 484 official_id $firstTagOfficialId")
        }
        if (tagCountryCode == "826") { // UK code
            firstTagOfficialId = 1
            Log.i("SimpleAdd", " 826 official_id $firstTagOfficialId")
        }
        if (tagCountryCode == "756") { // Switzerland code
            firstTagOfficialId = 1
            Log.i("SimpleAdd", " 756 official_id $firstTagOfficialId")
        }
        //todo get these from defaults not hard coded

        val birthTime = "08:00:00"
        val weanedDate = "0"
        val deathDate = "0"
        val alert = ""
        val birthWeight = "0"
        val inbreeding = "0"
        val birthWeightIdUnitsId = "0"
        val idBirthTypeId = 42 //TODO: from defaults
        val rearType = 42 //TODO: from defaults
        val idDeathReasonId = "0" //TODO: from defaults
        val sireId = 608 // Hard coded for unknown animal in all Customer DBs except us and ABWMSA
        val damId = 608 // Hard coded for unknown animal in all Customer DBs except us and ABWMSA
        val fosterDamId = 0
        val surrogateDamId = 0
        val handReared = "0"
        val birthOrder = 0

        //TODO: Add spinners for these fields.
        //TODO: Resolve !! required for defaultSettings lookups
        var idBreederIdContactId =
            defaultSettings[DefaultSettingsTable.Columns.BREEDER_CONTACT_ID]!!
        val idManagementGroupId =
            0 //management group table. none defined at present. DB static data updates to come.
        val idBreederIdPremiseId =
            defaultSettings[DefaultSettingsTable.Columns.BREEDER_PREMISE_ID]!!
        val idOwnerIdPremiseId =
            defaultSettings[DefaultSettingsTable.Columns.OWNER_PREMISE_ID]!!
        val ownerIdPremiseId = defaultSettings[DefaultSettingsTable.Columns.OWNER_PREMISE_ID]!!
        val myToday = Utilities.TodayIs()
        var myTime = Utilities.TimeIs()
        val today = Date()

        if (secondTagNumber == null) {
            Log.i("update DB ", "no second tag listed ")
        } else {
            Log.i("update DB ", "the second tag type is $secondTagTypeId")
            Log.i("update DB ", "the second tag location is $secondTagLocationId")
            Log.i("update DB ", "the second tag color is $secondTagColorId")
            Log.i("update db ", "second tag is $secondTagNumber")
            if (secondTagTypeId == IdType.ID_TYPE_ID_TRICH) {
                Log.i("update db ", "Trich tag $secondTagNumber")
                val trichTagNum = secondTagNumber.toInt() + 1
                Log.i("update db ", "next trich tag is $trichTagNum")
                val cmd = String.format(
                    "update animaltrakker_default_settings_table set trich_tag_next_tag_number = %s",
                    trichTagNum
                )
                Log.i("update db ", "cmd is $cmd")
                dbh.exec(cmd)
                Log.i("update db ", "after update next trich tag to use ")
            }
        }

        if (thirdTagNumber == null) {
            Log.i("update DB ", "no third tag listed ")
        } else {
            Log.i("update DB ", "the tag type is $thirdTagTypeId")
            Log.i("update DB ", "the tag location is $thirdTagLocationId")
            Log.i("add a bull ", "the tag color is $thirdTagColorId")
            Log.i("update db ", "third tag is $thirdTagNumber")
        }
        Log.i("updatedb", " the first_tag_official_id flag is $firstTagOfficialId")
        val ownerIdContactId = selectedOwner!!.id
        //       owner_id_contactid =Integer.parseInt(String.valueOf(possible_owners_id.get(owner_id_contactid)));
        Log.i("SimpleAdd", " the owner id is $ownerIdContactId")
        idBreederIdContactId = ownerIdContactId
        val currentBreedId = selectedBreed!!.id
        Log.i("add animal ", "the breed is $currentBreedId")

        //todo may need to put this back to integers if the string conversions fail
//        if (first_tag_type_id == 0 || Integer.parseInt(first_tag_location) == 0 || Integer.parseInt(first_tag_color) == 0
//                || owner_id_contactid == 0 || current_breed_id == 0 ||
//                current_age_month == 0 || current_age_year == 0) {
// todo need to figure out how to identify on the screen which fields are required
//            Missing data so  display an alert
//            AlertDialog.Builder builder = new AlertDialog.Builder(this);
//            builder.setMessage(R.string.fill_fields)
//                    .setTitle(R.string.fill_fields);
//            builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
//                public void onClick(DialogInterface dialog, int idx) {
//                    // User clicked OK button
//                }
//            });
//            AlertDialog dialog = builder.create();
//            dialog.show();
//        } else {

        val animalyear = selectedAgeYears
        val animalmonth = selectedAgeMonths
        val calendar = Calendar.getInstance()
        calendar.time = today

        calendar.add(Calendar.YEAR, -animalyear)
        calendar.add(Calendar.MONTH, -animalmonth)
        calendar.time
        Log.i("add animal", " test birth date is " + calendar.time)
        val sdf = SimpleDateFormat("yyyy-MM-")
        val currentBirthDate = sdf.format(calendar.time) + "01"
        Log.i("add animal", " test birth date is $currentBirthDate")


//            Log.i("sex default is  ", " is " + animaltrakker_defaults.get(18));
//            default_sex = String.valueOf(animaltrakker_defaults.get(18));
        myTime = Utilities.TimeIs()
        val created = "$myToday $myTime"
        val modified = "$myToday $myTime"
        val currentSexId = selectedSex!!.id
        Log.i("add animal ", "the sex is $currentSexId")
        var cmd = String.format(
            "INSERT INTO animal_table " +
                    "(animal_name, id_sexid, birth_date, birth_time, id_birthtypeid, birth_weight, birth_weight_id_unitsid, " +
                    "birth_order, rear_type, weaned_date, death_date, id_deathreasonid, sire_id, dam_id," +
                    "foster_dam_id, surrogate_dam_id, hand_reared, id_managementgroupid, alert, created, modified) values " +
                    "('%s', '%s', '%s', '%s', '%s', %s, %s, %s, '%s','%s', %s, %s, %s, %s, %s, %s, %s, '%s', '%s', '%s', '%s')",
            animalName,
            currentSexId,
            currentBirthDate,
            birthTime,
            idBirthTypeId,
            birthWeight,
            birthWeightIdUnitsId,
            birthOrder,
            rearType,
            weanedDate,
            deathDate,
            idDeathReasonId,
            sireId,
            damId,
            fosterDamId,
            surrogateDamId,
            handReared,
            idManagementGroupId,
            alert,
            created,
            modified
        )
        Log.i("update db ", "cmd is $cmd")
        dbh.exec(cmd)
        Log.i("update db ", "after insert ")
        //	We need to get the id_animalid of this animal for use in the id, ownership and location records
        cmd = String.format("select last_insert_rowid()")
        dbh.exec(cmd)
        dbh.moveToFirstRecord()
        val thisAnimalId = dbh.getInt(0)
        Log.i("update db ", "the id_animalid is $thisAnimalId")

        //  Now go add a id record for the tag we got
        cmd = String.format(
            "INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                    ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                    ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified)" +
                    " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')",
            thisAnimalId,
            firstTagTypeId,
            firstTagColorId,
            firstTagColorId,
            firstTagLocationId,
            myToday,
            myTime,
            "",
            "",
            firstTagNumber,
            "",
            firstTagOfficialId,
            "",
            created,
            modified
        )
        Log.i("update db ", "cmd is $cmd")
        dbh.exec(cmd)
        Log.i("update db ", " after insert EID tag info ")
        if (secondTagNumber == null) {
            Log.i("update db ", "no second tag entered ")
        } else {
            Log.i("update db ", "second tag is $secondTagNumber")
            cmd = String.format(
                "INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                        ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                        ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified )" +
                        " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')",
                thisAnimalId,
                secondTagTypeId,
                secondTagColorId,
                secondTagColorId,
                secondTagLocationId,
                myToday,
                myTime,
                "",
                "",
                secondTagNumber,
                "",
                secondTagOfficialId,
                "",
                created,
                modified
            )
            Log.i("update db ", "cmd is $cmd")
            dbh.exec(cmd)
            Log.i("update db ", " after insert second tag info ")
        }
        //
        if (thirdTagNumber == null) {
            Log.i("update db ", "no third tag entered ")
        } else {
            Log.i("update db ", "third tag is $thirdTagNumber")
            cmd = String.format(
                "INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                        ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                        ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified )" +
                        " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')",
                thisAnimalId,
                thirdTagTypeId,
                thirdTagColorId,
                thirdTagColorId,
                thirdTagLocationId,
                myToday,
                myTime,
                "",
                "",
                thirdTagNumber,
                "",
                thirdTagOfficialId,
                "",
                created,
                modified
            )
            Log.i("update db ", "cmd is $cmd")
            dbh.exec(cmd)
            Log.i("update db ", " after insert third tag info ")
        }
        //  todo This makes the assumptions that on a new animal the selected owner is the breeder
        //  TODO This is in a table -> and that the reason for transfer is Natural Addition
        cmd = String.format(
            "INSERT INTO animal_ownership_history_table (id_animalid, transfer_date, from_id_contactid" +
                    ", to_id_contactid, from_id_companyid, to_id_companyid, id_transferreasonid, sell_price, sell_price_id_unitsid, created, modified) " +
                    " values ( %s, '%s', %s, %s, %s, %s, %s, %s, %s, '%s', '%s') ",
            thisAnimalId,
            currentBirthDate,
            0,
            ownerIdContactId,
            0,
            0,
            4,
            0.0f,
            8,
            created,
            modified
        )
        Log.i("update db ", "cmd is $cmd")
        dbh.exec(cmd)
        Log.i("update db ", " after insert ownership history ")
        cmd = String.format(
            "INSERT INTO animal_location_history_table (id_animalid, movement_date, from_id_premiseid" +
                    ", to_id_premiseid, created, modified) " +
                    " values ( %s, '%s', '%s', %s, '%s', '%s') ",
            thisAnimalId,
            currentBirthDate,
            0,
            ownerIdPremiseId,
            created,
            modified
        )
        Log.i("update db ", "cmd is $cmd")
        dbh.exec(cmd)
        Log.i("update db ", " after insert location history ")
        //  TODO (Post-Wool-Growers) this is currently a single breed. Structure in database in place to handle breed percentages but not implemented yet
        cmd = String.format(
            "INSERT INTO animal_breed_table (id_animalid, id_breedid, breed_percentage, created, modified) " +
                    " values ( %s, %s, %s, '%s','%s') ",
            thisAnimalId,
            currentBreedId,
            100.0f,
            created,
            modified
        )
        Log.i("update db ", "cmd is $cmd")
        dbh.exec(cmd)
        Log.i("update db ", " after insert breed ")
        //        }
//        clearBtn(v);
    }

    private fun showIdEntryIsRequiredError() {
        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_title_id_entry_required_error)
            .setMessage(R.string.dialog_message_id_entry_entry_required_error)
            .setPositiveButton(R.string.ok) { _, _ -> /*NO-OP*/ }
            .create()
            .show()
    }

    private fun showPartialIdEntryError() {
        AlertDialog.Builder(this)
            .setTitle(R.string.dialog_title_partial_tag_entry_error)
            .setMessage(R.string.dialog_message_partial_tag_entry_error)
            .setPositiveButton(R.string.ok) { _, _ -> /*NO-OP*/ }
            .create()
            .show()
    }

    //  user clicked 'Scan' button
    private fun scanEid() {
        // Here is where I need to get a tag scanned and put the data into the variable LastEID
        //clearBtn(v);
        // TODO: verify that EID is always going to be selection 1 might change based on display order
        selectedIdType1 = idTypeRepo.queryForIdType(IdType.ID_TYPE_ID_EID)
        idType1Presenter.displaySelectedItem(selectedIdType1)
        if (mService != null) {
            try {
                //Start eidService sending tags
                val msg = Message.obtain(null, EIDReaderService.MSG_SEND_ME_TAGS)
                msg.replyTo = mMessenger
                mService!!.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    private fun checkRequiredPermissions(): Boolean {
        if (!areFulfilled(this)) {
            MainActivity.returnFrom(this)
            return false
        }
        return true
    }

    private fun onBluetoothActivationChanged() {
        checkRequiredPermissions()
    }

    private fun updateEidServiceConnectionStatus(eidReaderState: String) {
        eidReaderStatePresenter.updateReaderState(eidReaderState)
    }

    private fun CheckIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
        Log.i("SimpleAdd", "At eid isRunning?.")
        if (EIDReaderService.isRunning()) {
//			Log.i("SimpleAdd", " eidService is running");
            doBindEidService()
        } else {
//			Log.i("SimpleAdd", " eidService is not running, start it");
            startService(Intent(this@SimpleAddAnimalActivity, EIDReaderService::class.java))
            doBindEidService()
        }
    }

    //  Bind services, should be one set of bind & unbind methods for eid, scale and baacode
    //  First is the eid service bind
    private fun doBindEidService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("SimpleAdd", "At doBind1.");
        bindService(Intent(this, EIDReaderService::class.java), mConnection, BIND_AUTO_CREATE)
        //		Log.i("SimpleAdd", "At doBind2.");
        mIsBound = true
        mService?.let { service ->
//			Log.i("SimpleAdd", "At doBind3.");
            try {
                //Request status update
                var msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_STATUS, 0, 0)
                msg.replyTo = mMessenger
                service.send(msg)
                //				Log.i("SimpleAdd", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_LOG_FULL, 0, 0)
                service.send(msg)
            } catch (e: RemoteException) {
                //NO-OP
            }
        }
        //		Log.i("Breeding", "At doBind5.");
    }

    //     Next the unbind eid servides
    private fun doUnbindEidService() {
//		Log.i("SimpleAdd", "At DoUnbindservice");
        mService?.let { service ->
            try {
                //Stop eidService from sending tags
                val msg = Message.obtain(null, EIDReaderService.MSG_NO_TAGS_PLEASE)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsBound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            mService?.let { service ->
                try {
                    val msg = Message.obtain(null, EIDReaderService.MSG_UNREGISTER_CLIENT)
                    msg.replyTo = mMessenger
                    service.send(msg)
                } catch (e: RemoteException) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mConnection)
            mIsBound = false
        }
    }

    private inner class IncomingHandler(looper: Looper) : Handler(looper) {
        override fun handleMessage(msg: Message) {
            val bundle = msg.data
            when (msg.what) {
                EIDReaderService.MSG_UPDATE_STATUS -> {
                    val state: String = bundle.getString("stat", EIDReaderService.STATE_STRING_NONE)
                    updateEidServiceConnectionStatus(state)
                }

                EIDReaderService.MSG_NEW_EID_FOUND -> {
                    val scannedEID = bundle.getString("info1")
                    if (scannedEID != null) {
                        gotEID(scannedEID)
                    }
                    //We have a good whole EID number
                }

                EIDReaderService.MSG_UPDATE_LOG_APPEND -> {}
                EIDReaderService.MSG_UPDATE_LOG_FULL -> {}
                EIDReaderService.MSG_THREAD_SUICIDE -> {
                    //				    Log.i("BullTest", "Service informed Activity of Suicide.");
                    doUnbindEidService()
                    stopService(Intent(this@SimpleAddAnimalActivity, EIDReaderService::class.java))
                }

                else -> super.handleMessage(msg)
            }
        }
    }

    private inner class EidServiceConnection : ServiceConnection {
        override fun onServiceConnected(className: ComponentName, service: IBinder) {
            mService = Messenger(service)
            try {
                //Register client with service
                val msg = Message.obtain(null, EIDReaderService.MSG_REGISTER_CLIENT)
                msg.replyTo = mMessenger
                mService?.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }

        //  *** This is the eid service disconnection
        override fun onServiceDisconnected(className: ComponentName) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            Log.i("SimpleAdd", "At eid Service Disconnected.")
            mService = null
        }
    }

    companion object {
        private const val DEFAULT_ID_TYPE_1 = IdType.ID_TYPE_ID_EID
        private const val DEFAULT_ID_TYPE_2 = IdType.ID_TYPE_ID_FARM
        private const val DEFAULT_ID_TYPE_3 = IdType.ID_TYPE_ID_PAINT

        private const val REQUEST_SELECT_ID_TYPE_1 = "REQUEST_SELECT_TAG_TYPE_1"
        private const val REQUEST_SELECT_ID_TYPE_2 = "REQUEST_SELECT_TAG_TYPE_2"
        private const val REQUEST_SELECT_ID_TYPE_3 = "REQUEST_SELECT_TAG_TYPE_3"
        private const val REQUEST_SELECT_ID_LOCATION_1 = "REQUEST_SELECT_ID_LOCATION_1"
        private const val REQUEST_SELECT_ID_LOCATION_2 = "REQUEST_SELECT_ID_LOCATION_2"
        private const val REQUEST_SELECT_ID_LOCATION_3 = "REQUEST_SELECT_ID_LOCATION_3"
        private const val REQUEST_SELECT_ID_COLOR_1 = "REQUEST_SELECT_ID_COLOR_1"
        private const val REQUEST_SELECT_ID_COLOR_2 = "REQUEST_SELECT_ID_COLOR_2"
        private const val REQUEST_SELECT_ID_COLOR_3 = "REQUEST_SELECT_ID_COLOR_3"
    }
}
