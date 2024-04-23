package com.weyr_associates.animaltrakkerfarmmobile;

import android.app.ListActivity;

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
import android.view.View;
import android.view.LayoutInflater;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.RadioButton;
import android.widget.RatingBar;
import android.widget.ScrollView;
import android.widget.SimpleCursorAdapter;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Date;
import java.time.LocalDate;
import java.time.Period;

import kotlin.Unit;


public class SimpleBirth extends AppCompatActivity {
    String cmd;
    String tempLabel;
    Integer i;
    public int thisanimal_id, id_predefinednotesid;
    public Button button, btn, btn2;
    private ListView listView;
    public Spinner tag_type_spinner, tag_location_spinner, tag_color_spinner;
    public List<String> tag_types, tag_locations, tag_colors;

    public int current_tag_type_id, last_location, default_owner;
    public int trait01_data, trait02_data, trait03_data, trait04_data;
    public int trait05_data, trait06_data, trait07_data, trait08_data, trait09_data, trait10_data;
    public Float trait11_data, trait12_data, trait13_data, trait14_data, trait15_data;
    public int trait16_data, trait17_data, trait18_data, trait19_data, trait20_data;

    public int trait01, trait02, trait03, trait04, trait05, trait06, trait07, trait08, trait09, trait10;
    public int trait11, trait12, trait13, trait14, trait15, trait16, trait17, trait18, trait19, trait20;
    public int trait11_unitid, trait12_unitid, trait13_unitid, trait14_unitid, trait15_unitid;
    public RatingBar ratingBar;
    public List<String> tag_types_display_order, tag_types_id_order;
    public String alert_text, current_note;
    public String  current_tag_number, this_animal_alert;

    public RadioGroup radioGroup;
    private int recNo, nRecs;
    public int numbertagrecords, numberrealdataitems, numberuserdataitems, numbercustomdataitems;
    public int numberanimals, currentanimalrecord;

    List<Integer> user_scores;
    List<Float> real_scores;
    public List<String> scored_evaluation_traits, data_evaluation_traits, trait_units, user_evaluation_traits;
    public List<Integer> scored_trait_numbers, data_trait_numbers, user_trait_numbers, user_trait_number_items;

    ArrayAdapter<String> dataAdapter;

    private String LabelText = "";
    private String EID = "";
    private String TrichTag = "99999";
    private String TrichTagColor = "Blue";
    public String ThirdTag = "99999";
    public String ThirdTagColor = "Unknown";
    public String ThirdTagType = "Farm";
    private String BAA = "";
    private String AnimalName = "";
    private Boolean AutoPrint = false;
    private Boolean BirthSummary = false;
    private Boolean ReadyToPrint = false;

    public SimpleCursorAdapter myadapter, noteadapter;
    private DatabaseHandler dbh;

    public Cursor cursor, cursor2, cursor3, cursor4, tagCursor, animalcursor, breedCursor, ownerCursor, labCursor, locationCursor, noteCursor;
    public Object crsr, crsr2, crsr3, crsr4, tagcrsr, animalcrsr, breedcrsr, ownercrsr, labcrsr, locationcrsr, notecrsr;
    public int numnotes;
    public String note_text;
    public List<Integer> animaltrakker_defaults;
    public Date today;

    Messenger mService = null;
    Messenger mScaleService = null;
    Messenger mBaaCodeService = null;
    boolean mIsBound;
    boolean mIsScaleBound;
    boolean mIsBAABound;

