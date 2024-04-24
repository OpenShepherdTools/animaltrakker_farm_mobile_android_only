package com.weyr_associates.animaltrakkerfarmmobile.main;

import java.text.DecimalFormat;

import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.weyr_associates.animaltrakkerfarmmobile.About;
import com.weyr_associates.animaltrakkerfarmmobile.AddOwner;
import com.weyr_associates.animaltrakkerfarmmobile.BluetoothWatcher;
import com.weyr_associates.animaltrakkerfarmmobile.Counter;
import com.weyr_associates.animaltrakkerfarmmobile.DatabaseHandler;
import com.weyr_associates.animaltrakkerfarmmobile.LoadAnimalList;
import com.weyr_associates.animaltrakkerfarmmobile.MaleBreeding;
import com.weyr_associates.animaltrakkerfarmmobile.R;
import com.weyr_associates.animaltrakkerfarmmobile.RequiredPermissions;
import com.weyr_associates.animaltrakkerfarmmobile.RequiredPermissionsActivity;
import com.weyr_associates.animaltrakkerfarmmobile.RequiredPermissionsView;
import com.weyr_associates.animaltrakkerfarmmobile.ScanAndPrint;
import com.weyr_associates.animaltrakkerfarmmobile.SetDefaults;
import com.weyr_associates.animaltrakkerfarmmobile.SimpleAddAnimal;
import com.weyr_associates.animaltrakkerfarmmobile.SimpleBirth;
import com.weyr_associates.animaltrakkerfarmmobile.baacodeService;
import com.weyr_associates.animaltrakkerfarmmobile.eidService;
import com.weyr_associates.animaltrakkerfarmmobile.preferences.EditPreferencesActivity;
import com.weyr_associates.animaltrakkerfarmmobile.scaleService;

import kotlin.Unit;


public class MainActivity extends AppCompatActivity {

