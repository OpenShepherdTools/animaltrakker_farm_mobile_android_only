package com.weyr_associates.animaltrakkerfarmmobile;


import static com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.Columns.EID_TYPE_ID_PRIMARY;
import static com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.Columns.EID_TYPE_ID_SECONDARY;
import static com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.Columns.EID_TYPE_ID_TERTIARY;

import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.graphics.LightingColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.StringDef;
import androidx.appcompat.app.AppCompatActivity;

import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.SelectItem;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectAgeMonthsDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectAgeYearsDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectBreedDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectIdColorDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectIdLocationDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectIdTypeDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectOwnerDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectSexDialogFragment;
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable;
import com.weyr_associates.animaltrakkerfarmmobile.databinding.SimpleAddAnimalBinding;
import com.weyr_associates.animaltrakkerfarmmobile.main.MainActivity;
import com.weyr_associates.animaltrakkerfarmmobile.model.Breed;
import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor;
import com.weyr_associates.animaltrakkerfarmmobile.model.IdLocation;
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType;
import com.weyr_associates.animaltrakkerfarmmobile.model.Owner;
import com.weyr_associates.animaltrakkerfarmmobile.model.Sex;
import com.weyr_associates.animaltrakkerfarmmobile.repository.BreedRepository;
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdColorRepository;
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdLocationRepository;
import com.weyr_associates.animaltrakkerfarmmobile.repository.IdTypeRepository;
import com.weyr_associates.animaltrakkerfarmmobile.repository.OwnerRepository;
import com.weyr_associates.animaltrakkerfarmmobile.repository.SexRepository;
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.BreedRepositoryImpl;
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdColorRepositoryImpl;
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdLocationRepositoryImpl;
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.IdTypeRepositoryImpl;
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.OwnerRepositoryImpl;
import com.weyr_associates.animaltrakkerfarmmobile.repository.database.SexRepositoryImpl;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

import kotlin.Unit;

//TODO: Move data aggregation and submission to a view model and a background thread/coroutine.

public class SimpleAddAnimal extends AppCompatActivity {

    private static final int DEFAULT_ID_TYPE_1 = IdType.ID_TYPE_ID_EID;
    private static final int DEFAULT_ID_TYPE_2 = IdType.ID_TYPE_ID_FARM;
    private static final int DEFAULT_ID_TYPE_3 = IdType.ID_TYPE_ID_PAINT;

    private static final String REQUEST_SELECT_BREED = "REQUEST_SELECT_BREED";
    private static final String REQUEST_SELECT_AGE_YEARS = "REQUEST_SELECT_AGE_YEARS";
    private static final String REQUEST_SELECT_AGE_MONTHS = "REQUEST_SELECT_AGE_MONTHS";
    private static final String REQUEST_SELECT_SEX = "REQUEST_SELECT_SEX";
    private static final String REQUEST_SELECT_OWNER = "REQUEST_SELECT_OWNER";
    private static final String REQUEST_SELECT_ID_TYPE_1 = "REQUEST_SELECT_TAG_TYPE_1";
    private static final String REQUEST_SELECT_ID_TYPE_2 = "REQUEST_SELECT_TAG_TYPE_2";
    private static final String REQUEST_SELECT_ID_TYPE_3 = "REQUEST_SELECT_TAG_TYPE_3";

    @StringDef({
        REQUEST_SELECT_ID_TYPE_1,
        REQUEST_SELECT_ID_TYPE_2,
        REQUEST_SELECT_ID_TYPE_3
    })
    private @interface IdTypeRequestKey {}

    private static final String REQUEST_SELECT_ID_LOCATION_1 = "REQUEST_SELECT_ID_LOCATION_1";
    private static final String REQUEST_SELECT_ID_LOCATION_2 = "REQUEST_SELECT_ID_LOCATION_2";
    private static final String REQUEST_SELECT_ID_LOCATION_3 = "REQUEST_SELECT_ID_LOCATION_3";

    @StringDef({
        REQUEST_SELECT_ID_LOCATION_1,
        REQUEST_SELECT_ID_LOCATION_2,
        REQUEST_SELECT_ID_LOCATION_3
    })
    private @interface IdLocationRequestKey {}

    private static final String REQUEST_SELECT_ID_COLOR_1 = "REQUEST_SELECT_ID_COLOR_1";
    private static final String REQUEST_SELECT_ID_COLOR_2 = "REQUEST_SELECT_ID_COLOR_2";
    private static final String REQUEST_SELECT_ID_COLOR_3 = "REQUEST_SELECT_ID_COLOR_3";

    @StringDef({
        REQUEST_SELECT_ID_COLOR_1,
        REQUEST_SELECT_ID_COLOR_2,
        REQUEST_SELECT_ID_COLOR_3,
    })
    private @interface IdColorRequestKey {}

