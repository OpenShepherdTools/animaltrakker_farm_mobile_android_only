package com.weyr_associates.animaltrakkerfarmmobile;

import android.app.AlertDialog;
import android.app.ListActivity;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.LightingColorFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.SimpleCursorAdapter;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.weyr_associates.animaltrakkerfarmmobile.database.BreedTable;
import com.weyr_associates.animaltrakkerfarmmobile.database.Cursors;
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable;
import com.weyr_associates.animaltrakkerfarmmobile.database.IdTypeTable;
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderService;
import com.weyr_associates.animaltrakkerfarmmobile.app.main.MainActivity;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import kotlin.Unit;

public class MaleBreeding extends ListActivity {
    String cmd, tempText;
    String tempLabel;
    String[] radioBtnText;
    Integer i;

    public Button button, btn, btn2;

    public Float trait01_data, trait02_data, trait03_data, trait04_data, trait05_data ;
    public Float trait06_data, trait07_data, trait08_data, trait09_data, trait10_data;
    public Float trait11_data, trait12_data, trait13_data, trait14_data, trait15_data;
    public int trait16_data, trait17_data, trait18_data, trait19_data, trait20_data;

    public int trait01, trait02, trait03, trait04, trait05, trait06, trait07, trait08, trait09, trait10;
    public int trait11, trait12, trait13, trait14, trait15, trait16, trait17, trait18, trait19, trait20;
    public int trait11_unitid, trait12_unitid, trait13_unitid, trait14_unitid, trait15_unitid;

    public List<String> tag_types_display_order, tag_types_id_order;
    public String alert_text, summary_data, breed_code, ageinyears;
    public int  thisanimal_id , id_predefinednotesid;
    public RadioGroup radioGroup;
    private int recNo;
    public int numbertagrecords, numberrealdataitems, numberuserdataitems, numbercustomdataitems;
    public int numberanimals, currentanimalrecord;

    List<Integer>  user_scores;
    List<Float> real_scores;

    public List<String> data_evaluation_traits, trait_units, user_evaluation_traits;
    public List<Integer> data_trait_numbers, user_trait_numbers, user_trait_number_items;

    public Spinner age_month_spinner;
    public List<String> age_months;
    public Spinner age_year_spinner;
    public List<String> age_years;

    public Spinner animal_breed_spinner;
    public List<String> animal_breed, animal_breed_id_order, animal_breed_display_order;
    public int last_owner;
    public int breed_location, sample_test_location, sample_container_type_location;
    public int current_breed_id, current_tag_type_id, current_lab_name_id, last_location, default_owner, to_id_premiseid;
    public String default_species, default_breed, default_sample_type, default_sample_test, default_container_type, default_lab;
    public String current_animal_birth_date, current_tag_number, this_animal_alert, created, modified;
    public Spinner owner_name_spinner, lab_name_spinner;
    public Spinner tag_type_spinner;
    public List<String> tag_types;

    public CheckBox boxtissue;
    public Spinner sample_type_spinner, sample_test_spinner, sample_container_type_spinner;
    public List<String> sample_type, sample_type_id_order, sample_type_display_order;
    public List<String> sample_test, sample_test_id_order, sample_test_display_order;
    public List<String> possible_labs_display_order, possible_labs_id_order, possible_owners_display_order;
    public List <Integer> possible_owners_id_order;
    public List<String> sample_container_type, sample_container_type_id_order,sample_container_type_display_order;
    public List<Integer>  possible_owners_id;
    public int current_sample_type_id, sample_type_location, lab_location, current_test_id, current_container_id, current_container_type_id;
    public String current_container_serial_number, current_container_expiration, current_note;
    public int id_animaltissuesampletakenid;

    public String tissue_sample_lab_accession_id, tissue_test_results, tissue_test_results_date, tissue_test_results_time;
    public int id_tissue_test_results_id_animalexternalfileid;

    public List<String> possible_owners, possible_labs;
    public int owner_id_contactsid ;
    ArrayAdapter<String> dataAdapter;

    private DatabaseHandler dbh;
    public Cursor cursor, cursor2, cursor3, cursor4, tagCursor, animalcursor, breedCursor, ownerCursor, labCursor, locationCursor;
    public Object crsr, crsr2, crsr3, crsr4, tagcrsr, animalcrsr, breedcrsr, ownercrsr, labcrsr, locationcrsr;

    public Map<String,Integer> animaltrakker_defaults;
    public Date today;

    private String LabelText = "";
    private String EID = "";
    private String TrichTag = "Unknown";
    //todo pull this from the defaults as it changes every year.
    private String TrichTagColor = "White";
    public String ThirdTag = "Unknown";
    public String ThirdTagColor = "Unknown";
    public String ThirdTagType = "Farm";
    private String BAA = "";
    private String AnimalName = "";
    //todo can be deleted if we get rid of autoprint like we are talking about
    private Boolean AutoPrint = false;
    private Boolean SoundnessSummary = false;
    private Boolean ReadyToPrint = false;

    public SimpleCursorAdapter myadapter;

    Messenger mService = null;
    Messenger mScaleService = null;
    Messenger mBaaCodeService = null;
    boolean mIsBound;
    boolean mIsScaleBound;
    boolean mIsBAABound;

    final Messenger mMessenger = new Messenger(new IncomingHandler());
    // variable to hold the string
    public String LastEID;
    private String LastBAA;
    private String Weight;
    public String mytoday;
    public String mytime;

    private final BluetoothWatcher bluetoothWatcher = new BluetoothWatcher(this);

    class IncomingHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case EIDReaderService.MSG_UPDATE_STATUS:
                    Bundle b1 = msg.getData();
                    String State;
                    State = (b1.getString("stat"));
                    if (State == "Connected"){
                        btn = findViewById(R.id.bt_btn);
                        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
                    } else {
                        btn = findViewById(R.id.bt_btn);
                        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
                    }
                    break;
                case EIDReaderService.MSG_NEW_EID_FOUND:
                    Bundle b2 = msg.getData();
                    LastEID = (b2.getString("info1"));
//				    We have a good whole EID number
                    gotEID(null);
                    break;
                case scaleService.MSG_NEW_SCALE_FOUND:
                    Bundle b3 = msg.getData();
                    Weight = (b3.getString("info1"));
//				    Log.i("MaleBreeding", "Got Weight.");
//				    We have a good whole Scale weight
                    gotWeight(null);
                    break;
                case baacodeService.MSG_NEW_Baacode_FOUND:
                    Bundle b4 = msg.getData();
                    LastBAA = (b4.getString("info1"));
                    Log.i("MaleBreeding", "Got BaaCode.");
//				    We have a good baacode
                    gotBAA(null);
                    break;
                case EIDReaderService.MSG_UPDATE_LOG_APPEND:
//				    Log.i("MaleBreeding ", "Add to Log.");
                    break;
                case baacodeService.MSG_UPDATE_LOG_APPEND:
                    Log.i("MaleBreeding", "Baacode data received");
                    Bundle b5 = msg.getData();
                    Log.i("MaleBreeding", "BaaCode logappend.");
                    break;
                case EIDReaderService.MSG_UPDATE_LOG_FULL:
//				    Log.i("MaleBreeding ", "Log Full.");
                    break;
                case EIDReaderService.MSG_THREAD_SUICIDE:
//				    Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindService();
                    stopService(new Intent(MaleBreeding.this, EIDReaderService.class));
                    break;
                case baacodeService.MSG_THREAD_SUICIDE:
//				    Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindbaacodeService();
                    stopService(new Intent(MaleBreeding.this, baacodeService.class));
                    break;
                case scaleService.MSG_THREAD_SUICIDE:
//				Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindScaleService();
                    stopService(new Intent(MaleBreeding.this, scaleService.class));
                    break;
                default:
                    super.handleMessage(msg);
            }
        }
    }

    private void LoadPreferences(Boolean NotifyOfChanges) {
        //todo decide whether the deal with this deprecated structure
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
       try {
            String TextForLabel = preferences.getString("label", "text");
            LabelText = TextForLabel;
            AutoPrint = preferences.getBoolean("autop", false);
            SoundnessSummary = preferences.getBoolean("soundness_summary", false);
        } catch (NumberFormatException nfe) {
           //todo figure what to do if there is an exception throw an error to a log file?
        }
    }
    //    ***    Service connections & disconnections one for each eidService baacodeService and scaleService
    public ServiceConnection mConnection = new ServiceConnection() {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mService = new Messenger(service);
//			Log.i("MaleBreeding", "At Service.");
            try {
                //Register client with service
                Message msg = Message.obtain(null, EIDReaderService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        //  *** This is the eid service disconnection
        public void onServiceDisconnected(ComponentName className) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            Log.i("Breeding", "At eid Service Disconnected.");
            mService = null;
        }
    };
//    ***    Now the scale service connection
    public ServiceConnection mScaleConnection = new ServiceConnection() {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mScaleService = new Messenger(service);
            try {
                //Register client with service
                Message msg = Message.obtain(null, scaleService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mScaleService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    //    ***    Then the scale service disconnection
    public void onServiceDisconnected(ComponentName className) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            Log.i("Breeding", "At scaleService Disconnected.");
            mScaleService = null;
        }
    };

    //  baacode service connection & disconnection
    public ServiceConnection mbaacodeConnection = new ServiceConnection() {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mBaaCodeService = new Messenger(service);
            Log.i("Breeding", "At baacodeService.");
            try {
                //Register client with service
                Message msg = Message.obtain(null, baacodeService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("Breeding", "At baacodeService exception.");
                // In this case the service has crashed before we could even do anything with it
            }
            //Update status
            try {
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("Breeding", "At baacodeService update status crash.");
                // In this case the service has crashed before we could even do anything with it
            }
            //Request full log from service.
            try {
                //Update status
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("Breeding", "At baacodeService update log full crash.");
                // In this case the service has crashed before we could even do anything with it
            }
        }
        //    ***    And last the baacode service disconnection
        public void onServiceDisconnected(ComponentName className) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            mBaaCodeService = null;
        }
    };
    //  Really should be check if services are running...
    //  Start the service if it is not already running and bind to it
    //  Should be one each for eid, scale and baacode
    private void CheckIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
		Log.i("Breeding", "At eid isRunning?.");
        if (EIDReaderService.isRunning()) {
//			Log.i("Breeding", " eidService is running");
            doBindService();
        } else {
//			Log.i("Breeding", " eidService is not running, start it");
            startService(new Intent(MaleBreeding.this, EIDReaderService.class));
            doBindService();
        }
        if (scaleService.isScaleRunning()) {
//			Log.i("Breeding", " check if scaleService is running");
            doBindScaleService();
        } else {
//			Log.i("Breeding", " scaleService is not running, start it");
            startService(new Intent(MaleBreeding.this, scaleService.class));
            doBindScaleService();
        }
        if (baacodeService.isBaaRunning()) {
            //  Log.i("Breeding", " check if baacodeService service is running");
            doBindbaacodeService();
        } else {
            Log.i("Breeding", " baacodeService is not running, start it");
            startService(new Intent(MaleBreeding.this, baacodeService.class));
            Log.i("Breeding", "At baacodeService service started");
            doBindbaacodeService();
            Log.i("Breeding", "At baacodeService service bound");
        }
    };
    //  Bind services, should be one set of bind & unbind methods for eid, scale and baacode
    //  First is the eid service bind
    void doBindService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("Breeding", "At doBind1.");
        bindService(new Intent(this, EIDReaderService.class), mConnection, Context.BIND_AUTO_CREATE);
//		Log.i("Breeding", "At doBind2.");
        mIsBound = true;
        if (mService != null) {
//			Log.i("Breeding", "At doBind3.");
            try {
                //Request status update
                Message msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mService.send(msg);
//				Log.i("Breeding", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);
            } catch (RemoteException e) {
            }
        }
