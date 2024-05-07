package com.weyr_associates.animaltrakkerfarmmobile;


import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.LightingColorFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.weyr_associates.animaltrakkerfarmmobile.database.BreedTable;
import com.weyr_associates.animaltrakkerfarmmobile.database.Cursors;
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable;
import com.weyr_associates.animaltrakkerfarmmobile.database.IdTypeTable;
import com.weyr_associates.animaltrakkerfarmmobile.main.MainActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import kotlin.Unit;

public class SimpleAddAnimal extends AppCompatActivity {
    private DatabaseHandler dbh;
    String cmd;
    public Button button, btn, btn2;
    public Spinner first_tag_type_spinner, first_tag_location_spinner, first_tag_color_spinner;
    public Spinner second_tag_type_spinner, second_tag_location_spinner, second_tag_color_spinner;
    public Spinner third_tag_type_spinner, third_tag_location_spinner, third_tag_color_spinner;
    public Spinner animal_sex_spinner;
    public int first_tag_type_id, second_tag_type_id, third_tag_type_id;
    public String first_tag_location, second_tag_location, third_tag_location;// these are the defaults based on tag type
    public String tag1_loc,tag2_loc,tag3_loc;
    public String first_tag_color, second_tag_color, third_tag_color;// these are the defaults based on tag type
    public int first_tag_official_id, second_tag_official_id, third_tag_official_id ;
    public String this_tag_color, this_tag_location;
    public String first_tag_type, second_tag_type, third_tag_type;
    public String first_tag_number, second_tag_number, third_tag_number;
    public List<String> tag_types, tag_locations, tag_colors;
    public List<String> tag_location_id_order, tag_location_display_order;
    public List<String> tag_types_display_order, tag_types_id_order;
    public List<String> tag_color_display_order, tag_color_id_order;
    public List<String> animal_sex;
    public List<Integer> animal_sex_id_order, animal_sex_display_order;
    public Spinner animal_breed_spinner;
    public List<String> animal_breed, animal_breed_id_order, animal_breed_display_order;
    public int thisanimal_id, foster_dam_id, surrogate_dam_id;
    public String animal_name, birth_time, weaned_date, death_date, alert, hand_reared, created, modified;
    public String id_deathreasonid, id_managementgroupid, birth_weight, inbreeding, birth_weight_id_unitsid;
    public int id_birthtypeid, rear_type, sire_id, dam_id, id_breeder_id_contactid;
    public int birth_order;
    public Spinner age_month_spinner;
    public List<String> age_months;
    public Spinner age_year_spinner;
    public List<String> age_years;
    public int owner_id_contactid, current_breed_id, owner_id_premiseid;
    public int current_age_year, current_age_month;
    public String current_birth_date;
    public int breed_location, owner_location;
    public String id_breeder_id_premiseid, id_owner_id_premiseid;
    public int default_owner;
    public String default_species, default_sex, default_breed;
    public int current_sex_id;
    public Spinner owner_name_spinner;
    public List<String> possible_owners;
    public List<Integer> possible_owners_id, possible_owners_id_order;
    public Cursor cursor, animalCursor, tagCursor, breedCursor, ownerCursor, tagLocationCursor, tagColorCursor, sexCursor;
    public Object crsr, animalcrsr, tagcrsr, breedcrsr, ownercrsr, taglocationcrsr, tagcolorcrsr, sexcrsr;

    public String tag_country_code;
    ArrayAdapter<String> dataAdapter;
    public Map<String,Integer> animaltrakker_defaults;
    public Date today;

    private String LabelText = "";
    private String EID = "";
//    private String TrichTag = "Unknown";
//    private String TrichTagColor = "White";
//    public String ThirdTag = "Unknown";
//    public String ThirdTagColor = "Unknown";
 //   public String ThirdTagType = "Farm";
    private String BAA = "";
    private String AnimalName = "";
    private Boolean AutoPrint = false;
    private Boolean SoundnessSummary = false;
    private Boolean ReadyToPrint = false;

    Messenger mService = null;
    Messenger mScaleService = null;
    Messenger mBaaCodeService = null;
    boolean mIsBound;
    boolean mIsScaleBound;
    boolean mIsBAABound;