    final Messenger mMessenger = new Messenger(new SimpleBirth.IncomingHandler());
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
                    if (State == "Connected"){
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
//				    Log.i("SimpleBirth", "Got Weight.");
//				    We have a good whole Scale weight
                    gotWeight(null);
                    break;
                case baacodeService.MSG_NEW_Baacode_FOUND:
                    Bundle b4 = msg.getData();
                    LastBAA = (b4.getString("info1"));
                    Log.i("SimpleBirth", "Got BaaCode.");
//				    We have a good baacode
                    gotBAA(null);
                    break;
                case eidService.MSG_UPDATE_LOG_APPEND:
//				    Log.i("SimpleBirth ", "Add to Log.");
                    break;
                case baacodeService.MSG_UPDATE_LOG_APPEND:
                    Log.i("SimpleBirth", "Baacode data received");
                    Bundle b5 = msg.getData();
                    Log.i("SimpleBirth", "BaaCode logappend.");
                    break;
                case eidService.MSG_UPDATE_LOG_FULL:
//				    Log.i("SimpleBirth ", "Log Full.");
                    break;
                case eidService.MSG_READER_CONNECTED:
                    //             Log.e("Counter", "READER CONNECTED.");
                    btn = findViewById(R.id.bt_btn);
                    btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
                    break;
                case eidService.MSG_READER_CONNECTING:
                    //              Log.e("Counter", "READER CONNECTING.");
                    btn = findViewById(R.id.bt_btn);
                    btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
                    break;
                case eidService.MSG_THREAD_SUICIDE:
//				    Log.i("SimpleBirth", "Service informed Activity of Suicide.");
                    doUnbindService();
                    stopService(new Intent(SimpleBirth.this, eidService.class));
                    break;
                case baacodeService.MSG_THREAD_SUICIDE:
//				    Log.i("SimpleBirth", "Service informed Activity of Suicide.");
                    doUnbindbaacodeService();
                    stopService(new Intent(SimpleBirth.this, baacodeService.class));
                    break;
                case scaleService.MSG_THREAD_SUICIDE:
//				Log.i("SimpleBirth", "Service informed Activity of Suicide.");
                    doUnbindScaleService();
                    stopService(new Intent(SimpleBirth.this, scaleService.class));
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
            BirthSummary = preferences.getBoolean("birth_summary", false);
        } catch (NumberFormatException nfe) {
            //todo figure what to do if there is an exception throw an error to a log file?
        }
    }

    //    ***    Service connections & disconnections one for each eidService baacodeService and scaleService
    public ServiceConnection mConnection = new ServiceConnection() {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mService = new Messenger(service);
//			Log.i("SimpleBirth", "At Service.");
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
            Log.i("SimpleBirth", "At eid Service Disconnected.");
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
            Log.i("SimpleBirth", "At scaleService Disconnected.");
            mScaleService = null;
        }
    };

    //  baacode service connection & disconnection
    public ServiceConnection mbaacodeConnection = new ServiceConnection() {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mBaaCodeService = new Messenger(service);
            Log.i("SimpleBirth", "At baacodeService.");
            try {
                //Register client with service
                Message msg = Message.obtain(null, baacodeService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("SimpleBirth", "At baacodeService exception.");
                // In this case the service has crashed before we could even do anything with it
            }
            //Update status
            try {
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("SimpleBirth", "At baacodeService update status crash.");
                // In this case the service has crashed before we could even do anything with it
            }
            //Request full log from service.
            try {
                //Update status
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                Log.i("SimpleBirth", "At baacodeService update log full crash.");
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
        Log.i("SimpleBirth", "At eid isRunning?.");
        if (eidService.isRunning()) {
//			Log.i("SimpleBirth", " eidService is running");
            doBindService();
        } else {
//			Log.i("SimpleBirth", " eidService is not running, start it");
            startService(new Intent(SimpleBirth.this, eidService.class));
            doBindService();
        }
        if (scaleService.isScaleRunning()) {
//			Log.i("SimpleBirth", " check if scaleService is running");
            doBindScaleService();
        } else {
//			Log.i("SimpleBirth", " scaleService is not running, start it");
            startService(new Intent(SimpleBirth.this, scaleService.class));
            doBindScaleService();
        }
        if (baacodeService.isBaaRunning()) {
            //  Log.i("SimpleBirth", " check if baacodeService service is running");
            doBindbaacodeService();
        } else {
            Log.i("SimpleBirth", " baacodeService is not running, start it");
            startService(new Intent(SimpleBirth.this, baacodeService.class));
            Log.i("SimpleBirth", "At baacodeService service started");
            doBindbaacodeService();
            Log.i("SimpleBirth", "At baacodeService service bound");
        }
    }

    ;

    //  Bind services, should be one set of bind & unbind methods for eid, scale and baacode
    //  First is the eid service bind
    void doBindService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("SimpleBirth", "At doBind1.");
        bindService(new Intent(this, eidService.class), mConnection, Context.BIND_AUTO_CREATE);
//		Log.i("SimpleBirth", "At doBind2.");
        mIsBound = true;
        if (mService != null) {
//			Log.i("SimpleBirth", "At doBind3.");
            try {
                //Request status update
                Message msg = Message.obtain(null, eidService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mService.send(msg);
//				Log.i("SimpleBirth", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, eidService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);
            } catch (RemoteException e) {
            }
        }
//		Log.i("SimpleBirth", "At doBind5.");
    }

    //     Next the unbind eid servides
    void doUnbindService() {
//		Log.i("SimpleBirth", "At DoUnbindservice");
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
//		Log.i("SimpleBirth", "At doBind1.");
        bindService(new Intent(this, scaleService.class), mScaleConnection, Context.BIND_AUTO_CREATE);
//		Log.i("SimpleBirth", "At doBind2.");
        mIsScaleBound = true;
    }

    //      And unbind
    void doUnbindScaleService() {
//		Log.i("SimpleBirth", "At DoUnbindscaleservice");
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
        Log.i("SimpleBirth", "At baacode bind1.");
        bindService(new Intent(this, baacodeService.class), mbaacodeConnection, Context.BIND_AUTO_CREATE);
        mIsBAABound = true;
        if (mBaaCodeService != null) {
            try {
                //Request status update
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
//			Log.i("SimpleBirth", "At baacode bind2.");
                //Request full log from service.
                msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
//			Log.i("SimpleBirth", "message exception bind");
            }
        }
    }

    /// baacode unbind
    void doUnbindbaacodeService() {
        Log.i("SimpleBirth", "At baacodeUnbindservice");
        if (mBaaCodeService != null) {
            try {
                //Stop baacodeService from sending tags
                Message msg = Message.obtain(null, baacodeService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                Log.i("SimpleBirth", "At baacode unbind.");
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
        // 		Log.i("SimpleBirth", "Got EID " + LastEID);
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
        setContentView(R.layout.simple_birth);
        String dbname = getString(R.string.real_database_file);
        Log.i("SimpleBirth", "dbname is " + dbname);
        String cmd;
        Button btn;
        TextView TV;
        thisanimal_id = 0;
        dbh = new DatabaseHandler(this, dbname);
        // Get the defaults and fill the defaults list for use later.
        animaltrakker_defaults = new ArrayList<Integer>();
        //todo Change this to get the correct default set selected by the user
        // Requires implementation of a selection for the various sets of defaults.
        cmd = "SELECT * FROM animaltrakker_default_settings_table";
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
            for (int i = 0; i < 80; i++) {
                animaltrakker_defaults.add(cursor.getInt(i));
                Log.i("AddDefault", "defaults " + cursor.getString(i));
            }
        }
//		CheckIfServiceIsRunning();
        LoadPreferences(true);
        Log.i("SimpleBirth", "back from isRunning");

        scored_evaluation_traits = new ArrayList<String>();
        data_evaluation_traits = new ArrayList<String>();
        user_evaluation_traits = new ArrayList<String>();

        scored_trait_numbers = new ArrayList<Integer>();
        data_trait_numbers = new ArrayList<Integer>();
        user_trait_numbers = new ArrayList<Integer>();
        user_trait_number_items = new ArrayList<Integer>();

        // Fill the trait name variables from the saved Generic Simple Lambing evaluation
        cmd = "Select * from saved_evaluations_table where evaluation_name LIKE 'Simple Lambing%' AND " +
                " saved_evaluation_id_companyid = 700 ";
//        cmd = "select * from last_evaluation_table";
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        nRecs = cursor.getCount();
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
//        evaluation_name = dbh.getString(cursor.getColumnIndex("evaluation_name"));
        // We don't care about whose evaluation this is so we ignore the contact and company
//        id_contactid = dbh.getInt(cursor.getColumnIndex("saved_evaluation_id_contactid"));
//        id_companyid = dbh.getInt(cursor.getColumnIndex("saved_evaluation_id_companyid"));
        //trait01 = dbh.getInt(cursor.getColumnIndex("trait_name01"));
        trait01 = dbh.getInt(4);
        scored_trait_numbers.add (trait01);
        trait02 = dbh.getInt(cursor.getColumnIndex("trait_name02"));
        scored_trait_numbers.add (trait02);
        trait03 = dbh.getInt(cursor.getColumnIndex("trait_name03"));
        scored_trait_numbers.add (trait03);
        trait04 = dbh.getInt(cursor.getColumnIndex("trait_name04"));
        scored_trait_numbers.add (trait04);
        trait05 = dbh.getInt(cursor.getColumnIndex("trait_name05"));
        scored_trait_numbers.add (trait05);
        trait06 = dbh.getInt(cursor.getColumnIndex("trait_name06"));
        scored_trait_numbers.add (trait06);
        trait07 = dbh.getInt(cursor.getColumnIndex("trait_name07"));
        scored_trait_numbers.add (trait07);
        trait08 = dbh.getInt(cursor.getColumnIndex("trait_name08"));
        scored_trait_numbers.add (trait08);
        trait09 = dbh.getInt(cursor.getColumnIndex("trait_name09"));
        scored_trait_numbers.add (trait09);
        trait10 = dbh.getInt(cursor.getColumnIndex("trait_name10"));
        scored_trait_numbers.add (trait10);
        trait11 = dbh.getInt(cursor.getColumnIndex("trait_name11"));
        trait11_unitid = dbh.getInt(cursor.getColumnIndex("trait_units11"));
        trait12 = dbh.getInt(cursor.getColumnIndex("trait_name12"));
        trait12_unitid = dbh.getInt(cursor.getColumnIndex("trait_units12"));
        trait13 = dbh.getInt(cursor.getColumnIndex("trait_name13"));
        trait13_unitid = dbh.getInt(cursor.getColumnIndex("trait_units13"));
        trait14 = dbh.getInt(cursor.getColumnIndex("trait_name14"));
        trait14_unitid = dbh.getInt(cursor.getColumnIndex("trait_units14"));
        trait15 = dbh.getInt(cursor.getColumnIndex("trait_name15"));
        trait15_unitid = dbh.getInt(cursor.getColumnIndex("trait_units15"));
        trait16 = dbh.getInt(cursor.getColumnIndex("trait_name16"));
        trait17 = dbh.getInt(cursor.getColumnIndex("trait_name17"));
        trait18 = dbh.getInt(cursor.getColumnIndex("trait_name18"));
        trait19 = dbh.getInt(cursor.getColumnIndex("trait_name19"));
        trait20 = dbh.getInt(cursor.getColumnIndex("trait_name20"));

        //	Fill the trait name variables from the last evaluation
//        trait01 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait02 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait03 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait04 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait05 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait06 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait07 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait08 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait09 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait10 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait11 = dbh.getInt(1);
//        trait11_unitid = dbh.getInt(2);
//        cursor.moveToNext();
//        trait12 = dbh.getInt(1);
//        trait12_unitid = dbh.getInt(2);
//        cursor.moveToNext();
//        trait13 = dbh.getInt(1);
//        trait13_unitid = dbh.getInt(2);
//        cursor.moveToNext();
//        trait14 = dbh.getInt(1);
//        trait14_unitid = dbh.getInt(2);
//        cursor.moveToNext();
//        trait15 = dbh.getInt(1);
//        trait15_unitid = dbh.getInt(2);
//        cursor.moveToNext();
//        trait16 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait17 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait18 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait19 = dbh.getInt(1);
//        cursor.moveToNext();
//        trait20 = dbh.getInt(1);


//todo Problem with this code is that it requires that you know exactly how many traits in the
// selected evaluation have data in them. It would probably be better to add logic to test if a
// trait is empty or 0 and if so skip it and move on.

        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait01);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
        scored_evaluation_traits.add(cursor.getString(0));
        Log.i("evaluate2", " trait name is " + cursor.getString(0));

        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait02);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
        scored_evaluation_traits.add(cursor.getString(0));
        Log.i("evaluate2", " trait name is " + cursor.getString(0));

        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait03);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
        scored_evaluation_traits.add(cursor.getString(0));
        Log.i("evaluate2", " trait name is " + cursor.getString(0));

        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait04);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
        scored_evaluation_traits.add(cursor.getString(0));
        Log.i("evaluate2", " trait name is " + cursor.getString(0));

        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait05);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
        scored_evaluation_traits.add(cursor.getString(0));
        Log.i("evaluate2", " trait name is " + cursor.getString(0));

        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait06);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
        scored_evaluation_traits.add(cursor.getString(0));
        Log.i("evaluate2", " trait name is " + cursor.getString(0));

        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait07);
        crsr = dbh.exec(cmd);
        cursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        cursor.moveToFirst();
        scored_evaluation_traits.add(cursor.getString(0));
        Log.i("evaluate2", " trait name is " + cursor.getString(0));

