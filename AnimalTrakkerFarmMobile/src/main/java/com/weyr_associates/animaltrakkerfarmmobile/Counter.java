package com.weyr_associates.animaltrakkerfarmmobile;


import android.content.ComponentName;
import android.content.Context;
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
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.weyr_associates.animaltrakkerfarmmobile.main.MainActivity;

import java.util.ArrayList;
import java.util.List;

import kotlin.Unit;

public class Counter extends AppCompatActivity {
    private DatabaseHandler dbh;
    String     	cmd;

    private Boolean AutoPrint = false;

    private String LabelText = "";


    public Button btn;

    public Cursor   generalcursor, tagcursor, tagcolorcursor ;
    public Object 	crsr;

    public int numAnimals = 0;

    public List<Integer> animaltrakker_defaults;

    public String LastEID ;
    public String  FileName;

    Messenger mService = null;
    boolean mIsBound;

    final Messenger mMessenger = new Messenger(new Counter.IncomingHandler());;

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
                    FileName = (b2.getString("stat"));
                    //We have a good whole EID number
         //           Log.i ("Counter" , "got eid of " + LastEID);
                    gotEID ();
                    break;
                case eidService.MSG_UPDATE_LOG_APPEND:
                    //Bundle b3 = msg.getData();
                    //Log.i("Counter", "Add to Log.");
                    break;
                case eidService.MSG_UPDATE_LOG_FULL:
                    //Log.i("Counter", "Log Full.");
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
                    Log.i("Counter", "Service informed Activity of Suicide.");
                    doUnbindService();
                    stopService(new Intent(Counter.this, eidService.class));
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
            Log.i("Counter", "At Service Connected");
            try {
                //Register client with service
                Message msg = Message.obtain(null, eidService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mService.send(msg);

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
        Log.i("Counter", "At isRunning?.");
        if (eidService.isRunning()) {
            //Log.i("Counter", "is.");
            doBindService();
        } else {
            //Log.i("Counter", "is not, start it");
            startService(new Intent(Counter.this, eidService.class));
            doBindService();
        }

    }

    void doBindService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        //Log.i("Counter", "At doBind1.");
        bindService(new Intent(this, eidService.class), mConnection, Context.BIND_AUTO_CREATE);
        //Log.i("Counter", "At doBind2.");

        mIsBound = true;

        if (mService != null) {
            //Log.i("Counter", "At doBind3.");
            try {
                //Request reload preferences
                Message msg = Message.obtain(null, eidService.MSG_RELOAD_PREFERENCES);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //Request status update
                msg = Message.obtain(null, eidService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mService.send(msg);
       //         Log.i("Counter", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, eidService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);
            } catch (RemoteException e) {}
        }
    }

    void doUnbindService() {
        //Log.i("Counter", "At DoUnbindservice");
        if (mService != null) {
            try {
                //Stop eidService from sending tags
                Message msg = Message.obtain(null, eidService.MSG_NO_COUNTER_TAGS_PLEASE);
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

        TextView TV = findViewById(R.id.tag_number_EID);
        TV.setText(LastEID);
        Log.i("Counter", " with LastEID of " + LastEID);
        numAnimals = numAnimals + 1;
        TV = findViewById(R.id.num_animals);
        TV.setText(Integer.toString(numAnimals));

        TV = findViewById(R.id.file_name);
        TV.setText(FileName);

        //  Set Stop Counter button Green

        btn = findViewById(R.id.stop_counter_btn);
        btn.setEnabled(true);
        btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.race_reader);
        Log.i("Counter", " after set content view");
//        View v = null;
        String dbfile = getString(R.string.real_database_file);
        Log.i("Counter", " after get database file");
        dbh = new DatabaseHandler(this, dbfile);
        LoadPreferences(true);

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

        CheckIfServiceIsRunning();
        Log.i("Counter", "back from isRunning");

        //	make the scan eid button red
        btn = findViewById(R.id.counter_btn);
        btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        bluetoothWatcher.setOnActivationChanged(enabled -> {
            onBluetoothActivationChanged();
            return Unit.INSTANCE;
        });
    }

    //  user clicked 'Start Counter' button
    public void start_counter( View v){
        // Here is where scanning starts and tags scanned are put the data into the variable LastEID

        if (mService != null) {
            try {
                //Request reload preferences
                Message msg = Message.obtain(null, eidService.MSG_RELOAD_PREFERENCES);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //Start eidService sending tags
                msg = Message.obtain(null, eidService.MSG_SEND_ME_COUNTER_TAGS);
                msg.replyTo = mMessenger;
                mService.send(msg);
                numAnimals = 0;
                TextView TV1 = findViewById(R.id.num_animals);
                TV1.setText(Integer.toString(numAnimals));
                TV1 = findViewById(R.id.file_name);
                TV1.setText("");
                TV1 = findViewById(R.id.tag_number_EID);
                TV1.setText("");
                //	make the buttons green
                Button btn = findViewById( R.id.counter_btn );
                btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
                btn.setText("Reset Count");
                btn = findViewById( R.id.stop_counter_btn );
                btn.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    //  user clicked 'Stop Counter' button
    public void stop_counter( View v ) {

        if (mService != null) {
            try {
                //Start eidService sending tags
                Message msg = Message.obtain(null, eidService.MSG_NO_COUNTER_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //	make the buttons red
                Button btn = findViewById(R.id.counter_btn);
                btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
                btn.setText("Start Counter");
                btn = findViewById(R.id.stop_counter_btn);
                btn.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        Log.i("Counter", " Stop Counter" );
    }

    public void clearBtn( View v )
    {

    }

    @Override
    public void onResume (){
        super.onResume();
        Log.i("Counter", " OnResume");
        if (checkRequiredPermissions()) {
            CheckIfServiceIsRunning();
            Log.i("Counter", " OnResume after Check ");
        }
        bluetoothWatcher.startWatching();
    }

    @Override
    protected void onPause() {
        super.onPause();
        bluetoothWatcher.stopWatching();
    }

    public boolean onKeyDown(int keyCode, KeyEvent event){
        if(keyCode==KeyEvent.KEYCODE_BACK && event.getRepeatCount()==0){
            Log.i("Counter", "Back clicked ");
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