    final Messenger mMessenger = new Messenger(new SimpleAddAnimal.IncomingHandler());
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
                case eidService.MSG_UPDATE_STATUS:
                    Bundle b1 = msg.getData();
                    String State;
                    State = (b1.getString("stat"));
                    if (State == "Connected") {
                        btn = findViewById(R.id.bt_btn);
                        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
                    } else {
                        btn = findViewById(R.id.bt_btn);
                        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
                    }
                    break;
                case eidService.MSG_NEW_EID_FOUND:
                    Bundle b2 = msg.getData();
                    LastEID = (b2.getString("info1"));
//				    We have a good whole EID number
                    gotEID(null);
                    break;
                case scaleService.MSG_NEW_SCALE_FOUND:
                    Bundle b3 = msg.getData();
                    Weight = (b3.getString("info1"));
//				    Log.i("BullTest", "Got Weight.");
//				    We have a good whole Scale weight
                    gotWeight(null);
                    break;
                case baacodeService.MSG_NEW_Baacode_FOUND:
                    Bundle b4 = msg.getData();
                    LastBAA = (b4.getString("info1"));
                    Log.i("SimpleAdd", "Got BaaCode.");
//				    We have a good baacode
                    gotBAA(null);
                    break;
                case eidService.MSG_UPDATE_LOG_APPEND:
//				    Log.i("BullTest ", "Add to Log.");
                    break;
                case baacodeService.MSG_UPDATE_LOG_APPEND:
                    Log.i("SimpleAdd", "Baacode data received");
                    Bundle b5 = msg.getData();
                    Log.i("SimpleAdd", "BaaCode logappend.");
                    break;
                case eidService.MSG_UPDATE_LOG_FULL:
//				    Log.i("BullTest ", "Log Full.");
                    break;
                case eidService.MSG_THREAD_SUICIDE:
//				    Log.i("BullTest", "Service informed Activity of Suicide.");
                    doUnbindService();
                    stopService(new Intent(SimpleAddAnimal.this, eidService.class));
                    break;
                case baacodeService.MSG_THREAD_SUICIDE:
//				    Log.i("BullTest", "Service informed Activity of Suicide.");
                    doUnbindbaacodeService();
                    stopService(new Intent(SimpleAddAnimal.this, baacodeService.class));
                    break;
                case scaleService.MSG_THREAD_SUICIDE:
//				Log.i("BullTest", "Service informed Activity of Suicide.");
                    doUnbindScaleService();
                    stopService(new Intent(SimpleAddAnimal.this, scaleService.class));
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
            Log.i("SimpleAdd", "At scaleService Disconnected.");
            mScaleService = null;
        }
    };

    //  baacode service connection & disconnection
    public ServiceConnection mbaacodeConnection = new ServiceConnection() {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mBaaCodeService = new Messenger(service);
            Log.i("SimpleAdd", "At baacodeService.");
            try {
                //Register client with service
                Message msg = Message.obtain(null, baacodeService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("SimpleAdd", "At baacodeService exception.");
                // In this case the service has crashed before we could even do anything with it
            }
            //Update status
            try {
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("SimpleAdd", "At baacodeService update status crash.");
                // In this case the service has crashed before we could even do anything with it
            }
            //Request full log from service.
            try {
                //Update status
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("SimpleAdd", "At baacodeService update log full crash.");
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
        Log.i("SimpleAdd", "At eid isRunning?.");
        if (eidService.isRunning()) {
//			Log.i("SimpleAdd", " eidService is running");
            doBindService();
        } else {
//			Log.i("SimpleAdd", " eidService is not running, start it");
            startService(new Intent(SimpleAddAnimal.this, eidService.class));
            doBindService();
        }
        if (scaleService.isScaleRunning()) {
//			Log.i("SimpleAdd", " check if scaleService is running");
            doBindScaleService();
        } else {
//			Log.i("SimpleAdd", " scaleService is not running, start it");
            startService(new Intent(SimpleAddAnimal.this, scaleService.class));
            doBindScaleService();
        }
        if (baacodeService.isBaaRunning()) {
            //  Log.i("SimpleAdd", " check if baacodeService service is running");
            doBindbaacodeService();
        } else {
            Log.i("SimpleAdd", " baacodeService is not running, start it");
            startService(new Intent(SimpleAddAnimal.this, baacodeService.class));
            Log.i("SimpleAdd", "At baacodeService service started");
            doBindbaacodeService();
            Log.i("SimpleAdd", "At baacodeService service bound");
        }
    }

    ;

    //  Bind services, should be one set of bind & unbind methods for eid, scale and baacode
    //  First is the eid service bind
    void doBindService() {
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
            }
        }
//		Log.i("Breeding", "At doBind5.");
    }

    //     Next the unbind eid servides
    void doUnbindService() {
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

    //      Now for the scale service bind
    void doBindScaleService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("SimpleAdd", "At doBind1.");
        bindService(new Intent(this, scaleService.class), mScaleConnection, Context.BIND_AUTO_CREATE);
//		Log.i("SimpleAdd", "At doBind2.");
        mIsScaleBound = true;
    }

    //      And unbind
    void doUnbindScaleService() {
//		Log.i("SimpleAdd", "At DoUnbindscaleservice");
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
        Log.i("SimpleAdd", "At baacode bind1.");
        bindService(new Intent(this, baacodeService.class), mbaacodeConnection, Context.BIND_AUTO_CREATE);
        mIsBAABound = true;
        if (mBaaCodeService != null) {
            try {
                //Request status update
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
//			Log.i("SimpleAdd", "At baacode bind2.");
                //Request full log from service.
                msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
//			Log.i("SimpleAdd", "message exception bind");
            }
        }
    }

    /// baacode unbind
    void doUnbindbaacodeService() {
        Log.i("SimpleAdd", "At baacodeUnbindservice");
        if (mBaaCodeService != null) {
            try {
                //Stop baacodeService from sending tags
                Message msg = Message.obtain(null, baacodeService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                Log.i("SimpleAdd", "At baacode unbind.");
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
//        	   	TextView TV = (TextView) findViewById (R.id.eidText);
//        	   	TV.setText( LastEID );
//         		Log.i("SimpleAdd", "Got EID " + LastEID);
        TextView TV = (TextView) findViewById(R.id.inputText);
        TV.setText(LastEID);
        TV = (TextView) findViewById(R.id.first_new_tag_number);
        TV.setText(LastEID);
        Log.i("in gotEID ", "with LastEID of " + LastEID);
//        btn2 = (Button) findViewById(R.id.look_up_animal_btn);
//        btn2.performClick();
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
        setContentView(R.layout.simple_add_animal);
        View v = null;
        TextView TV;
        String dbfile = getString(R.string.real_database_file);
        Log.i("SimpleAdd", " after get database file");
        dbh = new DatabaseHandler(this, dbfile);
        // Get the defaults and fill the defaults list for use later.
        animaltrakker_defaults = DefaultSettingsTable.readAsMapFrom(dbh);
        ////////////////////////////////////
        CheckIfServiceIsRunning();
        Log.i("SimpleAdd", "back from isRunning");
        ////////////////////////////////////
        LoadPreferences(true);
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
            Log.i("add animal", "animal_breed_id_order " + breedId);
            String breedName = Cursors.getString(breedCursor, BreedTable.Columns.NAME);
            animal_breed.add(breedName);
            Log.i("add animal", "animal_breed" + breedName);
            String breedDisplayOrder = Cursors.getString(breedCursor, BreedTable.Columns.ORDER);
            animal_breed_display_order.add(breedDisplayOrder);
            Log.i("add animal", "animal_breed_display_order " + breedDisplayOrder);
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, animal_breed);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        animal_breed_spinner.setAdapter(dataAdapter);
        //  Need to first get the default which is the actual primary key in the breed_table
        //  Then need to find the spinner number that corresponds to that breed
        default_breed = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BREED_ID));
        Log.i("add animal", " breed default is " + default_breed);
        breed_location = animal_breed_id_order.indexOf(default_breed);
        Log.i("add animal", " breed location is " + breed_location);
        //  Then set the spinner to that number
        animal_breed_spinner.setSelection((breed_location));

        // Fill the Sex Spinner
        animal_sex = new ArrayList<String>();
        animal_sex_id_order = new ArrayList<Integer>();
        animal_sex_display_order = new ArrayList<Integer>();
        // Select All fields from species table to build the spinner
        //todo get species from defaults not just for sheep
        cmd = "select * from sex_table where id_speciesid = 1 ";
        Log.i("add animal", " sex spinner command is " + cmd);
        sexcrsr = dbh.exec(cmd);
        sexCursor = (Cursor) sexcrsr;
        dbh.moveToFirstRecord();
        animal_sex.add("Select Animal Sex");
        animal_sex_id_order.add(0);
        animal_sex_display_order.add(0);
        Log.i("add animal", " fill sex spinner added first option ");
        // looping through all rows and adding to list
        for (sexCursor.moveToFirst(); !sexCursor.isAfterLast(); sexCursor.moveToNext()) {
            animal_sex_id_order.add(sexCursor.getColumnIndex("id_sexid"));
            Log.i("add animal", " sex id order to add is " + dbh.getInt(sexCursor.getColumnIndex("id_sexid")));
            animal_sex.add(dbh.getStr(sexCursor.getColumnIndex("sex_name")));
            Log.i("add animal", " tag type to add is " + sexCursor.getString(1));
            animal_sex_display_order.add(sexCursor.getColumnIndex("sex_display_order"));
            Log.i("add animal", " tag type display order to add is " + sexCursor.getString(5));
        }

        animal_sex_spinner = (Spinner) findViewById(R.id.animal_sex_spinner);
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, animal_sex);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        animal_sex_spinner.setAdapter(dataAdapter);
        animal_sex_spinner.setSelection(0);

        // Fill the Tag Type Spinners
        tag_types = new ArrayList<String>();
        tag_types_id_order = new ArrayList<String>();
        tag_types_display_order = new ArrayList<String>();
        // Select All fields from id types to build the spinner
        cmd = "select * from id_type_table order by id_type_display_order";
        Log.i("add animal", " tag spinner command is " + cmd);
        tagcrsr = dbh.exec(cmd);
        tagCursor = (Cursor) tagcrsr;
        dbh.moveToFirstRecord();
        tag_types.add("Select ID Type");
        tag_types_id_order.add("tag_types_id");
        tag_types_display_order.add("tag_type_display_order");
        Log.i("add animal", " fill tag spinner added first option ");
        // looping through all rows and adding to list
        for (tagCursor.moveToFirst(); !tagCursor.isAfterLast(); tagCursor.moveToNext()) {
            String tagId = Cursors.getString(tagCursor, IdTypeTable.Columns.ID);
            tag_types_id_order.add(tagId);
            Log.i("add animal", " tag type id order to add is " + tagId);
            String tagName = Cursors.getString(tagCursor, IdTypeTable.Columns.NAME);
            tag_types.add(tagName);
            Log.i("add animal", " tag type to add is " + tagName);
            String tagDisplayOrder = Cursors.getString(tagCursor, IdTypeTable.Columns.ORDER);
            tag_types_display_order.add(tagDisplayOrder);
            Log.i("add animal", " tag type display order to add is " + tagDisplayOrder);
        }