//		Log.i("Breeding", "At doBind5.");
    }
    //     Next the unbind eid servides
    void doUnbindService() {
//		Log.i("Breeding", "At DoUnbindservice");
        if (mService != null) {
            try {
                //Stop eidService from sending tags
                Message msg = Message.obtain(null, EIDReaderService.MSG_NO_TAGS_PLEASE);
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
                    Message msg = Message.obtain(null, EIDReaderService.MSG_UNREGISTER_CLIENT);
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
    //      Now for the scale service bind
    void doBindScaleService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("Breeding", "At doBind1.");
        bindService(new Intent(this, scaleService.class), mScaleConnection, Context.BIND_AUTO_CREATE);
//		Log.i("Breeding", "At doBind2.");
        mIsScaleBound = true;
    }
    //      And unbind
    void doUnbindScaleService() {
//		Log.i("Breeding", "At DoUnbindscaleservice");
        if (mScaleService != null) {
            try {
                //Stop eidService from sending tags
                Message msg = Message.obtain(null, scaleService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                mScaleService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsScaleBound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            if (mScaleService != null) {
                try {
                    Message msg = Message.obtain(null, scaleService.MSG_UNREGISTER_CLIENT);
                    msg.replyTo = mMessenger;
                    mScaleService.send(msg);
                } catch (RemoteException e) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mScaleConnection);
            mIsScaleBound = false;
        }
    }

    //  Finally the baacode bind
    void doBindbaacodeService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        Log.i("Breeding", "At baacode bind1.");
        bindService(new Intent(this, baacodeService.class), mbaacodeConnection, Context.BIND_AUTO_CREATE);
        mIsBAABound = true;
        if (mBaaCodeService != null) {
            try {
                //Request status update
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
//			Log.i("Breeding", "At baacode bind2.");
                //Request full log from service.
                msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
//			Log.i("Breeding", "message exception bind");
            }
        }
    }
    /// baacode unbind
    void doUnbindbaacodeService() {
        Log.i("Breeding", "At baacodeUnbindservice");
        if (mBaaCodeService != null) {
            try {
                //Stop baacodeService from sending tags
                Message msg = Message.obtain(null, baacodeService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                Log.i("Breeding", "At baacode unbind.");
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsBAABound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            if (mBaaCodeService != null) {
                try {
                    Message msg = Message.obtain(null, baacodeService.MSG_UNREGISTER_CLIENT);
                    msg.replyTo = mMessenger;
                    mBaaCodeService.send(msg);
                } catch (RemoteException e) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mbaacodeConnection);
            mIsBAABound = false;
        }
    }

    // use EID reader to look up an animal
    public void gotEID(View v) {
        //	make the scan eid button red
        btn = (Button) findViewById(R.id.scan_eid_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        //	   	TextView TV = (TextView) findViewById (R.id.eidText);
        //	   	TV.setText( LastEID );
        // 		Log.i("Breeding", "Got EID " + LastEID);
        TextView TV = (TextView) findViewById(R.id.inputText);
        TV.setText(LastEID);
        Log.i("in gotEID ", "with LastEID of " + LastEID);
        btn2 = (Button) findViewById(R.id.look_up_animal_btn);
        btn2.performClick();
    }
    // use scale to weigh the animal
    public void gotWeight(View v) {
        // make the scan weight button red
        btn = (Button) findViewById(R.id.scan_weight_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        // TODO
        // 	Display the Weight number This needs to be the proper trait variable name not trait11
        TextView TV = (TextView) findViewById(R.id.trait11_data);
        TV.setText(Weight);
        Log.i("in gotWeight ", "with weight of " + Weight);
    }

    // use BaaCode reader
    public void gotBAA(View v) {
        //	make the scan sample container button red
        btn = (Button) findViewById(R.id.scan_sample_container_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        // 	Display the BaaCode number
        TextView TV = (TextView) findViewById(R.id.sample_container_id);
        TV.setText(LastBAA);
        Log.i("in gotBAA ", "with LastBAA of " + LastBAA);
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.male_breeding_soundness);
        String dbname = getString(R.string.real_database_file);
        Log.i("MaleBreeding", "dbname is " + dbname);
        String cmd;
        Button btn;
        TextView TV;
        thisanimal_id = 0;
        dbh = new DatabaseHandler(this, dbname);
        // Get the defaults and fill the defaults list for use later.
        animaltrakker_defaults = DefaultSettingsTable.readAsMapFrom(this, dbh);
//		CheckIfServiceIsRunning();
        LoadPreferences(true);
        Log.i("Breeding", "back from isRunning");

        data_evaluation_traits = new ArrayList<String>();
        user_evaluation_traits = new ArrayList<String>();

        data_trait_numbers = new ArrayList<Integer>();
        user_trait_numbers = new ArrayList<Integer>();
        user_trait_number_items = new ArrayList<Integer>();

        numbertagrecords = 0;
        numberrealdataitems = 0;
        numberuserdataitems = 0;
        numbercustomdataitems = 0; // Used to fill the radio buttons
        numberanimals = 0;
        currentanimalrecord = 0;
//todo Get a saved evaluation instead.
        //	Fill the trait name variables from the last evaluation
        cmd = "select * from last_evaluation_table";
        crsr = dbh.exec( cmd );
        cursor   = ( Cursor ) crsr;
        dbh.moveToFirstRecord();

        trait01 = dbh.getInt(1);
        cursor.moveToNext();
        trait02 = dbh.getInt(1);
        cursor.moveToNext();
        trait03 = dbh.getInt(1);
        cursor.moveToNext();
        trait04 = dbh.getInt(1);
        cursor.moveToNext();
        trait05 = dbh.getInt(1);
        cursor.moveToNext();
        trait06 = dbh.getInt(1);
        cursor.moveToNext();
        trait07 = dbh.getInt(1);
        cursor.moveToNext();
        trait08 = dbh.getInt(1);
        cursor.moveToNext();
        trait09 = dbh.getInt(1);
        cursor.moveToNext();
        trait10 = dbh.getInt(1);
        cursor.moveToNext();
        trait11 = dbh.getInt(1);
        trait11_unitid = dbh.getInt(2);
        cursor.moveToNext();
        trait12 = dbh.getInt(1);
        trait12_unitid = dbh.getInt(2);
        cursor.moveToNext();
        trait13 = dbh.getInt(1);
        trait13_unitid = dbh.getInt(2);
        cursor.moveToNext();
        trait14 = dbh.getInt(1);
        trait14_unitid = dbh.getInt(2);
        cursor.moveToNext();
        trait15 = dbh.getInt(1);
        trait15_unitid = dbh.getInt(2);
        cursor.moveToNext();
        trait16 = dbh.getInt(1);
        cursor.moveToNext();
        trait17 = dbh.getInt(1);
        cursor.moveToNext();
        trait18 = dbh.getInt(1);
        cursor.moveToNext();
        trait19 = dbh.getInt(1);
        cursor.moveToNext();
        trait20 = dbh.getInt(1);

        // Fill the animal Breed Spinner
        animal_breed_spinner = (Spinner) findViewById(R.id.animal_breed_spinner);
        animal_breed = new ArrayList<String>();
        animal_breed_id_order = new ArrayList<String>();
        animal_breed_display_order = new ArrayList<String>();
        default_species = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.SPECIES_ID));
        Log.i("species default is  ", " is " + default_species);
        //  Select the fields we need from the list of animal breeds
        cmd = String.format("SELECT id_breedid, breed_name, breed_display_order FROM breed_table WHERE id_speciesid = '%s' ORDER BY breed_display_order", default_species);
        Log.i("fill breed spinner", "command is " + cmd);
        breedcrsr = dbh.exec(cmd);
        breedCursor = (Cursor) breedcrsr;
        dbh.moveToFirstRecord();
        animal_breed.add("Select a Breed");
        animal_breed_id_order.add("animal_breed_id");
        animal_breed_display_order.add("animal_breed_display_order");
        for (breedCursor.moveToFirst(); !breedCursor.isAfterLast(); breedCursor.moveToNext()) {
            String breedId = Cursors.getString(breedCursor, BreedTable.Columns.ID);
            animal_breed_id_order.add(breedId);
            Log.i("MaleBreeding", "animal_breed_id_order " + breedId);
            String breedName = Cursors.getString(breedCursor, BreedTable.Columns.NAME);
            animal_breed.add(breedName);
            Log.i("MaleBreeding", "animal_breed" + breedName);
            String breedDisplayOrder = Cursors.getString(breedCursor, BreedTable.Columns.ORDER);
            animal_breed_display_order.add(breedDisplayOrder);
            Log.i("MaleBreeding", "animal_breed_display_order " + breedDisplayOrder);
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, animal_breed);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        animal_breed_spinner.setAdapter(dataAdapter);
        //  Need to first get the default which is the actual primary key in the breed_table
        //  Then need to find the spinner number that corresponds to that breed
        default_breed = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BREED_ID));
        Log.i("breed default is  ", " is " + default_breed);
        breed_location = animal_breed_id_order.indexOf(default_breed);
        Log.i("breed location ", " is " + breed_location);
        //  Then set the spinner to that number
        animal_breed_spinner.setSelection((breed_location));

        // Fill the Tag Type Spinner
        tag_type_spinner = (Spinner) findViewById(R.id.tag_type_spinner);
        tag_types = new ArrayList<String>();
        tag_types_id_order = new ArrayList<String>();
        tag_types_display_order = new ArrayList<String>();
        // Select All fields from id types to build the spinner
        cmd = "SELECT * FROM id_type_table ORDER BY id_type_display_order";
        Log.i("fill tag spinner", "command is " + cmd);
        tagcrsr = dbh.exec(cmd);
        tagCursor = (Cursor) tagcrsr;
        Log.i("fill tag spinner", "number tag types is " + String.valueOf(tagCursor.getCount()));
        dbh.moveToFirstRecord();
        tag_types.add("Select a Type");
        tag_types_id_order.add("tag_types_id");
        tag_types_display_order.add("tag_type_display_order");
        Log.i("fill tag spinner", "added first option ");
        // looping through all rows and adding to list
        for (tagCursor.moveToFirst(); !tagCursor.isAfterLast(); tagCursor.moveToNext()) {
            String tagId = Cursors.getString(tagCursor, IdTypeTable.Columns.ID);
            tag_types_id_order.add(tagId);
            Log.i("MaleBreeding", "tag_types_id_order " + tagId);
            String tagName = Cursors.getString(tagCursor, IdTypeTable.Columns.NAME);
            tag_types.add(tagName);
            Log.i("MaleBreeding", "tag_type" + tagName);
            String tagDisplayOrder = Cursors.getString(tagCursor, IdTypeTable.Columns.ORDER);
            tag_types_display_order.add(tagDisplayOrder);
            Log.i("MaleBreeding", "tag_types_display_order " + tagDisplayOrder);
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_types);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        tag_type_spinner.setAdapter(dataAdapter);
        //	set initial tag type to look for to be EID it's based on the display order
        // TODO: 12/30/21 possible default for what tag type to look for initially
        tag_type_spinner.setSelection(1);

        //  Fill the age years spinner
        age_year_spinner = (Spinner) findViewById(R.id.age_year_spinner);
        age_years = new ArrayList<String>();
        age_years.add("Years");
        age_years.add("0");
        age_years.add("1");
        age_years.add("2");
        age_years.add("3");
        age_years.add("4");
        age_years.add("5");
        age_years.add("6");
        age_years.add("7");
        age_years.add("8");
        age_years.add("9");
        age_years.add("10");
        age_years.add("11");
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item_center, age_years);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item_center);
        age_year_spinner.setAdapter(dataAdapter);
        age_year_spinner.setSelection(0);

        //  Fill the age months spinner
        age_month_spinner = (Spinner) findViewById(R.id.age_month_spinner);
        age_months = new ArrayList<String>();
        age_months.add("Months");
        age_months.add("0");
        age_months.add("1");
        age_months.add("2");
        age_months.add("3");
        age_months.add("4");
        age_months.add("5");
        age_months.add("6");
        age_months.add("7");
        age_months.add("8");
        age_months.add("9");
        age_months.add("10");
        age_months.add("11");
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item_center, age_months);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item_center);
        age_month_spinner.setAdapter(dataAdapter);
        age_month_spinner.setSelection(0);

        //  Fill the data traits
//        FROM last_evaluation_table  LEFT JOIN evaluation_trait_table on
//        evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_traitid
//        where  evaluation_trait_table.id_evaluationtraittypeid = 2 AND last_evaluation_table. id_traitid <> 0
//todo Need to set this to pull one of the saved male breeding soundness evaluation sets. 
        // Consider whether this is best added as part of setup to decide what male breeding soundness will get used?
        //If so then have to figure out how to switch on the fly. 
        //Use case is a ranch with both cattle and sheep and doing breeding soundness on both species 
        // need 2 sets of evals and an easy way to switch between them 
        cmd = String.format("SELECT evaluation_trait_table.trait_name, evaluation_trait_table.id_evaluationtraitid " +
                " FROM last_evaluation_table INNER JOIN evaluation_trait_table " +
                "ON evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_evaluationtraitid " +
                "WHERE " +
//                " evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_lastevaluationid " +
                " evaluation_trait_table.id_evaluationtraittypeid = 2 AND last_evaluation_table.id_evaluationtraitid<> 0");
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        numberrealdataitems = cursor.getCount();
        dbh.moveToFirstRecord();
        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
            data_trait_numbers.add(cursor.getInt(1));