    public static void returnFrom(Context context) {
        Intent intent = new Intent(context, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        context.startActivity(intent);
    }

    private Boolean KeepScreenOn = false;
    private Boolean UseSerialEID = false;
    private Boolean De_Duplicate = false;
    private Boolean Is_RaceReader = false;
    private Boolean ResetSettings = false;
    private Boolean mIspaused = false;
    private DatabaseHandler dbh;
    private Object crsr;
    DecimalFormat df = new DecimalFormat();
    ImageView mLogoImage;
    View contentContainer;
    RequiredPermissionsView requiredPermissionsCurtain;
    Messenger mService = null;
    Messenger mScaleService = null;
    Messenger mBaaCodeService = null;
    boolean mIsBound;
    boolean mIsScaleBound;
    boolean mIsBAABound;

    final Messenger mMessenger = new Messenger(new IncomingHandler());
    // variable to hold the string
    public String LastEID ;
    public String LastBAA ;

    private boolean hasExecutedForegroundChecks = false;

    private final BluetoothWatcher bluetoothWatcher = new BluetoothWatcher(this);

    class IncomingHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
            case eidService.MSG_UPDATE_STATUS:
                Bundle b1 = msg.getData();

                break;

            case eidService.MSG_NEW_EID_FOUND:
                Bundle b2 = msg.getData();

                LastEID = (b2.getString("info1"));
//				We have a good whole EID number so send it to the LookUpSheep component
                break;

            case baacodeService.MSG_UPDATE_STATUS:
                Bundle b11 = msg.getData();

                break;

            case baacodeService.MSG_NEW_Baacode_FOUND:
                Bundle b21 = msg.getData();

                LastBAA = (b21.getString("info1"));
//				We have a good whole Baacode number so send it to the LookUpSheep component
                break;

            case eidService.MSG_UPDATE_LOG_APPEND:
                Log.i("Activity", "EID data received");
                Bundle b3 = msg.getData();
  //              LogMessage(b3.getString("logappend"));
                break;

            case scaleService.MSG_UPDATE_LOG_APPEND:
                Log.i("Activity", "Scale data received");
                Bundle b6 = msg.getData();
   //             LogMessage(b6.getString("logappend"));
                break;

            case baacodeService.MSG_UPDATE_LOG_APPEND:
                Log.i("Activity", "Baacode data received");
                Bundle b5 = msg.getData();
   //             LogMessage(b5.getString("logappend"));
                break;

            case eidService.MSG_UPDATE_LOG_FULL:
                Bundle b4 = msg.getData();

                break;

            case scaleService.MSG_UPDATE_LOG_FULL:
                Bundle b7 = msg.getData();

                break;

            case baacodeService.MSG_UPDATE_LOG_FULL:
                Bundle b8 = msg.getData();

                break;

            case eidService.MSG_THREAD_SUICIDE:
                Log.i("Activity", "Service informed Activity of Suicide.");
                doUnbindService();
                stopService(new Intent(MainActivity.this, eidService.class));
 //               LogMessage("Service Stopped");
                break;

            default:
                super.handleMessage(msg);
            }
        }
    }

    // runs once for each service (eid, baa, scale) doesn't seem to do anything though
    public ServiceConnection mConnection = new ServiceConnection() {

        public void onServiceConnected(ComponentName className, IBinder service) {
            mService = new Messenger(service);
            try {
                //Register client with service
                Message msg = Message.obtain(null, eidService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mService.send(msg);

                //Request a status update.
                msg = Message.obtain(null, eidService.MSG_UPDATE_STATUS, 0, 0);
                mService.send(msg);

                //Request full log from service.
                msg = Message.obtain(null, eidService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);

                //Register client with service
                msg = Message.obtain(null, baacodeService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mService.send(msg);

                //Request a status update.
                msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                mService.send(msg);

                //Request full log from service.
                msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);

                //Register client with service
                msg = Message.obtain(null, scaleService.MSG_REGISTER_CLIENT);
                msg.replyTo = mMessenger;
                mService.send(msg);

            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }

        // this may never run
        public void onServiceDisconnected(ComponentName className) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            mService = null;
        }
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        setTitle(R.string.app_name_long);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mLogoImage = (ImageView)findViewById(R.id.logo_image);
        contentContainer = findViewById(R.id.container_content);
        requiredPermissionsCurtain = findViewById(R.id.container_required_permissions);
        requiredPermissionsCurtain.setOnOpenRequiredPermissions(() -> {
            openRequiredPermissions();
            return Unit.INSTANCE;
        });
        bluetoothWatcher.setOnActivationChanged(enabled -> {
            onBluetoothActivationChanged();
            return Unit.INSTANCE;
        });
        LastEID = "none read";
        restoreMe(savedInstanceState);
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
        UseSerialEID = preferences.getBoolean("useserialeid", false);
        De_Duplicate = preferences.getBoolean("deduplicate", false);
        Is_RaceReader = preferences.getBoolean("isracereader", false);
//		Log.i("LambTracker", "At Restore Prefs.");
        CheckIfServiceIsRunning();
        //todo Fix these activities to handle the new DB schema dn then come back here and re-enable them.
        Button btn = (Button) findViewById( R.id.setup_btn );
        btn.setEnabled(false);
        btn = (Button) findViewById( R.id.add_owner_btn );
        btn.setEnabled(false);
        //btn = (Button) findViewById( R.id.breeding_soundness_btn );
        //btn.setEnabled(false);
    }


    // runs when name button is clicked
    public void AddOwner (View v){
        String cmd;
        String dbname = getString(R.string.real_database_file);
        try {
            dbh = new DatabaseHandler(this, dbname);
            cmd = "SELECT * FROM animaltrakker_default_settings_table";
            crsr = dbh.exec(cmd);
            Intent i = null;
            i = new Intent(MainActivity.this, AddOwner.class);
            MainActivity.this.startActivity(i);
        }
        catch (Exception e) {
            installDatabase();
        }
    }
    public void MaleBreeding(View v){
        String cmd;
        String dbname = getString(R.string.real_database_file);
        try {
            dbh = new DatabaseHandler(this, dbname);
            cmd = "SELECT * FROM animaltrakker_default_settings_table";
            crsr = dbh.exec(cmd);
            Intent i = null;
            i = new Intent(MainActivity.this, MaleBreeding.class);
            MainActivity.this.startActivity(i);
        }
        catch (Exception e) {
            installDatabase();
        }
    }
    public void installDatabase () {
        // Display alerts here
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage( R.string.please_install_database )
                .setTitle( R.string.please_install_database1 );
        builder.setNeutralButton(R.string.ok, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int idx) {
                dialog.cancel();
            }
        }).create() .show();
    }

    public void useBluetoothReader () {
        // Display alerts here
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage( R.string.please_use_BT_reader )
                .setTitle( R.string.please_use_BT_reader1 );
        builder.setNeutralButton(R.string.ok, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int idx) {
                dialog.cancel();
            }
        }).create() .show();
    }

    public void LoadAnimalList(View v){
        Intent i = null;
        i = new Intent(MainActivity.this, LoadAnimalList.class);
        MainActivity.this.startActivity(i);
    }
    public void ScanAndPrint (View v){
        String cmd;
        String dbname = getString(R.string.real_database_file);
        try {
            dbh = new DatabaseHandler(this, dbname);
            cmd = "SELECT * FROM animaltrakker_default_settings_table";
            crsr = dbh.exec(cmd);
            Intent i = null;
            i = new Intent(MainActivity.this, ScanAndPrint.class);
            MainActivity.this.startActivity(i);
        }
        catch (Exception e) {
            installDatabase();
        }
    }
    public void Counter (View v){
        String cmd;
        String dbname = getString(R.string.real_database_file);
        try {
            dbh = new DatabaseHandler(this, dbname);
            cmd = "SELECT * FROM animaltrakker_default_settings_table";
            crsr = dbh.exec(cmd);
            Intent i = null;
            i = new Intent(MainActivity.this, Counter.class);
            MainActivity.this.startActivity(i);
        }
        catch (Exception e) {
            installDatabase();
        }
    }


    public void SimpleBirth (View v) {
        String cmd;
        String dbname = getString(R.string.real_database_file);
        try {
            dbh = new DatabaseHandler(this, dbname);
            cmd = "SELECT * FROM animaltrakker_default_settings_table";
            crsr = dbh.exec(cmd);
            Intent i = null;
            i = new Intent(MainActivity.this, SimpleBirth.class);
            MainActivity.this.startActivity(i);
        } catch (Exception e) {
            installDatabase();
        }
    }
    public void SimpleAddAnimal (View v) {
        String cmd;
        String dbname = getString(R.string.real_database_file);
        try {
            dbh = new DatabaseHandler(this, dbname);
            cmd = "SELECT * FROM animaltrakker_default_settings_table";
            crsr = dbh.exec(cmd);
            Intent i = null;
            i = new Intent(MainActivity.this, SimpleAddAnimal.class);
            MainActivity.this.startActivity(i);
        } catch (Exception e) {
            installDatabase();
        }
    }
    public void SetDefaults (View v){
        Intent i = null;
        i = new Intent(MainActivity.this, SetDefaults.class);
        MainActivity.this.startActivity(i);
    }
    public void quitApp( View v )
    {
		Log.i("Activity", "Quit clicked");
        doUnbindService();
        doUnbindScaleService();
        doUnbindBaaService();
        stopService(new Intent(MainActivity.this, eidService.class));
        stopService(new Intent(MainActivity.this, scaleService.class));
        stopService(new Intent(MainActivity.this, baacodeService.class));
 //       LogMessage("Services Stopped");
        finish();
        this.moveTaskToBack( true );
    }
    private String SetDefaultStatusText() {
        String t = "Contact: Support@AnimalTrakker.com";
        try {
            PackageInfo packageInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
            return "Version: " + packageInfo.versionName + "\n" + t;
        } catch (PackageManager.NameNotFoundException e) {
            return t;
        }
    }

    // runs when MainActivity resumes
    @Override
    public void onResume() {
        super.onResume();
        checkRequiredPermissions();
        bluetoothWatcher.startWatching();
    }

    private void executeForegroundChecks() {

        if (hasExecutedForegroundChecks) return;

        hasExecutedForegroundChecks = true;

        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
        KeepScreenOn = preferences.getBoolean("keepscreenon", false);
        ResetSettings = preferences.getBoolean("reset", false);
        UseSerialEID = preferences.getBoolean("useserialeid", false);
        De_Duplicate = preferences.getBoolean("deduplicate", false);
        Is_RaceReader = preferences.getBoolean("isracereader", false);

        if (UseSerialEID) {
            if (!"NAUTIZ_X6P".equals(Build.MODEL)) {
                useBluetoothReader ();
                Log.i("SerialEID", "Got pref2.");
            }
        }
        if (ResetSettings) {
//            Log.i("Main Activity", "ResetSettings");
            preferences.edit().putBoolean("reset",false).apply();
            preferences.edit().putString("bluetooth_mac","00:00:00:00:00:00").apply();
            preferences.edit().putString("bluetooth1_mac","00:00:00:00:00:00").apply();
            preferences.edit().putString("bluetooth2_mac","00:00:00:00:00:00").apply();
            preferences.edit().putString("bluetooth_printer","00:00:00:00:00:00").apply();
            preferences.edit().putString("filenamemod","0").apply();

        }
        if (mIsBound) { // Request a status update.
            if (mService != null) {
                Log.i("Activity", "Resume Bound" );
                try {
                    //Request service reload preferences, in case those changed
                    Message msg = Message.obtain(null, eidService.MSG_RELOAD_PREFERENCES, 0, 0);
                    msg.replyTo = mMessenger;
                    mService.send(msg);
                    mIspaused = false;
                } catch (RemoteException e) {}
            }
        }
        if (KeepScreenOn) {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        }
        if (mService != null) {
            try {
                //Start eidService sending tags
                Message msg = Message.obtain(null, eidService.MSG_SEND_ME_TAGS);
                msg.replyTo = mMessenger;
                mService.send(msg);

            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    // runs just before another activity starts up
    @Override
    public void onPause(){
        super.onPause();
        Log.i("Activity", "Paused" );
        hasExecutedForegroundChecks = false;
        bluetoothWatcher.stopWatching();
        if (mService != null) {
            try {
                //Stop tags eidService from sending tags
                Message msg = Message.obtain(null, eidService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                mService.send(msg);
                mIspaused = true;
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    // runs when MainActivity resumes
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);

    }

    // runs once on app startup
    private void restoreMe(Bundle state) {
        if (state!=null) {

        }
    }

    // runs once on app startup
    private void CheckIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
        // It usually isn't.
//		Log.i("LambTracker", "At isRunning.");
        if (eidService.isRunning()) {
            doBindService();
            mLogoImage.setVisibility(View.GONE);
        } else {

        }
        if (scaleService.isScaleRunning()) {
            doBindScaleService();
            mLogoImage.setVisibility(View.GONE);
        } else {

        }
        if (baacodeService.isBaaRunning()) {
            doBindBaaService();
            mLogoImage.setVisibility(View.GONE);
        } else {

        }
    }


    // options menu code below
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        super.onCreateOptionsMenu(menu);

        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.activity_main, menu);

        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        //startActivity(new Intent(this, EditPreferences.class));
        super.onCreateOptionsMenu(menu);
        menu.removeItem(1);
        return true;
    }

    // process three dot options menu items
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch(item.getItemId()) {

            case R.id.menu_settings: //Settings
                startActivity(new Intent(this, EditPreferencesActivity.class));
                return true;

            case R.id.menu_about: //About
                startActivity(new Intent(this, About.class));
                return true;
        }
        //       default:
        return super.onOptionsItemSelected(item);
    }

    // Service Binding and unbinding code below

    void doBindService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        bindService(new Intent(this, eidService.class), mConnection, Context.BIND_AUTO_CREATE);

        mIsBound = true;
        if (mService != null) {
            try {
                //Request status update
                Message msg = Message.obtain(null, eidService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mService.send(msg);

                //Request full log from service.
                msg = Message.obtain(null, eidService.MSG_UPDATE_LOG_FULL, 0, 0);
                mService.send(msg);
            } catch (RemoteException e) {}
        }
    }

    void doBindScaleService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        bindService(new Intent(this, scaleService.class), mConnection, Context.BIND_AUTO_CREATE);

        mIsScaleBound = true;
        Log.i("Activity","Binding Scale Service");
        if (mScaleService != null) {
            try {
                //Request status update
                Message msg = Message.obtain(null, scaleService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mScaleService.send(msg);

                //Request full log from service.
                msg = Message.obtain(null, scaleService.MSG_UPDATE_LOG_FULL, 0, 0);
                mScaleService.send(msg);
            } catch (RemoteException e) {}
        }

    }
    void doBindBaaService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        bindService(new Intent(this, baacodeService.class), mConnection, Context.BIND_AUTO_CREATE);

        mIsBAABound = true;
        if (mBaaCodeService != null) {
            try {
                //Request status update
                Message msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);

                //Request full log from service.
                msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0);
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {}
        }
    }

    void doUnbindService() {
//		Log.i("Activity", "At DoUnbindservice");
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

    void doUnbindScaleService() {
//		Log.i("Activity", "At DoUnbindservice");
        if (mScaleService != null) {
            try {
                //Stop scale Service from sending tags
                Message msg = Message.obtain(null,  scaleService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                mScaleService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsScaleBound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            if (mService != null) {
                try {
                    Message msg = Message.obtain(null, scaleService.MSG_UNREGISTER_CLIENT);
                    msg.replyTo = mMessenger;
                    mScaleService.send(msg);
                } catch (RemoteException e) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mConnection);
            mIsScaleBound = false;
        }

    }

    void doUnbindBaaService() {
//		Log.i("Activity", "At DoUnbindservice");
        if (mBaaCodeService != null) {
            try {
                //Stop baa Service from sending tags
                Message msg = Message.obtain(null, baacodeService.MSG_NO_TAGS_PLEASE);
                msg.replyTo = mMessenger;
                mBaaCodeService.send(msg);
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsBAABound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            if (mService != null) {
                try {
                    Message msg = Message.obtain(null, baacodeService.MSG_UNREGISTER_CLIENT);
                    msg.replyTo = mMessenger;
                    mService.send(msg);
                } catch (RemoteException e) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mConnection);
            mIsBAABound = false;
        }

    }

    private void checkRequiredPermissions() {
        boolean requiredPermissionsFulfilled = RequiredPermissions.areFulfilled(this);
        showRequiredPermissionsCurtain(!requiredPermissionsFulfilled);
        if (requiredPermissionsFulfilled) {
            executeForegroundChecks();
        }
    }

    private void showRequiredPermissionsCurtain(boolean show) {
        requiredPermissionsCurtain.setVisibility(
                show ? View.VISIBLE : View.GONE);
        contentContainer.setVisibility(
                show ? View.GONE : View.VISIBLE);
    }

    private void openRequiredPermissions() {
        startActivity(new Intent(this,
                        RequiredPermissionsActivity.class));
    }

    private void onBluetoothActivationChanged() {
        checkRequiredPermissions();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (KeepScreenOn) {
            getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        }
        try {
//			Log.i("Activity", "onDestroy");
            doUnbindService();
            doUnbindScaleService();
            doUnbindBaaService();
            stopService(new Intent(MainActivity.this, eidService.class));
            stopService(new Intent(MainActivity.this, scaleService.class));
            stopService(new Intent(MainActivity.this, baacodeService.class));
        } catch (Throwable t) {
            Log.e("MainActivity", "Failed to unbind from the service(s)", t);
        }
    }
}