package com.weyr_associates.animaltrakkerfarmmobile;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.graphics.LightingColorFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.preference.PreferenceManager;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityScanAndPrintBinding;
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderService;
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderStatePresenter;
import com.weyr_associates.animaltrakkerfarmmobile.main.MainActivity;
import com.weyr_associates.animaltrakkerfarmmobile.model.IdColor;
import com.weyr_associates.animaltrakkerfarmmobile.model.IdType;

import kotlin.Unit;

public class ScanAndPrintActivity extends AppCompatActivity {
    private DatabaseHandler dbh;
    private Boolean AutoPrint = false;
    private Boolean ReadyToPrint = false;
    //TODO need to fix the type of tags based on defaults to handle multiple species No trich tags for rams
    private String LabelText = "";

    private String otherTagNumber = "99999";
    private String otherTagTypeName;
    private String otherTagColorName = "";

    private String LastEID;

    private IdType selectedOtherIdType;
    private IdColor selectedOtherIdColor;

    /////////////////////////////////////////////////////
    private Messenger mService = null;
    private boolean mIsBound;

    private final ServiceConnection mConnection = new EIDReaderServiceConnection();
    private final Messenger mMessenger = new Messenger(new IncomingHandler(Looper.getMainLooper()));

    private final BluetoothWatcher bluetoothWatcher = new BluetoothWatcher(this);

    private EIDReaderStatePresenter eidReaderStatePresenter;

    private ActivityScanAndPrintBinding binding;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityScanAndPrintBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        dbh = DatabaseHandler.create(this);
        loadPreferences();

        ////////////////////////////////////
        checkIfServiceIsRunning();
        Log.i("Scan & Print", "back from isRunning");
        ////////////////////////////////////

        eidReaderStatePresenter = new EIDReaderStatePresenter(this, binding.imageScannerStatus);

        //	make the scan eid button red
        binding.btnScanEid.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        binding.btnScanEid.setOnClickListener(view -> scanEid());

        binding.btnPrintLabel.setOnClickListener(view -> printLabel());