// todo fix this with the new primary, secondary and tertiary tag type defaults rather than by species.
        first_tag_type_spinner = (Spinner) findViewById(R.id.first_tag_type_spinner);
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_types);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        first_tag_type_spinner.setAdapter(dataAdapter);
        first_tag_type = "Electronic";
        first_tag_type_id = tag_types.indexOf(first_tag_type);
        first_tag_type_spinner = (Spinner) findViewById(R.id.first_tag_type_spinner);
        first_tag_type_spinner.setSelection(first_tag_type_id); // electronic tag

        second_tag_type_spinner = (Spinner) findViewById(R.id.second_tag_type_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_types);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        second_tag_type_spinner.setAdapter(dataAdapter);
        second_tag_type = "Farm";
        second_tag_type_id = tag_types.indexOf(second_tag_type);
        second_tag_type_spinner = (Spinner) findViewById(R.id.second_tag_type_spinner);
        second_tag_type_spinner.setSelection(second_tag_type_id); // farm tag

        third_tag_type_spinner = (Spinner) findViewById(R.id.third_tag_type_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_types);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        third_tag_type_spinner.setAdapter(dataAdapter);
        third_tag_type = "Paint";
        third_tag_type_id = tag_types.indexOf(third_tag_type);
        third_tag_type_spinner = (Spinner) findViewById(R.id.third_tag_type_spinner);
        third_tag_type_spinner.setSelection(third_tag_type_id);

        tag_locations = new ArrayList<String>();
        tag_location_id_order = new ArrayList<String>();
        tag_location_display_order = new ArrayList<String>();
        // Select All fields from id types to build the spinner
        cmd = "select * from id_location_table order by id_location_display_order";
        Log.i("AddAnimal ", "command is " + cmd);
        taglocationcrsr = dbh.exec(cmd);
        tagLocationCursor = (Cursor) taglocationcrsr;
        dbh.moveToFirstRecord();
        tag_locations.add("Location");
        tag_location_id_order.add("tag_location_id");
        tag_location_display_order.add("tag_location_display_order");
        Log.i("AddAnimal ", "added first option ");
        // looping through all rows and adding to list
        for (tagLocationCursor.moveToFirst(); !tagLocationCursor.isAfterLast(); tagLocationCursor.moveToNext()) {
            tag_location_id_order.add(tagLocationCursor.getString(0));
            tag_locations.add(tagLocationCursor.getString(1));
            tag_location_display_order.add(tagLocationCursor.getString(3));
        }

        tag_colors = new ArrayList<String>();
        tag_color_id_order = new ArrayList<String>();
        tag_color_display_order = new ArrayList<String>();
        // Select All fields from id types to build the spinner
        cmd = "select * from id_color_table order by id_color_display_order";
        Log.i(" add animal", " fill tag color spinner command is " + cmd);
        tagcolorcrsr = dbh.exec(cmd);
        tagColorCursor = (Cursor) tagcolorcrsr;
        dbh.moveToFirstRecord();
        tag_colors.add("Color");
        tag_color_id_order.add("tag_color_id");
        tag_color_display_order.add("tag_color_display_order");
        Log.i("add animal", "fill tag color spinner added first option ");
        // looping through all rows and adding to list
        for (tagColorCursor.moveToFirst(); !tagColorCursor.isAfterLast(); tagColorCursor.moveToNext()) {
            tag_color_id_order.add(tagColorCursor.getString(0));
            tag_colors.add(tagColorCursor.getString(1));
            tag_color_display_order.add(tagColorCursor.getString(3));
        }

        first_tag_type = first_tag_type_spinner.getSelectedItem().toString();
        first_tag_official_id = 0;
        switch (first_tag_type) {
            case "Federal":
                Log.i("add animal", " current_tag_type Federal");
                first_tag_official_id = 1;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FED_TAG_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FED_TAG_COLOR_MALE));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf (first_tag_color));
                break;
            case "Electronic":
                Log.i("add animal", " current_tag_type Electronic");
                first_tag_official_id = 0;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.EID_TAG_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.EID_TAG_COLOR_MALE));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                break;
            case "Paint":
                Log.i("add animal", " current_tag_type Paint");
                first_tag_official_id = 0;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.PAINT_MARK_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.PAINT_MARK_COLOR));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                break;
            case "Farm":
                Log.i("add animal", " current_tag_type Farm");
                first_tag_official_id = 0;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FARM_TAG_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FARM_TAG_COLOR_MALE));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                break;
            case "Tattoo":
                Log.i("add animal", " current_tag_type Tattoo");
                first_tag_official_id = 0;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TATTOO_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TATTOO_COLOR));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                break;
            case "Trich":
                Log.i("add animal", " current_tag_type Trich");
                first_tag_official_id = 0;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_COLOR_MALE));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                this_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_LOCATION));
                break;
            case "NUES":
                Log.i("add animal", " current_tag_type NUES");
                first_tag_official_id = 1;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.NUES_TAG_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.NUES_TAG_COLOR_MALE));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                break;
            case "Bangs":
                Log.i("add animal", " current_tag_type Bangs");
                first_tag_official_id = 1;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BANGS_TAG_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BANGS_TAG_COLOR_MALE));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                break;
            case "Freeze Brand":
                Log.i("add animal", " current_tag_type Freeze Brand");
                first_tag_official_id = 0;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FREEZE_BRAND_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = "3"; //Set to white for freeze brands
                break;
            case "Sale Order":
                Log.i("add animal", " current_tag_type Sale Order");
                first_tag_official_id = 0;
                first_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.SALE_ORDER_TAG_LOCATION));
                first_tag_location = String.valueOf(tag_location_id_order.indexOf(first_tag_location));
                first_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.SALE_ORDER_TAG_COLOR_MALE));
                first_tag_color = String.valueOf(tag_color_id_order.indexOf(first_tag_color));
                break;
            // todo add name, split and notch ID stuff here
            case "Split":
            case "Name":
            case "Notch":
                Log.i("add animal", " not yet implemented tag types");
                break;
        }
        second_tag_type = second_tag_type_spinner.getSelectedItem().toString();
        second_tag_official_id = 0;
        switch (second_tag_type) {
            case "Federal":
                Log.i("add animal", " current_tag_type Federal");
                second_tag_official_id = 1;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FED_TAG_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FED_TAG_COLOR_MALE));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            case "Electronic":
                Log.i("add animal", " current_tag_type Electronic");
                second_tag_official_id = 0;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.EID_TAG_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.EID_TAG_COLOR_MALE));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            case "Paint":
                Log.i("add animal", " current_tag_type Paint");
                second_tag_official_id = 0;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.PAINT_MARK_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.PAINT_MARK_COLOR));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));;
                break;
            case "Farm":
                Log.i("add animal", " current_tag_type Farm");
                second_tag_official_id = 0;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FARM_TAG_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FARM_TAG_COLOR_MALE));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            case "Tattoo":
                Log.i("add animal", " current_tag_type Tattoo");
                second_tag_official_id = 0;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TATTOO_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TATTOO_COLOR));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            case "Trich":
                Log.i("add animal", " current_tag_type Trich");
                second_tag_official_id = 0;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_COLOR_MALE));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            case "NUES":
                Log.i("add animal", " current_tag_type NUES");
                second_tag_official_id = 1;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.NUES_TAG_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_COLOR_MALE));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            case "Bangs":
                Log.i("add animal", " current_tag_type Bangs");
                second_tag_official_id = 1;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BANGS_TAG_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BANGS_TAG_COLOR_MALE));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            case "Freeze Brand":
                Log.i("add animal", " current_tag_type Freeze Brand");
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FREEZE_BRAND_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = "3"; //Set to white for freeze brands
                second_tag_official_id = 0;
                break;
            case "Sale Order":
                Log.i("add animal", " current_tag_type Sale Order");
                second_tag_official_id = 0;
                second_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.SALE_ORDER_TAG_LOCATION));
                second_tag_location = String.valueOf(tag_location_id_order.indexOf(second_tag_location));
                second_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.SALE_ORDER_TAG_COLOR_MALE));
                second_tag_color = String.valueOf(tag_color_id_order.indexOf(second_tag_color));
                break;
            // todo add name, split and notch ID stuff here
            case "Split":
            case "Name":
            case "Notch":
                Log.i("add animal", " not yet implemented tag types");
                break;
        }

        third_tag_type = third_tag_type_spinner.getSelectedItem().toString();
        third_tag_official_id = 0;
        switch (third_tag_type) {
            case "Federal":
                Log.i("add animal", " current_tag_type Federal");
                third_tag_official_id = 1;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FED_TAG_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FED_TAG_COLOR_MALE));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            case "Electronic":
                Log.i("add animal", " current_tag_type Electronic");
                third_tag_official_id = 0;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.EID_TAG_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.EID_TAG_COLOR_MALE));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            case "Paint":
                Log.i("add animal", " current_tag_type Paint");
                third_tag_official_id = 0;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.PAINT_MARK_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.PAINT_MARK_COLOR));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));;
                break;
            case "Farm":
                Log.i("add animal", " current_tag_type Farm");
                third_tag_official_id = 0;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FARM_TAG_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FARM_TAG_COLOR_MALE));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            case "Tattoo":
                Log.i("add animal", " current_tag_type Tattoo");
                third_tag_official_id = 0;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TATTOO_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TATTOO_COLOR));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            case "Trich":
                Log.i("add animal", " current_tag_type Trich");
                third_tag_official_id = 0;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_COLOR_MALE));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            case "NUES":
                Log.i("add animal", " current_tag_type NUES");
                third_tag_official_id = 1;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.NUES_TAG_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.TRICH_TAG_COLOR_MALE));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            case "Bangs":
                Log.i("add animal", " current_tag_type Bangs");
                third_tag_official_id = 1;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BANGS_TAG_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BANGS_TAG_COLOR_MALE));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            case "Freeze Brand":
                Log.i("add animal", " current_tag_type Freeze Brand");
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.FREEZE_BRAND_LOCATION));
                third_tag_color = "3"; //Set to white for freeze brands
                third_tag_official_id = 0;
                break;
            case "Sale Order":
                Log.i("add animal", " current_tag_type Sale Order");
                third_tag_official_id = 0;
                third_tag_location = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.SALE_ORDER_TAG_LOCATION));
                third_tag_location = String.valueOf(tag_location_id_order.indexOf(third_tag_location));
                third_tag_color = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.SALE_ORDER_TAG_COLOR_MALE));
                third_tag_color = String.valueOf(tag_color_id_order.indexOf(third_tag_color));
                break;
            // todo add name, split and notch ID stuff here
            case "Split":
            case "Name":
            case "Notch":
                Log.i("add animal", " not yet implemented tag types");
                break;
        }

        first_tag_location_spinner = (Spinner) findViewById(R.id.first_tag_location_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_locations);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        first_tag_location_spinner.setAdapter(dataAdapter);
        first_tag_location_spinner.setSelection(Integer.parseInt(first_tag_location));

        second_tag_location_spinner = (Spinner) findViewById(R.id.second_tag_location_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_locations);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        second_tag_location_spinner.setAdapter(dataAdapter);
        second_tag_location_spinner.setSelection(Integer.parseInt(second_tag_location));

        third_tag_location_spinner = (Spinner) findViewById(R.id.third_tag_location_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_locations);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        third_tag_location_spinner.setAdapter(dataAdapter);
        third_tag_location_spinner.setSelection(Integer.parseInt(third_tag_location));

        // Set the Tag Color Spinners
        first_tag_color_spinner = (Spinner) findViewById(R.id.first_tag_color_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_colors);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        first_tag_color_spinner.setAdapter(dataAdapter);
        first_tag_color_spinner.setSelection(Integer.parseInt(first_tag_color));

        second_tag_color_spinner = (Spinner) findViewById(R.id.second_tag_color_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_colors);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        second_tag_color_spinner.setAdapter(dataAdapter);
        second_tag_color_spinner.setSelection(Integer.parseInt(second_tag_color));

        third_tag_color_spinner = (Spinner) findViewById(R.id.third_tag_color_spinner);
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_colors);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        third_tag_color_spinner.setAdapter(dataAdapter);
        third_tag_color_spinner.setSelection(Integer.parseInt(third_tag_color));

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
        age_year_spinner.setSelection(1);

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
        age_month_spinner.setSelection(12);

        // Fill the owner Spinner
        // TODO this will only find owners who are people.
        //  But we need to find owners who are companies too and add them and know which is which.
        owner_name_spinner = (Spinner) findViewById(R.id.owner_name_spinner);
        possible_owners = new ArrayList<String>();
        possible_owners_id = new ArrayList<Integer>();
        possible_owners_id_order = new ArrayList<Integer>();
        //  Select the fields we need from the list of owners
        cmd = "SELECT id_contactid, contact_first_name, contact_last_name from contact_table";
        Log.i("fill owner spinner", "command is " + cmd);
        ownercrsr = dbh.exec(cmd);
        ownerCursor = (Cursor) ownercrsr;
        dbh.moveToFirstRecord();
        possible_owners_id.add(0);
        possible_owners.add("Select an Owner");
        possible_owners_id_order.add(0);
        int i = 0;
        for (ownerCursor.moveToFirst(); !ownerCursor.isAfterLast(); ownerCursor.moveToNext()) {
            i = i + 1;
            possible_owners_id.add(ownerCursor.getInt(0));
            //TODO This only works for people as owners. Need to fix to handle the company tables as well.
            //           possible_owners.add(ownerCursor.getString(1)+ " " + ownerCursor.getString(2) + " " +ownerCursor.getString(3));
            possible_owners.add(ownerCursor.getString(1) + " " + ownerCursor.getString(2));
            possible_owners_id_order.add(i);
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, possible_owners);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        owner_name_spinner.setAdapter(dataAdapter);
        // TODO: 12/30/21 set the default owner name again this only works for people as owners.
        //TODO: what about the default breeder?
        default_owner = animaltrakker_defaults.get(DefaultSettingsTable.Columns.OWNER_CONTACT_ID);
        owner_name_spinner.setSelection(possible_owners_id.indexOf(default_owner));