//        	Log.i("MaleBreeding2", " trait number is " + String.valueOf(cursor.getInt(1)));
            data_evaluation_traits.add(cursor.getString(0));
	    	Log.i("MaleBreeding2", " trait name is " + cursor.getString(0));
        }
        Log.i("MaleBreeding", "number of records in data traits cursor is " + String.valueOf(numberrealdataitems));
        LayoutInflater inflater = getLayoutInflater();
        for (int ii = 0; ii < numberrealdataitems; ii++) {
//    		Log.i("MaleBreeding" , " ii is " + String.valueOf(ii));
//    		Log.i ("MaleBreeding", " trait name is " + data_evaluation_traits.get(ii));
            TableLayout table = (TableLayout) findViewById(R.id.TableLayout02);
//			Log.i("MaleBreeding", " after TableLayout");
            TableRow row = (TableRow) inflater.inflate(R.layout.eval_data_item_entry, table, false);
            tempLabel = data_evaluation_traits.get(ii);
//	    	Log.i("MaleBreeding", " tempLabel is " + tempLabel);
            ((TextView) row.findViewById(R.id.data_lbl)).setText(tempLabel);
//	    	Log.i("MaleBreeding", " after set text view");
            table.addView(row);
        }

        // Set up the user traits
        // todo hard coded for Breeding Soundness as the only trait for now. Also hard coded for the location of the traits in the database.
        //  Might need to fix once I fill the table with other defaults
        //todo consider how to implement when I combine database from LambTracker with several traits.
        // Should I implement some form of standard evaluation types that work for multiple species?

        cmd = String.format("SELECT evaluation_trait_table.trait_name, evaluation_trait_table.id_evaluationtraitid, " +
                "custom_evaluation_number_options_table.custom_eval_number " +
                "FROM evaluation_trait_table INNER JOIN last_evaluation_table on " +
                " evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_evaluationtraitid" +
                " INNER JOIN custom_evaluation_number_options_table ON evaluation_trait_table.id_evaluationtraitid = " +
                " custom_evaluation_number_options_table.id_evaluationtraitid WHERE evaluation_trait_table.id_evaluationtraittypeid = 3 ");
//    	Log.i("MaleBreeding", " cmd is " + cmd);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        numberuserdataitems = cursor.getCount(); // number of user defined traits to use
        dbh.moveToFirstRecord();
        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
            user_evaluation_traits.add(cursor.getString(0));
            Log.i("MaleBreeding", " trait name is " + cursor.getString(0));
            user_trait_numbers.add(cursor.getInt(1));
            Log.i("MaleBreeding", " trait id number is " + String.valueOf(cursor.getInt(1)));
            user_trait_number_items.add(cursor.getInt(2));
            Log.i("MaleBreeding", " number of items for this trait is " + String.valueOf(cursor.getInt(2)));
        }
        Log.i("MaleBreeding", "number of records in user traits cursor is " + String.valueOf(numberuserdataitems));
        inflater = getLayoutInflater();
        TableLayout table = (TableLayout) findViewById(R.id.TableLayout03);
        for (int ii = 0; ii < numberuserdataitems; ii++) {
            Log.i("in for loop", " ii is " + String.valueOf(ii));
            Log.i("in first loop", " user trait number is " + String.valueOf(user_trait_numbers.get(ii)));
            Log.i("in for loop", " trait name is " + user_evaluation_traits.get(ii));
            Log.i("in first loop", " number of trait entries is " + String.valueOf(user_trait_number_items.get(ii)));
            TableRow row = (TableRow) inflater.inflate(R.layout.eval_custom_item, table, false);
            tempLabel = user_evaluation_traits.get(ii);
            Log.i("in first loop", " tempLabel is " + tempLabel);
            //	Set the text for the radiogroup label
            ((TextView) row.findViewById(R.id.radioGroup1_lbl)).setText(tempLabel);
            //	Get the text for the buttons
            tempText = String.valueOf(user_trait_numbers.get(ii));
            Log.i("in first loop", "trait numbers is " + tempText);
            cmd = String.format("select custom_evaluation_traits_table.custom_evaluation_item " +
                    " from custom_evaluation_traits_table " +
                    " where custom_evaluation_traits_table.id_evaluationtraitid = '%s' " +
                    " order by custom_evaluation_traits_table.custom_evaluation_order ASC ", tempText);
            Log.i("MaleBreeding", " ready to get button text cmd is " + cmd);
            crsr = dbh.exec(cmd);
            cursor = (Cursor) crsr;
            numbercustomdataitems = cursor.getCount();
            dbh.moveToFirstRecord();
            ArrayList buttons = new ArrayList();
            for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
                buttons.add(cursor.getString(0));
            }
            radioBtnText = (String[]) buttons.toArray(new String[buttons.size()]);
            // Build the radio buttons here
            radioGroup = ((RadioGroup) row.findViewById(R.id.radioGroup1));
            addRadioButtons(user_trait_number_items.get(ii), radioBtnText);
            table.addView(row);
            Log.i("MaleBreeding ", " after inflate the row");
        }
        Log.i("TissueSample", " start of fill out the tissue sampling stuff ");
        //	Fill the sample Type Spinner
        sample_type_spinner = (Spinner) findViewById(R.id.sample_type_spinner);
        Log.i("MaleBreeding", " after get the place to fill the spinner ");
        sample_type = new ArrayList<String>();
        sample_type_id_order = new ArrayList<String>();
        sample_type_display_order = new ArrayList<String>();
        cmd = String.format("SELECT id_tissuesampletypeid, tissue_sample_type_name, tissue_sample_type_display_order  " +
                " FROM tissue_sample_type_table ORDER BY tissue_sample_type_display_order ASC ");
        Log.i("tissue types", "command is " + cmd);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        sample_type.add("Select a Sample Type");
        sample_type_id_order.add("sample_type_id");
        sample_type_display_order.add("sample_type_display_order");
        Log.i("tissue types", "after add sample type order  ");
        // looping through all rows and adding to list
        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
            Log.i("TissueSample", " adding tissue id " + cursor.getInt(0));
            sample_type_id_order.add(cursor.getString(0));
            Log.i("TissueSample", " adding tissue type " + cursor.getString(1));
            sample_type.add(cursor.getString(1));
            Log.i("TissueSample", " in loop fill spinner after get sample type ");
            sample_type_display_order.add(cursor.getString(2));
            Log.i("TissueSample", " in loop fill spinner after get sample type display order ");
        }
        Log.i("TissueSample", " after filling tissue sample type spinner");
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, sample_type);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        sample_type_spinner.setAdapter(dataAdapter);
        default_sample_type = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TISSUE_SAMPLE_TYPE_ID));
        Log.i("sample type default ", " is " + default_sample_type);
        sample_type_location = sample_type_id_order.indexOf(default_sample_type);
        Log.i("sample type location ", " is " + sample_type_location);
        //  Then set the spinner to that number
        sample_type_spinner.setSelection(sample_type_location);
        Log.i("TissueSample", " after display tissue type spinner");
        //	Fill the tissue test selection spinner
        sample_test_spinner = (Spinner) findViewById(R.id.sample_test_spinner);
        sample_test = new ArrayList<String>();
        sample_test_id_order = new ArrayList<String>();
        sample_test_display_order = new ArrayList<String>();
        // Select All fields from test options to build the spinner
        cmd = "select id_tissuetestid, tissue_test_abbrev, tissue_test_display_order from " +
                "tissue_test_table order by tissue_test_display_order";
        Log.i("fill sample spinner", "command is " + cmd);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        sample_test.add("Select a Test");
        sample_test_id_order.add("sample_test_id_order");
        sample_test_display_order.add("sample_test_display_order");
        // looping through all rows and adding to list
        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
            sample_test_id_order.add(cursor.getString(0));
            sample_test.add(cursor.getString(1));
            Log.i("TissueSample", " tissue test " + cursor.getString(1));
            sample_test_display_order.add(cursor.getString(2));
            Log.i("TissueSample", " after add to tissue test display spinner " + cursor.getString(2));
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, sample_test);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        sample_test_spinner.setAdapter(dataAdapter);
        default_sample_test = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TISSUE_TEST_ID));
        Log.i("sampletest default is ", " is " + default_sample_test);
        sample_test_location = sample_test_id_order.indexOf(default_sample_test);
        sample_test_spinner.setSelection(sample_test_location);

