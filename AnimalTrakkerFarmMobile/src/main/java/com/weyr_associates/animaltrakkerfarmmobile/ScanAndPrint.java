package com.weyr_associates.animaltrakkerfarmmobile;

import java.util.ArrayList;
import java.util.List;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.KeyEvent;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.database.Cursor;
import android.graphics.LightingColorFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

public class ScanAndPrint extends Activity {
    private DatabaseHandler dbh;
    ArrayAdapter<String> dataAdapter;

    String     	cmd;

    private Boolean AutoPrint = false;
    private Boolean ReadyToPrint = false;
//TODO need to fix the type of tags based on defaults to handle multiple species No trich tags for rams
    private String LabelText = "";
    private String EID = "";
    private String TrichTag = "99999";
    private String ThirdTag = "99998";
    private String ThirdTagColor = "";
    private String TrichTagColor = "" ;

    public Button btn;

    public Cursor   generalcursor, tagcursor, tagcolorcursor ;
    public Object 	crsr;

    public int  trich_color_position, third_color_position, third_tag_position;
    public int sex;

    public List<Integer> animaltrakker_defaults;

    public List<String> tag_color_display_order, tag_color_id_order;
    public List<String> tag_types_display_order, tag_types_id_order;
    public List<String> tag_types, tag_colors;

    public Spinner tag_color_spinner_TRICH, tag_color_spinner_THIRD, tag_type_spinner_THIRD;

    public String LastEID ;
    public String  third_tag_type;

    public String default_trich_tag_color, default_farm_tag_color;
    public int trich_tag_color_location, farm_tag_color_location;


    /////////////////////////////////////////////////////
    Messenger mService = null;
    boolean mIsBound;