//        owner_name_spinner.setSelection(default_owner);

        Log.i("add animal", " at the end of the on create class");
        btn = (Button) findViewById(R.id.update_database_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));

        //	make the scan eid button red
        btn = (Button) findViewById(R.id.scan_eid_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));

        bluetoothWatcher.setOnActivationChanged(enabled -> {
            onBluetoothActivationChanged();
            return Unit.INSTANCE;
        });
    }

    public void updateDatabase(View v) {
        TextView TV;
        Log.i("SimpleAdd", " ready to start the updateDatabase in SimpleAddAnimal code");
        btn = (Button) findViewById(R.id.update_database_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        btn.setEnabled(false);
        tag_country_code = LastEID.substring(0, 3);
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
        first_tag_number = LastEID;
        //todo get these from defaults not hard coded
        animal_name= LastEID.substring(16 - 5); // last 5 digits of previous EID tag
        birth_time = "08:00:00";
        weaned_date = "0";
        death_date = "0";
        alert = "";
        birth_weight = "0";
        inbreeding = "0";
        birth_weight_id_unitsid = "0";
        id_birthtypeid = 42;
        // id_birthinghistoryid = "";
        rear_type = 42;
        id_deathreasonid = "0";
        sire_id = 608; // Hard coded for unknown animal in all Customer DBs except us and ABWMSA
        dam_id = 608; // Hard coded for unknown animal in all Customer DBs except us and ABWMSA
        foster_dam_id = 0;
        surrogate_dam_id = 0;
        hand_reared = "0";
        birth_order = 0;
        // todo Only gets a contact not a company as owner
        id_breeder_id_contactid = animaltrakker_defaults.get(DefaultSettingsTable.Columns.BREEDER_CONTACT_ID);
        id_managementgroupid = "0"; // This is being removed from animal table but left in until I fix the code
        id_breeder_id_premiseid = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.BREEDER_PREMISE_ID));
        id_owner_id_premiseid = String.valueOf(animaltrakker_defaults.get(DefaultSettingsTable.Columns.OWNER_PREMISE_ID));
        owner_id_premiseid =  animaltrakker_defaults.get(DefaultSettingsTable.Columns.OWNER_PREMISE_ID);

        String mytoday = Utilities.TodayIs();
        String mytime = Utilities.TimeIs();
        Date today = new Date();