//	    Fill the container type selection spinner
        sample_container_type_spinner = (Spinner) findViewById(R.id.sample_container_type_spinner);
        sample_container_type_id_order = new ArrayList<String>();
        sample_container_type = new ArrayList<String>();
        sample_container_type_display_order = new ArrayList<String>();
        // Select All fields from test options to build the spinner
        cmd = "select id_tissuesamplecontainertypeid, tissue_sample_container_name, tissue_sample_container_display_order " +
                "from tissue_sample_container_type_table order by tissue_sample_container_display_order";
        Log.i("fill container spinner", "command is " + cmd);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        sample_container_type_id_order.add("sample_container_type_id_location");
        sample_container_type.add("Select a Container");
        sample_container_type_display_order.add("sample_container_type_display_order");
        // looping through all rows and adding to list
        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
            sample_container_type_id_order.add(cursor.getString(0));
            Log.i("TissueSample", " tissue test id spinner " + cursor.getString(0));
            sample_container_type.add(cursor.getString(1));
            Log.i("TissueSample", " container " + cursor.getString(1));
            sample_container_type_display_order.add(cursor.getString(2));
            Log.i("TissueSample", " tissue test display spinner " + cursor.getString(2));
        }
        // Creating adapter for spinner
        Log.i("TissueSample", " before get container spinner ");
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, sample_container_type);
        Log.i("TissueSample", " after get container spinner ");
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        sample_container_type_spinner.setAdapter(dataAdapter);
        Log.i("TissueSample", " after set container spinner adapter");
        default_container_type = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TISSUE_CONTAINER_TYPE_ID));
        sample_container_type_location = sample_container_type_id_order.indexOf(default_container_type);
        sample_container_type_spinner.setSelection(sample_container_type_location);
        Log.i("TissueSample", " after set container selection ");

        //  Fill the lab Spinner
        lab_name_spinner = (Spinner) findViewById(R.id.lab_name_spinner);
        possible_labs = new ArrayList<String>();
        possible_labs_id_order = new ArrayList<String>();
        possible_labs_display_order = new ArrayList<String>();
        //  Select the fields we need from the list of owners that are laboratories
        cmd = "SELECT company_table.id_companyid, company_table.company, company_laboratory_table.laboratory_display_order FROM company_table " +
                "INNER JOIN company_laboratory_table on company_table.id_companyid = company_laboratory_table.id_companyid " +
                "ORDER BY company_laboratory_table.laboratory_display_order ";
        Log.i("fill lab spinner", "command is " + cmd);
        labcrsr = dbh.exec(cmd);
        labCursor = (Cursor) labcrsr;
        dbh.moveToFirstRecord();
        possible_labs.add("Select a Laboratory");
        possible_labs_id_order.add ("possible_labs_id_order");
        possible_labs_display_order.add("possible_labs_display_order");
        for (labCursor.moveToFirst(); !labCursor.isAfterLast(); labCursor.moveToNext()) {
            possible_labs_id_order.add(labCursor.getString(0));
            possible_labs.add(labCursor.getString(1));
            possible_labs_display_order.add(labCursor.getString(2));
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, possible_labs);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        lab_name_spinner.setAdapter(dataAdapter);
        default_lab = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.LAB_COMPANY_ID));
        lab_location = possible_labs_id_order.indexOf(default_lab);
        lab_name_spinner.setSelection(lab_location);

        // Fill the owner Spinner
        // TODO this will only find owners who are people.
        //  But we need to find owners who are companies too and add them and know which is which.
        //  Need to think how to do this.
        owner_name_spinner = (Spinner) findViewById(R.id.owner_name_spinner);
        possible_owners = new ArrayList<String>();
        possible_owners_id = new ArrayList<Integer>();
        possible_owners_id_order = new ArrayList<Integer>();
   //     possible_owners_display_order = new ArrayList<String>();
        //  Select the fields we need from the list of owners
        cmd = "SELECT id_contactid, contact_first_name, contact_last_name from contact_table";
        Log.i("fill owner spinner", "command is " + cmd);
        ownercrsr = dbh.exec(cmd);
        ownerCursor = (Cursor) ownercrsr;
        dbh.moveToFirstRecord();
        possible_owners_id.add(0);
        possible_owners.add("Select a Ranch or Owner");
        possible_owners_id_order.add(0);
        int i = 0;
        for (ownerCursor.moveToFirst(); !ownerCursor.isAfterLast(); ownerCursor.moveToNext()) {
            i=i+1;
            possible_owners_id.add(ownerCursor.getInt(0));
            //TODO This only works for people as owners. Need to fix to handle the company tables as well.
 //           possible_owners.add(ownerCursor.getString(1)+ " " + ownerCursor.getString(2) + " " +ownerCursor.getString(3));
            possible_owners.add(ownerCursor.getString(1)+ " " + ownerCursor.getString(2));
            possible_owners_id_order.add(i);
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, possible_owners);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        owner_name_spinner.setAdapter(dataAdapter);
        // TODO: 12/30/22 set the default owner name again this only works for people as owners. Fix to handle companies as well
        //TODO: Add the default breeder
        default_owner = animaltrakker_defaults.get(DefaultSettingsTable.Columns.OWNER_CONTACT_ID);
        owner_name_spinner.setSelection(possible_owners_id.indexOf(default_owner));
 //       owner_name_spinner.setSelection(default_owner);

        // make the alert button normal and disabled
        btn = (Button) findViewById(R.id.alert_btn);
        btn.setEnabled(false);

        //	make the look up animal button green
        btn = (Button) findViewById( R.id.look_up_animal_btn );
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));

        //	Disable the Next Record and Prev. Record buttons until we have multiple records
        btn = (Button) findViewById(R.id.next_rec_btn);
        btn.setEnabled(false);
        btn = (Button) findViewById(R.id.prev_rec_btn);
        btn.setEnabled(false);

        //	Disable the Update Tags, Print Label and Update Database buttons until we have an animal selected
        btn = (Button) findViewById(R.id.update_tag_btn);
        btn.setEnabled(false);
        btn = (Button) findViewById(R.id.print_label_btn);
        btn.setEnabled(false);
        btn = (Button) findViewById(R.id.update_database_btn);
        btn.setEnabled(false);

        //	make the scan eid button red
        btn = (Button) findViewById(R.id.scan_eid_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));

        //	make the scan TSU button red
        btn = (Button) findViewById(R.id.scan_sample_container_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        bluetoothWatcher.setOnActivationChanged(enabled -> {
            onBluetoothActivationChanged();
            return Unit.INSTANCE;
        });
    }

    private void addRadioButtons(int numButtons, String[] radioBtnText) {
        int i;
        for (i = 0; i < numButtons; i++) {
            //instantiate...
            RadioButton radioBtn = new RadioButton(this);
            //set the values that you would otherwise hardcode in the xml...
            radioBtn.setLayoutParams
                    (new LinearLayout.LayoutParams
                            (LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            //label the button...
            radioBtn.setText(radioBtnText[i]);
            Log.i("addradiobuttons", radioBtnText[i]);
            radioBtn.setId(i);
            //todo deal with deprecated styles
            radioBtn.setTextAppearance(this, android.R.style.TextAppearance_Large);
            //add it to the group.
            radioGroup.addView(radioBtn, i);
            Log.i("Breeding ", " after add radio Button ");
        }
    }

    //  user clicked 'Scan' button
    public void scanEid( View v){
        // Here is where I need to get a tag scanned and put the data into the variable LastEID
        clearBtn(v);
        // TODO: verify that EID is always going to be selection 1 might change based on display order
        tag_type_spinner.setSelection(1);
        if (mService != null) {
            try {
                //Start eidService sending tags
                Message msg = Message.obtain(null, EIDReaderService.MSG_SEND_ME_TAGS);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //	make the scan eid button green
                Button btn = (Button) findViewById( R.id.scan_eid_btn );
                btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    public void lookForAnimal (View v){
        Boolean exists;
        Integer temp1;
        String temp2;
        TextView TV;
//        exists = true;
        // Hide the keyboard when you click the button
        InputMethodManager imm = (InputMethodManager)getSystemService(INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
//    	Disable the Next Record and Prev. Record button until we have multiple records
        btn = (Button) findViewById( R.id.next_rec_btn );
        btn.setEnabled(false);
        btn = (Button) findViewById( R.id.prev_rec_btn );
        btn.setEnabled(false);

        btn = (Button) findViewById(R.id.update_database_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
        btn.setEnabled(true);

        TV = (TextView) findViewById( R.id.inputText );
        String	tag_num = TV.getText().toString();
        current_tag_number = tag_num;
        Log.i("LookForAnimal", " got to LookForAnimal with Tag Number of " + String.valueOf(tag_num));
        Log.i("LookForAnimal", " got to LookForAnimal with Tag position of " + tag_type_spinner.getSelectedItemPosition());
        temp2 = String.valueOf(tag_type_spinner.getSelectedItemPosition());
        current_tag_type_id = tag_type_spinner.getSelectedItemPosition();
        Log.i("LookForAnimal", " got to LookForAnimal with Tag spinner number of " + temp2);
        temp1 = Integer.valueOf(temp2);
        temp2 = tag_types_id_order.get(temp1);
        Log.i("LookForAnimal", " got to LookForAnimal with Tag type id order number of " + temp2);
        temp1 = Integer.valueOf(temp2);
        Log.i("LookForAnimal", " got to LookForAnimal with Tag type id number of " + String.valueOf(temp1));
        exists = tableExists("animal_table");
        // todo edit to add the Bangs tag option Wait till I get a new Bangs tag as they are 840 EID tags now
        if (exists){
            // In this case temp1 holds the id_typeid for the selected item.
            // It's not the display order but the real primary key into the id_type_table
            switch (temp1){
                case 1:     //  Federal Tag
                case 2:     //  Electronic Tag
                case 3:     //  Paint Mark
                case 4:     //  Farm Tag
                case 5:     //  Tattoo
                case 6:     //  Split ear
                case 7:     //  notch
                case 9:     //  Freeze Brand
                case 10:    //  Trich Tag
                case 11:    //  NUES Tag
                case 12:    //  Sale Order Tag
                    if( tag_num.length() > 0 ){
                        // Get the animal id from the id table for this tag number and selected tag type
                        cmd = String.format( "select id_animalid from animal_id_info_table where id_number='%s' "+
                                        "and animal_id_info_table.id_idtypeid='%s' "
                                , tag_num , temp1);
                        Log.i("searchByNumber", "command is " + cmd);
                        animalcrsr = dbh.exec(cmd);
                        animalcursor = (Cursor)animalcrsr;
                        recNo    = 1;
                        numberanimals = animalcursor.getCount();
                        Log.i("searchByNumber", " nRecs = "+ String.valueOf(numberanimals));
                        dbh.moveToFirstRecord();
                        Log.i("searchByNumber", " the cursor is of size " + String.valueOf(dbh.getSize()));
                        if( dbh.getSize() == 0 ){
                            AlertDialog.Builder builder = new AlertDialog.Builder(this);
                                builder.setMessage(R.string.add_bull);
                                builder.setTitle(R.string.add_bull);
                                builder.setPositiveButton(R.string.yes_label, new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int idx) {
                                                // User clicked yes button
                                                addAnimal(v);
                                            }
                                        });
                                 builder.setNegativeButton(R.string.no_label, new DialogInterface.OnClickListener() {
                                            public void onClick(DialogInterface dialog, int idx) {
                                                // User clicked no button
                                                dialog.dismiss();
                                                clearBtn (v);
                                            }
                                });
                                AlertDialog dialog = builder.create();
                                dialog.show();
                                return;
                        }
                        thisanimal_id = dbh.getInt(0);
                        Log.i("searchByNumber", "This animal is record " + String.valueOf(thisanimal_id));
                        if (numberanimals >1){
                            //	Have multiple animals with this tag so enable next button
                            btn = (Button) findViewById( R.id.next_rec_btn );
                            btn.setEnabled(true);
                        }
                        Log.i("searchByNumber", " Before formatting the record");
                        //	We need to call the format the record method
                        formatAnimalRecord(v);
                    }
                    break;
                    //todo fix to look for common split types? Swallow tail and other notches
                // for pigs we have to decode the notch into numbers
//                case 6: //  Split ear
//                    //	got a split
//                    if( tag_num != null && tag_num.length() < 1 ){
//                        // Get the animal id from the id table for split ears
//                        cmd = String.format( "select id_animalid from animal_id_info_table where tag_number='%s' "+
//                                        "and animal_id_info_table.id_tagtypeid='%s' "
//                                , tag_num , temp1);
//                        Log.i("searchBySplit", "command is " + cmd);
//                        animalcrsr = dbh.exec( cmd );
//                        animalcursor   = ( Cursor ) animalcrsr;
//                        recNo    = 1;
//                        numberanimals = animalcursor.getCount();
//                        Log.i("searchBySplit", " nRecs = "+ String.valueOf(numberanimals));
//                        dbh.moveToFirstRecord();
//                        Log.i("searchBySplit", " the cursor is of size " + String.valueOf(dbh.getSize()));
//                        if( dbh.getSize() == 0 ){
//                            // no animal with split ears in the database so need to set up and add the animal now
//                            addAnimal(v);
//                            return;
//                        }
//                        thisanimal_id = dbh.getInt(0);
//                        Log.i("searchBySplit", "This animal is record " + String.valueOf(thisanimal_id));
//                        if (numberanimals >1){
//                            //	Have multiple animals with split ears so enable next button
//                            btn = (Button) findViewById( R.id.next_rec_btn );
//                            btn.setEnabled(true);
//                        }
//                        Log.i("searchBySplit", " Before formatting the record");
//                        //	We need to call the format the record method
//                        formatAnimalRecord(v);
//                    }
//                    break;
//                case 7: //  Notched ear
//                    //	got a notch
//                      if( tag_num != null && tag_num.length() < 1 ){
//                        // Get the animal id from the id table for notches
//                        cmd = String.format( "select id_animalid from animal_id_info_table where tag_number='%s' "+
//                                        "and animal_id_info_table.id_tagtypeide='%s' "
//                                , tag_num , temp1);
//                        Log.i("searchByNotch", "command is " + cmd);
//                        animalcrsr = dbh.exec( cmd );
//                        animalcursor   = ( Cursor ) animalcrsr;
//                        recNo    = 1;
//                        numberanimals = animalcursor.getCount();
//                        Log.i("searchByNotch", " nRecs = "+ String.valueOf(numberanimals));
//                        dbh.moveToFirstRecord();
//                        Log.i("searchByNotch", " the cursor is of size " + String.valueOf(dbh.getSize()));
//                        if( dbh.getSize() == 0 ){
//                            // no animal with notches in the database so need to set up and add the animal now
//                            addAnimal(v);
//                            return;
//                        }
//                        thisanimal_id = dbh.getInt(0);
//                        Log.i("searchByNotch", "This animal is record " + String.valueOf(thisanimal_id));
//                        if (numberanimals >1){
//                            //	Have multiple animals with notches so enable next button
//                            btn = (Button) findViewById( R.id.next_rec_btn );
//                            btn.setEnabled(true);
//                        }
//                        Log.i("searchByNotch", " Before formatting the record");
//                        //	We need to call the format the record method
//                        formatAnimalRecord(v);
//                    }
//                    break;
                case 8: //  Name
                    //	got a name
                    tag_num = "%" + tag_num + "%";
                    cmd = String.format( "select id_animalid, animal_name from animal_table where animal_name like '%s'"
                            , tag_num );
                    Log.i("searchByName", "command is " + cmd);
                    crsr = dbh.exec( cmd );
                    animalcrsr = dbh.exec( cmd );
                    animalcursor   = ( Cursor ) animalcrsr;
                    recNo    = 1;
                    numberanimals = animalcursor.getCount();
                    Log.i("searchByName", " number of animals  = "+ String.valueOf(numberanimals));
                    dbh.moveToFirstRecord();
                    Log.i("searchByName", " the cursor is of size " + String.valueOf(dbh.getSize()));
                    if( dbh.getSize() == 0 ){
//                        no animal with that name in the database so need to set up and add the animal now
                        TV = (TextView) findViewById(R.id.inputText);
                        TV.setText(getResources().getString(R.string.animal_not_found));
                        return;
                    }
                    thisanimal_id = dbh.getInt(0);
                    if (numberanimals >1){
                        //	Have multiple animals with this name so enable next button
                        btn = (Button) findViewById( R.id.next_rec_btn );
                        btn.setEnabled(true);
                        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
                    }
                    //	We need to call the format the record method
                    formatAnimalRecord(v);
                    break;
            } // end of case switch
        }else {
            clearBtn( null );
//            TV = (TextView) findViewById( R.id.animalnameText );
//            TV.setText( "Animal Database does not exist." );
        }
        //  Set update database button green
        btn = (Button) findViewById( R.id.update_database_btn );
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
    }

    public void formatAnimalRecord (View v){
        TextView TV;
        Log.i("formatAnimalRecord", "This animal is record " + String.valueOf(thisanimal_id));
        Log.i("formatAnimalRecord", " the animal cursor is of size " + String.valueOf(numberanimals));
        Log.i("formatAnimalRecord", " record number is " + String.valueOf(recNo));
        //  Set the Update Tags button Green
        btn = (Button) findViewById(R.id.update_tag_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
// todo hid this to move it into the update database button section

//  Set Print Label button Green
//        btn = (Button) findViewById(R.id.print_label_btn);
//        btn.setEnabled(true);
//        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
        cmd = String.format( "select animal_table.animal_name, animal_id_info_table.id_number, id_location_table.id_location_abbrev," +
                " id_color_table.id_color_name, id_type_table.id_type_name,  " +
                "animal_id_info_table.id_animalidinfoid as _id, animal_id_info_table.id_date_off  " +
                "from animal_table inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                "left outer join id_color_table on animal_id_info_table.id_male_id_idcolorid = id_color_table.id_idcolorid " +
                "left outer join id_location_table on animal_id_info_table.id_idlocationid = id_location_table.id_idlocationid " +
                "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                "animal_id_info_table.id_date_off is '')order by id_type_name asc", thisanimal_id);
        Log.i("formatAnimalRecord", " Before running get ids command");
        tagcrsr = dbh.exec( cmd );
        tagCursor   = ( Cursor ) tagcrsr;
        tagCursor.moveToFirst();
        Log.i("formatAnimalRecord", " the id cursor is of size " + String.valueOf(dbh.getSize()));
        Log.i("formatAnimalRecord", " before formatting results");
//        TV = (TextView) findViewById(R.id.inputText);
//        TV.setText(dbh.getStr(0));
        AnimalName = dbh.getStr(0);
        //	Get set up to use the CursorAdapter to display all the tag data
        //	Select only the columns I need for the tag display section
        String[] fromColumns = new String[ ]{  "id_number", "id_color_name", "id_location_abbrev", "id_type_name"};
        Log.i("FormatRecord", "after setting string array fromColumns");
        //	Set the views for each column for each line. A tag takes up 1 line on the screen
        int[] toViews = new int[] {  R.id.tag_number, R.id.tag_color_name, R.id.id_location_abbrev, R.id.idtype_name };
//        Log.i("FormatRecord", "after setting string array toViews");
        myadapter = new SimpleCursorAdapter(this, R.layout.tag_list, tagCursor ,fromColumns, toViews, 0);
//        Log.i("FormatRecord", "after setting myadapter");
        setListAdapter(myadapter);
//        Log.i("FormatRecord", "after setting list adapter");
        try {
//            Log.i("try block", " Before finding an electronic tag if it exists");
            cmd = String.format( "select animal_table.id_animalid, id_type_table.id_type_name, " +
                    "animal_id_info_table.id_number " +
                    "from animal_table inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                    "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                    "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                    " animal_id_info_table.id_date_off is '') and " +
                    "animal_id_info_table.id_idtypeid = 2 " +
                    "order by id_type_name asc", thisanimal_id);
            Log.i("CMD", cmd);
            crsr4 = dbh.exec( cmd );
            cursor4   = ( Cursor ) crsr4;
            cursor4.moveToFirst();
            Log.i("xxxx", "with LastEID of " + LastEID);
            LastEID = dbh.getStr(2);
            Log.i("xxxxx", "with LastEID of " + LastEID);
            Log.i("LastEID is ", dbh.getStr(2));
        }
        catch(Exception r)
        {
            LastEID = "000_000000000000";
            Log.v("fill LAST EID ", " in  MaleBreeding test RunTimeException with all zeros" + r);
        }

        try {
            // todo This needs to be fixed to be a second tag type not always a trich tag for species independence
            Log.i("FormatRecord", "try block Before finding a trich tag if it exists");
            cmd = String.format( "select animal_table.id_animalid, id_type_table.id_type_name " +
                    " , animal_id_info_table.id_number , id_color_table.id_color_name " +
                    "from animal_table " +
                    "inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                    "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                    "inner join id_color_table on animal_id_info_table.id_male_id_idcolorid = id_color_table.id_idcolorid " +
                    "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                    " animal_id_info_table.id_date_off is '') and " +
                    "animal_id_info_table.id_idtypeid = 10 " +
                    "order by id_type_name asc", thisanimal_id);
            crsr4 = dbh.exec( cmd );
            cursor4   = ( Cursor ) crsr4;
            cursor4.moveToFirst();
            TrichTag = dbh.getStr(2);
            TrichTagColor = dbh.getStr(3);
            Log.i("TrichTag is ", dbh.getStr(2));
        }
        catch(Exception r)
        {
            TrichTag = "Unknown" ;
            Log.v("fill trich ", " in  Breeding test RunTimeException with nines" + r);
        }
        try {
            //todo again needs some thought for how to handle not trich testing for multi species
            // Fill third number with a farm tag for printing if no trich tag available
            Log.i("FormatRecord", "try block Before finding a farm tag if it exists");
            cmd = String.format( "select animal_table.id_animalid, id_type_table.id_type_name " +
                    " , animal_id_info_table.id_number , id_color_table.id_color_name " +
                    "from animal_table " +
                    "inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                    "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                    "inner join id_color_table on animal_id_info_table.id_male_id_idcolorid = id_color_table.id_idcolorid " +
                    "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                    " animal_id_info_table.id_date_off is '') and " +
                    "animal_id_info_table.id_idtypeid = 4 " +
                    "order by id_type_name asc", thisanimal_id);
            crsr4 = dbh.exec( cmd );
            cursor4   = ( Cursor ) crsr4;
            cursor4.moveToFirst();
            ThirdTag = dbh.getStr(2);
            ThirdTagColor = dbh.getStr(3);
            ThirdTagType = "Farm";
            Log.i("FarmTag is ", dbh.getStr(2));
        }
        catch(Exception r)
        {
            ThirdTag = "Unknown" ;
            Log.v("fill third tag ", " in MaleBreeding test RunTimeException with nines" + r);
        }
        // TODO This only works for animals owned by a person not a company
        try { //  Get the current owner for this animal and put the spinner to that
            Log.i("before get owner", " getting ready to get owner ID ");
            cmd = String.format( "select to_id_contactid from animal_ownership_history_table " +
                    "where id_animalid ='%s'  order by transfer_date", thisanimal_id);
            Log.i("formatrecord", "command is " + cmd);
            ownercrsr = dbh.exec( cmd );
            ownerCursor   = ( Cursor ) ownercrsr;
            ownerCursor.moveToLast();
            owner_id_contactsid = dbh.getInt(0);
            // now I have the id of the current owner
            Log.i("get owner", " owner_id is " + String.valueOf(owner_id_contactsid));
//            cmd = String.format("SELECT ");
            owner_name_spinner = (Spinner) findViewById(R.id.owner_name_spinner);
            Log.i("get owner", " after got spinner ");
            Log.i("get owner", " index " + possible_owners_id.indexOf(owner_id_contactsid));
            owner_name_spinner.setSelection(possible_owners_id.indexOf(owner_id_contactsid));
  //          owner_name_spinner.setSelection(owner_id_contactsid);
            Log.i("get owner", " after got  index ");
    //       owner_name_spinner.setSelection(possible_owners_id.get(owner_id_contactsid));
        }
        catch(Exception r)
        {
            //todo should this be pulled from the defaults?
            //  no owner for this animal so set selection to get an owner
            owner_name_spinner = (Spinner) findViewById(R.id.owner_name_spinner);
            owner_name_spinner.setSelection(0);
        }
        Log.i("FormatRecord ", " this animal is id number " + String.valueOf(thisanimal_id));
        cmd = String.format( "SELECT animal_table.id_animalid, birth_date, animal_breed_table.id_breedid, alert FROM" +
                " animal_table \n" +
                "LEFT JOIN animal_breed_table ON animal_breed_table.id_animalid = animal_table.id_animalid " +
                "WHERE animal_table.id_animalid ='%s' ", thisanimal_id);
        Log.i("formatrecord", "command is " + cmd);
        crsr2 = dbh.exec( cmd );
        cursor2   = ( Cursor ) crsr2;
        cursor2.moveToFirst();
        alert_text = dbh.getStr(3);
        this_animal_alert = alert_text;
        Log.i("formatrecord", "alert text  is " + alert_text);
        current_animal_birth_date = dbh.getStr(1);
        if (TextUtils.isEmpty(current_animal_birth_date))  {
            Log.i("formatrecord", "animal birth is empty ");
            //  Set the age spinners to the zero record
            age_year_spinner = (Spinner) findViewById(R.id.age_year_spinner);
            age_year_spinner.setSelection(0);
            age_month_spinner = (Spinner) findViewById(R.id.age_month_spinner);
            age_month_spinner.setSelection(0);
        } else {
            LocalDate today = LocalDate.now();
            int animalyear = Integer.valueOf(current_animal_birth_date.substring(0, 4));
            int animalmonth = Integer.valueOf(current_animal_birth_date.substring(5, 7));
            int animalday = Integer.valueOf(current_animal_birth_date.substring(8, 10));
            LocalDate birthday = LocalDate.of(animalyear, animalmonth, animalday);
            Period p = Period.between(birthday, today);
            age_year_spinner = (Spinner) findViewById(R.id.age_year_spinner);
            age_year_spinner.setSelection(p.getYears()+1);
            age_month_spinner = (Spinner) findViewById(R.id.age_month_spinner);
            age_month_spinner.setSelection(p.getMonths()+1);
        }
//        The current breed gets set to zero somehow and is not keeping its status with the 63 from when we added the animal.

        current_breed_id = dbh.getInt(2);
        Log.i("formatrecord", "animal breed from database " + current_breed_id);
        if (current_breed_id == 0) {
            Log.i("formatrecord", "animalbreed is empty ");
            //  Set the breed spinner to the zero record
            animal_breed_spinner = (Spinner) findViewById(R.id.animal_breed_spinner);
            // todo set this to the default breed?
            animal_breed_spinner.setSelection (0);
        } else{
            Log.i("formatrecord", "animal breed " + current_breed_id);
            cmd = String.format( "select breed_display_order, breed_name from breed_table where id_breedid = '%s' ", current_breed_id );
            breedcrsr = dbh.exec( cmd );
            breedCursor = ( Cursor) breedcrsr;
            breedCursor.moveToFirst();
            int breedDisplayOrder = dbh.getInt(BreedTable.Columns.ORDER);
            String breedName = dbh.getStr(BreedTable.Columns.NAME);
            Log.i("formatrecord", "breed display order " + breedDisplayOrder);
            Log.i("formatrecord", "breed name " + breedName);
            Log.i("formatrecord", "before set the breed spinner ");

            animal_breed_spinner = (Spinner) findViewById(R.id.animal_breed_spinner);
            // todo fix this should be getting the position not the breed display order
            animal_breed_spinner.setSelection (breedDisplayOrder);
            int test = breedDisplayOrder+1;
            Log.i("formatrecord", "animal breed spinner selection " + test );
            Log.i("formatrecord", "animal breed spinner selection " + (breedDisplayOrder+1) );
            Log.i("formatrecord", "animal breed  after set the breed spinner" );
            Log.i("formatrecord", "with LastEID of " + LastEID);
        }
//        Log.i("in formatAnimalRecord ", "Alert Text is " + alert_text);
//    	Now to test of the animal has an alert and if so then display the alert & set the alerts button to
        if (alert_text != null && !alert_text.isEmpty() && !alert_text.trim().isEmpty()){
            // make the alert button red
            Button btn = (Button) findViewById( R.id.alert_btn );
            btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
            btn.setEnabled(true);
            showAlert(v);
        }
    }

    public void printLabel( View v ){
        // todo Will need mods to handle other tag types for multiple species
        if (TrichTag.equals("Unknown")) {
            //  Do the farm tag version
            try {
                String[] lines = EID.split("\n"); // works for both
                String contents = LastEID.substring(0, 3) + LastEID.substring(4, 16);
//                contents = contents + "_" + ThirdTag;
                Log.i("MaleBreeding", " contents " + contents);
                Intent encodeIntent = new Intent("weyr.LT.ENCODE");
                encodeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                encodeIntent.addCategory(Intent.CATEGORY_DEFAULT);
                encodeIntent.putExtra("ENCODE_FORMAT", "CODE_128");
                encodeIntent.putExtra("ENCODE_SHOW_CONTENTS", false);
                encodeIntent.putExtra("ENCODE_DATA", contents);
                encodeIntent.putExtra("ENCODE_AUTOPRINT", "false");
                if (AutoPrint) {
                    encodeIntent.putExtra("ENCODE_AUTOPRINT", "true");
                    Log.i("MaleBreeding", " autoprint is true ");
                }
// TODO here is where we need to figure out what the placeholder 1234 444 444 needs to be for Geri's soundness summary
// on entry to this screen we need to not enable the print button but wait till the database has
// been updated to avoid printing unsaved summary info.
// this will probably require a query to find what info we want to summarize.

                if (SoundnessSummary) {
                    Log.i("MaleBreeding", " soundness_summary is true ");

                    encodeIntent.putExtra("ENCODE_DATA1", summary_data);
                } else {
                    Log.i("MaleBreeding", " soundness_summary is false ");
                    Log.i("MaleBreeding", "labeltext " + LabelText);
                    encodeIntent.putExtra("ENCODE_DATA1", LabelText);
                }

                encodeIntent.putExtra("ENCODE_DATE", Utilities.TodayIs() + "  " + Utilities.TimeIs());
                Log.i("MaleBreeding", " before put extra sheepName ");
//                encodeIntent.putExtra("ENCODE_SHEEPNAME", "ThirdTag# = " + ThirdTag + " " + ThirdTagColor);
                encodeIntent.putExtra("ENCODE_SHEEPNAME", ThirdTagType + " = " + ThirdTag + " " + ThirdTagColor);
                Log.i("MaleBreeding", " after put extra sheepName " + ThirdTag + " " + ThirdTagColor);
                encodeIntent.setFlags(0);
                startActivityForResult(encodeIntent, 999);
                Log.i("MaleBreeding", " after start activity encode ");
            } catch (Exception r) {
                Log.v("PrintLabel ", " in ScanAndPrint RunTimeException: " + r);
            }
        } else {
            // todo Will need mods to handle other tag types for multiple species
            //  Do the trich tag version
            Log.i("MaleBreeding", " have a trich tag number");
            try {
                String[] lines = EID.split("\n"); // works for both
                String contents = LastEID.substring(0, 3) + LastEID.substring(4, 16);
                contents = contents + "_" + TrichTag;
                Log.i("MaleBreeding", " contents " + contents);
                Intent encodeIntent = new Intent("weyr.LT.ENCODE");
                encodeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                encodeIntent.addCategory(Intent.CATEGORY_DEFAULT);
                encodeIntent.putExtra("ENCODE_FORMAT", "CODE_128");
                encodeIntent.putExtra("ENCODE_SHOW_CONTENTS", false);
                encodeIntent.putExtra("ENCODE_DATA", contents);
                encodeIntent.putExtra("ENCODE_AUTOPRINT", "false");
                if (AutoPrint) {
                    encodeIntent.putExtra("ENCODE_AUTOPRINT", "true");
                    Log.i("MaleBreeding", " autoprint is true ");
                }
                if (SoundnessSummary) {
                    Log.i("MaleBreeding", " soundness_summary is true ");
                    encodeIntent.putExtra("ENCODE_DATA1", "1234 444 444 444");
                } else {
                    Log.i("MaleBreeding", " soundness_summary is false ");
                    Log.i("MaleBreeding", "labeltext " + LabelText);
                    encodeIntent.putExtra("ENCODE_DATA1", LabelText);
                }
                encodeIntent.putExtra("ENCODE_DATE", Utilities.TodayIs() + "  " + Utilities.TimeIs());
                Log.i("MaleBreeding", " before put extra sheepName ");
                encodeIntent.putExtra("ENCODE_SHEEPNAME", "TrichTag# = " + TrichTag + " " + TrichTagColor);
                Log.i("MaleBreeding", " after put extra sheepName " + TrichTag + " " + TrichTagColor);
                encodeIntent.setFlags(0);
                startActivityForResult(encodeIntent, 999);
                Log.i("MaleBreeding", " after start activity encode ");
            } catch (Exception r) {
                Log.v("MaleBreedingt", " in ScanAndPrint RunTimeException: " + r);
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data){
        super.onActivityResult(requestCode, resultCode, data);
        Log.i("BreedingSound", "requestCode ");
        if(requestCode == 999){
            Log.i("MaleBreeding", "999 " + "xxx " + resultCode);
            if(resultCode == 444){
                Log.i("MaleBreeding2", "Result OK ");
//                String fileName = getIntent().getExtras().get("NAME").toString();
//                Bundle extras = getIntent().getExtras();
//                String fileName = extras.getString("NAME");
  //              String fileName = getIntent().getExtras().getString("NAME");
//                    Log.i("MaleBreeding3", fileName);
                ReadyToPrint = true;
            }
        }
        else
        if(resultCode == RESULT_OK){
            Log.i("MaleBreeding4", "zzz ");
        }
    }

    public void updateDatabase( View v ) {
        String cmd, blank_space;
        TextView TV;
        Float tempData;
        List<Float> rating_scores;
        int tempRadioBtn, tempTrait;
        int temp_integer;
        TableLayout table;
        rating_scores = new ArrayList<Float>();
        real_scores = new ArrayList<Float>();
        user_scores = new ArrayList<Integer>();
        Button btn;
        blank_space = "";


        mytoday = Utilities.TodayIs();
        mytime = Utilities.TimeIs();
        created = mytoday + " " + mytime;
        modified = mytoday + " " + mytime;
        Calendar calendar = Calendar.getInstance();
//        int month = calendar.get(Calendar.MONTH);
//        int year = calendar.get(Calendar.YEAR);
        current_container_serial_number = " ";
        current_container_expiration = " ";
        // Disable Update Database button and make it red to prevent getting 2 records at one time
        btn = (Button) findViewById(R.id.update_database_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        btn.setEnabled(false);

        Log.i("in updateDatabase", " this animal id is " + String.valueOf(thisanimal_id));
        // 	Fill the rating bar scores array with zeros as no rating bars in this evaluation
        for (int ii = 0; ii < 10; ii++) {
            rating_scores.add(0.0f);
            Log.i("in save scores ", "Filling rating bar array with zeros");
        }
        // Fill the rating bar score variables from the rating_scores array
        // They are all zeros for the Breeding Soundness Test per user requirements
        // todo Will need mods for multiple species that use other breeding soundness parameters
        trait01_data = rating_scores.get(0);
//    		Log.i("trait01_ratingbar ", String.valueOf(trait01_data));
        trait02_data = rating_scores.get(1);
//    		Log.i("trait02_ratingbar ", String.valueOf(trait02_data));
        trait03_data = rating_scores.get(2);
//    		Log.i("trait03_ratingbar ", String.valueOf(trait03_data));
        trait04_data = rating_scores.get(3);
//    		Log.i("trait04_ratingbar ", String.valueOf(trait04_data));
        trait05_data = rating_scores.get(4);
//    		Log.i("trait05_ratingbar ", String.valueOf(trait05_data));
        trait06_data = rating_scores.get(5);
//    		Log.i("trait06_ratingbar ", String.valueOf(trait06_data));
        trait07_data = rating_scores.get(6);
//    		Log.i("trait07_ratingbar ", String.valueOf(trait07_data));
        trait08_data = rating_scores.get(7);
//    		Log.i("trait08_ratingbar ", String.valueOf(trait08_data));
        trait09_data = rating_scores.get(8);
//    		Log.i("trait09_ratingbar ", String.valueOf(trait09_data));
        trait10_data = rating_scores.get(9);
//    		Log.i("trait10_ratingbar ", String.valueOf(trait10_data));

        //	get the real data values
        Log.i("in updateDatabase", " number real data points is " + String.valueOf(numberrealdataitems));
        table = (TableLayout) findViewById(R.id.TableLayout02);
//    		Log.i("in save scores", " after find tablelayout02 ");
        if (numberrealdataitems != 0) {
            for (int ii = 0; ii < numberrealdataitems; ii++) {
                TableRow row1 = (TableRow) table.getChildAt(ii);
                TV = (EditText) row1.getChildAt(1);
                try {
                    tempData = Float.valueOf(TV.getText().toString());
                } catch (Exception ex) {
                    tempData = 0.0f;
                }
                real_scores.add(ii, tempData);
                Log.i("index ii ", String.valueOf(ii));
                Log.i("real_score ", String.valueOf(real_scores.get(ii)));
                Log.i("realscore ", String.valueOf(tempData));
            }
            for (int ii = numberrealdataitems; ii < 5; ii++) {
                Log.i("in save scores ", "Filling remainder of real data array with zeros");
                real_scores.add((float) 0.0f);
            }
        } else {
            for (int ii = 0; ii < 5; ii++) {
                Log.i("in save scores ", "Filling entire real data array with zeros");
                real_scores.add((float) 0.0f);
            }
        }
        //	Fill the real score variables from the real_scores array
        trait11_data = real_scores.get(0);
        trait12_data = real_scores.get(1);
        trait13_data = real_scores.get(2);
        trait14_data = real_scores.get(3);
        trait15_data = real_scores.get(4);

//    	get the User data values
//    		Log.i("in save scores", " number user data points is " + String.valueOf(nRecs3));
        table = (TableLayout) findViewById(R.id.TableLayout03);
//    		Log.i("in save scores", " after find tablelayout03 ");
        if (numberuserdataitems != 0) {
            for (int ii = 0; ii < numberuserdataitems; ii++) {
//    				Log.i("in save scores", " before get child row ");
                TableRow row1 = (TableRow) table.getChildAt(ii);
//    				Log.i("in save scores", " after get child row ");
                tempTrait = user_trait_numbers.get(ii);
                Log.i("in save scores", " trait number is " + String.valueOf(tempTrait));
                RadioGroup rg = ((RadioGroup) row1.findViewById(R.id.radioGroup1));
                Log.i("in save scores", " after get radiogroup view ");
                try {
//	    				Log.i("in save scores", " in try block ");
                    tempRadioBtn = rg.getCheckedRadioButtonId();
                    Log.i("try radioBtn ", String.valueOf(tempRadioBtn));
                    cmd = String.format("SELECT custom_evaluation_traits_table.id_custom_evaluationtraitsid " +
                            " FROM custom_evaluation_traits_table " +
                            " WHERE custom_evaluation_traits_table.id_evaluationtraitid = %s " +
                            " AND custom_evaluation_traits_table.custom_evaluation_order =  %s ", tempTrait, tempRadioBtn + 1);
                    crsr2 = dbh.exec(cmd);
                    cursor2 = (Cursor) crsr2;
                    dbh.moveToFirstRecord();
                    tempRadioBtn = cursor2.getInt(0);
                    Log.i("try ", String.valueOf(tempRadioBtn));
                } catch (Exception ex) {
                    tempRadioBtn = 0;
                    Log.i("catch ", String.valueOf(tempRadioBtn));
                }
                Log.i("out of try ", "before adding score to user.scores");
                Log.i("index ii ", String.valueOf(ii));
                user_scores.add(tempRadioBtn);
                Log.i("user_score ", String.valueOf(user_scores.get(ii)));
                Log.i("user_score ", String.valueOf(tempRadioBtn));
            }
            for (int ii = numberuserdataitems; ii < 5; ii++) {
//    	    		Log.i("in save scores ", "Filling remainder of user data array with zeros");
                user_scores.add(0);
            }
        } else {
            for (int ii = 0; ii < 5; ii++) {
//    				Log.i("in save scores ", "no user scores so make all 0");
                user_scores.add(0);
            }
        }
//    		Fill the user score variables from the user_scores array
        // todo this is hard coded for the testing we currently have but it should be pulled from database instead I think
        trait16_data = user_scores.get(0);
        Log.i("trait16_data ", String.valueOf(trait16_data));
//        trait16 contains the id_evaluationtraitid for the custom trait we are using
//        trait16_data contains the id_customevaluationtraitid primary key from the custom_evaluation_traits_table
//         It should be more generic to handle more variations or different traits.
        //  This covers the standard Trich testing breeding soundness exam
        if (trait16 == 46) {
            if (trait16_data == 31) {
                this_animal_alert = "Recheck " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 30) {
                this_animal_alert = "Unsatisfactory " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 29) {
                this_animal_alert = "Satisfactory " + mytoday + "\n" + this_animal_alert;
                ;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
        }
        //  This covers the Optimal Ag's Custom Version
        if (trait16 == 53) {
            if (trait16_data == 39) {
                this_animal_alert = "Unsatisfactory " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 38) {
                this_animal_alert = "Questionable " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 37) {
                this_animal_alert = "Satisfactory " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 36) {
                this_animal_alert = "Excellent " + mytoday + "\n" + this_animal_alert;
                ;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
        }
        //  This covers the Simple Sort option
        if (trait16 == 54) {
            if (trait16_data == 40) {
                this_animal_alert = "Keep " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 41) {
                this_animal_alert = "Ship " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 42) {
                this_animal_alert = "Cull " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
            if (trait16_data == 43) {
                this_animal_alert = "Other " + mytoday + "\n" + this_animal_alert;
                cmd = String.format("UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ", this_animal_alert, thisanimal_id);
                dbh.exec(cmd);
            }
        }
        trait17_data = user_scores.get(1);
        Log.i("trait17_data ", String.valueOf(trait17_data));
        trait18_data = user_scores.get(2);
        Log.i("trait18_data ", String.valueOf(trait18_data));
        trait19_data = user_scores.get(3);
        Log.i("trait19_data ", String.valueOf(trait19_data));
        trait20_data = user_scores.get(4);
        Log.i("trait20_data ", String.valueOf(trait20_data));

        // todo get all data before checking for needs data
        Log.i("before checkbox", " getting ready to get tissue or not ");
        boxtissue = (CheckBox) findViewById(R.id.checkBoxTakeTissue);
        if (boxtissue.isChecked()) {
            //	Go get which sample type was selected in the spinner
            sample_type_spinner = (Spinner) findViewById(R.id.sample_type_spinner);
            current_sample_type_id = sample_type_spinner.getSelectedItemPosition();
            current_sample_type_id = Integer.parseInt(sample_type_display_order.get(current_sample_type_id));
            Log.i("Update Database ", "sample type position " + current_sample_type_id);
            //	Go get which test was selected in the spinner
            sample_test_spinner = (Spinner) findViewById(R.id.sample_test_spinner);
            current_test_id = sample_test_spinner.getSelectedItemPosition();
            current_test_id = Integer.parseInt(sample_test_display_order.get(current_test_id));
            Log.i("Update Database ", "sample test position " + current_test_id);
            //	Go get which container was selected in the spinner
            sample_container_type_spinner = (Spinner) findViewById(R.id.sample_container_type_spinner);
            current_container_type_id = sample_container_type_spinner.getSelectedItemPosition();
            current_container_type_id = Integer.parseInt(sample_container_type_display_order.get(current_container_type_id));
            Log.i("Update Database ", "sample container type " + current_container_type_id);
            // go get which lab was selected in the spinner
            // todo verify this works if the display order of labs is changed
            lab_name_spinner = (Spinner) findViewById(R.id.lab_name_spinner);
            current_lab_name_id = lab_name_spinner.getSelectedItemPosition();
            current_lab_name_id = Integer.parseInt(possible_labs_id_order.get(current_lab_name_id));
            Log.i("Update Database ", "lab name " + current_lab_name_id);
            TV = (TextView) findViewById(R.id.sample_container_id);
            current_container_serial_number = TV.getText().toString();
            if (current_container_serial_number == null || current_container_serial_number.isEmpty()) {
                current_container_serial_number = "";
            }
            Log.i("container ", "serial number is " + current_container_serial_number);
            //  Go get the container expiration date
            TV = (TextView) findViewById(R.id.sample_exp_date);
            current_container_expiration = TV.getText().toString();
            if (current_container_expiration == null || current_container_expiration.isEmpty()) {
                current_container_expiration = "";
            }
            Log.i("sample taken ", "Before add record to tissue_sample_taken_table db");
            cmd = String.format("INSERT INTO animal_tissue_sample_taken_table " +
                            "(id_animalid, id_tissuesampletypeid, tissue_sample_date, " +
                            "tissue_sample_time, id_tissuesamplecontainertypeid, tissue_sample_container_id " +
                            ", tissue_sample_container_exp_date, created, modified ) " +
                            "values (%s, '%s', '%s', '%s', %s, '%s', '%s','%s','%s') "
                    , thisanimal_id, current_sample_type_id, mytoday, mytime, current_container_type_id
                    , current_container_serial_number, current_container_expiration, created, modified);

            Log.i("sample taken ", "add to tissue_sample_taken_table db cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("sample taken ", "after insert into tissue_sample_taken_table");
            // Need the "id_animaltissuesampletakenid of that record
            cmd = String.format("SELECT last_insert_rowid()");
            crsr = dbh.exec(cmd);
            cursor = (Cursor) crsr;
            dbh.moveToFirstRecord();
            id_animaltissuesampletakenid = dbh.getInt(0);
            Log.i("tissue sample ", "the sample taken id is " + String.valueOf(id_animaltissuesampletakenid));
            tissue_sample_lab_accession_id = "";
            tissue_test_results = "";
            tissue_test_results_date = "";
            tissue_test_results_time = "";
            id_tissue_test_results_id_animalexternalfileid = -1;
            cmd = String.format("INSERT INTO animal_tissue_test_request_table (id_animaltissuesampletakenid, id_tissuetestid " +
                            ", id_companylaboratoryid, tissue_sample_lab_accession_id" +
                            ", tissue_test_results, tissue_test_results_date" +
                            ", tissue_test_results_time, id_tissue_test_results_id_animalexternalfileid, created, modified " +
                            " ) values (%s, %s, %s, '%s', '%s', '%s', '%s', %s, '%s', '%s') "
                    , id_animaltissuesampletakenid, current_test_id, current_lab_name_id, "", "", "", "", -1, created, modified);
            Log.i("sample taken ", "add to tissue_test_request_table db cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("sample taken ", "after insert into animal_tissue_test_request_table_table");
        }
        // todo verify this works if the display order of owners is changed
        Log.i("container ", "expiration date is " + current_container_expiration);
        owner_name_spinner = (Spinner) findViewById(R.id.owner_name_spinner);
        owner_id_contactsid = owner_name_spinner.getSelectedItemPosition();
        owner_id_contactsid = possible_owners_id.get(owner_id_contactsid);

//        if (current_tag_type_id == 0 || owner_id_contactsid == 0 || current_breed_id == 0 ||
//                current_lab_name_id == 0) {
        if (owner_id_contactsid == 0 || current_breed_id == 0) {
            // Missing data so  display an alert
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(R.string.fill_fields)
                    .setTitle(R.string.fill_fields);
            builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialog, int idx) {
                    Button btn1;
                    // User clicked OK button
                    //  Set update database button green
                    btn1 = (Button) findViewById(R.id.update_database_btn);
                    btn1.setEnabled(true);
                    btn1.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
                }
            });
            AlertDialog dialog = builder.create();
            dialog.show();
        } else {
            Log.i("breed ", String.valueOf(current_breed_id));
            cmd = String.format("UPDATE animal_breed_table SET id_breedid = %s WHERE id_animalid = %s ", current_breed_id, thisanimal_id);
            dbh.exec(cmd);
            Log.i("breed ", String.valueOf(current_breed_id));
            // Calculate the age in days for this animal for this evaluation to fill the age_in_days field
            cmd = String.format("SELECT julianday(birth_date) FROM animal_table WHERE id_animalid = '%s'", thisanimal_id);
            Log.i("get birthdate eval ", cmd);
            dbh.exec(cmd);
            crsr3 = dbh.exec(cmd);
            cursor3 = (Cursor) crsr3;
            dbh.moveToFirstRecord();
            temp_integer = (int) Utilities.GetJulianDate() - (dbh.getInt(0));
            Log.i("get age in days ", String.valueOf(temp_integer));
            cmd = String.format("INSERT INTO animal_evaluation_table (id_animalid, " +
                            "trait_name01, trait_score01, trait_name02, trait_score02, trait_name03, trait_score03, " +
                            "trait_name04, trait_score04, trait_name05, trait_score05, trait_name06, trait_score06," +
                            "trait_name07, trait_score07, trait_name08, trait_score08, trait_name09, trait_score09, " +
                            "trait_name10, trait_score10, trait_name11, trait_score11, trait_name12, trait_score12, " +
                            "trait_name13, trait_score13, trait_name14, trait_score14, trait_name15, trait_score15, " +
                            "trait_name16, trait_score16, trait_name17, trait_score17, trait_name18, trait_score18, " +
                            "trait_name19, trait_score19, trait_name20, trait_score20, animal_rank, number_animals_ranked, " +
                            "trait_units11, trait_units12, trait_units13, trait_units14, trait_units15, eval_date, eval_time, age_in_days, created, modified) " +
                            "values (%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s," +
                            "%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,'%s','%s', %s,%s,%s,%s,%s,'%s','%s',%s,'%s','%s') ",
                    thisanimal_id, trait01, trait01_data, trait02, trait02_data, trait03, trait03_data,
                    trait04, trait04_data, trait05, trait05_data, trait06, trait06_data,
                    trait07, trait07_data, trait08, trait08_data, trait09, trait09_data,
                    trait10, trait10_data, trait11, trait11_data, trait12, trait12_data,
                    trait13, trait13_data, trait14, trait14_data, trait15, trait15_data,
                    trait16, trait16_data, trait17, trait17_data, trait18, trait18_data,
                    trait19, trait19_data, trait20, trait20_data, blank_space, blank_space,
                    trait11_unitid, trait12_unitid, trait13_unitid, trait14_unitid, trait15_unitid, mytoday, mytime, temp_integer, created, modified);
            Log.i("save eval ", cmd);
            dbh.exec(cmd);

            //  Go get the note if there is one
            TV = (TextView) findViewById(R.id.note_text);
            current_note = TV.getText().toString();
            Log.i("add note ", "add to animal_note_table this note " + current_note);
            //  Update the note if there is one
            if (TextUtils.isEmpty(current_note)) {
                // doing nothing
                Log.i("add note ", "empty note ");
            } else {

                // todo add a section for some pre-defined notes for standard problems or issues
                // Look in LambTracker for how that handles predefined notes.

                cmd = String.format("insert into animal_note_table (id_animalid, note_text, note_date, note_time, id_predefinednotesid, created, modified) " +
                                "Values (%s, '%s', '%s', '%s', %s, '%s', '%s')"
                        , thisanimal_id, current_note, mytoday, mytime, '0', created, modified);
                //                    , thisanimal_id, StringEscapeUtils.current_note.replace("'","`"), mytoday, mytime);
                Log.i("add note ", "add to animal_note_table db cmd is " + cmd);
                dbh.exec(cmd);
                Log.i("add note ", "after add to animal_note_table db cmd is " + cmd);
            }
            // todo Need to see if the ownership history and location history tables are correct and if not then update them both
            // look for all the ownership records for this animal and then find the latest one
            cmd = String.format("SELECT id_animalid, to_id_contactid FROM  (SELECT id_animalid, MAX(transfer_date) " +
                    " , to_id_contactid, id_animalownershiphistoryid FROM animal_ownership_history_table GROUP BY id_animalid) " +
                    " AS last_owner WHERE id_animalid = %s ", thisanimal_id);
            Log.i("ownership history ", " db cmd is " + cmd);
            ownercrsr = dbh.exec(cmd);
            ownerCursor = (Cursor) ownercrsr;
            dbh.moveToFirstRecord();
            last_owner = (ownerCursor.getInt(1));
            if (last_owner == owner_id_contactsid) {
                // same last owner no need to change the info
                Log.i("update ownership", " same last owner ");
            } else {
                // need to update owner and location records
                // todo hard coded for sold for breeding might need to change
                cmd = String.format("INSERT into animal_ownership_history_table (id_animalid, transfer_date, from_id_contactid, " +
                        "to_id_contactid, id_transferreasonid, sell_price, sell_price_id_unitsid, created, modified) " +
                        "Values (%s, '%s', %s, %s, %s, %s, %s, '%s', '%s' )", thisanimal_id, mytoday, last_owner, owner_id_contactsid, 1, 0.0, 1, created, modified);
                Log.i("update ownership", " history db cmd is " + cmd);
                dbh.exec(cmd);
                // now update the location history table
                // first get the last location for this animal
                cmd = String.format("SELECT id_animalid, to_id_premiseid FROM  (SELECT id_animalid, MAX(movement_date) " +
                        " , to_id_premiseid, id_animallocationhistoryid FROM animal_location_history_table GROUP BY id_animalid) " +
                        " AS last_location WHERE id_animalid = %s ", thisanimal_id);
                Log.i("update location", " history db cmd is " + cmd);
                locationcrsr = dbh.exec(cmd);
                locationCursor = (Cursor) locationcrsr;
                dbh.moveToFirstRecord();
                last_location = (locationCursor.getInt(1));
                // Next get the new premise where the animal is going

                // todo currently putting in the old owner's premise id for both from and to need a query here the cross references the new owner to the correct premise
                to_id_premiseid = last_location;

                cmd = String.format("INSERT into animal_location_history_table (id_animalid, movement_date, from_id_premiseid, " +
                        "to_id_premiseid, created, modified ) Values (%s, '%s', %s, %s, '%s', '%s')", thisanimal_id, mytoday, last_location, to_id_premiseid, created, modified);
                dbh.exec(cmd);
            }

            // todo this fails if you look up mixed species animals due to the breed spinner being set to the wrong species' list
            animal_breed_spinner = (Spinner) findViewById(R.id.animal_breed_spinner);
            current_breed_id = animal_breed_spinner.getSelectedItemPosition();
            current_breed_id = Integer.parseInt(animal_breed_id_order.get(current_breed_id));
//        Get the breed abbreviation for the selected breed and add to the summary info.
            cmd = String.format("SELECT breed_abbrev from breed_table where id_breedid = '%s'", current_breed_id);
            breedcrsr = dbh.exec(cmd);
            breedCursor = (Cursor) breedcrsr;
            dbh.moveToFirstRecord();
//        Add the breed code to the summary data here
            breed_code = Cursors.getString(breedCursor, BreedTable.Columns.ABBREVIATION); // Breed code

            ageinyears = String.valueOf(age_year_spinner.getSelectedItem());
//        Trait11 is scrotal circumgerence, trait 14 is body condition score
            summary_data = LastEID.substring(13, 16) + " - " + ageinyears + " - " + breed_code + " - " + String.valueOf(trait11_data) + " - " + String.valueOf(trait14_data);
            Log.i("summary", summary_data);

            //  Set update database button green
            btn = (Button) findViewById(R.id.update_database_btn);
            btn.setEnabled(true);
            btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));

            //  Set Print Label button Green
            btn = (Button) findViewById(R.id.print_label_btn);
            btn.setEnabled(true);
            btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));

//        clearBtn( null );
        }
    }
    private void CheckForPrint() {
        if (ReadyToPrint) {

       Intent print = new Intent(MaleBreeding.this, StartMenu.class);
            print.putExtra(Intent.EXTRA_STREAM, StartMenu.tempFileForBarcodePrinting(this));
            print.setType("image/png");
            if (AutoPrint) {
                print.addFlags(Intent.FLAG_ACTIVITY_NO_USER_ACTION);
            };
       startActivity(print);

            ReadyToPrint = false;
            Button btn = (Button) findViewById( R.id.print_label_btn );
            btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
            btn.setEnabled(false);
            return;
        }
    }

    @Override
    public void onResume (){
        super.onResume();
        if (checkRequiredPermissions()) {
            Log.i("Breeding", " OnResume");
            CheckIfServiceIsRunning();

//		scanEid( null );
            Log.i("Breeding", " OnResume after Check if service is running");
            CheckForPrint();
            // Re-draw the screen when we come back from the update tags activity
            btn2 = (Button) findViewById(R.id.look_up_animal_btn);
            btn2.performClick();
        }
        bluetoothWatcher.startWatching();
    }

    @Override
    public void onPause (){
        super.onPause();
        Log.i("Breeding", " OnPause");
        doUnbindService();
        doUnbindbaacodeService();
        doUnbindScaleService();
        bluetoothWatcher.stopWatching();
    }

    public void scanTSU( View v){
        if (mBaaCodeService != null) {
            try {
                //Start baacodeService sending tags
                Message msg = Message.obtain(null, baacodeService.MSG_SEND_ME_TAGS);
                Log.i("MaleBreeding", " after baacode send me tags msg sent ");
                msg.replyTo = mMessenger;
                Log.i("MaleBreeding", " after msg.reply in scanTSU part ");
                mBaaCodeService.send(msg);
                //	make the scan baacode button green
                Button btn = (Button) findViewById(R.id.scan_sample_container_btn);
                btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
                boxtissue = (CheckBox) findViewById(R.id.checkBoxTakeTissue);
                boxtissue.setChecked(true);
                Log.i("MaleBreeding", " set to scan TSU ");
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    public void doNote( View v )
    {
        Utilities.takeNote(v, thisanimal_id, this);
    }

    // user clicked the "next record" button
    public void nextRecord( View v)
    {
        Log.i("in nextRecord", "this animal ID is " + String.valueOf(thisanimal_id));
        Log.i("in nextRecord", " the animal cursor is of size " + String.valueOf(numberanimals));
        Log.i("in nextRecord", " record number is " + String.valueOf(recNo));
        Log.i("in nextRecord", "before moving the cursor ");
        //	Clear out the display first
        clearBtn( v );
        //	Go get the animal id of this record
        Log.i("in next record", "this animal ID is " + String.valueOf(thisanimal_id));
        animalcursor.moveToNext();
        Log.i("in next record", "after moving the cursor ");
        thisanimal_id = animalcursor.getInt(0);
        Log.i("in next record", "this animal ID is " + String.valueOf(thisanimal_id));
        recNo         += 1;
        Log.i("in nextRecord", " first record number is " + String.valueOf(recNo));
        Log.i("in nextRecord", " before formatAnimalRecord ");
        formatAnimalRecord(v);
//    	I've moved forward so I need to enable the previous record button and make it green
        Button btn = (Button) findViewById( R.id.prev_rec_btn );
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
        Log.i("in nextRecord", " record number is " + String.valueOf(recNo));
        Log.i("in nextRecord", " number animal records is " + String.valueOf(numberanimals));
        Log.i("in nextRecord", " before test disable next button ");

        if (recNo == (numberanimals)) {
            // at end so disable next record button
            Button btn2 = (Button) findViewById( R.id.next_rec_btn );
            btn2.setEnabled(false);
        }
    }

    // user clicked the "previous record" button
    public void previousRecord( View v){
        //	    	Clear out the display first
        clearBtn( v );
        Log.i("in prev record", "this animal ID is " + String.valueOf(thisanimal_id));
        animalcursor.moveToPrevious();
        Log.i("in prev record", "after moving the cursor ");
        thisanimal_id = animalcursor.getInt(0);
        Log.i("in prev record", "this animal ID is " + String.valueOf(thisanimal_id));
        recNo         -= 1;
        formatAnimalRecord(v);
        // I've moved back so enable the next record button
        Button btn = (Button) findViewById( R.id.next_rec_btn );
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
        btn.setEnabled(true);
        if (recNo == 1) {
            // at beginning so disable prev record button
            Button btn2 = (Button) findViewById( R.id.prev_rec_btn );
            btn2.setEnabled(false);
        }
    }

    public void addAnimal( View v ){
        Log.i("addAnimal", " at the beginning");
        Intent i = null;
        i = new Intent(MaleBreeding.this, AddAnimal.class);
        i.putExtra("tagtype", current_tag_type_id);
        i.putExtra("tagnumber", current_tag_number);
        MaleBreeding.this.startActivity(i);
    }
    
    public void updateTags (View v){
        Log.i("updateTags btn", " at the beginning");
        Intent i = null;
        if (thisanimal_id == 0){
            return;
        }
        i = new Intent(MaleBreeding.this, UpdateTags.class);
        Log.i("breeding soundness", " before send to update this animal ID is  " + String.valueOf(thisanimal_id));
        i.putExtra("id_animalid", thisanimal_id);
        i.putExtra("animal_eid", LastEID);
        MaleBreeding.this.startActivity(i);
    }


    public void clearBtn( View v )
    {
        // clear out the display of everything
        TextView TV ;
        ScrollView sv;
        // TODO: Should be the default tag type here not a fixed one
        tag_type_spinner.setSelection(1);
        //  Set update database button green
        btn = (Button) findViewById( R.id.update_database_btn );
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
        TableLayout table;
        TV = (TextView) findViewById( R.id.inputText );
        TV.setText( "" );
        TV = (TextView) findViewById( R.id.note_text );
        TV.setText( "" );
        TV = (TextView) findViewById( R.id.sample_container_id );
        TV.setText( "" );
        CheckBox mCheckBox = (CheckBox) findViewById(R.id.checkBoxTakeTissue);
        mCheckBox.setChecked(true); // set to take a tissue sample by default
        //  Clear out the tag list
        Log.i("clear btn", "before changing myadapter");
        try {
            myadapter.changeCursor(null);
        } catch (Exception e) {
            // In this case there is no adapter so do nothing
        }
        try {
            //	Clear the real scored traits
            table = (TableLayout) findViewById(R.id.TableLayout02);
            if (numberrealdataitems != 0){
                for( int ii = 0; ii < numberrealdataitems; ii++ ){
                    TableRow row1= (TableRow)table.getChildAt(ii);
                    TV = (EditText ) row1.getChildAt(1);
                    TV.setText ( "" );
                }
                //  move the scroll view up to the top of the real traits
                sv = (ScrollView)findViewById(R.id.scroll02);
                sv.scrollTo(0,0);
            }
            //	Clear the radio group checks
//			Log.i("in clear button", " number radio group traits is " + String.valueOf(nRecs3));
            table = (TableLayout) findViewById(R.id.TableLayout03);
            if (numberuserdataitems != 0) {
                for(int ii = 0; ii < numberuserdataitems; ii++ ){
                    TableRow row1= (TableRow)table.getChildAt(ii);
                    RadioGroup rg = ((RadioGroup) row1.findViewById(R.id.radioGroup1));
                    rg.clearCheck();
                }
                // move the scroll view up to the top of the radio traits
                sv = (ScrollView)findViewById(R.id.scroll03);
                sv.scrollTo(0,0);
            }
        }catch (Exception e){
            //	something failed so log it
			Log.i("in clear button", " in catch of try clearing rating, real and radio groups " );
        }
        // make the alert button normal and disabled
        btn = (Button) findViewById( R.id.alert_btn );
        btn.setEnabled(false);
        //	make the scan eid button red
        btn = (Button) findViewById( R.id.scan_eid_btn );
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
    }
    public boolean tableExists (String table){
        try {
            dbh.exec("select * from "+ table);
            return true;
        } catch (SQLiteException e) {
            return false;
        }
    }
    public void showAlert(View v) {
        // Display alerts here
        AlertDialog.Builder builder = new AlertDialog.Builder( this );
        builder.setMessage( alert_text )
                .setTitle( R.string.alert_warning );
        builder.setPositiveButton( R.string.ok, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int idx) {
                // User clicked OK button
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }
    public void notImplemented (View v ) {
        // Display alerts here
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage("This is not yet implemented.")
                .setTitle(R.string.alert_warning);
        builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int idx) {
                // User clicked OK button
                ;
//                finish();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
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

    @Override
    public void onDestroy(){
        super.onDestroy();
        dbh.close();
    }
}