//        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait08);
//        crsr = dbh.exec(cmd);
//        cursor = (Cursor) crsr;
//        dbh.moveToFirstRecord();
//        cursor.moveToFirst();
//        scored_evaluation_traits.add(cursor.getString(0));
//        Log.i("evaluate2", " trait name is " + cursor.getString(0));
//
//        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait09);
//        crsr = dbh.exec(cmd);
//        cursor = (Cursor) crsr;
//        dbh.moveToFirstRecord();
//        cursor.moveToFirst();
//        scored_evaluation_traits.add(cursor.getString(0));
//        Log.i("evaluate2", " trait name is " + cursor.getString(0));
//
//        cmd = String.format("SELECT trait_name FROM evaluation_trait_table WHERE id_evaluationtraitid = '%s' ", trait10);
//        crsr = dbh.exec(cmd);
//        cursor = (Cursor) crsr;
//        dbh.moveToFirstRecord();
//        cursor.moveToFirst();
//        scored_evaluation_traits.add(cursor.getString(0));
//        Log.i("evaluate2", " trait name is " + cursor.getString(0));
        //	Set up the scored traits and inflate the layout
        //        cmd = String.format("select evaluation_trait_table.trait_name, evaluation_trait_table.id_evaluationtraitid " +
//                "from evaluation_trait_table inner join last_evaluation_table where " +
//                " evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_evaluationtraitid and evaluation_trait_table.id_evaluationtraittypeid = 1 ");
////    	Log.i("evaluate2", " cmd is " + cmd);
//        crsr = dbh.exec(cmd);
//        cursor = (Cursor) crsr;
//        nRecs = cursor.getCount();
//        Log.i("SimpleBirths", " nRecs is " + String.valueOf(nRecs));
//        dbh.moveToFirstRecord();
//        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext()) {
//            scored_trait_numbers.add(cursor.getInt(1));
//       	Log.i("evaluate2", " trait number is " + String.valueOf(cursor.getInt(1)));
//            scored_evaluation_traits.add(cursor.getString(0));
//    	Log.i("evaluate2", " trait name is " + cursor.getString(0));
//        }