    private static final String TAG_FRAGMENT_SELECT_BREED = "TAG_FRAGMENT_SELECT_BREED";
    private static final String TAG_FRAGMENT_SELECT_SEX = "TAG_FRAGMENT_SELECT_SEX";
    private static final String TAG_FRAGMENT_SELECT_OWNER = "TAG_FRAGMENT_SELECT_OWNER";
    private static final String TAG_FRAGMENT_SELECT_ID_TYPE = "TAG_FRAGMENT_SELECT_ID_TYPE";
    private static final String TAG_FRAGMENT_SELECT_ID_LOCATION = "TAG_FRAGMENT_SELECT_ID_LOCATION";
    private static final String TAG_FRAGMENT_SELECT_ID_COLOR = "TAG_FRAGMENT_SELECT_ID_COLOR";
    private static final String TAG_FRAGMENT_SELECT_AGE_YEARS = "TAG_FRAGMENT_SELECT_AGE_YEARS";
    private static final String TAG_FRAGMENT_SELECT_AGE_MONTHS = "TAG_FRAGMENT_SELECT_AGE_MONTHS";

    private static final LightingColorFilter STATUS_FILTER_OK = new LightingColorFilter(0x0000FF00, 0xFF9CFF99);
    private static final LightingColorFilter STATUS_FILTER_ERR = new LightingColorFilter(0xFF000000, 0xFFFF919C);

    private SimpleAddAnimalBinding binding;

    private DatabaseHandler dbh;
    private BreedRepository breedRepo;
    private SexRepository sexRepo;
    private OwnerRepository ownerRepo;

    private IdTypeRepository idTypeRepo;
    private IdColorRepository idColorRepo;
    private IdLocationRepository idLocationRepo;

    private Breed selectedBreed;
    private int selectedAgeYears = 0;
    private int selectedAgeMonths = 0;
    private Sex selectedSex;
    private Owner selectedOwner;

    private IdType selectedIdType1;
    private IdColor selectedIdColor1;
    private IdLocation selectedIdLocation1;

    private IdType selectedIdType2;
    private IdColor selectedIdColor2;
    private IdLocation selectedIdLocation2;

    private IdType selectedIdType3;
    private IdColor selectedIdColor3;
    private IdLocation selectedIdLocation3;

    public int defaultSpeciesId;

    public Map<String,Integer> defaultSettings;

    Messenger mService = null;
    boolean mIsBound;

    final Messenger mMessenger = new Messenger(new IncomingHandler(Looper.getMainLooper()));

    public String LastEID;

    private final BluetoothWatcher bluetoothWatcher = new BluetoothWatcher(this);
    private final ServiceConnection mConnection = new EidServiceConnection();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = SimpleAddAnimalBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbh = DatabaseHandler.create(this);
        breedRepo = new BreedRepositoryImpl(dbh);
        sexRepo = new SexRepositoryImpl(dbh);
        ownerRepo = new OwnerRepositoryImpl(dbh);
        idTypeRepo = new IdTypeRepositoryImpl(dbh);
        idColorRepo = new IdColorRepositoryImpl(dbh);
        idLocationRepo = new IdLocationRepositoryImpl(dbh);

        // Get the defaults and fill the defaults list for use later.
        defaultSettings = DefaultSettingsTable.readAsMapFrom(dbh);
        ////////////////////////////////////
        CheckIfServiceIsRunning();
        Log.i("SimpleAdd", "back from isRunning");
        ////////////////////////////////////
        defaultSpeciesId = defaultSettings.get(DefaultSettingsTable.Columns.SPECIES_ID);
        setupBreedSpinner();
        setupAgeSpinners();
        setupSexSpinner();
        setupOwnerSpinner();
        setupIdTypeSpinners();
        setupTagLocationSpinners();
        setupTagColorSpinners();
        preselectIdLocationAndColor();

        registerFragmentResultListeners();

        Log.i("add animal", " at the end of the on create class");
        applyStatusColorFilter(binding.btnUpdateDatabase, true);
        binding.btnUpdateDatabase.setOnClickListener(view -> updateDatabase());

        //	make the scan eid button red
        applyStatusColorFilter(binding.btnScanEid, false);
        binding.btnScanEid.setOnClickListener(view -> scanEid());

