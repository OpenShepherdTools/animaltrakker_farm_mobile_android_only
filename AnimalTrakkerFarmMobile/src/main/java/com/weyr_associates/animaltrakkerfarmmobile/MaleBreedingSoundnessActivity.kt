package com.weyr_associates.animaltrakkerfarmmobile

import android.app.AlertDialog
import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.database.Cursor
import android.database.sqlite.SQLiteException
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Message
import android.os.Messenger
import android.os.RemoteException
import android.preference.PreferenceManager
import android.text.TextUtils
import android.util.Log
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.ScrollView
import android.widget.SimpleCursorAdapter
import android.widget.Spinner
import android.widget.TableLayout
import android.widget.TableRow
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.weyr_associates.animaltrakkerfarmmobile.RequiredPermissions.areFulfilled
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.TopButtonBar
import com.weyr_associates.animaltrakkerfarmmobile.app.main.MainActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectAnimal
import com.weyr_associates.animaltrakkerfarmmobile.app.select.SelectAnimalActivity.Companion.newIntent
import com.weyr_associates.animaltrakkerfarmmobile.database.BreedTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable
import com.weyr_associates.animaltrakkerfarmmobile.database.DefaultSettingsTable.readAsMapFrom
import com.weyr_associates.animaltrakkerfarmmobile.database.IdTypeTable
import com.weyr_associates.animaltrakkerfarmmobile.database.getString
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityMaleBreedingSoundnessBinding
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderService
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.model.SexStandard
import java.time.LocalDate
import java.time.Period
import java.util.Calendar
import java.util.Date

class MaleBreedingSoundnessActivity : AppCompatActivity() {
    private lateinit var cmd: String
    private var tempText: String? = null
    private var tempLabel: String? = null
    private var radioBtnText: Array<String> = emptyArray()
    private var i: Int? = null

    private var button: Button? = null
    private lateinit var btn: Button
    private var btn2: Button? = null

    private var trait01_data: Float = 0.0f
    private var trait02_data: Float = 0.0f
    private var trait03_data: Float = 0.0f
    private var trait04_data: Float = 0.0f
    private var trait05_data: Float = 0.0f
    private var trait06_data: Float = 0.0f
    private var trait07_data: Float = 0.0f
    private var trait08_data: Float = 0.0f
    private var trait09_data: Float = 0.0f
    private var trait10_data: Float = 0.0f
    private var trait11_data: Float = 0.0f
    private var trait12_data: Float = 0.0f
    private var trait13_data: Float = 0.0f
    private var trait14_data: Float = 0.0f
    private var trait15_data: Float = 0.0f

    private var trait16_data: Int = 0
    private var trait17_data: Int = 0
    private var trait18_data: Int = 0
    private var trait19_data: Int = 0
    private var trait20_data: Int = 0

    private var trait01: Int = 0
    private var trait02: Int = 0
    private var trait03: Int = 0
    private var trait04: Int = 0
    private var trait05: Int = 0
    private var trait06: Int = 0
    private var trait07: Int = 0
    private var trait08: Int = 0
    private var trait09: Int = 0
    private var trait10: Int = 0
    private var trait11: Int = 0
    private var trait12: Int = 0
    private var trait13: Int = 0
    private var trait14: Int = 0
    private var trait15: Int = 0
    private var trait16: Int = 0
    private var trait17: Int = 0
    private var trait18: Int = 0
    private var trait19: Int = 0
    private var trait20: Int = 0
    private var trait11_unitid: Int = 0
    private var trait12_unitid: Int = 0
    private var trait13_unitid: Int = 0
    private var trait14_unitid: Int = 0
    private var trait15_unitid: Int = 0

    private lateinit var tag_types_display_order: MutableList<String>
    private lateinit var tag_types_id_order: MutableList<String>
    private lateinit var alert_text: String
    private lateinit var summary_data: String
    private var breed_code: String? = null
    private var ageinyears: String? = null
    private var thisanimal_id: Int = 0
    private var id_predefinednotesid: Int = 0
    private lateinit var radioGroup: RadioGroup
    private var recNo = 0
    private var numbertagrecords: Int = 0
    private var numberrealdataitems: Int = 0
    private var numberuserdataitems: Int = 0
    private var numbercustomdataitems: Int = 0
    private var numberanimals: Int = 0
    private var currentanimalrecord: Int = 0

    private lateinit var animal_breed_spinner: Spinner
    private lateinit var animal_breed: MutableList<String>
    private lateinit var animal_breed_id_order: MutableList<String>
    private lateinit var animal_breed_display_order: MutableList<String>
    private lateinit var user_scores: MutableList<Int>
    private lateinit var real_scores: MutableList<Float>

    private lateinit var data_evaluation_traits: MutableList<String>
    private lateinit var trait_units: List<String>
    private lateinit var user_evaluation_traits: MutableList<String>
    private lateinit var data_trait_numbers: MutableList<Int>
    private lateinit var user_trait_numbers: MutableList<Int>
    private lateinit var user_trait_number_items: MutableList<Int>

    private lateinit var age_month_spinner: Spinner
    private lateinit var age_months: MutableList<String>
    private lateinit var age_year_spinner: Spinner
    private lateinit var age_years: MutableList<String>

    private var last_owner: Int = 0
    private var breed_location: Int = 0
    private var sample_test_location: Int = 0
    private var sample_container_type_location: Int = 0
    private var current_breed_id: Int = 0
    private var current_tag_type_id: Int = 0
    private var current_lab_name_id: Int = 0
    private var last_location: Int = 0
    private var default_owner: Int = 0
    private var to_id_premiseid: Int = 0
    private lateinit var default_species: String
    private lateinit var default_breed: String
    private lateinit var default_sample_type: String
    private lateinit var default_sample_test: String
    private lateinit var default_container_type: String
    private lateinit var default_lab: String
    private lateinit var current_animal_birth_date: String
    private lateinit var current_tag_number: String
    private lateinit var this_animal_alert: String
    private var created: String? = null
    private var modified: String? = null
    private lateinit var owner_name_spinner: Spinner
    private lateinit var lab_name_spinner: Spinner
    private lateinit var tag_type_spinner: Spinner
    private lateinit var tag_types: MutableList<String>

    private lateinit var boxtissue: CheckBox
    private lateinit var sample_type_spinner: Spinner
    private lateinit var sample_test_spinner: Spinner
    private lateinit var sample_container_type_spinner: Spinner
    private lateinit var sample_type: MutableList<String>
    private lateinit var sample_type_id_order: MutableList<String>
    private lateinit var sample_type_display_order: MutableList<String>
    private lateinit var sample_test: MutableList<String>
    private lateinit var sample_test_id_order: MutableList<String>
    private lateinit var sample_test_display_order: MutableList<String>
    private lateinit var possible_labs_display_order: MutableList<String>
    private lateinit var possible_labs_id_order: MutableList<String>
    private lateinit var possible_owners_display_order: List<String>
    private lateinit var possible_owners_id_order: MutableList<Int>
    private lateinit var sample_container_type: MutableList<String>
    private lateinit var sample_container_type_id_order: MutableList<String>
    private lateinit var sample_container_type_display_order: MutableList<String>
    private lateinit var possible_owners_id: MutableList<Int>
    private var current_sample_type_id: Int = 0
    private var sample_type_location: Int = 0
    private var lab_location: Int = 0
    private var current_test_id: Int = 0
    private var current_container_id: Int = 0
    private var current_container_type_id: Int = 0
    private lateinit var current_container_serial_number: String
    private lateinit var current_container_expiration: String
    private var current_note: String? = null
    private var id_animaltissuesampletakenid: Int = 0

    private var tissue_sample_lab_accession_id: String? = null
    private var tissue_test_results: String? = null
    private var tissue_test_results_date: String? = null
    private var tissue_test_results_time: String? = null
    private var id_tissue_test_results_id_animalexternalfileid: Int = 0

    private lateinit var possible_owners: MutableList<String>
    private lateinit var possible_labs: MutableList<String>
    private var owner_id_contactsid: Int = 0
    private lateinit var dataAdapter: ArrayAdapter<String>

    private lateinit var dbh: DatabaseHandler
    
    private lateinit var cursor: Cursor
    private lateinit var cursor2: Cursor
    private lateinit var cursor3: Cursor
    private lateinit var cursor4: Cursor
    private lateinit var tagCursor: Cursor
    private lateinit var animalcursor: Cursor
    private lateinit var breedCursor: Cursor
    private lateinit var ownerCursor: Cursor
    private lateinit var labCursor: Cursor
    private lateinit var locationCursor: Cursor
    private lateinit var crsr: Any
    private lateinit var crsr2: Any
    private lateinit var crsr3: Any
    private lateinit var crsr4: Any
    private lateinit var tagcrsr: Any
    private lateinit var animalcrsr: Any
    private lateinit var breedcrsr: Any
    private lateinit var ownercrsr: Any
    private lateinit var labcrsr: Any
    private lateinit var locationcrsr: Any

    private lateinit var animaltrakker_defaults: Map<String, Int>
    private var today: Date? = null

    private var LabelText: String? = ""
    private val EID = ""
    private var TrichTag = "Unknown"

    //todo pull this from the defaults as it changes every year.
    private var TrichTagColor = "White"
    private var ThirdTag: String = "Unknown"
    private var ThirdTagColor: String = "Unknown"
    private var ThirdTagType: String = "Farm"
    private val BAA = ""
    private var AnimalName = ""

    //todo can be deleted if we get rid of autoprint like we are talking about
    private var AutoPrint = false
    private var SoundnessSummary = false
    private var ReadyToPrint = false

    private lateinit var myadapter: SimpleCursorAdapter

    private var mService: Messenger? = null
    private var mScaleService: Messenger? = null
    private var mBaaCodeService: Messenger? = null
    private var mIsBound: Boolean = false
    private var mIsScaleBound: Boolean = false
    private var mIsBAABound: Boolean = false

    private val mMessenger: Messenger = Messenger(IncomingHandler())

    // variable to hold the string
    private lateinit var LastEID: String
    private lateinit var LastBAA: String
    private val Weight: String? = null
    private var mytoday: String? = null
    private var mytime: String? = null

    private val bluetoothWatcher = BluetoothWatcher(this)

    private lateinit var binding: ActivityMaleBreedingSoundnessBinding
    private lateinit var eidReaderStatePresenter: EIDReaderStatePresenter

    internal inner class IncomingHandler : Handler() {
        override fun handleMessage(msg: Message) {
            when (msg.what) {
                EIDReaderService.MSG_UPDATE_STATUS -> {
                    val b1 = msg.data
                    val State = b1.getString("stat")
                    if (State != null) {
                        eidReaderStatePresenter.updateReaderState(State)
                    }
                }

                EIDReaderService.MSG_NEW_EID_FOUND -> {
                    val b2 = msg.data
                    LastEID = b2.getString("info1") ?: ""
                    //				    We have a good whole EID number
                    gotEID(null)
                }

                baacodeService.MSG_NEW_Baacode_FOUND -> {
                    val b4 = msg.data
                    LastBAA = b4.getString("info1") ?: ""
                    Log.i("MaleBreeding", "Got BaaCode.")
                    //				    We have a good baacode
                    gotBAA(null)
                }

                EIDReaderService.MSG_UPDATE_LOG_APPEND -> {}
                baacodeService.MSG_UPDATE_LOG_APPEND -> {
                    Log.i("MaleBreeding", "Baacode data received")
                    val b5 = msg.data
                    Log.i("MaleBreeding", "BaaCode logappend.")
                }

                EIDReaderService.MSG_UPDATE_LOG_FULL -> {}
                EIDReaderService.MSG_THREAD_SUICIDE -> {
                    //				    Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindService()
                    stopService(Intent(this@MaleBreedingSoundnessActivity, EIDReaderService::class.java))
                }

                baacodeService.MSG_THREAD_SUICIDE -> {
                    //				    Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindbaacodeService()
                    stopService(Intent(this@MaleBreedingSoundnessActivity, baacodeService::class.java))
                }

                scaleService.MSG_THREAD_SUICIDE -> {
                    //				Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindScaleService()
                    stopService(Intent(this@MaleBreedingSoundnessActivity, scaleService::class.java))
                }

                else -> super.handleMessage(msg)
            }
        }
    }