// todo This is fine so long as everything is at something other than item 0 in the spinners.
//  It crashes then because the parseInt can't handle the string text of the 0th item in each of my lists
        first_tag_type_spinner = (Spinner) findViewById(R.id.first_tag_type_spinner);
        first_tag_type_id = first_tag_type_spinner.getSelectedItemPosition();
        Log.i("update DB ", "the tag type position is " + first_tag_type_id);
        first_tag_type_id = Integer.valueOf(tag_types_id_order.get(first_tag_type_id));
        Log.i("update DB ", "the first tag type is " + first_tag_type);
        Log.i("update DB ", "the first tag type id is " + first_tag_type_id);

        first_tag_location_spinner = (Spinner) findViewById(R.id.first_tag_location_spinner);
        first_tag_location = String.valueOf(first_tag_location_spinner.getSelectedItemPosition());
        first_tag_location = tag_location_id_order.get(Integer.parseInt(first_tag_location));
        Log.i("update DB ", "the first tag location is " + first_tag_location);

        first_tag_color_spinner = (Spinner) findViewById(R.id.first_tag_color_spinner);
        first_tag_color = String.valueOf(first_tag_color_spinner.getSelectedItemPosition());
        first_tag_color = tag_color_id_order.get(Integer.parseInt(first_tag_color));
        Log.i("update DB ", "the first tag color is " + first_tag_color);

        second_tag_type_spinner = (Spinner) findViewById(R.id.second_tag_type_spinner);
        second_tag_type_id = second_tag_type_spinner.getSelectedItemPosition();
        if (second_tag_type_id == 0) {
            Log.i("update DB ", "no second tag listed ");
        } else {
            Log.i("update DB ", "the second tag type position is " + second_tag_type_id);
            second_tag_type_id = Integer.valueOf(tag_types_id_order.get(second_tag_type_id));
//        second_tag_type_id = Integer.parseInt(tag_types_id_order.get(second_tag_type_id));
            Log.i("update DB ", "the second tag type is " + second_tag_type_id);

            second_tag_location_spinner = (Spinner) findViewById(R.id.second_tag_location_spinner);
            second_tag_location = String.valueOf(second_tag_location_spinner.getSelectedItemPosition());
            second_tag_location = tag_location_id_order.get(Integer.parseInt(second_tag_location));
            Log.i("update DB ", "the second tag location is " + second_tag_location);

            second_tag_color_spinner = (Spinner) findViewById(R.id.second_tag_color_spinner);
            second_tag_color = String.valueOf(second_tag_color_spinner.getSelectedItemPosition());
            second_tag_color = tag_color_id_order.get(Integer.parseInt(second_tag_color));
            Log.i("update DB ", "the second tag color is " + second_tag_color);

            TV = (TextView) findViewById(R.id.second_new_tag_number);
            second_tag_number = TV.getText().toString();
            Log.i("update db ", "second tag is " + second_tag_number);
            if (second_tag_type_id == 10) {

                Log.i("update db ", "Trich tag " + second_tag_number);
                int trich_tag_num = Integer.parseInt(TV.getText().toString()) + 1;
                Log.i("update db ", "next trich tag is " + trich_tag_num);
                cmd = String.format("update animaltrakker_default_settings_table set trich_tag_next_tag_number = %s", trich_tag_num);
                Log.i("update db ", "cmd is " + cmd);
                dbh.exec(cmd);
                Log.i("update db ", "after update next trich tag to use ");
            }
        }
        third_tag_type_spinner = (Spinner) findViewById(R.id.third_tag_type_spinner);
        third_tag_type_id = third_tag_type_spinner.getSelectedItemPosition();
        if (third_tag_type_id == 0) {
            Log.i("update DB ", "no third tag listed ");
        }else {
            Log.i("update DB ", "the tag type position is " + third_tag_type_id);
            third_tag_type_id = Integer.valueOf(tag_types_id_order.get(third_tag_type_id));
//            third_tag_type_id = Integer.parseInt(tag_types_id_order.get(third_tag_type_id));
            Log.i("update DB ", "the tag type is " + third_tag_type_id);

            third_tag_location_spinner = (Spinner) findViewById(R.id.third_tag_location_spinner);
            third_tag_location = String.valueOf(third_tag_location_spinner.getSelectedItemPosition());
            third_tag_location = tag_location_id_order.get(Integer.parseInt(third_tag_location));
            Log.i("update DB ", "the tag location is " + third_tag_location);

            third_tag_color_spinner = (Spinner) findViewById(R.id.third_tag_color_spinner);
            third_tag_color = String.valueOf(third_tag_color_spinner.getSelectedItemPosition());
            third_tag_color = tag_color_id_order.get(Integer.parseInt(third_tag_color));
            Log.i("add a bull ", "the tag color is " + third_tag_color);

            TV = (TextView) findViewById(R.id.third_new_tag_number);
            third_tag_number = TV.getText().toString();
            Log.i("update db ", "third tag is " + third_tag_number);
        }
        Log.i("updatedb", " the first_tag_official_id flag is " + first_tag_official_id);
        owner_name_spinner = (Spinner) findViewById(R.id.owner_name_spinner);
        owner_id_contactid = owner_name_spinner.getSelectedItemPosition();
        owner_id_contactid = possible_owners_id.get(owner_id_contactid);
        //       owner_id_contactid =Integer.parseInt(String.valueOf(possible_owners_id.get(owner_id_contactid)));
        Log.i("SimpleAdd", " the owner id is " + owner_id_contactid);
        id_breeder_id_contactid = owner_id_contactid;

        animal_breed_spinner = (Spinner) findViewById(R.id.animal_breed_spinner);
        current_breed_id = animal_breed_spinner.getSelectedItemPosition();
        current_breed_id = Integer.parseInt(animal_breed_id_order.get(current_breed_id));
        Log.i("add animal ", "the breed is " + current_breed_id);

        age_year_spinner = (Spinner) findViewById(R.id.age_year_spinner);
        current_age_year = age_year_spinner.getSelectedItemPosition();
        Log.i("update DB ", "the age year is " + current_age_year);

        age_month_spinner = (Spinner) findViewById(R.id.age_month_spinner);
        current_age_month = age_month_spinner.getSelectedItemPosition();
        Log.i("update DB ", "the age month is " + current_age_month);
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
            int animalyear = age_year_spinner.getSelectedItemPosition();
            animalyear = animalyear - 1;
            int animalmonth = age_month_spinner.getSelectedItemPosition();
            animalmonth = animalmonth - 1;
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(today);

            calendar.add(Calendar.YEAR, -animalyear);
            calendar.add(Calendar.MONTH, -animalmonth);
            calendar.getTime();
            Log.i("add animal", " test birth date is " + calendar.getTime());
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-");
            current_birth_date = sdf.format(calendar.getTime()) + "01";
            Log.i("add animal", " test birth date is " + current_birth_date);