    final Messenger mMessenger = new Messenger(new ScanAndPrint.IncomingHandler());;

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
                    //We have a good whole EID number
                    Log.i ("Scan & Print" , "got eid of " + LastEID);
                    gotEID ();
                    break;
                case eidService.MSG_UPDATE_LOG_APPEND:
                    //Bundle b3 = msg.getData();
                    //Log.i("Scan & Print", "Add to Log.");
                    break;
                case eidService.MSG_UPDATE_LOG_FULL:
                    //Log.i("Scan & Print", "Log Full.");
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
                    Log.i("Scan & Print", "Service informed Activity of Suicide.");
                    doUnbindService();
                    stopService(new Intent(ScanAndPrint.this, eidService.class));
                    break;
                default:
                    super.handleMessage(msg);
            }
        }
    }
    private void LoadPreferences(Boolean NotifyOfChanges) {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
        try {
            String TextForLabel = preferences.getString("label", "text");
            LabelText = TextForLabel;
            AutoPrint = preferences.getBoolean("autop", false);
        } catch (NumberFormatException nfe) {
        }
    }

    public ServiceConnection mConnection = new ServiceConnection() {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mService = new Messenger(service);
            Log.i("Scan & Print", "At Service.");
            try {
                //Register client with service
                Message msg = Message.obtain(null, eidService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mService.send(msg);

                //Request a status update.
                //msg = Message.obtain(null, eidService.MSG_UPDATE_STATUS, 0, 0);
                //				mService.send(msg);

                //Request full log from service.
                //				msg = Message.obtain(null, eidService.MSG_UPDATE_LOG_FULL, 0, 0);
                //				mService.send(msg);

            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        public void onServiceDisconnected(ComponentName className) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            mService = null;
        }
    };

    private void CheckIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
        Log.i("Scan & Print", "At isRunning?.");
        if (eidService.isRunning()) {
            //Log.i("Scan & Print", "is.");
            doBindService();
        } else {
            //Log.i("Scan & Print", "is not, start it");
            startService(new Intent(ScanAndPrint.this, eidService.class));
            doBindService();
        }
        //Log.i("Scan & Print", "Done isRunning.");
    }

    void doBindService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        //Log.i("Scan & Print", "At doBind1.");
        bindService(new Intent(this, eidService.class), mConnection, Context.BIND_AUTO_CREATE);
        //Log.i("Scan & Print", "At doBind2.");

        mIsBound = true;

        if (mService != null) {
            //Log.i("Scan & Print", "At doBind3.");
            try {
                Message msg = Message.obtain(null, eidService.MSG_RELOAD_PREFERENCES);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //Request status update
                msg = Message.obtain(null, eidService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mService.send(msg);
                Log.i("Scan & Print", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, eidService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);
            } catch (RemoteException e) {}
        }
        //Log.i("Scan & Print", "At doBind5.");
    }
    void doUnbindService() {
        //Log.i("Scan & Print", "At DoUnbindservice");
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

    public void gotEID( ) {
        //	make the scan eid button red
        btn = (Button) findViewById(R.id.scan_eid_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        TextView TV = (TextView) findViewById(R.id.tag_number_EID);
        TV.setText(LastEID);
        Log.i("Scan & Print", " with LastEID of " + LastEID);
        //  Set Print Label button Green
        btn = (Button) findViewById(R.id.print_label_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
    }
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.scan_and_print);
        Log.i("Scan & Print", " after set content view");
        View v = null;
        String dbfile = getString(R.string.real_database_file);
        Log.i("Scan & Print", " after get database file");
        dbh = new DatabaseHandler(this, dbfile);
        LoadPreferences(true);
//        Object crsr;
        TextView TV;
        int tempint;
        double temp_julian_today;
        int[] jintdate = new int[]{0, 0, 0};
// Get the defaults and fill the defaults list for use later.
        animaltrakker_defaults = new ArrayList<Integer>() ;
        cmd = "SELECT * FROM animaltrakker_default_settings_table";
        crsr = dbh.exec(cmd);
        generalcursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        for (generalcursor.moveToFirst(); !generalcursor.isAfterLast(); generalcursor.moveToNext()) {
            for (int i = 0; i < 80; i++){
                animaltrakker_defaults.add(generalcursor.getInt(i));
                Log.i("AddDefault", "defaults " + generalcursor.getString(i));
            }
        }
        ////////////////////////////////////
        CheckIfServiceIsRunning();
        Log.i("Scan & Print", "back from isRunning");
        ////////////////////////////////////
// TODO: 12/30/21 Set for default for species here was setting for bulls
//        sex = 9; // male
          sex = animaltrakker_defaults.get(18);
        // Fill the Tag Types List
        tag_types = new ArrayList<String>();
        tag_types_id_order = new ArrayList<String>();
        tag_types_display_order = new ArrayList<String>();
        // Select All fields from id types to build the spinner
        cmd = "select * from id_type_table order by id_type_display_order";
        Log.i("Scan & Print", "command is " + cmd);
        crsr = dbh.exec(cmd);
        tagcursor = (Cursor) crsr;
        dbh.moveToFirstRecord();
        tag_types.add("Select ID Type");
        tag_types_id_order.add("tag_types_id");
        tag_types_display_order.add("tag_type_display_order");
        Log.i("Scan & Print", "added first option ");
        // looping through all rows and adding to list
        for (tagcursor.moveToFirst(); !tagcursor.isAfterLast(); tagcursor.moveToNext()) {
            tag_types_id_order.add(tagcursor.getString(0));
            Log.i("Scan & Print", "tag_types_id_order " + tagcursor.getString(0));
            tag_types.add(tagcursor.getString(1));
            Log.i("Scan & Print", "tag_type name" + tagcursor.getString(1));
            tag_types_display_order.add(tagcursor.getString(3));
            Log.i("Scan & Print", "tag_types_display_order " + tagcursor.getString(3));
        }
        tag_type_spinner_THIRD = (Spinner) findViewById(R.id.tag_type_name_THIRD);
        dataAdapter = new ArrayAdapter<String>(this,R.layout.large_spinner_item, tag_types);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        tag_type_spinner_THIRD.setAdapter (dataAdapter);
        // TODO: 12/30/21 Set default for last spinner as Farm

//        default_lab = String.valueOf(animaltrakker_defaults.get(3));
//        lab_location = possible_labs_id_order.indexOf(default_lab);
//        lab_name_spinner.setSelection(lab_location);


        // need to update the color if the tag type is changed.
        tag_type_spinner_THIRD.setSelection(2);

        // Fill the Tag Color Spinner and Tag Color List
        tag_colors = new ArrayList<String>();
        tag_color_id_order = new ArrayList<String>();
        tag_color_display_order = new ArrayList<String>();

        // Select All fields from tag colors to build the spinner
        cmd = "select * from id_color_table order by id_color_display_order";
        crsr = dbh.exec( cmd );
        tagcolorcursor   = ( Cursor ) crsr;
        dbh.moveToFirstRecord();
        tag_colors.add("Select a Color");
//        Log.i("Scan & Print", " set first color " );
        tag_color_id_order.add("id_color_id");
        tag_color_display_order.add("id_color_display_order");
        // looping through all rows and adding to list
//        Log.i("Scan & Print", " before for loop " );
        for (tagcolorcursor.moveToFirst(); !tagcolorcursor.isAfterLast(); tagcolorcursor.moveToNext()){
            tag_colors.add(tagcolorcursor.getString(1));
            Log.i("Scan & Print", "tag_colors " + tagcolorcursor.getString(1));
            tag_color_id_order.add(tagcolorcursor.getString(0));
            Log.i("Scan & Print", "tag_color_id_order " + tagcolorcursor.getString(0));
            tag_color_display_order.add(tagcolorcursor.getString(3));
            Log.i("Scan & Print", "tag_color_display_order " + tagcolorcursor.getString(3));
        }

        tag_color_spinner_TRICH = (Spinner) findViewById(R.id.tag_color_name_TRICH);
        dataAdapter = new ArrayAdapter<String>(this,R.layout.large_spinner_item, tag_colors);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        tag_color_spinner_TRICH.setAdapter (dataAdapter);

        Log.i("trich", " default tag color is " + animaltrakker_defaults.get(46));
        default_trich_tag_color = String.valueOf(animaltrakker_defaults.get(46));
        trich_tag_color_location = tag_color_id_order.indexOf(default_trich_tag_color);
        Log.i("trich color ", " is " + default_trich_tag_color);
        //  Then set the spinner to that number
        tag_color_spinner_TRICH.setSelection(trich_tag_color_location);


        tag_color_spinner_THIRD = (Spinner) findViewById(R.id.tag_color_name_THIRD);
        dataAdapter = new ArrayAdapter<String>(this,R.layout.large_spinner_item, tag_colors);
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item);
        tag_color_spinner_THIRD.setAdapter (dataAdapter);
        //	Set the tag color to be the defaults nothing for farm tag
        default_farm_tag_color = String.valueOf(animaltrakker_defaults.get(34));
        farm_tag_color_location = tag_color_id_order.indexOf(default_farm_tag_color);
        tag_color_spinner_THIRD.setSelection(farm_tag_color_location);

        //	make the scan eid button red
        btn = (Button) findViewById(R.id.scan_eid_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
    }

    //  user clicked 'Scan' button
    public void scanEid( View v){
        // Here is where I need to get a tag scanned and put the data into the variable LastEID
        clearBtn(v);
        if (mService != null) {
            try {
                //Request reload preferences
                Message msg = Message.obtain(null, eidService.MSG_RELOAD_PREFERENCES);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //Start eidService sending tags
                msg = Message.obtain(null, eidService.MSG_SEND_ME_TAGS);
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

    public void printLabel( View v ) {
        TextView TV;
        //  get TRICH tag color selected
        tag_color_spinner_TRICH = (Spinner) findViewById(R.id.tag_color_name_TRICH);
        trich_color_position = tag_color_spinner_TRICH.getSelectedItemPosition();
        TrichTagColor = tag_colors.get(trich_color_position);
        Log.i("Scan & Print", " Color is " + TrichTagColor);
        //  get Trich tag number
        TV = (TextView) findViewById(R.id.tag_number_TRICH);
        TrichTag = TV.getText().toString();
        Log.i("Scan & Print", " Number is /" + TrichTag + "/");

        //  get the third tag type selected
        tag_type_spinner_THIRD = (Spinner) findViewById(R.id.tag_type_name_THIRD);
        third_tag_position = tag_type_spinner_THIRD.getSelectedItemPosition();
        third_tag_type= tag_types.get(third_tag_position);
        Log.i("Scan & Print", " Type is " + third_tag_type);
        //  get third tag number
        TV = (TextView) findViewById(R.id.tag_number_THIRD);
        ThirdTag = TV.getText().toString();
        Log.i("Scan & Print", " Number is " + ThirdTag);

        //  get third tag color selected
        tag_color_spinner_THIRD = (Spinner) findViewById(R.id.tag_color_name_THIRD);
        third_color_position = tag_color_spinner_THIRD.getSelectedItemPosition();
        ThirdTagColor = tag_colors.get(third_color_position);
        Log.i("Scan & Print", " Color is " + ThirdTagColor);
        //  get third tag number
        TV = (TextView) findViewById(R.id.tag_number_THIRD);
        ThirdTag = TV.getText().toString();
        Log.i("Scan & Print", " Number is " + ThirdTag);


        if (TextUtils.isEmpty(TrichTag)) {
            //  Do the third tag version
            try {
                String[] lines = EID.split("\n"); // works for both
                String contents = LastEID.substring(0, 3) + LastEID.substring(4, 16);
               // commented out for no other tag version
               // contents = contents + "_" + ThirdTag;
                Log.i("Scan & Print", " contents " + contents);
                Intent encodeIntent = new Intent("weyr.LT.ENCODE");
                encodeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                encodeIntent.addCategory(Intent.CATEGORY_DEFAULT);
                encodeIntent.putExtra("ENCODE_FORMAT", "CODE_128");
                encodeIntent.putExtra("ENCODE_SHOW_CONTENTS", false);
                encodeIntent.putExtra("ENCODE_DATA", contents);
                encodeIntent.putExtra("ENCODE_AUTOPRINT", "false");
                if (AutoPrint) {
                    encodeIntent.putExtra("ENCODE_AUTOPRINT", "true");
                    Log.i("Scan & Print", " autoprint is true ");
                }
                Log.i("Scan & Print", "labeltext " + LabelText);
                encodeIntent.putExtra("ENCODE_DATA1", LabelText);
                encodeIntent.putExtra("ENCODE_DATE", Utilities.TodayIs() + "  " + Utilities.TimeIs());
                Log.i("Scan & Print", " before put extra sheepName ");
//                encodeIntent.putExtra("ENCODE_SHEEPNAME", "ThirdTag# = " + ThirdTag + " " + ThirdTagColor);
                encodeIntent.putExtra("ENCODE_SHEEPNAME", third_tag_type + " = " + ThirdTag + " " + ThirdTagColor);
                Log.i("Scan & Print", " after put extra sheepName " + ThirdTag + " " + ThirdTagColor);
                encodeIntent.setFlags(0);
                startActivityForResult(encodeIntent, 899);
                Log.i("Scan & Print", " after start activity encode ");
            } catch (Exception r) {
                Log.v("PrintLabel ", " in ScanAndPrint RunTimeException: " + r);
            }

        } else {
            //  Do the trich tag version
            Log.i("Scan & Print", " have a trich tag number");
            try {
                String[] lines = EID.split("\n"); // works for both
                String contents = LastEID.substring(0, 3) + LastEID.substring(4, 16);
                // removed for quick no _ tag version
               // contents = contents + "_" + TrichTag;
                Log.i("Scan & Print", " contents " + contents);
                Intent encodeIntent = new Intent("weyr.LT.ENCODE");
                encodeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                encodeIntent.addCategory(Intent.CATEGORY_DEFAULT);
                encodeIntent.putExtra("ENCODE_FORMAT", "CODE_128");
                encodeIntent.putExtra("ENCODE_SHOW_CONTENTS", false);
                encodeIntent.putExtra("ENCODE_DATA", contents);
                encodeIntent.putExtra("ENCODE_AUTOPRINT", "false");
                if (AutoPrint) {
                    encodeIntent.putExtra("ENCODE_AUTOPRINT", "true");
                    Log.i("Scan & Print", " autoprint is true ");
                }
                Log.i("Scan & Print", "labeltext " + LabelText);
                encodeIntent.putExtra("ENCODE_DATA1", LabelText);
                encodeIntent.putExtra("ENCODE_DATE", Utilities.TodayIs() + "  " + Utilities.TimeIs());
                Log.i("Scan & Print", " before put extra sheepName ");
                encodeIntent.putExtra("ENCODE_SHEEPNAME", "TrichTag# = " + TrichTag + " " + TrichTagColor);
                Log.i("Scan & Print", " after put extra sheepName " + TrichTag + " " + TrichTagColor);
                encodeIntent.setFlags(0);
                startActivityForResult(encodeIntent, 899);
                Log.i("Scan & Print", " after start activity encode ");
            } catch (Exception r) {
                Log.v("Scan & Print", " in ScanAndPrint RunTimeException: " + r);
            }
        }
        Log.i("Scan & Print", " Ready to print" );
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data){
        super.onActivityResult(requestCode, resultCode, data);
        Log.i("Scan & Print", " requestCode ");
        if(requestCode == 899){
            Log.i("Scan & Print", " 899 " + "xxx " + resultCode);
            if(resultCode == 444){
                Log.i("Scan & Print", " Result OK ");
                ReadyToPrint = true;
            }
        }
        else
        if(requestCode == 799) {
            Log.i("Scan & Print", "799 " + "xxx " + resultCode);
            if (resultCode == 445) {
                Log.i("Scan & Print", "Result OK ");

            }
        }
        else
        if(resultCode == RESULT_OK){
            Log.i("Scan & Print", " zzz ");
        }
    }

    private void CheckForPrint(String fileName) {
        if (ReadyToPrint) {
       Intent print = new Intent(ScanAndPrint.this, StartMenu.class);
//            print.putExtra(Intent.EXTRA_STREAM, Uri.parse("content://" + fileName.getAbsolutePath()));
            print.putExtra(Intent.EXTRA_STREAM, fileName);
            print.setType("image/png");
            if (AutoPrint) {
                print.addFlags(Intent.FLAG_ACTIVITY_NO_USER_ACTION);
            };
//       startActivity(print);
            startActivityForResult(print, 799);

            ReadyToPrint = false;
            Button btn = (Button) findViewById( R.id.print_label_btn );
            btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
            btn.setEnabled(false);
            return;
        }
    }

    public void clearBtn( View v )
    {
        // clear out the display of everything
        TextView TV ;
        TV = (TextView) findViewById( R.id.tag_number_EID );
        TV.setText( "" );
        TV = (TextView) findViewById( R.id.tag_number_TRICH );
        TV.setText( "" );
        TV = (TextView) findViewById( R.id.tag_number_THIRD );
        TV.setText( "" );
    }

    @Override
    public void onResume (){
        super.onResume();
        Log.i("Scan & Print", " OnResume");
        CheckIfServiceIsRunning();
        Log.i("Scan & Print", " OnResume after Check ");
        String fileName = "/storage/emulated/0/BarcodeScanner/Barcodes/temp_barcode.png";
        CheckForPrint(fileName);
        clearBtn(null);
    }

    public boolean onKeyDown(int keyCode, KeyEvent event){
        if(keyCode==KeyEvent.KEYCODE_BACK && event.getRepeatCount()==0){
			Log.i("Scan & Print", "Back clicked ");
           finish();
        }
        return false;
    }

    @Override
    protected void onDestroy(){
        super.onDestroy();
        doUnbindService();
        dbh.close();

    }


}