    private fun LoadPreferences(NotifyOfChanges: Boolean) {
        //todo decide whether the deal with this deprecated structure
        val preferences = PreferenceManager.getDefaultSharedPreferences(
            baseContext
        )
        try {
            val TextForLabel = preferences.getString("label", "text")
            LabelText = TextForLabel
            AutoPrint = preferences.getBoolean("autop", false)
            SoundnessSummary = preferences.getBoolean("soundness_summary", false)
        } catch (nfe: NumberFormatException) {
            //todo figure what to do if there is an exception throw an error to a log file?
        }
    }

    //    ***    Service connections & disconnections one for each eidService baacodeService and scaleService
    var mConnection: ServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(className: ComponentName, binder: IBinder) {
            val service = Messenger(binder).also { mService = it }
            //			Log.i("MaleBreeding", "At Service.");
            try {
                //Register client with service
                val msg = Message.obtain(null, EIDReaderService.MSG_REGISTER_CLIENT)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }

        //  *** This is the eid service disconnection
        override fun onServiceDisconnected(className: ComponentName) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            Log.i("Breeding", "At eid Service Disconnected.")
            mService = null
        }
    }

    //    ***    Now the scale service connection
    var mScaleConnection: ServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(className: ComponentName, binder: IBinder) {
            val service = Messenger(binder).also { mScaleService = it }
            try {
                //Register client with service
                val msg = Message.obtain(null, scaleService.MSG_REGISTER_CLIENT)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }

        //    ***    Then the scale service disconnection
        override fun onServiceDisconnected(className: ComponentName) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            Log.i("Breeding", "At scaleService Disconnected.")
            mScaleService = null
        }
    }

    //  baacode service connection & disconnection
    var mbaacodeConnection: ServiceConnection = object : ServiceConnection {
        override fun onServiceConnected(className: ComponentName, binder: IBinder) {
            val service = Messenger(binder).also { mBaaCodeService = it }
            Log.i("Breeding", "At baacodeService.")
            try {
                //Register client with service
                val msg = Message.obtain(null, baacodeService.MSG_REGISTER_CLIENT)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                Log.i("Breeding", "At baacodeService exception.")
                // In this case the service has crashed before we could even do anything with it
            }
            //Update status
            try {
                val msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                Log.i("Breeding", "At baacodeService update status crash.")
                // In this case the service has crashed before we could even do anything with it
            }
            //Request full log from service.
            try {
                //Update status
                val msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                Log.i("Breeding", "At baacodeService update log full crash.")
                // In this case the service has crashed before we could even do anything with it
            }
        }

        //    ***    And last the baacode service disconnection
        override fun onServiceDisconnected(className: ComponentName) {
            // This is called when the connection with the service has been unexpectedly disconnected - process crashed.
            mBaaCodeService = null
        }
    }

    //  Really should be check if services are running...
    //  Start the service if it is not already running and bind to it
    //  Should be one each for eid, scale and baacode
    private fun CheckIfServiceIsRunning() {
        //If the service is running when the activity starts, we want to automatically bind to it.
        Log.i("Breeding", "At eid isRunning?.")
        if (EIDReaderService.isRunning()) {
//			Log.i("Breeding", " eidService is running");
            doBindService()
        } else {
//			Log.i("Breeding", " eidService is not running, start it");
            startService(Intent(this@MaleBreedingSoundnessActivity, EIDReaderService::class.java))
            doBindService()
        }
        if (scaleService.isScaleRunning()) {
//			Log.i("Breeding", " check if scaleService is running");
            doBindScaleService()
        } else {
//			Log.i("Breeding", " scaleService is not running, start it");
            startService(Intent(this@MaleBreedingSoundnessActivity, scaleService::class.java))
            doBindScaleService()
        }
        if (baacodeService.isBaaRunning()) {
            //  Log.i("Breeding", " check if baacodeService service is running");
            doBindbaacodeService()
        } else {
            Log.i("Breeding", " baacodeService is not running, start it")
            startService(Intent(this@MaleBreedingSoundnessActivity, baacodeService::class.java))
            Log.i("Breeding", "At baacodeService service started")
            doBindbaacodeService()
            Log.i("Breeding", "At baacodeService service bound")
        }
    }

    //  Bind services, should be one set of bind & unbind methods for eid, scale and baacode
    //  First is the eid service bind
    fun doBindService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("Breeding", "At doBind1.");
        bindService(Intent(this, EIDReaderService::class.java), mConnection, BIND_AUTO_CREATE)
        //		Log.i("Breeding", "At doBind2.");
        mIsBound = true
        val service = mService
        if (service != null) {
//			Log.i("Breeding", "At doBind3.");
            try {
                //Request status update
                var msg = Message.obtain(null, EIDReaderService.MSG_UPDATE_STATUS, 0, 0)
                msg.replyTo = mMessenger
                service.send(msg)
                //				Log.i("Breeding", "At doBind4.");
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
    fun doUnbindService() {
//		Log.i("Breeding", "At DoUnbindservice");
        val service = mService
        if (service != null) {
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
            if (service != null) {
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

    //      Now for the scale service bind
    fun doBindScaleService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
//		Log.i("Breeding", "At doBind1.");
        bindService(Intent(this, scaleService::class.java), mScaleConnection, BIND_AUTO_CREATE)
        //		Log.i("Breeding", "At doBind2.");
        mIsScaleBound = true
    }

    //      And unbind
    fun doUnbindScaleService() {
//		Log.i("Breeding", "At DoUnbindscaleservice");
        val service = mScaleService
        if (service != null) {
            try {
                //Stop eidService from sending tags
                val msg = Message.obtain(null, scaleService.MSG_NO_TAGS_PLEASE)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsScaleBound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            if (service != null) {
                try {
                    val msg = Message.obtain(null, scaleService.MSG_UNREGISTER_CLIENT)
                    msg.replyTo = mMessenger
                    service.send(msg)
                } catch (e: RemoteException) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mScaleConnection)
            mIsScaleBound = false
        }
    }

    //  Finally the baacode bind
    fun doBindbaacodeService() {
        // Establish a connection with the service.  We use an explicit
        // class name because there is no reason to be able to let other
        // applications replace our component.
        Log.i("Breeding", "At baacode bind1.")
        bindService(Intent(this, baacodeService::class.java), mbaacodeConnection, BIND_AUTO_CREATE)
        mIsBAABound = true
        val service = mBaaCodeService
        if (service != null) {
            try {
                //Request status update
                var msg = Message.obtain(null, baacodeService.MSG_UPDATE_STATUS, 0, 0)
                msg.replyTo = mMessenger
                service.send(msg)
                //			Log.i("Breeding", "At baacode bind2.");
                //Request full log from service.
                msg = Message.obtain(null, baacodeService.MSG_UPDATE_LOG_FULL, 0, 0)
                service.send(msg)
            } catch (e: RemoteException) {
//			Log.i("Breeding", "message exception bind");
            }
        }
    }

    /// baacode unbind
    fun doUnbindbaacodeService() {
        Log.i("Breeding", "At baacodeUnbindservice")
        val service = mBaaCodeService
        if (service != null) {
            try {
                //Stop baacodeService from sending tags
                val msg = Message.obtain(null, baacodeService.MSG_NO_TAGS_PLEASE)
                msg.replyTo = mMessenger
                Log.i("Breeding", "At baacode unbind.")
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
        if (mIsBAABound) {
            // If we have received the service, and hence registered with it, then now is the time to unregister.
            if (service != null) {
                try {
                    val msg = Message.obtain(null, baacodeService.MSG_UNREGISTER_CLIENT)
                    msg.replyTo = mMessenger
                    service.send(msg)
                } catch (e: RemoteException) {
                    // There is nothing special we need to do if the service has crashed.
                }
            }
            // Detach our existing connection.
            unbindService(mbaacodeConnection)
            mIsBAABound = false
        }
    }

    // use EID reader to look up an animal
    fun gotEID(v: View?) {
        val TV: TextView = binding.inputText
        TV.text = LastEID
        Log.i("in gotEID ", "with LastEID of $LastEID")
        binding.btnLookUpAnimalTemp.performClick()
    }

    // use BaaCode reader
    fun gotBAA(v: View?) {
        // 	Display the BaaCode number
        val TV: TextView = binding.sampleContainerId
        TV.text = LastBAA
        Log.i("in gotBAA ", "with LastBAA of $LastBAA")
    }

    public override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMaleBreedingSoundnessBinding.inflate(
            layoutInflater
        )
        setContentView(binding.root)
        val dbname = getString(R.string.real_database_file)
        Log.i("MaleBreeding", "dbname is $dbname")
        var cmd: String
        var TV: TextView
        thisanimal_id = 0
        dbh = DatabaseHandler(this, dbname)
        // Get the defaults and fill the defaults list for use later.
        animaltrakker_defaults = readAsMapFrom(this, dbh)
        //		CheckIfServiceIsRunning();
        LoadPreferences(true)
        Log.i("Breeding", "back from isRunning")

        data_evaluation_traits = ArrayList()
        user_evaluation_traits = ArrayList()

        data_trait_numbers = ArrayList()
        user_trait_numbers = ArrayList()
        user_trait_number_items = ArrayList()

        numbertagrecords = 0
        numberrealdataitems = 0
        numberuserdataitems = 0
        numbercustomdataitems = 0 // Used to fill the radio buttons
        numberanimals = 0
        currentanimalrecord = 0
        //todo Get a saved evaluation instead.
        //	Fill the trait name variables from the last evaluation
        cmd = "select * from last_evaluation_table"
        crsr = dbh.exec(cmd)
        cursor = crsr as Cursor
        dbh.moveToFirstRecord()

        trait01 = dbh.getInt(1)
        cursor.moveToNext()
        trait02 = dbh.getInt(1)
        cursor.moveToNext()
        trait03 = dbh.getInt(1)
        cursor.moveToNext()
        trait04 = dbh.getInt(1)
        cursor.moveToNext()
        trait05 = dbh.getInt(1)
        cursor.moveToNext()
        trait06 = dbh.getInt(1)
        cursor.moveToNext()
        trait07 = dbh.getInt(1)
        cursor.moveToNext()
        trait08 = dbh.getInt(1)
        cursor.moveToNext()
        trait09 = dbh.getInt(1)
        cursor.moveToNext()
        trait10 = dbh.getInt(1)
        cursor.moveToNext()
        trait11 = dbh.getInt(1)
        trait11_unitid = dbh.getInt(2)
        cursor.moveToNext()
        trait12 = dbh.getInt(1)
        trait12_unitid = dbh.getInt(2)
        cursor.moveToNext()
        trait13 = dbh.getInt(1)
        trait13_unitid = dbh.getInt(2)
        cursor.moveToNext()
        trait14 = dbh.getInt(1)
        trait14_unitid = dbh.getInt(2)
        cursor.moveToNext()
        trait15 = dbh.getInt(1)
        trait15_unitid = dbh.getInt(2)
        cursor.moveToNext()
        trait16 = dbh.getInt(1)
        cursor.moveToNext()
        trait17 = dbh.getInt(1)
        cursor.moveToNext()
        trait18 = dbh.getInt(1)
        cursor.moveToNext()
        trait19 = dbh.getInt(1)
        cursor.moveToNext()
        trait20 = dbh.getInt(1)

        // Capture default species to support looking up breed.
        default_species =
            animaltrakker_defaults[DefaultSettingsTable.Columns.SPECIES_ID].toString()
        default_breed = animaltrakker_defaults[DefaultSettingsTable.Columns.BREED_ID].toString()

        // Fill the Tag Type Spinner
        tag_type_spinner = binding.tagTypeSpinner
        tag_types = ArrayList()
        tag_types_id_order = ArrayList()
        tag_types_display_order = ArrayList()
        // Select All fields from id types to build the spinner
        cmd = "SELECT * FROM id_type_table ORDER BY id_type_display_order"
        Log.i("fill tag spinner", "command is $cmd")
        tagcrsr = dbh.exec(cmd)
        tagCursor = tagcrsr as Cursor
        Log.i("fill tag spinner", "number tag types is " + tagCursor.count.toString())
        dbh.moveToFirstRecord()
        tag_types.add("Select a Type")
        tag_types_id_order.add("tag_types_id")
        tag_types_display_order.add("tag_type_display_order")
        Log.i("fill tag spinner", "added first option ")
        // looping through all rows and adding to list
        tagCursor.moveToFirst()
        while (!tagCursor.isAfterLast) {
            val tagId = tagCursor.getString(IdTypeTable.Columns.ID)
            tag_types_id_order.add(tagId)
            Log.i("MaleBreeding", "tag_types_id_order $tagId")
            val tagName = tagCursor.getString(IdTypeTable.Columns.NAME)
            tag_types.add(tagName)
            Log.i("MaleBreeding", "tag_type$tagName")
            val tagDisplayOrder = tagCursor.getString(IdTypeTable.Columns.ORDER)
            tag_types_display_order.add(tagDisplayOrder)
            Log.i("MaleBreeding", "tag_types_display_order $tagDisplayOrder")
            tagCursor.moveToNext()
        }
        // Creating adapter for spinner
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item, tag_types)
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item)
        tag_type_spinner.adapter = dataAdapter
        //	set initial tag type to look for to be EID it's based on the display order
        // TODO: 12/30/21 possible default for what tag type to look for initially
        tag_type_spinner.setSelection(1)

        //  Fill the age years spinner
        age_year_spinner = binding.ageYearSpinner
        age_years = ArrayList()
        age_years.add("Years")
        age_years.add("0")
        age_years.add("1")
        age_years.add("2")
        age_years.add("3")
        age_years.add("4")
        age_years.add("5")
        age_years.add("6")
        age_years.add("7")
        age_years.add("8")
        age_years.add("9")
        age_years.add("10")
        age_years.add("11")
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item_center, age_years)
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item_center)
        age_year_spinner.adapter = dataAdapter
        age_year_spinner.setSelection(0)

        //  Fill the age months spinner
        age_month_spinner = binding.ageMonthSpinner
        age_months = ArrayList()
        age_months.add("Months")
        age_months.add("0")
        age_months.add("1")
        age_months.add("2")
        age_months.add("3")
        age_months.add("4")
        age_months.add("5")
        age_months.add("6")
        age_months.add("7")
        age_months.add("8")
        age_months.add("9")
        age_months.add("10")
        age_months.add("11")
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item_center, age_months)
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item_center)
        age_month_spinner.adapter = dataAdapter
        age_month_spinner.setSelection(0)

        //  Fill the data traits
//        FROM last_evaluation_table  LEFT JOIN evaluation_trait_table on
//        evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_traitid
//        where  evaluation_trait_table.id_evaluationtraittypeid = 2 AND last_evaluation_table. id_traitid <> 0
//todo Need to set this to pull one of the saved male breeding soundness evaluation sets. 
        // Consider whether this is best added as part of setup to decide what male breeding soundness will get used?
        //If so then have to figure out how to switch on the fly. 
        //Use case is a ranch with both cattle and sheep and doing breeding soundness on both species 
        // need 2 sets of evals and an easy way to switch between them 
        cmd = String.format(
            "SELECT evaluation_trait_table.trait_name, evaluation_trait_table.id_evaluationtraitid " +
                    " FROM last_evaluation_table INNER JOIN evaluation_trait_table " +
                    "ON evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_evaluationtraitid " +
                    "WHERE " +  //                " evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_lastevaluationid " +
                    " evaluation_trait_table.id_evaluationtraittypeid = 2 AND last_evaluation_table.id_evaluationtraitid<> 0"
        )
        crsr = dbh.exec(cmd)
        cursor = crsr as Cursor
        numberrealdataitems = cursor.count
        dbh.moveToFirstRecord()
        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            data_trait_numbers.add(cursor.getInt(1))
            //        	Log.i("MaleBreeding2", " trait number is " + String.valueOf(cursor.getInt(1)));
            data_evaluation_traits.add(cursor.getString(0))
            Log.i("MaleBreeding2", " trait name is " + cursor.getString(0))
            cursor.moveToNext()
        }
        Log.i("MaleBreeding", "number of records in data traits cursor is $numberrealdataitems")
        var inflater = layoutInflater
        for (ii in 0 until numberrealdataitems) {
//    		Log.i("MaleBreeding" , " ii is " + String.valueOf(ii));
//    		Log.i ("MaleBreeding", " trait name is " + data_evaluation_traits.get(ii));
            val table = binding.TableLayout02
            //			Log.i("MaleBreeding", " after TableLayout");
            val row = inflater.inflate(R.layout.eval_data_item_entry, table, false) as TableRow
            tempLabel = data_evaluation_traits.get(ii)
            //	    	Log.i("MaleBreeding", " tempLabel is " + tempLabel);
            (row.findViewById<View>(R.id.data_lbl) as TextView).text = tempLabel
            //	    	Log.i("MaleBreeding", " after set text view");
            table.addView(row)
        }

        // Set up the user traits
        // todo hard coded for Breeding Soundness as the only trait for now. Also hard coded for the location of the traits in the database.
        //  Might need to fix once I fill the table with other defaults
        //todo consider how to implement when I combine database from LambTracker with several traits.
        // Should I implement some form of standard evaluation types that work for multiple species?
        cmd = String.format(
            "SELECT evaluation_trait_table.trait_name, evaluation_trait_table.id_evaluationtraitid, " +
                    "custom_evaluation_number_options_table.custom_eval_number " +
                    "FROM evaluation_trait_table INNER JOIN last_evaluation_table on " +
                    " evaluation_trait_table.id_evaluationtraitid = last_evaluation_table.id_evaluationtraitid" +
                    " INNER JOIN custom_evaluation_number_options_table ON evaluation_trait_table.id_evaluationtraitid = " +
                    " custom_evaluation_number_options_table.id_evaluationtraitid WHERE evaluation_trait_table.id_evaluationtraittypeid = 3 "
        )
        //    	Log.i("MaleBreeding", " cmd is " + cmd);
        crsr = dbh.exec(cmd)
        cursor = crsr as Cursor
        numberuserdataitems = cursor.count // number of user defined traits to use
        dbh.moveToFirstRecord()
        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            user_evaluation_traits.add(cursor.getString(0))
            Log.i("MaleBreeding", " trait name is " + cursor.getString(0))
            user_trait_numbers.add(cursor.getInt(1))
            Log.i("MaleBreeding", " trait id number is " + cursor.getInt(1).toString())
            user_trait_number_items.add(cursor.getInt(2))
            Log.i(
                "MaleBreeding",
                " number of items for this trait is " + cursor.getInt(2).toString()
            )
            cursor.moveToNext()
        }
        Log.i("MaleBreeding", "number of records in user traits cursor is $numberuserdataitems")
        inflater = layoutInflater
        val table = binding.TableLayout03
        for (ii in 0 until numberuserdataitems) {
            Log.i("in for loop", " ii is $ii")
            Log.i("in first loop", " user trait number is " + user_trait_numbers.get(ii).toString())
            Log.i("in for loop", " trait name is " + user_evaluation_traits.get(ii))
            Log.i(
                "in first loop",
                " number of trait entries is " + user_trait_number_items.get(ii).toString()
            )
            val row = inflater.inflate(R.layout.eval_custom_item, table, false) as TableRow
            tempLabel = user_evaluation_traits.get(ii)
            Log.i("in first loop", " tempLabel is $tempLabel")
            //	Set the text for the radiogroup label
            (row.findViewById<View>(R.id.radioGroup1_lbl) as TextView).text = tempLabel
            //	Get the text for the buttons
            tempText = user_trait_numbers.get(ii).toString()
            Log.i("in first loop", "trait numbers is $tempText")
            cmd = String.format(
                "select custom_evaluation_traits_table.custom_evaluation_item " +
                        " from custom_evaluation_traits_table " +
                        " where custom_evaluation_traits_table.id_evaluationtraitid = '%s' " +
                        " order by custom_evaluation_traits_table.custom_evaluation_order ASC ",
                tempText
            )
            Log.i("MaleBreeding", " ready to get button text cmd is $cmd")
            crsr = dbh.exec(cmd)
            cursor = crsr as Cursor
            numbercustomdataitems = cursor.count
            dbh.moveToFirstRecord()
            val buttons: ArrayList<Any?> = ArrayList<Any?>()
            cursor.moveToFirst()
            while (!cursor.isAfterLast) {
                buttons.add(cursor.getString(0))
                cursor.moveToNext()
            }
            radioBtnText = buttons.toTypedArray() as Array<String>
            // Build the radio buttons here
            radioGroup = (row.findViewById<View>(R.id.radioGroup1) as RadioGroup)
            addRadioButtons(user_trait_number_items.get(ii), radioBtnText)
            table.addView(row)
            Log.i("MaleBreeding ", " after inflate the row")
        }
        Log.i("TissueSample", " start of fill out the tissue sampling stuff ")
        //	Fill the sample Type Spinner
        sample_type_spinner = binding.sampleTypeSpinner
        Log.i("MaleBreeding", " after get the place to fill the spinner ")
        sample_type = ArrayList()
        sample_type_id_order = ArrayList()
        sample_type_display_order = ArrayList()
        cmd = String.format(
            "SELECT id_tissuesampletypeid, tissue_sample_type_name, tissue_sample_type_display_order  " +
                    " FROM tissue_sample_type_table ORDER BY tissue_sample_type_display_order ASC "
        )
        Log.i("tissue types", "command is $cmd")
        crsr = dbh.exec(cmd)
        cursor = crsr as Cursor
        dbh.moveToFirstRecord()
        sample_type.add("Select a Sample Type")
        sample_type_id_order.add("sample_type_id")
        sample_type_display_order.add("sample_type_display_order")
        Log.i("tissue types", "after add sample type order  ")
        // looping through all rows and adding to list
        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            Log.i("TissueSample", " adding tissue id " + cursor.getInt(0))
            sample_type_id_order.add(cursor.getString(0))
            Log.i("TissueSample", " adding tissue type " + cursor.getString(1))
            sample_type.add(cursor.getString(1))
            Log.i("TissueSample", " in loop fill spinner after get sample type ")
            sample_type_display_order.add(cursor.getString(2))
            Log.i("TissueSample", " in loop fill spinner after get sample type display order ")
            cursor.moveToNext()
        }
        Log.i("TissueSample", " after filling tissue sample type spinner")
        // Creating adapter for spinner
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item, sample_type)
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item)
        sample_type_spinner.adapter = dataAdapter
        default_sample_type =
            animaltrakker_defaults[DefaultSettingsTable.Columns.TISSUE_SAMPLE_TYPE_ID].toString()
        Log.i("sample type default ", " is $default_sample_type")
        sample_type_location = sample_type_id_order.indexOf(default_sample_type)
        Log.i("sample type location ", " is $sample_type_location")
        //  Then set the spinner to that number
        sample_type_spinner.setSelection(sample_type_location)
        Log.i("TissueSample", " after display tissue type spinner")
        //	Fill the tissue test selection spinner
        sample_test_spinner = binding.sampleTestSpinner
        sample_test = ArrayList()
        sample_test_id_order = ArrayList()
        sample_test_display_order = ArrayList()
        // Select All fields from test options to build the spinner
        cmd = "select id_tissuetestid, tissue_test_abbrev, tissue_test_display_order from " +
                "tissue_test_table order by tissue_test_display_order"
        Log.i("fill sample spinner", "command is $cmd")
        crsr = dbh.exec(cmd)
        cursor = crsr as Cursor
        dbh.moveToFirstRecord()
        sample_test.add("Select a Test")
        sample_test_id_order.add("sample_test_id_order")
        sample_test_display_order.add("sample_test_display_order")
        // looping through all rows and adding to list
        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            sample_test_id_order.add(cursor.getString(0))
            sample_test.add(cursor.getString(1))
            Log.i("TissueSample", " tissue test " + cursor.getString(1))
            sample_test_display_order.add(cursor.getString(2))
            Log.i(
                "TissueSample",
                " after add to tissue test display spinner " + cursor.getString(2)
            )
            cursor.moveToNext()
        }
        // Creating adapter for spinner
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item, sample_test)
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item)
        sample_test_spinner.adapter = dataAdapter
        default_sample_test =
            animaltrakker_defaults[DefaultSettingsTable.Columns.TISSUE_TEST_ID].toString()
        Log.i("sampletest default is ", " is $default_sample_test")
        sample_test_location = sample_test_id_order.indexOf(default_sample_test)
        sample_test_spinner.setSelection(sample_test_location)

        //	    Fill the container type selection spinner
        sample_container_type_spinner = binding.sampleContainerTypeSpinner
        sample_container_type_id_order = ArrayList()
        sample_container_type = ArrayList()
        sample_container_type_display_order = ArrayList()
        // Select All fields from test options to build the spinner
        cmd =
            "select id_tissuesamplecontainertypeid, tissue_sample_container_name, tissue_sample_container_display_order " +
                    "from tissue_sample_container_type_table order by tissue_sample_container_display_order"
        Log.i("fill container spinner", "command is $cmd")
        crsr = dbh.exec(cmd)
        cursor = crsr as Cursor
        dbh.moveToFirstRecord()
        sample_container_type_id_order.add("sample_container_type_id_location")
        sample_container_type.add("Select a Container")
        sample_container_type_display_order.add("sample_container_type_display_order")
        // looping through all rows and adding to list
        cursor.moveToFirst()
        while (!cursor.isAfterLast) {
            sample_container_type_id_order.add(cursor.getString(0))
            Log.i("TissueSample", " tissue test id spinner " + cursor.getString(0))
            sample_container_type.add(cursor.getString(1))
            Log.i("TissueSample", " container " + cursor.getString(1))
            sample_container_type_display_order.add(cursor.getString(2))
            Log.i("TissueSample", " tissue test display spinner " + cursor.getString(2))
            cursor.moveToNext()
        }
        // Creating adapter for spinner
        Log.i("TissueSample", " before get container spinner ")
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item, sample_container_type)
        Log.i("TissueSample", " after get container spinner ")
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item)
        sample_container_type_spinner.adapter = dataAdapter
        Log.i("TissueSample", " after set container spinner adapter")
        default_container_type =
            animaltrakker_defaults[DefaultSettingsTable.Columns.TISSUE_CONTAINER_TYPE_ID].toString()
        sample_container_type_location = sample_container_type_id_order.indexOf(
            default_container_type
        )
        sample_container_type_spinner.setSelection(sample_container_type_location)
        Log.i("TissueSample", " after set container selection ")

        //  Fill the lab Spinner
        lab_name_spinner = binding.labNameSpinner
        possible_labs = ArrayList()
        possible_labs_id_order = ArrayList()
        possible_labs_display_order = ArrayList()
        //  Select the fields we need from the list of owners that are laboratories
        cmd =
            "SELECT company_table.id_companyid, company_table.company, company_laboratory_table.laboratory_display_order FROM company_table " +
                    "INNER JOIN company_laboratory_table on company_table.id_companyid = company_laboratory_table.id_companyid " + "ORDER BY company_laboratory_table.laboratory_display_order "
        Log.i("fill lab spinner", "command is $cmd")
        labcrsr = dbh.exec(cmd)
        labCursor = labcrsr as Cursor
        dbh.moveToFirstRecord()
        possible_labs.add("Select a Laboratory")
        possible_labs_id_order.add("possible_labs_id_order")
        possible_labs_display_order.add("possible_labs_display_order")
        labCursor.moveToFirst()
        while (!labCursor.isAfterLast) {
            possible_labs_id_order.add(labCursor.getString(0))
            possible_labs.add(labCursor.getString(1))
            possible_labs_display_order.add(labCursor.getString(2))
            labCursor.moveToNext()
        }
        // Creating adapter for spinner
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item, possible_labs)
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item)
        lab_name_spinner.adapter = dataAdapter
        default_lab =
            animaltrakker_defaults[DefaultSettingsTable.Columns.LAB_COMPANY_ID].toString()
        lab_location = possible_labs_id_order.indexOf(default_lab)
        lab_name_spinner.setSelection(lab_location)

        // Fill the owner Spinner
        // TODO this will only find owners who are people.
        //  But we need to find owners who are companies too and add them and know which is which.
        //  Need to think how to do this.
        owner_name_spinner = binding.ownerNameSpinner
        possible_owners = ArrayList()
        possible_owners_id = ArrayList()
        possible_owners_id_order = ArrayList()
        //     possible_owners_display_order = new ArrayList<String>();
        //  Select the fields we need from the list of owners
        cmd = "SELECT id_contactid, contact_first_name, contact_last_name from contact_table"
        Log.i("fill owner spinner", "command is $cmd")
        ownercrsr = dbh.exec(cmd)
        ownerCursor = ownercrsr as Cursor
        dbh.moveToFirstRecord()
        possible_owners_id.add(0)
        possible_owners.add("Select a Ranch or Owner")
        possible_owners_id_order.add(0)
        var i = 0
        ownerCursor.moveToFirst()
        while (!ownerCursor.isAfterLast) {
            i = i + 1
            possible_owners_id.add(ownerCursor.getInt(0))
            //TODO This only works for people as owners. Need to fix to handle the company tables as well.
            //           possible_owners.add(ownerCursor.getString(1)+ " " + ownerCursor.getString(2) + " " +ownerCursor.getString(3));
            possible_owners.add(ownerCursor.getString(1) + " " + ownerCursor.getString(2))
            possible_owners_id_order.add(i)
            ownerCursor.moveToNext()
        }
        // Creating adapter for spinner
        dataAdapter = ArrayAdapter(this, R.layout.large_spinner_item, possible_owners)
        dataAdapter.setDropDownViewResource(R.layout.large_spinner_item)
        owner_name_spinner.adapter = dataAdapter
        // TODO: 12/30/22 set the default owner name again this only works for people as owners. Fix to handle companies as well
        //TODO: Add the default breeder
        default_owner = animaltrakker_defaults[DefaultSettingsTable.Columns.OWNER_CONTACT_ID]!!
        owner_name_spinner.setSelection(possible_owners_id.indexOf(default_owner))

        //       owner_name_spinner.setSelection(default_owner);

        // make the alert button normal and disabled
        var btn = binding.buttonPanelTop.showAlertButton
        btn.setOnClickListener { showAlert() }
        btn.isEnabled = false

        //	make the look up animal button green
        btn = binding.buttonPanelTop.lookupAnimalButton
        btn.setOnClickListener { v: View -> this.onLookupAnimalClicked(v) }

        //	Disable the Next Record and Prev. Record buttons until we have multiple records
        btn = binding.nextRecBtn
        btn.isEnabled = false
        btn = binding.prevRecBtn
        btn.isEnabled = false

        //	Disable the Update Tags, Print Label and Update Database buttons until we have an animal selected
        btn = binding.updateTagBtn
        btn.isEnabled = false
        btn = binding.printLabelBtn
        btn.isEnabled = false
        btn = binding.buttonPanelTop.mainActionButton
        btn.setOnClickListener { view: View? -> updateDatabase() }
        btn.isEnabled = false

        //	make the scan eid button red
        btn = binding.buttonPanelTop.scanEIDButton
        btn.setOnClickListener { v: View -> this.scanEid(v) }

        binding.buttonPanelTop.show(
            (TopButtonBar.UI_ALL and TopButtonBar.UI_CLEAR_DATA.inv()) or
                    TopButtonBar.UI_ACTION_UPDATE_DATABASE
        )

        eidReaderStatePresenter = EIDReaderStatePresenter(
            this,
            binding.buttonPanelTop.imageScannerStatus
        )

        bluetoothWatcher.onActivationChanged = { enabled: Boolean? ->
            onBluetoothActivationChanged()
            Unit
        }
    }

    private fun addRadioButtons(numButtons: Int, radioBtnText: Array<String>) {
        var i = 0
        while (i < numButtons) {
            //instantiate...
            val radioBtn = RadioButton(this)
            //set the values that you would otherwise hardcode in the xml...
            radioBtn.layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            //label the button...
            radioBtn.text = radioBtnText[i]
            Log.i("addradiobuttons", radioBtnText[i])
            radioBtn.id = i
            //todo deal with deprecated styles
            radioBtn.setTextAppearance(this, android.R.style.TextAppearance_Large)
            //add it to the group.
            radioGroup.addView(radioBtn, i)
            Log.i("Breeding ", " after add radio Button ")
            i++
        }
    }

    //  user clicked 'Scan' button
    private fun scanEid(v: View) {
        // Here is where I need to get a tag scanned and put the data into the variable LastEID
        clearBtn(v)
        // TODO: verify that EID is always going to be selection 1 might change based on display order
        tag_type_spinner.setSelection(1)
        mService?.let { service ->
            try {
                //Start eidService sending tags
                val msg = Message.obtain(null, EIDReaderService.MSG_SEND_ME_TAGS)
                msg.replyTo = mMessenger
                service.send(msg)
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    private fun onLookupAnimalClicked(v: View) {
        startActivityForResult(
            newIntent(this, SexStandard.MALE),
            REQUEST_CODE_SELECT_ANIMAL
        )
    }

    fun lookForAnimal(v: View) {
        var temp1: Int
        var TV: TextView
        //        exists = true;
        // Hide the keyboard when you click the button
        val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(v.windowToken, 0)
        //    	Disable the Next Record and Prev. Record button until we have multiple records
        btn = binding.nextRecBtn
        btn.isEnabled = false
        btn = binding.prevRecBtn
        btn.isEnabled = false

        btn = binding.buttonPanelTop.mainActionButton
        btn.isEnabled = true

        TV = binding.inputText
        var tag_num = TV.text.toString()
        current_tag_number = tag_num
        Log.i("LookForAnimal", " got to LookForAnimal with Tag Number of $tag_num")
        Log.i(
            "LookForAnimal",
            " got to LookForAnimal with Tag position of " + tag_type_spinner.selectedItemPosition
        )
        var temp2 = tag_type_spinner.selectedItemPosition.toString()
        current_tag_type_id = tag_type_spinner.selectedItemPosition
        Log.i("LookForAnimal", " got to LookForAnimal with Tag spinner number of $temp2")
        temp1 = temp2.toInt()
        temp2 = tag_types_id_order[temp1]
        Log.i("LookForAnimal", " got to LookForAnimal with Tag type id order number of $temp2")
        temp1 = temp2.toInt()
        Log.i("LookForAnimal", " got to LookForAnimal with Tag type id number of $temp1")
        val exists = tableExists("animal_table")
        // todo edit to add the Bangs tag option Wait till I get a new Bangs tag as they are 840 EID tags now
        if (exists) {
            // In this case temp1 holds the id_typeid for the selected item.
            // It's not the display order but the real primary key into the id_type_table
            when (temp1) {
                1, 2, 3, 4, 5, 6, 7, 9, 10, 11, 12 -> if (tag_num.length > 0) {
                    // Get the animal id from the id table for this tag number and selected tag type
                    cmd = String.format(
                        "select id_animalid from animal_id_info_table where id_number='%s' " +
                                "and animal_id_info_table.id_idtypeid='%s' ",
                        tag_num, temp1
                    )
                    Log.i("searchByNumber", "command is $cmd")
                    animalcrsr = dbh.exec(cmd)
                    animalcursor = animalcrsr as Cursor
                    recNo = 1
                    numberanimals = animalcursor.count
                    Log.i("searchByNumber", " nRecs = $numberanimals")
                    dbh.moveToFirstRecord()
                    Log.i("searchByNumber", " the cursor is of size " + dbh.size.toString())
                    if (dbh.size == 0) {
                        val builder = AlertDialog.Builder(this)
                        builder.setMessage(R.string.add_bull)
                        builder.setTitle(R.string.add_bull)
                        builder.setPositiveButton(R.string.yes_label) { dialog, idx -> // User clicked yes button
                            addAnimal(v)
                        }
                        builder.setNegativeButton(R.string.no_label) { dialog, idx -> // User clicked no button
                            dialog.dismiss()
                            clearBtn(v)
                        }
                        val dialog = builder.create()
                        dialog.show()
                        return
                    }
                    thisanimal_id = dbh.getInt(0)
                    Log.i("searchByNumber", "This animal is record $thisanimal_id")
                    if (numberanimals > 1) {
                        //	Have multiple animals with this tag so enable next button
                        btn = binding.nextRecBtn
                        btn.isEnabled = true
                    }
                    Log.i("searchByNumber", " Before formatting the record")
                    //	We need to call the format the record method
                    formatAnimalRecord(v)
                }

                8 -> {
                    //	got a name
                    tag_num = "%$tag_num%"
                    cmd = String.format(
                        "select id_animalid, animal_name from animal_table where animal_name like '%s'",
                        tag_num
                    )
                    Log.i("searchByName", "command is $cmd")
                    crsr = dbh.exec(cmd)
                    animalcrsr = dbh.exec(cmd)
                    animalcursor = animalcrsr as Cursor
                    recNo = 1
                    numberanimals = animalcursor.count
                    Log.i("searchByName", " number of animals  = $numberanimals")
                    dbh.moveToFirstRecord()
                    Log.i("searchByName", " the cursor is of size " + dbh.size.toString())
                    if (dbh.size == 0) {
//                        no animal with that name in the database so need to set up and add the animal now
                        TV = binding.inputText
                        TV.setText(resources.getString(R.string.animal_not_found))
                        return
                    }
                    thisanimal_id = dbh.getInt(0)
                    if (numberanimals > 1) {
                        //	Have multiple animals with this name so enable next button
                        btn = binding.nextRecBtn
                        btn.isEnabled = true
                    }
                    //	We need to call the format the record method
                    formatAnimalRecord(v)
                }
            }
        } else {
            clearBtn(null)
        }
        //  Set update database button green
        btn = binding.buttonPanelTop.mainActionButton
        btn.isEnabled = true
    }

    private fun formatAnimalRecord(view: View?) {
        var TV: TextView
        Log.i("formatAnimalRecord", "This animal is record $thisanimal_id")
        Log.i("formatAnimalRecord", " the animal cursor is of size $numberanimals")
        Log.i("formatAnimalRecord", " record number is $recNo")
        //  Set the Update Tags button Green
        btn = binding.updateTagBtn
        btn.isEnabled = true

        // todo hid this to move it into the update database button section
        cmd = String.format(
            "select animal_table.animal_name, animal_id_info_table.id_number, id_location_table.id_location_abbrev," +
                    " id_color_table.id_color_name, id_type_table.id_type_name,  " +
                    "animal_id_info_table.id_animalidinfoid as _id, animal_id_info_table.id_date_off  " +
                    "from animal_table inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                    "left outer join id_color_table on animal_id_info_table.id_male_id_idcolorid = id_color_table.id_idcolorid " +
                    "left outer join id_location_table on animal_id_info_table.id_idlocationid = id_location_table.id_idlocationid " +
                    "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                    "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                    "animal_id_info_table.id_date_off is '')order by id_type_name asc",
            thisanimal_id
        )
        Log.i("formatAnimalRecord", " Before running get ids command")
        tagcrsr = dbh.exec(cmd)
        tagCursor = tagcrsr as Cursor
        tagCursor.moveToFirst()
        Log.i("formatAnimalRecord", " the id cursor is of size " + dbh.size.toString())
        Log.i("formatAnimalRecord", " before formatting results")
        //        TV = (TextView) findViewById(R.id.inputText);
//        TV.setText(dbh.getStr(0));
        AnimalName = dbh.getStr(0)
        //	Get set up to use the CursorAdapter to display all the tag data
        //	Select only the columns I need for the tag display section
        val fromColumns =
            arrayOf("id_number", "id_color_name", "id_location_abbrev", "id_type_name")
        Log.i("FormatRecord", "after setting string array fromColumns")
        //	Set the views for each column for each line. A tag takes up 1 line on the screen
        val toViews = intArrayOf(
            R.id.tag_number,
            R.id.tag_color_name,
            R.id.id_location_abbrev,
            R.id.idtype_name
        )
        //        Log.i("FormatRecord", "after setting string array toViews");
        myadapter = SimpleCursorAdapter(this, R.layout.tag_list, tagCursor, fromColumns, toViews, 0)
        //        Log.i("FormatRecord", "after setting myadapter");
        binding.list.adapter = myadapter
        //        Log.i("FormatRecord", "after setting list adapter");
        try {
//            Log.i("try block", " Before finding an electronic tag if it exists");
            cmd = String.format(
                "select animal_table.id_animalid, id_type_table.id_type_name, " +
                        "animal_id_info_table.id_number " +
                        "from animal_table inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                        "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                        "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                        " animal_id_info_table.id_date_off is '') and " +
                        "animal_id_info_table.id_idtypeid = 2 " +
                        "order by id_type_name asc", thisanimal_id
            )
            Log.i("CMD", cmd)
            crsr4 = dbh.exec(cmd)
            cursor4 = crsr4 as Cursor
            cursor4.moveToFirst()
            Log.i("xxxx", "with LastEID of $LastEID")
            LastEID = dbh.getStr(2)
            Log.i("xxxxx", "with LastEID of $LastEID")
            Log.i("LastEID is ", dbh.getStr(2))
        } catch (r: Exception) {
            LastEID = "000_000000000000"
            Log.v("fill LAST EID ", " in  MaleBreeding test RunTimeException with all zeros$r")
        }

        try {
            // todo This needs to be fixed to be a second tag type not always a trich tag for species independence
            Log.i("FormatRecord", "try block Before finding a trich tag if it exists")
            cmd = String.format(
                "select animal_table.id_animalid, id_type_table.id_type_name " +
                        " , animal_id_info_table.id_number , id_color_table.id_color_name " +
                        "from animal_table " +
                        "inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                        "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                        "inner join id_color_table on animal_id_info_table.id_male_id_idcolorid = id_color_table.id_idcolorid " +
                        "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                        " animal_id_info_table.id_date_off is '') and " +
                        "animal_id_info_table.id_idtypeid = 10 " +
                        "order by id_type_name asc", thisanimal_id
            )
            crsr4 = dbh.exec(cmd)
            cursor4 = crsr4 as Cursor
            cursor4.moveToFirst()
            TrichTag = dbh.getStr(2)
            TrichTagColor = dbh.getStr(3)
            Log.i("TrichTag is ", dbh.getStr(2))
        } catch (r: Exception) {
            TrichTag = "Unknown"
            Log.v("fill trich ", " in  Breeding test RunTimeException with nines$r")
        }
        try {
            //todo again needs some thought for how to handle not trich testing for multi species
            // Fill third number with a farm tag for printing if no trich tag available
            Log.i("FormatRecord", "try block Before finding a farm tag if it exists")
            cmd = String.format(
                "select animal_table.id_animalid, id_type_table.id_type_name " +
                        " , animal_id_info_table.id_number , id_color_table.id_color_name " +
                        "from animal_table " +
                        "inner join animal_id_info_table on animal_table.id_animalid = animal_id_info_table.id_animalid " +
                        "inner join id_type_table on animal_id_info_table.id_idtypeid = id_type_table.id_idtypeid " +
                        "inner join id_color_table on animal_id_info_table.id_male_id_idcolorid = id_color_table.id_idcolorid " +
                        "where animal_id_info_table.id_animalid ='%s' and (animal_id_info_table.id_date_off is null or " +
                        " animal_id_info_table.id_date_off is '') and " +
                        "animal_id_info_table.id_idtypeid = 4 " +
                        "order by id_type_name asc", thisanimal_id
            )
            crsr4 = dbh.exec(cmd)
            cursor4 = crsr4 as Cursor
            cursor4.moveToFirst()
            ThirdTag = dbh.getStr(2)
            ThirdTagColor = dbh.getStr(3)
            ThirdTagType = "Farm"
            Log.i("FarmTag is ", dbh.getStr(2))
        } catch (r: Exception) {
            ThirdTag = "Unknown"
            Log.v("fill third tag ", " in MaleBreeding test RunTimeException with nines$r")
        }
        // TODO This only works for animals owned by a person not a company
        try { //  Get the current owner for this animal and put the spinner to that
            Log.i("before get owner", " getting ready to get owner ID ")
            cmd = String.format(
                "select to_id_contactid from animal_ownership_history_table " +
                        "where id_animalid ='%s'  order by transfer_date", thisanimal_id
            )
            Log.i("formatrecord", "command is $cmd")
            ownercrsr = dbh.exec(cmd)
            ownerCursor = ownercrsr as Cursor
            ownerCursor.moveToLast()
            owner_id_contactsid = dbh.getInt(0)
            // now I have the id of the current owner
            Log.i("get owner", " owner_id is $owner_id_contactsid")
            //            cmd = String.format("SELECT ");
            owner_name_spinner = binding.ownerNameSpinner
            Log.i("get owner", " after got spinner ")
            Log.i("get owner", " index " + possible_owners_id.indexOf(owner_id_contactsid))
            owner_name_spinner.setSelection(possible_owners_id.indexOf(owner_id_contactsid))
            //          owner_name_spinner.setSelection(owner_id_contactsid);
            Log.i("get owner", " after got  index ")
            //       owner_name_spinner.setSelection(possible_owners_id.get(owner_id_contactsid));
        } catch (r: Exception) {
            //todo should this be pulled from the defaults?
            //  no owner for this animal so set selection to get an owner
            owner_name_spinner = binding.ownerNameSpinner
            owner_name_spinner.setSelection(0)
        }
        Log.i("FormatRecord ", " this animal is id number $thisanimal_id")
        cmd = String.format(
            """
    SELECT animal_table.id_animalid, birth_date, animal_breed_table.id_breedid, alert FROM animal_table 
    LEFT JOIN animal_breed_table ON animal_breed_table.id_animalid = animal_table.id_animalid WHERE animal_table.id_animalid ='%s' 
    """.trimIndent(), thisanimal_id
        )
        Log.i("formatrecord", "command is $cmd")
        crsr2 = dbh.exec(cmd)
        cursor2 = crsr2 as Cursor
        cursor2.moveToFirst()
        alert_text = dbh.getStr(3)
        this_animal_alert = alert_text
        Log.i("formatrecord", "alert text  is $alert_text")
        current_animal_birth_date = dbh.getStr(1)
        if (TextUtils.isEmpty(current_animal_birth_date)) {
            Log.i("formatrecord", "animal birth is empty ")
            //  Set the age spinners to the zero record
            age_year_spinner = binding.ageYearSpinner
            age_year_spinner.setSelection(0)
            age_month_spinner = binding.ageMonthSpinner
            age_month_spinner.setSelection(0)
        } else {
            val today = LocalDate.now()
            val animalyear = current_animal_birth_date.substring(0, 4).toInt()
            val animalmonth = current_animal_birth_date.substring(5, 7).toInt()
            val animalday = current_animal_birth_date.substring(8, 10).toInt()
            val birthday = LocalDate.of(animalyear, animalmonth, animalday)
            val p = Period.between(birthday, today)
            age_year_spinner = binding.ageYearSpinner
            age_year_spinner.setSelection(p.years + 1)
            age_month_spinner = binding.ageMonthSpinner
            age_month_spinner.setSelection(p.months + 1)
        }

        //        The current breed gets set to zero somehow and is not keeping its status with the 63 from when we added the animal.
        current_breed_id = dbh.getInt(2)
        Log.i("formatrecord", "animal breed from database $current_breed_id")
        if (current_breed_id == 0) {
            Log.i("formatrecord", "animalbreed is empty ")
            //  Set the breed spinner to the zero record
            animal_breed_spinner = binding.animalBreedSpinner
            // todo set this to the default breed?
            animal_breed_spinner.setSelection(0)
        } else {
            Log.i("formatrecord", "animal breed $current_breed_id")
            cmd = String.format(
                "select breed_display_order, breed_name from breed_table where id_breedid = '%s' ",
                current_breed_id
            )
            breedcrsr = dbh.exec(cmd)
            breedCursor = breedcrsr as Cursor
            breedCursor.moveToFirst()
            val breedDisplayOrder = dbh.getInt(BreedTable.Columns.ORDER)
            val breedName = dbh.getStr(BreedTable.Columns.NAME)
            Log.i("formatrecord", "breed display order $breedDisplayOrder")
            Log.i("formatrecord", "breed name $breedName")
            Log.i("formatrecord", "before set the breed spinner ")

            animal_breed_spinner = binding.animalBreedSpinner
            // todo fix this should be getting the position not the breed display order
            animal_breed_spinner.setSelection(breedDisplayOrder)
            val test = breedDisplayOrder + 1
            Log.i("formatrecord", "animal breed spinner selection $test")
            Log.i("formatrecord", "animal breed spinner selection " + (breedDisplayOrder + 1))
            Log.i("formatrecord", "animal breed  after set the breed spinner")
            Log.i("formatrecord", "with LastEID of $LastEID")
        }
        //        Log.i("in formatAnimalRecord ", "Alert Text is " + alert_text);
//    	Now to test of the animal has an alert and if so then display the alert & set the alerts button to
        if (alert_text != null && !alert_text.isEmpty() && !alert_text.trim { it <= ' ' }
                .isEmpty()) {
            // make the alert button red
            val btn = binding.buttonPanelTop.showAlertButton
            btn.isEnabled = true
            showAlert()
        }
    }

    fun printLabel(v: View?) {
        // todo Will need mods to handle other tag types for multiple species
        if (TrichTag == "Unknown") {
            //  Do the farm tag version
            try {
                val lines = EID.split("\n".toRegex()).dropLastWhile { it.isEmpty() }
                    .toTypedArray() // works for both
                val contents = LastEID.substring(0, 3) + LastEID.substring(4, 16)
                //                contents = contents + "_" + ThirdTag;
                Log.i("MaleBreeding", " contents $contents")
                val encodeIntent = Intent("weyr.LT.ENCODE")
                encodeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                encodeIntent.addCategory(Intent.CATEGORY_DEFAULT)
                encodeIntent.putExtra("ENCODE_FORMAT", "CODE_128")
                encodeIntent.putExtra("ENCODE_SHOW_CONTENTS", false)
                encodeIntent.putExtra("ENCODE_DATA", contents)
                encodeIntent.putExtra("ENCODE_AUTOPRINT", "false")
                if (AutoPrint) {
                    encodeIntent.putExtra("ENCODE_AUTOPRINT", "true")
                    Log.i("MaleBreeding", " autoprint is true ")
                }

                // TODO here is where we need to figure out what the placeholder 1234 444 444 needs to be for Geri's soundness summary
// on entry to this screen we need to not enable the print button but wait till the database has
// been updated to avoid printing unsaved summary info.
// this will probably require a query to find what info we want to summarize.
                if (SoundnessSummary) {
                    Log.i("MaleBreeding", " soundness_summary is true ")

                    encodeIntent.putExtra("ENCODE_DATA1", summary_data)
                } else {
                    Log.i("MaleBreeding", " soundness_summary is false ")
                    Log.i("MaleBreeding", "labeltext $LabelText")
                    encodeIntent.putExtra("ENCODE_DATA1", LabelText)
                }

                encodeIntent.putExtra(
                    "ENCODE_DATE",
                    Utilities.TodayIs() + "  " + Utilities.TimeIs()
                )
                Log.i("MaleBreeding", " before put extra sheepName ")
                //                encodeIntent.putExtra("ENCODE_SHEEPNAME", "ThirdTag# = " + ThirdTag + " " + ThirdTagColor);
                encodeIntent.putExtra(
                    "ENCODE_SHEEPNAME",
                    "$ThirdTagType = $ThirdTag $ThirdTagColor"
                )
                Log.i("MaleBreeding", " after put extra sheepName $ThirdTag $ThirdTagColor")
                encodeIntent.setFlags(0)
                startActivityForResult(encodeIntent, 999)
                Log.i("MaleBreeding", " after start activity encode ")
            } catch (r: Exception) {
                Log.v("PrintLabel ", " in ScanAndPrint RunTimeException: $r")
            }
        } else {
            // todo Will need mods to handle other tag types for multiple species
            //  Do the trich tag version
            Log.i("MaleBreeding", " have a trich tag number")
            try {
                val lines = EID.split("\n".toRegex()).dropLastWhile { it.isEmpty() }
                    .toTypedArray() // works for both
                var contents = LastEID.substring(0, 3) + LastEID.substring(4, 16)
                contents = contents + "_" + TrichTag
                Log.i("MaleBreeding", " contents $contents")
                val encodeIntent = Intent("weyr.LT.ENCODE")
                encodeIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                encodeIntent.addCategory(Intent.CATEGORY_DEFAULT)
                encodeIntent.putExtra("ENCODE_FORMAT", "CODE_128")
                encodeIntent.putExtra("ENCODE_SHOW_CONTENTS", false)
                encodeIntent.putExtra("ENCODE_DATA", contents)
                encodeIntent.putExtra("ENCODE_AUTOPRINT", "false")
                if (AutoPrint) {
                    encodeIntent.putExtra("ENCODE_AUTOPRINT", "true")
                    Log.i("MaleBreeding", " autoprint is true ")
                }
                if (SoundnessSummary) {
                    Log.i("MaleBreeding", " soundness_summary is true ")
                    encodeIntent.putExtra("ENCODE_DATA1", "1234 444 444 444")
                } else {
                    Log.i("MaleBreeding", " soundness_summary is false ")
                    Log.i("MaleBreeding", "labeltext $LabelText")
                    encodeIntent.putExtra("ENCODE_DATA1", LabelText)
                }
                encodeIntent.putExtra(
                    "ENCODE_DATE",
                    Utilities.TodayIs() + "  " + Utilities.TimeIs()
                )
                Log.i("MaleBreeding", " before put extra sheepName ")
                encodeIntent.putExtra("ENCODE_SHEEPNAME", "TrichTag# = $TrichTag $TrichTagColor")
                Log.i("MaleBreeding", " after put extra sheepName $TrichTag $TrichTagColor")
                encodeIntent.setFlags(0)
                startActivityForResult(encodeIntent, 999)
                Log.i("MaleBreeding", " after start activity encode ")
            } catch (r: Exception) {
                Log.v("MaleBreedingt", " in ScanAndPrint RunTimeException: $r")
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        Log.i("BreedingSound", "requestCode ")
        if (requestCode == 999) {
            Log.i("MaleBreeding", "999 xxx $resultCode")
            if (resultCode == 444) {
                Log.i("MaleBreeding2", "Result OK ")
                //                String fileName = getIntent().getExtras().get("NAME").toString();
//                Bundle extras = getIntent().getExtras();
//                String fileName = extras.getString("NAME");
                //              String fileName = getIntent().getExtras().getString("NAME");
//                    Log.i("MaleBreeding3", fileName);
                ReadyToPrint = true
            }
        } else if (requestCode == REQUEST_CODE_SELECT_ANIMAL) {
            if (resultCode == RESULT_OK && data != null && data.hasExtra(SelectAnimal.EXTRA_SELECTED_ANIMAL_ID)) {
                val selectedAnimalId = data.getIntExtra(SelectAnimal.EXTRA_SELECTED_ANIMAL_ID, -1)
                if (selectedAnimalId != -1) {
                    thisanimal_id = selectedAnimalId
                    formatAnimalRecord(null)
                }
            }
        } else if (resultCode == RESULT_OK) {
            Log.i("MaleBreeding4", "zzz ")
        }
    }

    private fun updateDatabase() {
        var cmd: String
        var TV: TextView
        var tempData: Float
        var tempRadioBtn: Int
        var tempTrait: Int
        val temp_integer: Int
        val rating_scores: MutableList<Float> = ArrayList()
        real_scores = ArrayList()
        user_scores = ArrayList()
        var btn: Button
        val blank_space = ""


        mytoday = Utilities.TodayIs()
        mytime = Utilities.TimeIs()
        created = "$mytoday $mytime"
        modified = "$mytoday $mytime"
        val calendar = Calendar.getInstance()
        //        int month = calendar.get(Calendar.MONTH);
//        int year = calendar.get(Calendar.YEAR);
        current_container_serial_number = " "
        current_container_expiration = " "
        // Disable Update Database button and make it red to prevent getting 2 records at one time
        btn = binding.buttonPanelTop.mainActionButton
        btn.isEnabled = false

        Log.i("in updateDatabase", " this animal id is $thisanimal_id")
        // 	Fill the rating bar scores array with zeros as no rating bars in this evaluation
        for (ii in 0..9) {
            rating_scores.add(0.0f)
            Log.i("in save scores ", "Filling rating bar array with zeros")
        }
        // Fill the rating bar score variables from the rating_scores array
        // They are all zeros for the Breeding Soundness Test per user requirements
        // todo Will need mods for multiple species that use other breeding soundness parameters
        trait01_data = rating_scores[0]
        //    		Log.i("trait01_ratingbar ", String.valueOf(trait01_data));
        trait02_data = rating_scores[1]
        //    		Log.i("trait02_ratingbar ", String.valueOf(trait02_data));
        trait03_data = rating_scores[2]
        //    		Log.i("trait03_ratingbar ", String.valueOf(trait03_data));
        trait04_data = rating_scores[3]
        //    		Log.i("trait04_ratingbar ", String.valueOf(trait04_data));
        trait05_data = rating_scores[4]
        //    		Log.i("trait05_ratingbar ", String.valueOf(trait05_data));
        trait06_data = rating_scores[5]
        //    		Log.i("trait06_ratingbar ", String.valueOf(trait06_data));
        trait07_data = rating_scores[6]
        //    		Log.i("trait07_ratingbar ", String.valueOf(trait07_data));
        trait08_data = rating_scores[7]
        //    		Log.i("trait08_ratingbar ", String.valueOf(trait08_data));
        trait09_data = rating_scores[8]
        //    		Log.i("trait09_ratingbar ", String.valueOf(trait09_data));
        trait10_data = rating_scores[9]

        //    		Log.i("trait10_ratingbar ", String.valueOf(trait10_data));

        //	get the real data values
        Log.i("in updateDatabase", " number real data points is $numberrealdataitems")
        var table = binding.TableLayout02
        //    		Log.i("in save scores", " after find tablelayout02 ");
        if (numberrealdataitems != 0) {
            for (ii in 0 until numberrealdataitems) {
                val row1 = table.getChildAt(ii) as TableRow
                TV = row1.getChildAt(1) as EditText
                tempData = try {
                    TV.text.toString().toFloat()
                } catch (ex: Exception) {
                    0.0f
                }
                real_scores.add(ii, tempData)
                Log.i("index ii ", ii.toString())
                Log.i("real_score ", real_scores.get(ii).toString())
                Log.i("realscore ", tempData.toString())
            }
            for (ii in numberrealdataitems..4) {
                Log.i("in save scores ", "Filling remainder of real data array with zeros")
                real_scores.add(0.0f)
            }
        } else {
            for (ii in 0..4) {
                Log.i("in save scores ", "Filling entire real data array with zeros")
                real_scores.add(0.0f)
            }
        }
        //	Fill the real score variables from the real_scores array
        trait11_data = real_scores.get(0)
        trait12_data = real_scores.get(1)
        trait13_data = real_scores.get(2)
        trait14_data = real_scores.get(3)
        trait15_data = real_scores.get(4)

        //    	get the User data values
//    		Log.i("in save scores", " number user data points is " + String.valueOf(nRecs3));
        table = binding.TableLayout03
        //    		Log.i("in save scores", " after find tablelayout03 ");
        if (numberuserdataitems != 0) {
            for (ii in 0 until numberuserdataitems) {
//    				Log.i("in save scores", " before get child row ");
                val row1 = table.getChildAt(ii) as TableRow
                //    				Log.i("in save scores", " after get child row ");
                tempTrait = user_trait_numbers[ii]
                Log.i("in save scores", " trait number is $tempTrait")
                val rg = (row1.findViewById<View>(R.id.radioGroup1) as RadioGroup)
                Log.i("in save scores", " after get radiogroup view ")
                try {
//	    				Log.i("in save scores", " in try block ");
                    tempRadioBtn = rg.checkedRadioButtonId
                    Log.i("try radioBtn ", tempRadioBtn.toString())
                    cmd = String.format(
                        "SELECT custom_evaluation_traits_table.id_custom_evaluationtraitsid " +
                                " FROM custom_evaluation_traits_table " +
                                " WHERE custom_evaluation_traits_table.id_evaluationtraitid = %s " +
                                " AND custom_evaluation_traits_table.custom_evaluation_order =  %s ",
                        tempTrait,
                        tempRadioBtn + 1
                    )
                    crsr2 = dbh.exec(cmd)
                    cursor2 = crsr2 as Cursor
                    dbh.moveToFirstRecord()
                    tempRadioBtn = cursor2.getInt(0)
                    Log.i("try ", tempRadioBtn.toString())
                } catch (ex: Exception) {
                    tempRadioBtn = 0
                    Log.i("catch ", tempRadioBtn.toString())
                }
                Log.i("out of try ", "before adding score to user.scores")
                Log.i("index ii ", ii.toString())
                user_scores.add(tempRadioBtn)
                Log.i("user_score ", user_scores.get(ii).toString())
                Log.i("user_score ", tempRadioBtn.toString())
            }
            for (ii in numberuserdataitems..4) {
//    	    		Log.i("in save scores ", "Filling remainder of user data array with zeros");
                user_scores.add(0)
            }
        } else {
            for (ii in 0..4) {
//    				Log.i("in save scores ", "no user scores so make all 0");
                user_scores.add(0)
            }
        }
        //    		Fill the user score variables from the user_scores array
        // todo this is hard coded for the testing we currently have but it should be pulled from database instead I think
        trait16_data = user_scores.get(0)
        Log.i("trait16_data ", trait16_data.toString())
        //        trait16 contains the id_evaluationtraitid for the custom trait we are using
//        trait16_data contains the id_customevaluationtraitid primary key from the custom_evaluation_traits_table
//         It should be more generic to handle more variations or different traits.
        //  This covers the standard Trich testing breeding soundness exam
        if (trait16 == 46) {
            if (trait16_data == 31) {
                this_animal_alert = "Recheck $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 30) {
                this_animal_alert = "Unsatisfactory $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 29) {
                this_animal_alert = "Satisfactory $mytoday\n$this_animal_alert"

                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
        }
        //  This covers the Optimal Ag's Custom Version
        if (trait16 == 53) {
            if (trait16_data == 39) {
                this_animal_alert = "Unsatisfactory $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 38) {
                this_animal_alert = "Questionable $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 37) {
                this_animal_alert = "Satisfactory $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 36) {
                this_animal_alert = "Excellent $mytoday\n$this_animal_alert"

                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
        }
        //  This covers the Simple Sort option
        if (trait16 == 54) {
            if (trait16_data == 40) {
                this_animal_alert = "Keep $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 41) {
                this_animal_alert = "Ship $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 42) {
                this_animal_alert = "Cull $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
            if (trait16_data == 43) {
                this_animal_alert = "Other $mytoday\n$this_animal_alert"
                cmd = String.format(
                    "UPDATE animal_table set alert = '%s' WHERE id_animalid = %s ",
                    this_animal_alert,
                    thisanimal_id
                )
                dbh.exec(cmd)
            }
        }
        trait17_data = user_scores.get(1)
        Log.i("trait17_data ", trait17_data.toString())
        trait18_data = user_scores.get(2)
        Log.i("trait18_data ", trait18_data.toString())
        trait19_data = user_scores.get(3)
        Log.i("trait19_data ", trait19_data.toString())
        trait20_data = user_scores.get(4)
        Log.i("trait20_data ", trait20_data.toString())

        // todo get all data before checking for needs data
        Log.i("before checkbox", " getting ready to get tissue or not ")
        boxtissue = binding.checkBoxTakeTissue
        if (boxtissue.isChecked) {
            //	Go get which sample type was selected in the spinner
            sample_type_spinner = binding.sampleTypeSpinner
            current_sample_type_id = sample_type_spinner.selectedItemPosition
            current_sample_type_id = sample_type_display_order[current_sample_type_id].toInt()
            Log.i("Update Database ", "sample type position $current_sample_type_id")
            //	Go get which test was selected in the spinner
            sample_test_spinner = binding.sampleTestSpinner
            current_test_id = sample_test_spinner.selectedItemPosition
            current_test_id = sample_test_display_order[current_test_id].toInt()
            Log.i("Update Database ", "sample test position $current_test_id")
            //	Go get which container was selected in the spinner
            sample_container_type_spinner = binding.sampleContainerTypeSpinner
            current_container_type_id = sample_container_type_spinner.selectedItemPosition
            current_container_type_id =
                sample_container_type_display_order[current_container_type_id].toInt()
            Log.i("Update Database ", "sample container type $current_container_type_id")
            // go get which lab was selected in the spinner
            // todo verify this works if the display order of labs is changed
            lab_name_spinner = binding.labNameSpinner
            current_lab_name_id = lab_name_spinner.selectedItemPosition
            current_lab_name_id = possible_labs_id_order[current_lab_name_id].toInt()
            Log.i("Update Database ", "lab name $current_lab_name_id")
            TV = binding.sampleContainerId
            current_container_serial_number = TV.text.toString()
            if (current_container_serial_number == null || current_container_serial_number.isEmpty()) {
                current_container_serial_number = ""
            }
            Log.i("container ", "serial number is $current_container_serial_number")
            //  Go get the container expiration date
            TV = binding.sampleExpDate
            current_container_expiration = TV.text.toString()
            if (current_container_expiration == null || current_container_expiration.isEmpty()) {
                current_container_expiration = ""
            }
            Log.i("sample taken ", "Before add record to tissue_sample_taken_table db")
            cmd = String.format(
                "INSERT INTO animal_tissue_sample_taken_table " +
                        "(id_animalid, id_tissuesampletypeid, tissue_sample_date, " +
                        "tissue_sample_time, id_tissuesamplecontainertypeid, tissue_sample_container_id " +
                        ", tissue_sample_container_exp_date, created, modified ) " +
                        "values (%s, '%s', '%s', '%s', %s, '%s', '%s','%s','%s') ",
                thisanimal_id, current_sample_type_id, mytoday, mytime, current_container_type_id,
                current_container_serial_number, current_container_expiration, created, modified
            )

            Log.i("sample taken ", "add to tissue_sample_taken_table db cmd is $cmd")
            dbh.exec(cmd)
            Log.i("sample taken ", "after insert into tissue_sample_taken_table")
            // Need the "id_animaltissuesampletakenid of that record
            cmd = String.format("SELECT last_insert_rowid()")
            crsr = dbh.exec(cmd)
            cursor = crsr as Cursor
            dbh.moveToFirstRecord()
            id_animaltissuesampletakenid = dbh.getInt(0)
            Log.i("tissue sample ", "the sample taken id is $id_animaltissuesampletakenid")
            tissue_sample_lab_accession_id = ""
            tissue_test_results = ""
            tissue_test_results_date = ""
            tissue_test_results_time = ""
            id_tissue_test_results_id_animalexternalfileid = -1
            cmd = String.format(
                "INSERT INTO animal_tissue_test_request_table (id_animaltissuesampletakenid, id_tissuetestid " +
                        ", id_companylaboratoryid, tissue_sample_lab_accession_id" +
                        ", tissue_test_results, tissue_test_results_date" +
                        ", tissue_test_results_time, id_tissue_test_results_id_animalexternalfileid, created, modified " +
                        " ) values (%s, %s, %s, '%s', '%s', '%s', '%s', %s, '%s', '%s') ",
                id_animaltissuesampletakenid,
                current_test_id,
                current_lab_name_id,
                "",
                "",
                "",
                "",
                -1,
                created,
                modified
            )
            Log.i("sample taken ", "add to tissue_test_request_table db cmd is $cmd")
            dbh.exec(cmd)
            Log.i("sample taken ", "after insert into animal_tissue_test_request_table_table")
        }
        // todo verify this works if the display order of owners is changed
        Log.i("container ", "expiration date is $current_container_expiration")
        owner_name_spinner = binding.ownerNameSpinner
        owner_id_contactsid = owner_name_spinner.selectedItemPosition
        owner_id_contactsid = possible_owners_id[owner_id_contactsid]

        //        if (current_tag_type_id == 0 || owner_id_contactsid == 0 || current_breed_id == 0 ||
//                current_lab_name_id == 0) {
        if (owner_id_contactsid == 0 || current_breed_id == 0) {
            // Missing data so  display an alert
            val builder = AlertDialog.Builder(this)
            builder.setMessage(R.string.fill_fields)
                .setTitle(R.string.fill_fields)
            builder.setPositiveButton(R.string.ok) { dialog, idx ->
                // User clicked OK button
                //  Set update database button green
                val btn1 = binding.buttonPanelTop.mainActionButton
                btn1.isEnabled = true
            }
            val dialog = builder.create()
            dialog.show()
        } else {
            Log.i("breed ", current_breed_id.toString())
            cmd = String.format(
                "UPDATE animal_breed_table SET id_breedid = %s WHERE id_animalid = %s ",
                current_breed_id,
                thisanimal_id
            )
            dbh.exec(cmd)
            Log.i("breed ", current_breed_id.toString())
            // Calculate the age in days for this animal for this evaluation to fill the age_in_days field
            cmd = String.format(
                "SELECT julianday(birth_date) FROM animal_table WHERE id_animalid = '%s'",
                thisanimal_id
            )
            Log.i("get birthdate eval ", cmd)
            dbh.exec(cmd)
            crsr3 = dbh.exec(cmd)
            cursor3 = crsr3 as Cursor
            dbh.moveToFirstRecord()
            temp_integer = Utilities.GetJulianDate().toInt() - (dbh.getInt(0))
            Log.i("get age in days ", temp_integer.toString())
            cmd = String.format(
                "INSERT INTO animal_evaluation_table (id_animalid, " +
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
                thisanimal_id,
                trait01,
                trait01_data,
                trait02,
                trait02_data,
                trait03,
                trait03_data,
                trait04,
                trait04_data,
                trait05,
                trait05_data,
                trait06,
                trait06_data,
                trait07,
                trait07_data,
                trait08,
                trait08_data,
                trait09,
                trait09_data,
                trait10,
                trait10_data,
                trait11,
                trait11_data,
                trait12,
                trait12_data,
                trait13,
                trait13_data,
                trait14,
                trait14_data,
                trait15,
                trait15_data,
                trait16,
                trait16_data,
                trait17,
                trait17_data,
                trait18,
                trait18_data,
                trait19,
                trait19_data,
                trait20,
                trait20_data,
                blank_space,
                blank_space,
                trait11_unitid,
                trait12_unitid,
                trait13_unitid,
                trait14_unitid,
                trait15_unitid,
                mytoday,
                mytime,
                temp_integer,
                created,
                modified
            )
            Log.i("save eval ", cmd)
            dbh.exec(cmd)

            //  Go get the note if there is one
            TV = binding.noteText
            current_note = TV.text.toString()
            Log.i("add note ", "add to animal_note_table this note $current_note")
            //  Update the note if there is one
            if (TextUtils.isEmpty(current_note)) {
                // doing nothing
                Log.i("add note ", "empty note ")
            } else {
                // todo add a section for some pre-defined notes for standard problems or issues
                // Look in LambTracker for how that handles predefined notes.

                cmd = String.format(
                    "insert into animal_note_table (id_animalid, note_text, note_date, note_time, id_predefinednotesid, created, modified) " +
                            "Values (%s, '%s', '%s', '%s', %s, '%s', '%s')",
                    thisanimal_id, current_note, mytoday, mytime, '0', created, modified
                )
                //                    , thisanimal_id, StringEscapeUtils.current_note.replace("'","`"), mytoday, mytime);
                Log.i("add note ", "add to animal_note_table db cmd is $cmd")
                dbh.exec(cmd)
                Log.i("add note ", "after add to animal_note_table db cmd is $cmd")
            }
            // todo Need to see if the ownership history and location history tables are correct and if not then update them both
            // look for all the ownership records for this animal and then find the latest one
            cmd = String.format(
                "SELECT id_animalid, to_id_contactid FROM  (SELECT id_animalid, MAX(transfer_date) " +
                        " , to_id_contactid, id_animalownershiphistoryid FROM animal_ownership_history_table GROUP BY id_animalid) " +
                        " AS last_owner WHERE id_animalid = %s ", thisanimal_id
            )
            Log.i("ownership history ", " db cmd is $cmd")
            ownercrsr = dbh.exec(cmd)
            ownerCursor = ownercrsr as Cursor
            dbh.moveToFirstRecord()
            last_owner = (ownerCursor.getInt(1))
            if (last_owner == owner_id_contactsid) {
                // same last owner no need to change the info
                Log.i("update ownership", " same last owner ")
            } else {
                // need to update owner and location records
                // todo hard coded for sold for breeding might need to change
                cmd = String.format(
                    "INSERT into animal_ownership_history_table (id_animalid, transfer_date, from_id_contactid, " +
                            "to_id_contactid, id_transferreasonid, sell_price, sell_price_id_unitsid, created, modified) " +
                            "Values (%s, '%s', %s, %s, %s, %s, %s, '%s', '%s' )",
                    thisanimal_id,
                    mytoday,
                    last_owner,
                    owner_id_contactsid,
                    1,
                    0.0,
                    1,
                    created,
                    modified
                )
                Log.i("update ownership", " history db cmd is $cmd")
                dbh.exec(cmd)
                // now update the location history table
                // first get the last location for this animal
                cmd = String.format(
                    "SELECT id_animalid, to_id_premiseid FROM  (SELECT id_animalid, MAX(movement_date) " +
                            " , to_id_premiseid, id_animallocationhistoryid FROM animal_location_history_table GROUP BY id_animalid) " +
                            " AS last_location WHERE id_animalid = %s ", thisanimal_id
                )
                Log.i("update location", " history db cmd is $cmd")
                locationcrsr = dbh.exec(cmd)
                locationCursor =locationcrsr as Cursor
                dbh.moveToFirstRecord()
                last_location = (locationCursor.getInt(1))

                // Next get the new premise where the animal is going

                // todo currently putting in the old owner's premise id for both from and to need a query here the cross references the new owner to the correct premise
                to_id_premiseid = last_location

                cmd = String.format(
                    "INSERT into animal_location_history_table (id_animalid, movement_date, from_id_premiseid, " +
                            "to_id_premiseid, created, modified ) Values (%s, '%s', %s, %s, '%s', '%s')",
                    thisanimal_id,
                    mytoday,
                    last_location,
                    to_id_premiseid,
                    created,
                    modified
                )
                dbh.exec(cmd)
            }

            // todo this fails if you look up mixed species animals due to the breed spinner being set to the wrong species' list
            animal_breed_spinner = binding.animalBreedSpinner
            current_breed_id = animal_breed_spinner.selectedItemPosition
            current_breed_id = animal_breed_id_order[current_breed_id].toInt()
            //        Get the breed abbreviation for the selected breed and add to the summary info.
            cmd = String.format(
                "SELECT breed_abbrev from breed_table where id_breedid = '%s'",
                current_breed_id
            )
            breedcrsr = dbh.exec(cmd)
            breedCursor = breedcrsr as Cursor
            dbh.moveToFirstRecord()
            //        Add the breed code to the summary data here
            breed_code = breedCursor.getString(BreedTable.Columns.ABBREVIATION) // Breed code

            ageinyears = age_year_spinner.selectedItem.toString()
            //        Trait11 is scrotal circumgerence, trait 14 is body condition score
            summary_data = LastEID.substring(
                13,
                16
            ) + " - " + ageinyears + " - " + breed_code + " - " + trait11_data.toString() + " - " + trait14_data.toString()
            Log.i("summary", summary_data)

            //  Set update database button green
            btn = binding.buttonPanelTop.mainActionButton
            btn.isEnabled = true

            //  Set Print Label button Green
            btn = binding.printLabelBtn
            btn.isEnabled = true

            //        clearBtn( null );
        }
    }

    private fun CheckForPrint() {
        if (ReadyToPrint) {
            val print = Intent(this@MaleBreedingSoundnessActivity, StartMenu::class.java)
            print.putExtra(Intent.EXTRA_STREAM, StartMenu.tempFileForBarcodePrinting(this))
            print.setType("image/png")
            if (AutoPrint) {
                print.addFlags(Intent.FLAG_ACTIVITY_NO_USER_ACTION)
            }

            startActivity(print)

            ReadyToPrint = false
            val btn = binding.printLabelBtn
            btn.isEnabled = false
            return
        }
    }

    public override fun onResume() {
        super.onResume()
        if (checkRequiredPermissions()) {
            Log.i("Breeding", " OnResume")
            CheckIfServiceIsRunning()

            //		scanEid( null );
            Log.i("Breeding", " OnResume after Check if service is running")
            CheckForPrint()
            // Re-draw the screen when we come back from the update tags activity
            binding.btnLookUpAnimalTemp.performClick()
        }
        bluetoothWatcher.startWatching()
    }

    public override fun onPause() {
        super.onPause()
        Log.i("Breeding", " OnPause")
        doUnbindService()
        doUnbindbaacodeService()
        doUnbindScaleService()
        bluetoothWatcher.stopWatching()
    }

    fun scanTSU(v: View?) {
        mBaaCodeService?.let { service ->
            try {
                //Start baacodeService sending tags
                val msg = Message.obtain(null, baacodeService.MSG_SEND_ME_TAGS)
                Log.i("MaleBreeding", " after baacode send me tags msg sent ")
                msg.replyTo = mMessenger
                Log.i("MaleBreeding", " after msg.reply in scanTSU part ")
                service.send(msg)
                //	make the scan baacode button green
                val btn = binding.scanSampleContainerBtn
                boxtissue = binding.checkBoxTakeTissue
                boxtissue.isChecked = true
                Log.i("MaleBreeding", " set to scan TSU ")
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    fun doNote(v: View?) {
        Utilities.takeNote(v, thisanimal_id, this)
    }

    // user clicked the "next record" button
    fun nextRecord(v: View?) {
        Log.i("in nextRecord", "this animal ID is $thisanimal_id")
        Log.i("in nextRecord", " the animal cursor is of size $numberanimals")
        Log.i("in nextRecord", " record number is $recNo")
        Log.i("in nextRecord", "before moving the cursor ")
        //	Clear out the display first
        clearBtn(v)
        //	Go get the animal id of this record
        Log.i("in next record", "this animal ID is $thisanimal_id")
        animalcursor.moveToNext()
        Log.i("in next record", "after moving the cursor ")
        thisanimal_id = animalcursor.getInt(0)
        Log.i("in next record", "this animal ID is $thisanimal_id")
        recNo += 1
        Log.i("in nextRecord", " first record number is $recNo")
        Log.i("in nextRecord", " before formatAnimalRecord ")
        formatAnimalRecord(v)
        //    	I've moved forward so I need to enable the previous record button and make it green
        val btn = binding.prevRecBtn
        btn.isEnabled = true
        Log.i("in nextRecord", " record number is $recNo")
        Log.i("in nextRecord", " number animal records is $numberanimals")
        Log.i("in nextRecord", " before test disable next button ")

        if (recNo == (numberanimals)) {
            // at end so disable next record button
            val btn2 = binding.nextRecBtn
            btn2.isEnabled = false
        }
    }

    // user clicked the "previous record" button
    fun previousRecord(v: View?) {
        //	    	Clear out the display first
        clearBtn(v)
        Log.i("in prev record", "this animal ID is $thisanimal_id")
        animalcursor.moveToPrevious()
        Log.i("in prev record", "after moving the cursor ")
        thisanimal_id = animalcursor.getInt(0)
        Log.i("in prev record", "this animal ID is $thisanimal_id")
        recNo -= 1
        formatAnimalRecord(v)
        // I've moved back so enable the next record button
        val btn = binding.nextRecBtn
        btn.isEnabled = true
        if (recNo == 1) {
            // at beginning so disable prev record button
            val btn2 = binding.prevRecBtn
            btn2.isEnabled = false
        }
    }

    fun addAnimal(v: View?) {
        Log.i("addAnimal", " at the beginning")
        var i: Intent? = null
        i = Intent(this@MaleBreedingSoundnessActivity, AddAnimal::class.java)
        i.putExtra("tagtype", current_tag_type_id)
        i.putExtra("tagnumber", current_tag_number)
        this@MaleBreedingSoundnessActivity.startActivity(i)
    }

    fun updateTags(v: View?) {
        Log.i("updateTags btn", " at the beginning")
        var i: Intent? = null
        if (thisanimal_id == 0) {
            return
        }
        i = Intent(this@MaleBreedingSoundnessActivity, UpdateTags::class.java)
        Log.i("breeding soundness", " before send to update this animal ID is  $thisanimal_id")
        i.putExtra("id_animalid", thisanimal_id)
        i.putExtra("animal_eid", LastEID)
        this@MaleBreedingSoundnessActivity.startActivity(i)
    }


    private fun clearBtn(v: View?) {
        // clear out the display of everything
        var TV: TextView
        var sv: ScrollView
        // TODO: Should be the default tag type here not a fixed one
        tag_type_spinner.setSelection(1)
        //  Set update database button green
        btn = binding.buttonPanelTop.mainActionButton
        btn.isEnabled = true
        var table: TableLayout
        TV = binding.inputText
        TV.setText("")
        TV = binding.noteText
        TV.setText("")
        TV = binding.sampleContainerId
        TV.setText("")
        val mCheckBox = binding.checkBoxTakeTissue
        mCheckBox.isChecked = true // set to take a tissue sample by default
        //  Clear out the tag list
        Log.i("clear btn", "before changing myadapter")
        try {
            myadapter.changeCursor(null)
        } catch (e: Exception) {
            // In this case there is no adapter so do nothing
        }
        try {
            //	Clear the real scored traits
            table = binding.TableLayout02
            if (numberrealdataitems != 0) {
                for (ii in 0 until numberrealdataitems) {
                    val row1 = table.getChildAt(ii) as TableRow
                    TV = row1.getChildAt(1) as EditText
                    TV.setText("")
                }
                //  move the scroll view up to the top of the real traits
                sv = binding.scroll02
                sv.scrollTo(0, 0)
            }
            //	Clear the radio group checks
//			Log.i("in clear button", " number radio group traits is " + String.valueOf(nRecs3));
            table = binding.TableLayout03
            if (numberuserdataitems != 0) {
                for (ii in 0 until numberuserdataitems) {
                    val row1 = table.getChildAt(ii) as TableRow
                    val rg = (row1.findViewById<View>(R.id.radioGroup1) as RadioGroup)
                    rg.clearCheck()
                }
                // move the scroll view up to the top of the radio traits
                sv = binding.scroll03
                sv.scrollTo(0, 0)
            }
        } catch (e: Exception) {
            //	something failed so log it
            Log.i("in clear button", " in catch of try clearing rating, real and radio groups ")
        }
        // make the alert button normal and disabled
        btn = binding.buttonPanelTop.showAlertButton
        btn.isEnabled = false
        //	make the scan eid button red
        btn = binding.buttonPanelTop.scanEIDButton
        btn.isEnabled = true
    }

    fun tableExists(table: String): Boolean {
        try {
            dbh.exec("select * from $table")
            return true
        } catch (e: SQLiteException) {
            return false
        }
    }

    private fun showAlert() {
        // Display alerts here
        val builder = AlertDialog.Builder(this)
        builder.setMessage(alert_text)
            .setTitle(R.string.alert_warning)
        builder.setPositiveButton(R.string.ok) { dialog, idx ->
            // User clicked OK button
        }
        val dialog = builder.create()
        dialog.show()
    }

    fun notImplemented(v: View?) {
        // Display alerts here
        val builder = AlertDialog.Builder(this)
        builder.setMessage("This is not yet implemented.")
            .setTitle(R.string.alert_warning)
        builder.setPositiveButton(R.string.ok) { dialog, idx ->
            // User clicked OK button
//                finish();
        }
        val dialog = builder.create()
        dialog.show()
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

    public override fun onDestroy() {
        super.onDestroy()
        dbh.close()
    }

    companion object {
        private const val REQUEST_CODE_SELECT_ANIMAL = 200
    }
}