//            Log.i("sex default is  ", " is " + animaltrakker_defaults.get(18));
//            default_sex = String.valueOf(animaltrakker_defaults.get(18));
            mytime = Utilities.TimeIs();
            created = mytoday + " " + mytime;
            modified = mytoday + " " + mytime;

            animal_sex_spinner = (Spinner) findViewById(R.id.animal_sex_spinner);
            current_sex_id = animal_sex_spinner.getSelectedItemPosition();
            Log.i("add animal ", "the sex is " + current_sex_id );
            //todo Works for sheep species but not for other species. Need to fix to get the key
            // from the sex_table as that's what goes into the animal_table
//            current_sex_id = Integer.parseInt(String.valueOf(animal_sex_id_order.get(current_sex_id)));
//            Log.i("add animal ", "the sex is " + current_sex_id );

            cmd = String.format("INSERT INTO animal_table " +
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
            animalcrsr = dbh.exec(cmd);
            animalCursor = (Cursor) crsr;
            dbh.moveToFirstRecord();
            thisanimal_id = dbh.getInt(0);
            Log.i("update db ", "the id_animalid is " + String.valueOf(thisanimal_id));

            //  Now go add a id record for the tag we got
            cmd = String.format("INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                            ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                            ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified)" +
                            " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')"
                    , thisanimal_id, first_tag_type_id, first_tag_color, first_tag_color, first_tag_location
                    , mytoday, mytime, "", "", first_tag_number, "", first_tag_official_id, "", created, modified);
            Log.i("update db ", "cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("update db ", " after insert EID tag info ");

            if (second_tag_number == null || second_tag_number.isEmpty() || second_tag_number.trim().isEmpty())
                Log.i("update db ", "no second tag entered ");
            else {
                TV = (TextView) findViewById(R.id.second_new_tag_number);
                Log.i("update db ", "second tag is " + second_tag_number);
                cmd = String.format("INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                                ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                                ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified )" +
                                " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')"
                        , thisanimal_id, second_tag_type_id, second_tag_color, second_tag_color, second_tag_location
                        , mytoday, mytime, "", "", second_tag_number, "", second_tag_official_id, "", created, modified);
                Log.i("update db ", "cmd is " + cmd);
                dbh.exec(cmd);
                Log.i("update db ", " after insert second tag info ");
            }
//

            if (third_tag_number == null || third_tag_number.isEmpty() || third_tag_number.trim().isEmpty())
                Log.i("update db ", "no third tag entered ");
            else {
                TV = (TextView) findViewById(R.id.third_new_tag_number);
                Log.i("update db ", "third tag is " + third_tag_number);
                cmd = String.format("INSERT INTO animal_id_info_table (id_animalid, id_idtypeid, id_male_id_idcolorid" +
                                ", id_female_id_idcolorid, id_idlocationid, id_date_on, id_time_on, id_date_off, id_time_off, id_number" +
                                ", id_scrapieflockid, official_id, id_idremovereasonid, created, modified )" +
                                " values (%s, %s, %s, %s, %s, '%s', '%s', '%s', '%s', '%s', '%s', %s, '%s', '%s', '%s')"
                        , thisanimal_id, third_tag_type_id, third_tag_color, third_tag_color, third_tag_location
                        , mytoday, mytime, "", "", third_tag_number, "", third_tag_official_id, "", created, modified);
                Log.i("update db ", "cmd is " + cmd);
                dbh.exec(cmd);
                Log.i("update db ", " after insert third tag info ");
            }
            //  todo This makes the assumptions that on a new animal the selected owner is the breeder
            //todo only handles people as owners not companies
            //  and that the reason for transfer is Natural Addition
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
            //  todo this is currently a single breed. Structure in database in place to handle breed percentages but not implemented yet
            cmd = String.format("INSERT INTO animal_breed_table (id_animalid, id_breedid, breed_percentage, created, modified) " +
                            " values ( %s, %s, %s, '%s','%s') "
                    , thisanimal_id, current_breed_id, 100.0f, created, modified);
            Log.i("update db ", "cmd is " + cmd);
            dbh.exec(cmd);
            Log.i("update db ", " after insert breed ");
//        }
//        clearBtn(v);
    }

    // user clicked the 'back' button
    public void backBtn(View v) {
        dbh.closeDB();
        finish();
    }

    public void notImplemented(View v) {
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

    //  user clicked 'Scan' button
    public void scanEid(View v) {
        // Here is where I need to get a tag scanned and put the data into the variable LastEID
        //clearBtn(v);
        // TODO: verify that EID is always going to be selection 1 might change based on display order
        first_tag_type_spinner.setSelection(1);
        if (mService != null) {
            try {
                //Start eidService sending tags
                Message msg = Message.obtain(null, eidService.MSG_SEND_ME_TAGS);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //	make the scan eid button green
                Button btn = (Button) findViewById(R.id.scan_eid_btn);
                btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    public void clearBtn(View v) {
        // clear out the display of everything
        TextView TV;
        //    ScrollView sv;
        // TODO: Should be the default tag type here not a fixed one
        // tag_type_spinner.setSelection(1);
        //  Set update database button green
        btn = (Button) findViewById(R.id.update_database_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));

        TV = (TextView) findViewById(R.id.first_new_tag_number);
        TV.setText("");

        TV = (TextView) findViewById(R.id.second_new_tag_number);
        TV.setText("");

        TV = (TextView) findViewById(R.id.third_new_tag_number);
        TV.setText("");
        //	make the scan eid button red
        btn = (Button) findViewById(R.id.scan_eid_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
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
}