        bluetoothWatcher.setOnActivationChanged(enabled -> {
            onBluetoothActivationChanged();
            return Unit.INSTANCE;
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        Log.i("SimpleAdd", " OnResume");
        if (checkRequiredPermissions()) {
            CheckIfServiceIsRunning();
            Log.i("SimpleAdd", " OnResume after Check ");
        }
        bluetoothWatcher.startWatching();
    }

    @Override
    protected void onPause() {
        super.onPause();
        bluetoothWatcher.stopWatching();
    }

    private void setupBreedSpinner() {
        int defaultBreedId = defaultSettings.get(DefaultSettingsTable.Columns.BREED_ID);
        selectedBreed = breedRepo.queryBreed(defaultBreedId);
        binding.animalBreedSpinner.setOnClickListener(view -> openBreedSelection());
        updateBreedSpinnerDisplay();
    }

    private void setupAgeSpinners() {
        binding.ageYearSpinner.setOnClickListener(view -> openAgeYearsSelection());
        binding.ageMonthSpinner.setOnClickListener(view -> openAgeMonthsSelection());
        updateAgeSpinnerDisplay();
    }

    private void setupSexSpinner() {
        int defaultSexId = defaultSettings.get(DefaultSettingsTable.Columns.SEX_ID);
        selectedSex = sexRepo.querySex(defaultSexId);
        binding.animalSexSpinner.setOnClickListener(view -> openSexSelection());
        updateSexSpinnerDisplay();
    }

    private void setupOwnerSpinner() {
        int defaultOwnerId = defaultSettings.get(DefaultSettingsTable.Columns.OWNER_CONTACT_ID);
        selectedOwner = ownerRepo.queryOwner(defaultOwnerId, Owner.Type.CONTACT.getId());
        binding.ownerNameSpinner.setOnClickListener(view -> openOwnerSelection());
        updateOwnerSpinnerDisplay();
    }

    private void setupIdTypeSpinners() {

        //Read from default settings but defer back to EID, FARM, and PAINT
        //as the original defaults in case, for whatever reason, the DB lookups fail.
        selectedIdType1 = idTypeRepo.queryForIdType(
            Coalesce.value(defaultSettings.get(EID_TYPE_ID_PRIMARY), DEFAULT_ID_TYPE_1)
        );
        selectedIdType2 = idTypeRepo.queryForIdType(
            Coalesce.value(defaultSettings.get(EID_TYPE_ID_SECONDARY), IdType.ID_TYPE_ID_FARM)
        );
        selectedIdType3 = idTypeRepo.queryForIdType(
            Coalesce.value(defaultSettings.get(EID_TYPE_ID_TERTIARY), IdType.ID_TYPE_ID_PAINT)
        );

        binding.firstTagTypeSpinner.setOnClickListener(view ->
                openIdTypeSelection(REQUEST_SELECT_ID_TYPE_1));
        binding.secondTagTypeSpinner.setOnClickListener(view ->
                openIdTypeSelection(REQUEST_SELECT_ID_TYPE_2));
        binding.thirdTagTypeSpinner.setOnClickListener(view ->
                openIdTypeSelection(REQUEST_SELECT_ID_TYPE_3));

        updateIdTypeSpinnerDisplays();
    }

    private void setupTagLocationSpinners() {
        binding.firstTagLocationSpinner.setOnClickListener(view ->
                openIdLocationSelection(REQUEST_SELECT_ID_LOCATION_1));
        binding.secondTagLocationSpinner.setOnClickListener(view ->
                openIdLocationSelection(REQUEST_SELECT_ID_LOCATION_2));
        binding.thirdTagLocationSpinner.setOnClickListener(view ->
                openIdLocationSelection(REQUEST_SELECT_ID_LOCATION_3));
    }

    private void setupTagColorSpinners() {
        binding.firstTagColorSpinner.setOnClickListener(view ->
                openIdColorSelection(REQUEST_SELECT_ID_COLOR_1));
        binding.secondTagColorSpinner.setOnClickListener(view ->
                openIdColorSelection(REQUEST_SELECT_ID_COLOR_2));
        binding.thirdTagColorSpinner.setOnClickListener(view ->
                openIdColorSelection(REQUEST_SELECT_ID_COLOR_3));
    }

    private void preselectIdLocationAndColor() {

        int first_tag_type = (selectedIdType1 != null) ? selectedIdType1.getId() : DEFAULT_ID_TYPE_1;
        int second_tag_type = (selectedIdType2 != null) ? selectedIdType2.getId() : DEFAULT_ID_TYPE_2;
        int third_tag_type = (selectedIdType3 != null) ? selectedIdType3.getId() : DEFAULT_ID_TYPE_3;

        selectedIdLocation1 = idLocationRepo.queryIdLocation(
                DefaultSettingsTable.defaultIdLocationFromIdTypeId(defaultSettings, first_tag_type));
        selectedIdLocation2 = idLocationRepo.queryIdLocation(
                DefaultSettingsTable.defaultIdLocationFromIdTypeId(defaultSettings, second_tag_type));
        selectedIdLocation3 = idLocationRepo.queryIdLocation(
                DefaultSettingsTable.defaultIdLocationFromIdTypeId(defaultSettings, third_tag_type));

        selectedIdColor1 = idColorRepo.queryIdColor(
                DefaultSettingsTable.defaultIdColorFromIdTypeId(defaultSettings, first_tag_type));
        selectedIdColor2 = idColorRepo.queryIdColor(
                DefaultSettingsTable.defaultIdColorFromIdTypeId(defaultSettings, second_tag_type));
        selectedIdColor3 = idColorRepo.queryIdColor(
                DefaultSettingsTable.defaultIdColorFromIdTypeId(defaultSettings, third_tag_type));

        updateIdLocationSpinnerDisplays();
        updateIdColorSpinnerDisplays();
    }

    // use EID reader to look up an animal
    private void gotEID() {
        //	make the scan eid button red
        applyStatusColorFilter(binding.btnScanEid, false);
        binding.firstNewTagNumber.setText(LastEID);
        Log.i("in gotEID ", "with LastEID of " + LastEID);
    }

    private void updateDatabase() {

        //Can't proceed if basic information is not filled out.
        if (selectedBreed == null || selectedSex == null || selectedOwner == null) {
            return;
        }

        //Can't proceed it there isn't at least one id setup.
        if (selectedIdType1 == null || selectedIdLocation1 == null || selectedIdColor1 == null) {
            return;
        }

        Log.i("SimpleAdd", " ready to start the updateDatabase in SimpleAddAnimal code");
        applyStatusColorFilter(binding.btnUpdateDatabase, false);
        binding.btnUpdateDatabase.setEnabled(false);

        //TODO: Is scanning for an EID required?  No, not required.
        String tag_country_code = LastEID.substring(0, 3);

        int first_tag_official_id = 0;
        int second_tag_official_id = 0;
        int third_tag_official_id = 0;

        Log.i("SimpleAdd", " tag_country_code is " + tag_country_code);
        if (tag_country_code.equals("840")) { // USA code
            first_tag_official_id = 1;
            Log.i("SimpleAdd", " 840 official_id " + first_tag_official_id);
        }
        if (tag_country_code.equals("124")) { // Canada code
            first_tag_official_id = 1;
            Log.i("SimpleAdd", " 124 official_id " + first_tag_official_id);
        }
        if (tag_country_code.equals("484")) { // Mexico code
            first_tag_official_id = 1;
            Log.i("SimpleAdd", " 484 official_id " + first_tag_official_id);
        }
        if (tag_country_code.equals("826")) { // UK code
            first_tag_official_id = 1;
            Log.i("SimpleAdd", " 826 official_id " + first_tag_official_id);
        }
        if (tag_country_code.equals("756")) { // Switzerland code
            first_tag_official_id = 1;
            Log.i("SimpleAdd", " 756 official_id " + first_tag_official_id);
        }
        //todo get these from defaults not hard coded

        //TODO animal name add a text field.
        String animal_name = LastEID.substring(16 - 5); // last 5 digits of previous EID tag
        String birth_time = "08:00:00";
        String weaned_date = "0";
        String death_date = "0";
        String alert = "";
        String birth_weight = "0";
        String inbreeding = "0";
        String birth_weight_id_unitsid = "0";
        int id_birthtypeid = 42; //TODO: from defaults
        int rear_type = 42; //TODO: from defaults
        String id_deathreasonid = "0"; //TODO: from defaults
        int sire_id = 608; // Hard coded for unknown animal in all Customer DBs except us and ABWMSA
        int dam_id = 608; // Hard coded for unknown animal in all Customer DBs except us and ABWMSA
        int foster_dam_id = 0;
        int surrogate_dam_id = 0;
        String hand_reared = "0";
        int birth_order = 0;

        //TODO: Add spinners for these fields.
        int id_breeder_id_contactid = defaultSettings.get(DefaultSettingsTable.Columns.BREEDER_CONTACT_ID);
        int id_managementgroupid = 0; //management group table. none defined at present. DB static data updates to come.
        int id_breeder_id_premiseid = defaultSettings.get(DefaultSettingsTable.Columns.BREEDER_PREMISE_ID);
        int id_owner_id_premiseid = defaultSettings.get(DefaultSettingsTable.Columns.OWNER_PREMISE_ID);
        int owner_id_premiseid =  defaultSettings.get(DefaultSettingsTable.Columns.OWNER_PREMISE_ID);

        String mytoday = Utilities.TodayIs();
        String mytime = Utilities.TimeIs();
        Date today = new Date();

        String first_tag_number = LastEID;

        int first_tag_type_id = selectedIdType1.getId();
        Log.i("update DB ", "the first tag type id is " + first_tag_type_id);

        int first_tag_location_id = selectedIdLocation1.getId();
        Log.i("update DB ", "the first tag location id is " + first_tag_location_id);

        int first_tag_color_id = selectedIdColor1.getId();
        Log.i("update DB ", "the first tag color id is " + first_tag_color_id);

        String second_tag_number = binding.secondNewTagNumber.toString();
        int second_tag_type_id = -1;
        int second_tag_location_id = -1;
        int second_tag_color_id = -1;

        String third_tag_number = binding.thirdNewTagNumber.toString();
        int third_tag_type_id = -1;
        int third_tag_location_id = -1;
        int third_tag_color_id = -1;

        if (selectedIdType2 == null || selectedIdLocation2 == null || selectedIdColor2 == null) {
            Log.i("update DB ", "no second tag listed ");
        } else {
            second_tag_type_id = selectedIdType2.getId();
            Log.i("update DB ", "the second tag type is " + second_tag_type_id);

            second_tag_location_id = selectedIdLocation2.getId();
            Log.i("update DB ", "the second tag location is " + second_tag_location_id);

            second_tag_color_id = selectedIdColor2.getId();
            Log.i("update DB ", "the second tag color is " + second_tag_color_id);

            Log.i("update db ", "second tag is " + second_tag_number);

            if (second_tag_type_id == IdType.ID_TYPE_ID_TRICH) {
                Log.i("update db ", "Trich tag " + second_tag_number);
                int trich_tag_num = Integer.parseInt(second_tag_number) + 1;
                Log.i("update db ", "next trich tag is " + trich_tag_num);
                String cmd = String.format("update animaltrakker_default_settings_table set trich_tag_next_tag_number = %s", trich_tag_num);
                Log.i("update db ", "cmd is " + cmd);
                dbh.exec(cmd);
                Log.i("update db ", "after update next trich tag to use ");
            }
        }

        if (selectedIdType3 == null || selectedIdLocation3 == null || selectedIdColor3 == null) {
            Log.i("update DB ", "no third tag listed ");
        } else {
            third_tag_type_id = selectedIdType3.getId();
            Log.i("update DB ", "the tag type is " + third_tag_type_id);

            third_tag_location_id = selectedIdLocation3.getId();
            Log.i("update DB ", "the tag location is " + third_tag_location_id);

            third_tag_color_id = selectedIdColor3.getId();
            Log.i("add a bull ", "the tag color is " + third_tag_color_id);

            Log.i("update db ", "third tag is " + third_tag_number);
        }

        Log.i("updatedb", " the first_tag_official_id flag is " + first_tag_official_id);
        int owner_id_contactid = selectedOwner.getId();
        //       owner_id_contactid =Integer.parseInt(String.valueOf(possible_owners_id.get(owner_id_contactid)));
        Log.i("SimpleAdd", " the owner id is " + owner_id_contactid);
        id_breeder_id_contactid = owner_id_contactid;

        int current_breed_id = selectedBreed.getId();
        Log.i("add animal ", "the breed is " + current_breed_id);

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
//       todo Doesn't handle an animal with nothing in either the year or month fields. Somehow it's miscalculating the proper birth date.
            int animalyear = selectedAgeYears;
            animalyear = animalyear - 1;
            int animalmonth = selectedAgeMonths;
            animalmonth = animalmonth - 1;
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(today);

            //TODO: Test this to make sure year/month capture is accurate.
            calendar.add(Calendar.YEAR, -animalyear);
            calendar.add(Calendar.MONTH, -animalmonth);
            calendar.getTime();
            Log.i("add animal", " test birth date is " + calendar.getTime());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-");
            String current_birth_date = sdf.format(calendar.getTime()) + "01";
            Log.i("add animal", " test birth date is " + current_birth_date);


//            Log.i("sex default is  ", " is " + animaltrakker_defaults.get(18));
//            default_sex = String.valueOf(animaltrakker_defaults.get(18));
            mytime = Utilities.TimeIs();
            String created = mytoday + " " + mytime;
            String modified = mytoday + " " + mytime;

            int current_sex_id = selectedSex.getId();
            Log.i("add animal ", "the sex is " + current_sex_id );

            String cmd = String.format("INSERT INTO animal_table " +
                            "(animal_name, id_sexid, birth_date, birth_time, id_birthtypeid, birth_weight, birth_weight_id_unitsid, " +
                            "birth_order, rear_type, weaned_date, death_date, id_deathreasonid, sire_id, dam_id," +
                            "foster_dam_id, surrogate_dam_id, hand_reared, id_managementgroupid, alert, created, modified) values " +
                            "('%s', '%s', '%s', '%s', '%s', %s, %s, %s, '%s','%s', %s, %s, %s, %s, %s, %s, %s, '%s', '%s', '%s', '%s')",
                    animal_name, current_sex_id, current_birth_date, birth_time, id_birthtypeid, birth_weight, birth_weight_id_unitsid,
                    birth_order, rear_type, weaned_date, death_date, id_deathreasonid, sire_id, dam_id, foster_dam_id,
                    surrogate_dam_id, hand_reared, id_managementgroupid, alert, created, modified);

            Log.i("update db ", "cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("update db ", "after insert ");
            //	We need to get the id_animalid of this animal for use in the id, ownership and location records
            cmd = String.format("select last_insert_rowid()");
            Cursor animalCursor = (Cursor) dbh.exec(cmd);
            dbh.moveToFirstRecord();
            int thisanimal_id = dbh.getInt(0);
            Log.i("update db ", "the id_animalid is " + String.valueOf(thisanimal_id));

            //  Now go add a id record for the tag we got
            cmd = String.format("INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                            ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                            ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified)" +
                            " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')"
                    , thisanimal_id, first_tag_type_id, first_tag_color_id, first_tag_color_id, first_tag_location_id
                    , mytoday, mytime, "", "", first_tag_number, "", first_tag_official_id, "", created, modified);
            Log.i("update db ", "cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("update db ", " after insert EID tag info ");

            if (second_tag_type_id == -1 || second_tag_location_id == -1 ||
                second_tag_color_id == -1 || second_tag_number.isEmpty() ||
                second_tag_number.trim().isEmpty()) {
                Log.i("update db ", "no second tag entered ");
            } else {
                Log.i("update db ", "second tag is " + second_tag_number);
                cmd = String.format("INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                                ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                                ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified )" +
                                " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')"
                        , thisanimal_id, second_tag_type_id, second_tag_color_id, second_tag_color_id, second_tag_location_id
                        , mytoday, mytime, "", "", second_tag_number, "", second_tag_official_id, "", created, modified);
                Log.i("update db ", "cmd is " + cmd);
                dbh.exec(cmd);
                Log.i("update db ", " after insert second tag info ");
            }
//

            if (third_tag_type_id == -1 || third_tag_location_id == -1 ||
                third_tag_color_id == -1 || third_tag_number.isEmpty() ||
                third_tag_number.trim().isEmpty()) {
                Log.i("update db ", "no third tag entered ");
            } else {
                Log.i("update db ", "third tag is " + third_tag_number);
                cmd = String.format("INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                                ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                                ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified )" +
                                " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')"
                        , thisanimal_id, third_tag_type_id, third_tag_color_id, third_tag_color_id, third_tag_location_id
                        , mytoday, mytime, "", "", third_tag_number, "", third_tag_official_id, "", created, modified);
                Log.i("update db ", "cmd is " + cmd);
                dbh.exec(cmd);
                Log.i("update db ", " after insert third tag info ");
            }
            //  todo This makes the assumptions that on a new animal the selected owner is the breeder
            //  TODO This is in a table -> and that the reason for transfer is Natural Addition
            cmd = String.format("INSERT INTO animal_ownership_history_table (id_animalid, transfer_date, from_id_contactid" +
                            ", to_id_contactid, from_id_companyid, to_id_companyid, id_transferreasonid, sell_price, sell_price_id_unitsid, created, modified) " +
                            " values ( %s, '%s', %s, %s, %s, %s, %s, %s, %s, '%s', '%s') "
                    , thisanimal_id, current_birth_date, 0, owner_id_contactid, 0, 0, 4, 0.0f, 8, created, modified);
            Log.i("update db ", "cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("update db ", " after insert ownership history ");
            cmd = String.format("INSERT INTO animal_location_history_table (id_animalid, movement_date, from_id_premiseid" +
                            ", to_id_premiseid, created, modified) " +
                            " values ( %s, '%s', '%s', %s, '%s', '%s') "
                    , thisanimal_id, current_birth_date, 0, owner_id_premiseid, created, modified);
            Log.i("update db ", "cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("update db ", " after insert location history ");
            //  TODO (Post-Wool-Growers) this is currently a single breed. Structure in database in place to handle breed percentages but not implemented yet
            cmd = String.format("INSERT INTO animal_breed_table (id_animalid, id_breedid, breed_percentage, created, modified) " +
                            " values ( %s, %s, %s, '%s','%s') "
                    , thisanimal_id, current_breed_id, 100.0f, created, modified);
            Log.i("update db ", "cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("update db ", " after insert breed ");
//        }
//        clearBtn(v);
    }

    //  user clicked 'Scan' button
    private void scanEid() {
        // Here is where I need to get a tag scanned and put the data into the variable LastEID
        //clearBtn(v);
        // TODO: verify that EID is always going to be selection 1 might change based on display order
        selectedIdType1 = idTypeRepo.queryForIdType(IdType.ID_TYPE_ID_EID);
        updateIdTypeSpinnerDisplays();

        if (mService != null) {
            try {
                //Start eidService sending tags
                Message msg = Message.obtain(null, eidService.MSG_SEND_ME_TAGS);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //	make the scan eid button green
                applyStatusColorFilter(binding.btnScanEid, true);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    private void openBreedSelection() {
        SelectBreedDialogFragment.newInstance(defaultSpeciesId, REQUEST_SELECT_BREED)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_BREED);
    }

    private void openAgeYearsSelection() {
        SelectAgeYearsDialogFragment.newInstance(REQUEST_SELECT_AGE_YEARS)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_AGE_YEARS);
    }

    private void openAgeMonthsSelection() {
        SelectAgeMonthsDialogFragment.newInstance(REQUEST_SELECT_AGE_MONTHS)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_AGE_MONTHS);
    }

    private void openSexSelection() {
        SelectSexDialogFragment.newInstance(defaultSpeciesId, REQUEST_SELECT_SEX)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_SEX);
    }

    private void openOwnerSelection() {
        SelectOwnerDialogFragment.newInstance(REQUEST_SELECT_OWNER)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_OWNER);
    }

    private void openIdTypeSelection(@IdTypeRequestKey String requestKey) {
        SelectIdTypeDialogFragment.newInstance(requestKey)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_ID_TYPE);
    }

    private void openIdLocationSelection(@IdLocationRequestKey String requestKey) {
        SelectIdLocationDialogFragment.newInstance(requestKey)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_ID_LOCATION);
    }

    private void openIdColorSelection(@IdColorRequestKey String requestKey) {
        SelectIdColorDialogFragment.newInstance(requestKey)
                .show(getSupportFragmentManager(), TAG_FRAGMENT_SELECT_ID_COLOR);
    }

    private void registerFragmentResultListeners() {
        String[] requestKeys = new String[] {
                REQUEST_SELECT_BREED,
                REQUEST_SELECT_AGE_YEARS,
                REQUEST_SELECT_AGE_MONTHS,
                REQUEST_SELECT_SEX,
                REQUEST_SELECT_OWNER,
                REQUEST_SELECT_ID_TYPE_1,
                REQUEST_SELECT_ID_TYPE_2,
                REQUEST_SELECT_ID_TYPE_3,
                REQUEST_SELECT_ID_LOCATION_1,
                REQUEST_SELECT_ID_LOCATION_2,
                REQUEST_SELECT_ID_LOCATION_3,
                REQUEST_SELECT_ID_COLOR_1,
                REQUEST_SELECT_ID_COLOR_2,
                REQUEST_SELECT_ID_COLOR_3,
        };
        for (String requestKey : requestKeys) {
            registerFragmentResultListener(requestKey);
        }
    }

    private void registerFragmentResultListener(String requestKey) {
        getSupportFragmentManager().setFragmentResultListener(
                requestKey, this, this::handleFragmentResult);
    }

    private void handleFragmentResult(String key, Bundle result) {
        switch (key) {
            case REQUEST_SELECT_BREED:
                selectedBreed = selectedItemFrom(result);
                updateBreedSpinnerDisplay();
                break;
            case REQUEST_SELECT_AGE_YEARS:
                selectedAgeYears = selectedIntFrom(result);
                updateAgeSpinnerDisplay();
                break;
            case REQUEST_SELECT_AGE_MONTHS:
                selectedAgeMonths = selectedIntFrom(result);
                updateAgeSpinnerDisplay();
                break;
            case REQUEST_SELECT_SEX:
                selectedSex = selectedItemFrom(result);
                updateSexSpinnerDisplay();
                break;
            case REQUEST_SELECT_OWNER:
                selectedOwner = selectedItemFrom(result);
                updateOwnerSpinnerDisplay();
                break;
            case REQUEST_SELECT_ID_TYPE_1:
                selectedIdType1 = selectedItemFrom(result);
                updateIdTypeSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_TYPE_2:
                selectedIdType2 = selectedItemFrom(result);
                updateIdTypeSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_TYPE_3:
                selectedIdType3 = selectedItemFrom(result);
                updateIdTypeSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_LOCATION_1:
                selectedIdLocation1 = selectedItemFrom(result);
                updateIdLocationSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_LOCATION_2:
                selectedIdLocation2 = selectedItemFrom(result);
                updateIdLocationSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_LOCATION_3:
                selectedIdLocation3 = selectedItemFrom(result);
                updateIdLocationSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_COLOR_1:
                selectedIdColor1 = selectedItemFrom(result);
                updateIdColorSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_COLOR_2:
                selectedIdColor2 = selectedItemFrom(result);
                updateIdColorSpinnerDisplays();
                break;
            case REQUEST_SELECT_ID_COLOR_3:
                selectedIdColor3 = selectedItemFrom(result);
                updateIdColorSpinnerDisplays();
                break;
        }
    }

    private void updateBreedSpinnerDisplay() {
        binding.animalBreedSpinner.setText((selectedBreed == null) ?
                getString(R.string.hint_select_breed) :
                selectedBreed.getName());
    }

    private void updateAgeSpinnerDisplay() {
        binding.ageYearSpinner.setText(getString(R.string.age_years, selectedAgeYears,
                getResources().getQuantityText(R.plurals.age_number_of_years, selectedAgeYears)));
        binding.ageMonthSpinner.setText(getString(R.string.age_months, selectedAgeMonths,
                getResources().getQuantityText(R.plurals.age_number_of_months, selectedAgeMonths)));
    }

    private void updateSexSpinnerDisplay() {
        binding.animalSexSpinner.setText((selectedSex == null) ?
                getString(R.string.hint_select_sex) :
                selectedSex.getName());
    }

    private void updateOwnerSpinnerDisplay() {
        binding.ownerNameSpinner.setText((selectedOwner == null) ?
            getString(R.string.hint_select_owner) :
            selectedOwner.getName());
    }

    private void updateIdTypeSpinnerDisplays() {
        binding.firstTagTypeSpinner.setText(idTypeNameOrDefault(selectedIdType1));
        binding.secondTagTypeSpinner.setText(idTypeNameOrDefault(selectedIdType2));
        binding.thirdTagTypeSpinner.setText(idTypeNameOrDefault(selectedIdType3));
    }

    private void updateIdLocationSpinnerDisplays() {
        binding.firstTagLocationSpinner.setText(idLocationNameOrDefault(selectedIdLocation1));
        binding.secondTagLocationSpinner.setText(idLocationNameOrDefault(selectedIdLocation2));
        binding.thirdTagLocationSpinner.setText(idLocationNameOrDefault(selectedIdLocation3));
    }

    private void updateIdColorSpinnerDisplays() {
        binding.firstTagColorSpinner.setText(idColorNameOrDefault(selectedIdColor1));
        binding.secondTagColorSpinner.setText(idColorNameOrDefault(selectedIdColor2));
        binding.thirdTagColorSpinner.setText(idColorNameOrDefault(selectedIdColor3));
    }

    private String idTypeNameOrDefault(IdType idType) {
        return (idType != null) ? idType.getName() : "";
    }

    private String idLocationNameOrDefault(IdLocation idLocation) {
        return (idLocation != null) ? idLocation.getName() : "";
    }

    private String idColorNameOrDefault(IdColor idColor) {
        return (idColor != null) ? idColor.getName() : "";
    }

    /** @noinspection unchecked*/
    private <T> T selectedItemFrom(Bundle bundle) {
        return (T) bundle.getParcelable(SelectItem.EXTRA_SELECTED_ITEM);
    }

    private int selectedIntFrom(Bundle bundle) {
        return bundle.getInt(SelectItem.EXTRA_SELECTED_ITEM);
    }

    private boolean checkRequiredPermissions() {
        if (!RequiredPermissions.areFulfilled(this)) {
            MainActivity.returnFrom(this);
            return false;
        }
        return true;
    }

    private void onBluetoothActivationChanged() {
        checkRequiredPermissions();
    }

    private void updateEidServiceConnectionStatus(String eidServiceState) {
        applyStatusColorFilter(binding.imageScannerStatus,
                eidService.STATE_STRING_CONNECTED.equals(eidServiceState));
        int stateIconResId = EidDeviceState.iconForState(eidServiceState);
        binding.imageScannerStatus.setImageResource(stateIconResId);
    }

    private void applyStatusColorFilter(View view, boolean isOk) {
        Drawable background = view.getBackground();
        if (background != null) {
            background.setColorFilter((isOk) ? STATUS_FILTER_OK : STATUS_FILTER_ERR);
        }
    }

    private void CheckIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
        Log.i("SimpleAdd", "At eid isRunning?.");
        if (eidService.isRunning()) {
//			Log.i("SimpleAdd", " eidService is running");
            doBindEidService();
        } else {
//			Log.i("SimpleAdd", " eidService is not running, start it");
            startService(new Intent(SimpleAddAnimal.this, eidService.class));
            doBindEidService();
        }
    }

    //  Bind services, should be one set of bind & unbind methods for eid, scale and baacode
    //  First is the eid service bind
    private void doBindEidService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("SimpleAdd", "At doBind1.");
        bindService(new Intent(this, eidService.class), mConnection, Context.BIND_AUTO_CREATE);
//		Log.i("SimpleAdd", "At doBind2.");
        mIsBound = true;
        if (mService != null) {
//			Log.i("SimpleAdd", "At doBind3.");
            try {
                //Request status update
                Message msg = Message.obtain(null, eidService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mService.send(msg);
//				Log.i("SimpleAdd", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, eidService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);
            } catch (RemoteException e) {
                //NO-OP
            }
        }
//		Log.i("Breeding", "At doBind5.");
    }

    //     Next the unbind eid servides
    private void doUnbindEidService() {
//		Log.i("SimpleAdd", "At DoUnbindservice");
        if (mService != null) {
            try {
                //Stop eidService from sending tags
                Message msg = Message.obtain(null, eidService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                mService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsBound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            if (mService != null) {
                try {
                    Message msg = Message.obtain(null, eidService.MSG_UNREGISTER_CLIENT);
                    msg.replyTo = mMessenger;
                    mService.send(msg);
                } catch (RemoteException e) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mConnection);
            mIsBound = false;
        }
    }

    private class IncomingHandler extends Handler {

        public IncomingHandler(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case eidService.MSG_UPDATE_STATUS:
                    Bundle b1 = msg.getData();
                    String state;
                    state = (b1.getString("stat"));
                    updateEidServiceConnectionStatus(state);
                    break;
                case eidService.MSG_NEW_EID_FOUND:
                    Bundle b2 = msg.getData();
                    LastEID = (b2.getString("info1"));
//				    We have a good whole EID number
                    gotEID();
                    break;
                case eidService.MSG_UPDATE_LOG_APPEND:
//				    Log.i("BullTest ", "Add to Log.");
                    break;
                case eidService.MSG_UPDATE_LOG_FULL:
//				    Log.i("BullTest ", "Log Full.");
                    break;
                case eidService.MSG_THREAD_SUICIDE:
//				    Log.i("BullTest", "Service informed Activity of Suicide.");
                    doUnbindEidService();
                    stopService(new Intent(SimpleAddAnimal.this, eidService.class));
                    break;
                default:
                    super.handleMessage(msg);
            }
        }
    }

    private class EidServiceConnection implements ServiceConnection {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mService = new Messenger(service);

            try {
                //Register client with service
                Message msg = Message.obtain(null, eidService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }

        //  *** This is the eid service disconnection
        public void onServiceDisconnected(ComponentName className) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            Log.i("SimpleAdd", "At eid Service Disconnected.");
            mService = null;
        }
    }
}