//        Log.i("SimpleBirths", "number of records in scored traits cursor is " + String.valueOf(nRecs));
        LayoutInflater inflater = getLayoutInflater();
//    	Log.i ("evaluate2", scored_evaluation_traits.get(0));
        //todo hard coded for 7 evals for simple lambing needs to be done properly
        for (int ii = 0; ii < 7; ii++) {
            Log.i("in for loop", " trait name is " + scored_evaluation_traits.get(ii));
            TableLayout table = (TableLayout) findViewById(R.id.TableLayout01);
            Log.i("in for loop", " after TableLayout");
            TableRow row = (TableRow) inflater.inflate(R.layout.eval_item_entry, table, false);
            tempLabel = scored_evaluation_traits.get(ii);
            Log.i("in for loop", " tempLabel is " + tempLabel);
            ((TextView) row.findViewById(R.id.rb1_lbl)).setText(tempLabel);
            Log.i("in for loop", " after set text view");
            table.addView(row);
        }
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
            tag_types_id_order.add(tagCursor.getString(0));
            Log.i("BreedingSoundness", "tag_types_id_order " + tagCursor.getString(0));
            tag_types.add(tagCursor.getString(1));
            Log.i("BreedingSoundness", "tag_type" + tagCursor.getString(1));
            tag_types_display_order.add(tagCursor.getString(3));
            Log.i("BreedingSoundness", "tag_types_display_order " + tagCursor.getString(3));
        }
        // Creating adapter for spinner
        dataAdapter = new ArrayAdapter<String>(this, R.layout.large_spinner_item, tag_types);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        tag_type_spinner.setAdapter(dataAdapter);
        //	set initial tag type to look for to be EID it's based on the display order
        // TODO: 12/30/21 possible default for what tag type to look for initially
        tag_type_spinner.setSelection(1);

        mytoday = Utilities.TodayIs();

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
        btn = (Button) findViewById(R.id.update_database_btn);
        btn.setEnabled(false);
        btn = (Button) findViewById(R.id.take_note_btn);
        btn.setEnabled(false);
        btn = (Button) findViewById(R.id.clear_form_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));

        //	make the scan eid button red
        btn = (Button) findViewById(R.id.scan_eid_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));

        listView = findViewById(android.R.id.list);

        bluetoothWatcher.setOnActivationChanged(enabled -> {
            onBluetoothActivationChanged();
            return Unit.INSTANCE;
        });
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
                Message msg = Message.obtain(null, eidService.MSG_SEND_ME_TAGS);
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
        // todo edit to add the Bangs tag option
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
        btn = (Button) findViewById(R.id.take_note_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
    }


    public void formatAnimalRecord (View v){
        TableLayout table;
        TextView TV;
        ListView notelist = (ListView) findViewById(R.id.notelist);
        Log.i("formatAnimalRecord", "This animal is record " + String.valueOf(thisanimal_id));
        Log.i("formatAnimalRecord", " the animal cursor is of size " + String.valueOf(numberanimals));
        Log.i("formatAnimalRecord", " record number is " + String.valueOf(recNo));
        //  Set the Update Tags button Green
        btn = (Button) findViewById(R.id.update_tag_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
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
        listView.setAdapter(myadapter);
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
            crsr4 = dbh.exec( cmd );
            cursor4   = ( Cursor ) crsr4;
            cursor4.moveToFirst();
            LastEID = dbh.getStr(2);
            Log.i("LastEID is ", dbh.getStr(2));
        }
        catch(Exception r)
        {
            LastEID = "000_000000000000";
            Log.v("fill LAST EID ", " in  SimpleBirth test RunTimeException with all zeros" + r);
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
            TrichTag = "99999" ;
            Log.v("fill trich ", " in  SimpleBirth test RunTimeException with nines" + r);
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
            ThirdTag = "99999" ;
            Log.v("fill third tag ", " in simplebirth test RunTimeException with nines" + r);
        }


        // todo Trying to figure out how to set the display to show the lambs born from here if the ewe has been scanned but that not working.
// Find an evaluation if it exists
        //todo hard coded for first of April but need to figure out how to get the data and find the most recent eval for the ewe
//        scored_evaluation_traits = new ArrayList<String>();
//        cmd = String.format("SELECT * from animal_evaluation_table where id_animalid = %s AND eval_date > '%s'",thisanimal_id, "2023-04-01" );
//        crsr2 = dbh.exec( cmd );
//        cursor2   = ( Cursor ) crsr2;
//        dbh.moveToFirstRecord();

        // Now I want to get the data for the rating bars from the eval and set the display of those bars to that value

//        List<Integer> rating_scores;
//        rating_scores(0) = dbh.getInt(3);
//        trait02_data = dbh.getInt(5);
//        trait03_data = dbh.getInt(7);
//        trait04_data = dbh.getInt(9);
//        trait05_data = dbh.getInt(11);
//        trait06_data = dbh.getInt(12);
//        trait07_data = dbh.getInt(13);
//        trait08_data = dbh.getInt(7);
//        trait09_data = dbh.getInt(8);
//        trait10_data = dbh.getInt(9);

//        table = (TableLayout) findViewById(R.id.TableLayout01);
//        Log.i("in format record", " number rating bars is " + String.valueOf(nRecs));
//        if (nRecs != 0) {
//            for (int ii = 0; ii < nRecs; ii++) {
//                TableRow row1 = (TableRow) table.getChildAt(ii);
//                ratingBar = (RatingBar) row1.getChildAt(1);
//                ratingBar.setRating();
//            }

        //	Now go get all the notes for this animal and format them
        cmd = String.format( "select animal_note_table.id_animalnoteid as _id, animal_note_table.note_date, " +
                "animal_note_table.note_text, predefined_notes_table.predefined_note_text " +
                " from animal_note_table left join predefined_notes_table " +
                "on predefined_notes_table.id_predefinednotesid = animal_note_table.id_predefinednotesid" +
                " where id_animalid='%s' "+
                "order by note_date desc ", thisanimal_id);
        Log.i("format record", " command is  " + cmd);
        notecrsr = dbh.exec( cmd );
        noteCursor   = ( Cursor ) notecrsr;
        numnotes    = noteCursor.getCount();
        Log.i("formatrecord", " nRecs4 is " + String.valueOf(numnotes));
        noteCursor.moveToFirst();
        if (numnotes > 0) {
            // format the note records
            String[] fromColumns3 = new String[ ]{ "note_date", "note_text", "predefined_note_text"};
            //	Set the views for each column for each line. A note takes up 1 line on the screen
            int[] toViews2 = new int[] { R.id.note_date, R.id.note_text, R.id.predefined_note_text};
            Log.i("simpleBirth", "after setting string array toViews for notes");
            noteadapter = new SimpleCursorAdapter(this, R.layout.note_entry, noteCursor ,fromColumns3, toViews2, 0);
            Log.i("simpleBirth", "after setting myadapter to show notes");
            notelist.setAdapter(noteadapter);

        }
        //	Bugfix: Last animal's notes remain if sheep with no notes looked up
        //	Publish an empty notes list if the animal doesn't have any notes.
        //	From: Alex Evans <alex.evans@gmail.com>
        //	Date: Tue, 24 Jun 2014 17:09:01 -0600
        else {
            // No note data - publish an empty list to clear notes
            noteadapter = new SimpleCursorAdapter(this, R.layout.note_entry, null, null, null, 0);
            notelist.setAdapter(noteadapter);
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
//        The current breed gets set to zero somehow and is not keeping its status with the 63 from when we added the animal.

//        Log.i("in formatAnimalRecord ", "Alert Text is " + alert_text);
//    	Now to test of the animal has an alert and if so then display the alert & set the alerts button to red
        if (alert_text != null && !alert_text.isEmpty() && !alert_text.trim().isEmpty()){
            // make the alert button red
            Button btn = (Button) findViewById( R.id.alert_btn );
            btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
            btn.setEnabled(true);
            showAlert(v);
        }
    }

    public void updateDatabase( View v ) {
        String cmd, blank_space, create_modified;
        TextView TV;
        Float tempData;
        List<Integer> rating_scores;
        int tempRadioBtn, tempTrait;
        int temp_integer;
        TableLayout table;
        rating_scores = new ArrayList<Integer>();
     //   rating_scores = new ArrayList<Float>();
        real_scores = new ArrayList<Float>();
        user_scores = new ArrayList<Integer>();
        Button btn;
        blank_space = "";

        mytoday = Utilities.TodayIs();
        mytime = Utilities.TimeIs();
        Calendar calendar = Calendar.getInstance();
        // Disable Update Database button and make it red to prevent getting 2 records at one time
        btn = (Button) findViewById(R.id.update_database_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        btn.setEnabled(false);


        Log.i("in updateDatabase", " this animal id is " + String.valueOf(thisanimal_id));

        // 	get the rating bar scores and fill the rating_scores array
        table = (TableLayout) findViewById(R.id.TableLayout01);
        Log.i("in save scores", " number rating bars is " + String.valueOf(nRecs));
        if (nRecs != 0) {
            for (int ii = 0; ii < nRecs; ii++) {
                Log.i("in save scores", " in 1st for loop ii is" + String.valueOf(ii));
                TableRow row1 = (TableRow) table.getChildAt(ii);
                ratingBar = (RatingBar) row1.getChildAt(1);
                rating_scores.add((int) ratingBar.getRating());
                //  rating_scores.add(ratingBar.getRating());
                Log.i("RatingBar01 ", String.valueOf(ratingBar.getRating()));
            }
            //	Fill the rest of the array with zeros
            for (int ii = nRecs; ii < 10; ii++) {
               // rating_scores.add((float) 0.0f);
                rating_scores.add(0);
                Log.i("in save scores ", "Filling remainder of rating bar array with zeros");
            }
        } else {
            //	Nothing to add so fill the entire thing with zeros
            for (int ii = 0; ii < 10; ii++) {
 //               rating_scores.add((float) 0.0f);
                rating_scores.add(0);
                Log.i("in save scores ", "Filling entire rating bar array with zeros");
            }
        }
        // Fill the rating bar score variables from the rating_scores array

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

// no real scores so fill with zeros
        for (int ii = 0; ii < 5; ii++) {
            Log.i("in save scores ", "Filling entire real data array with zeros");
            real_scores.add((float) 0.0f);
        }
        //	Fill the real score variables from the real_scores array
        trait11_data = real_scores.get(0);
//        Log.i("trait11_data ", String.valueOf(trait11_data));
        trait12_data = real_scores.get(1);
//    		Log.i("trait12_data ", String.valueOf(trait12_data));
        trait13_data = real_scores.get(2);
//       	Log.i("trait13_data ", String.valueOf(trait13_data));
        trait14_data = real_scores.get(3);
//       	Log.i("trait14_data ", String.valueOf(trait14_data));
        trait15_data = real_scores.get(4);
//    		Log.i("trait15_data ", String.valueOf(trait15_data));

        // no user scores so fill with zeros
        for (int ii = 0; ii < 5; ii++) {
//    				Log.i("in save scores ", "no user scores so make all 0");
            user_scores.add(0);
        }

        //Fill the user score variables from the user_scores array
        trait16_data = user_scores.get(0);
        Log.i("trait16_data ", String.valueOf(trait16_data));
        trait17_data = user_scores.get(1);
        Log.i("trait17_data ", String.valueOf(trait17_data));
        trait18_data = user_scores.get(2);
        Log.i("trait18_data ", String.valueOf(trait18_data));
        trait19_data = user_scores.get(3);
        Log.i("trait19_data ", String.valueOf(trait19_data));
        trait20_data = user_scores.get(4);
        Log.i("trait20_data ", String.valueOf(trait20_data));

        // Calculate the age in days for this animal for this evaluation to fill the age_in_days field
        cmd = String.format("SELECT julianday(birth_date) FROM animal_table WHERE id_animalid = '%s'", thisanimal_id);
        Log.i("get birthdate eval ", cmd);
        dbh.exec(cmd);
        crsr3 = dbh.exec(cmd);
        cursor3 = (Cursor) crsr3;
        dbh.moveToFirstRecord();
        temp_integer = (int) Utilities.GetJulianDate() - (dbh.getInt(0));
        Log.i("get age in days ", String.valueOf(temp_integer));
        create_modified = mytoday + " " + mytime;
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
                        "%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,'%s','%s', %s,%s,%s,%s,%s,'%s','%s',%s,'%s', '%s') ",
                thisanimal_id, trait01, trait01_data, trait02, trait02_data, trait03, trait03_data,
                trait04, trait04_data, trait05, trait05_data, trait06, trait06_data,
                trait07, trait07_data, trait08, trait08_data, trait09, trait09_data,
                trait10, trait10_data, trait11, trait11_data, trait12, trait12_data,
                trait13, trait13_data, trait14, trait14_data, trait15, trait15_data,
                trait16, trait16_data, trait17, trait17_data, trait18, trait18_data,
                trait19, trait19_data, trait20, trait20_data, blank_space, blank_space,
                trait11_unitid, trait12_unitid, trait13_unitid, trait14_unitid, trait15_unitid, mytoday, mytime, temp_integer, create_modified, create_modified);
        Log.i("save eval ", cmd);
        dbh.exec(cmd);
        //todo fix this to read the trait data more accurately from the actual trait evaluation table
        alert_text = mytoday + mytime + "\n"
                + "Lambed Already" + "\n"
                + trait01_data + " Wether Lambs " + "\n"
                + trait02_data + " Ewe Lambs " + "\n"
                + trait03_data + " Ram Lambs " + "\n"
                + trait04_data + " Unknown Sex Lambs " + "\n"
                + trait05_data + " Stillborn Lambs "+ "\n"
                + trait06_data + " Aborted Lambs " + "\n"
                + trait07_data + " Adopted Lambs " + "\n"
                + alert_text ;
        cmd = String.format("update animal_table set alert='%s' where id_animalid=%d", alert_text, thisanimal_id);
        dbh.exec( cmd );
        cmd = String.format("update animal_table set modified ='%s' where id_animalid=%d", create_modified, thisanimal_id);
        dbh.exec( cmd );
        note_text = "Lambed Already" + "\n"
                + trait01_data + " Wether Lambs " + "\n"
                + trait02_data + " Ewe Lambs " + "\n"
                + trait03_data + " Ram Lambs " + "\n"
                + trait04_data + " Unknown Sex Lambs " + "\n"
                + trait05_data + " Stillborn Lambs "+ "\n"
                + trait06_data + " Aborted Lambs " + "\n"
                + trait07_data + " Adopted Lambs ";
        cmd = String.format("INSERT INTO animal_note_table (id_animalid, note_text, note_date, note_time, id_predefinednotesid, created, modified) " +
                "values ( %s, '%s', '%s', '%s', '%s', '%s', '%s') ", thisanimal_id, note_text, mytoday, mytime , blank_space, create_modified, create_modified) ;
        dbh.exec( cmd );
        clearBtn( null );
    }

    @Override
    public void onResume (){
        super.onResume();
        Log.i("SimpleBirth", " OnResume");
        if (checkRequiredPermissions()) {
            CheckIfServiceIsRunning();
            Log.i("SimpleBirth", " OnResume after Check if service is running");
            // Re-draw the screen when we come back from the update tags activity
            btn2 = (Button) findViewById(R.id.look_up_animal_btn);
            btn2.performClick();
        }
        bluetoothWatcher.startWatching();
    }

    @Override
    public void onPause (){
        super.onPause();
        Log.i("SimpleBirth", " OnPause");
        doUnbindService();
        doUnbindbaacodeService();
        doUnbindScaleService();
        bluetoothWatcher.stopWatching();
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
        i = new Intent(SimpleBirth.this, AddAnimal.class);
        i.putExtra("tagtype", current_tag_type_id);
        i.putExtra("tagnumber", current_tag_number);
        SimpleBirth.this.startActivity(i);
    }
    public void updateTags (View v){
        Log.i("updateTags btn", " at the beginning");
        Intent i = null;
        if (thisanimal_id == 0){
            return;
        }
        i = new Intent(SimpleBirth.this, UpdateTags.class);
        Log.i("breeding soundness", " before send to update this animal ID is  " + String.valueOf(thisanimal_id));
        i.putExtra("id_animalid", thisanimal_id);
        i.putExtra("animal_eid", LastEID);
        SimpleBirth.this.startActivity(i);
    }


    public void clearBtn( View v )
    {
        // clear out the display of everything
        TextView TV ;
        ScrollView sv;
        RatingBar ratingBar;
        // TODO: Should be the default tag type here not a fixed one
        tag_type_spinner.setSelection(1);
        //  Set update database button green
        btn = (Button) findViewById( R.id.update_database_btn );
        btn.setEnabled(false);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));

        btn = (Button) findViewById( R.id.take_note_btn );
        btn.setEnabled(false);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        TableLayout table;
        TV = (TextView) findViewById( R.id.inputText );
        TV.setText( "" );
        try {
            table = (TableLayout) findViewById(R.id.TableLayout01);
//			Log.i("in clear button", " number rating bars is " + String.valueOf(nRecs));
            if (nRecs != 0) {
                //todo Problem with clearing was that there is only 1 record when we use the
                // saved_evaluation_table So the quick workaround for the Simple Lambing version is
                // to hard code the number of rating bars to clear out. Must be fixed for versions
                // of simple biths for other species.
//                for( int ii = 0; ii < nRecs; ii++ ){
                for( int ii = 0; ii < 7; ii++ ){
//					Log.i("in clear button", " in 1st for loop ii is" + String.valueOf(ii));
                    TableRow row1= (TableRow)table.getChildAt(ii);
                    ratingBar = (RatingBar) row1.getChildAt(1);
                    ratingBar.setRating(0.0f);
//					Log.i("RatingBar01 ", String.valueOf(ratingBar.getRating()));
                }
            }
        }catch (Exception e){
            //	something failed so log it
            Log.i("in clear button", " in catch of try clearing rating, real and radio groups " );
        }
        //  Clear out the tag list
        Log.i("clear btn", "before changing myadapter");
        try {
            myadapter.changeCursor(null);
        } catch (Exception e) {
            // In this case there is no adapter so do nothing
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

    @Override
    public void onDestroy(){
        super.onDestroy();
        dbh.close();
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