        bluetoothWatcher.setOnActivationChanged(enabled -> {
            onBluetoothActivationChanged();
            return Unit.INSTANCE;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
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

    @Override
    public void onResume () {
        super.onResume();
        Log.i("Scan & Print", " OnResume");
        if (checkRequiredPermissions()) {
            checkIfServiceIsRunning();
            Log.i("Scan & Print", " OnResume after Check ");
            checkForPrint();
            clearData();
        }
        bluetoothWatcher.startWatching();
    }

    @Override
    protected void onPause() {
        super.onPause();
        bluetoothWatcher.stopWatching();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        doUnbindService();
        dbh.close();
    }

    private void loadPreferences() {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getBaseContext());
        try {
            LabelText = preferences.getString("label", "text");
            AutoPrint = preferences.getBoolean("autop", false);
        } catch (NumberFormatException nfe) {}
    }

    private void scanEid() {
        // Here is where I need to get a tag scanned and put the data into the variable LastEID
        clearData();
        if (mService != null) {
            try {
                //Request reload preferences
                Message msg = Message.obtain(null, EIDReaderService.MSG_RELOAD_PREFERENCES);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //Start eidService sending tags
                msg = Message.obtain(null, EIDReaderService.MSG_SEND_ME_TAGS);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //	make the scan eid button green
                binding.btnScanEid.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
            } catch (RemoteException e) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    private void gotEID() {
        //	make the scan eid button red
        binding.btnScanEid.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
        binding.eidNewTagNumber.setText(LastEID);
        Log.i("Scan & Print", " with LastEID of " + LastEID);
        //  Set Print Label button Green
        binding.btnPrintLabel.setEnabled(true);
        binding.btnPrintLabel.getBackground().setColorFilter(new LightingColorFilter(0x0000FF00, 0xFF9CFF99));
    }

    private void printLabel() {

        otherTagTypeName = selectedOtherIdType.getName();
        Log.i("Scan & Print", " type is " + otherTagTypeName);
        otherTagColorName = selectedOtherIdColor.getName();
        Log.i("Scan & Print", " Color is " + otherTagColorName);
        otherTagNumber = binding.otherNewTagNumber.getText().toString();
        Log.i("Scan & Print", " Number is /" + otherTagNumber + "/");

        try {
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
            encodeIntent.putExtra("ENCODE_SHEEPNAME", otherTagTypeName + " = " + otherTagNumber + " " + otherTagColorName);
            Log.i("Scan & Print", " after put extra sheepName " + otherTagNumber + " " + otherTagColorName);
            encodeIntent.setFlags(0);
            startActivityForResult(encodeIntent, 899);
            Log.i("Scan & Print", " after start activity encode ");
        } catch (Exception r) {
            Log.v("PrintLabel ", " in ScanAndPrint RunTimeException: " + r);
        }
        Log.i("Scan & Print", " Ready to print" );
    }

    private void checkForPrint() {
        if (ReadyToPrint) {
       Intent print = new Intent(ScanAndPrintActivity.this, StartMenu.class);
            print.putExtra(Intent.EXTRA_STREAM, StartMenu.tempFileForBarcodePrinting(this));
            print.setType("image/png");
            if (AutoPrint) {
                print.addFlags(Intent.FLAG_ACTIVITY_NO_USER_ACTION);
            };
            startActivityForResult(print, 799);

            ReadyToPrint = false;
            binding.btnPrintLabel.getBackground().setColorFilter(new LightingColorFilter(0xFF000000, 0xFFFF919C));
            binding.btnPrintLabel.setEnabled(false);
        }
    }

    private void clearData() {
        // clear out the display of everything
        binding.eidNewTagNumber.setText("");
        binding.otherNewTagNumber.setText("");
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

    private void updateEidServiceConnectionStatus(String eidReaderState) {
        eidReaderStatePresenter.updateReaderState(eidReaderState);
    }

    private void checkIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
        Log.i("Scan & Print", "At isRunning?.");
        if (EIDReaderService.isRunning()) {
            //Log.i("Scan & Print", "is.");
            doBindService();
        } else {
            //Log.i("Scan & Print", "is not, start it");
            startService(new Intent(ScanAndPrintActivity.this, EIDReaderService.class));
            doBindService();
        }
        //Log.i("Scan & Print", "Done isRunning.");
    }

    private void doBindService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        //Log.i("Scan & Print", "At doBind1.");
        bindService(new Intent(this, EIDReaderService.class), mConnection, Context.BIND_AUTO_CREATE);
        //Log.i("Scan & Print", "At doBind2.");

        mIsBound = true;

        if (mService != null) {
            //Log.i("Scan & Print", "At doBind3.");
            try {
                Message msg = Message.obtain(null, EIDReaderService.MSG_RELOAD_PREFERENCES);
                msg.replyTo = mMessenger;
                mService.send(msg);
                //Request status update
                msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_STATUS, 0, 0);
                msg.replyTo = mMessenger;
                mService.send(msg);
                Log.i("Scan & Print", "At doBind4.");
                //Request full log from service.
                msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_LOG_FULL, 0, 0);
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

    private class IncomingHandler extends Handler {

        public IncomingHandler(Looper looper) {
            super(looper);
        }

        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case EIDReaderService.MSG_UPDATE_STATUS:
                    Bundle b1 = msg.getData();
                    String state = (b1.getString("stat"));
                    updateEidServiceConnectionStatus(state);
                    break;
                case EIDReaderService.MSG_NEW_EID_FOUND:
                    Bundle b2 = msg.getData();

                    LastEID = (b2.getString("info1"));
                    //We have a good whole EID number
                    Log.i ("Scan & Print" , "got eid of " + LastEID);
                    gotEID ();
                    break;
                case EIDReaderService.MSG_UPDATE_LOG_APPEND:
                    //Bundle b3 = msg.getData();
                    //Log.i("Scan & Print", "Add to Log.");
                    break;
                case EIDReaderService.MSG_UPDATE_LOG_FULL:
                    //Log.i("Scan & Print", "Log Full.");
                    break;
                case EIDReaderService.MSG_THREAD_SUICIDE:
                    Log.i("Scan & Print", "Service informed Activity of Suicide.");
                    doUnbindService();
                    stopService(new Intent(ScanAndPrintActivity.this, EIDReaderService.class));
                    break;
                default:
                    super.handleMessage(msg);
            }
        }
    }

    private class EIDReaderServiceConnection implements ServiceConnection {
        public void onServiceConnected(ComponentName className, IBinder service) {
            mService = new Messenger(service);
            Log.i("Scan & Print", "At Service.");
            try {
                //Register client with service
                Message msg = Message.obtain(null, EIDReaderService.MSG_REGISTER_CLIENT);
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
    }
}
