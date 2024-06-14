package com.weyr_associates.animaltrakkerfarmmobile

import android.content.ComponentName
import android.content.Intent
import android.content.ServiceConnection
import android.database.Cursor
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Message
import android.os.Messenger
import android.os.RemoteException
import android.preference.PreferenceManager
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.weyr_associates.animaltrakkerfarmmobile.app.core.select.ItemSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.laboratorySelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.tissueSampleContainerTypeSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.tissueSampleTypeSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.app.select.tissueTestSelectionPresenter
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityTissueSampleBinding
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderService
import com.weyr_associates.animaltrakkerfarmmobile.eid.EIDReaderStatePresenter
import com.weyr_associates.animaltrakkerfarmmobile.model.Laboratory
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleContainerType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueSampleType
import com.weyr_associates.animaltrakkerfarmmobile.model.TissueTest

class TissueSampleActivity : AppCompatActivity() {

    //todo can be deleted if we get rid of autoprint like we are talking about
    private var AutoPrint = false
    private var ReadyToPrint = false
    private var SoundnessSummary = false
    private var LabelText: String? = ""
    private var TrichTag = "Unknown"
    //todo pull this from the defaults as it changes every year.
    private var TrichTagColor = "White"
    private var ThirdTag: String = "Unknown"
    private var ThirdTagColor: String = "Unknown"
    private var ThirdTagType: String = "Farm"
    private lateinit var cursor4: Cursor
    private lateinit var crsr4: Any
    private lateinit var cmd: String
    private lateinit var EID: String
    private lateinit var LastEID: String
    private lateinit var LastBAA: String
    private lateinit var summary_data: String
    private var thisanimal_id: Int = 0
    private lateinit var dbh: DatabaseHandler
    private val BAA = ""
    private var mService: Messenger? = null
    private var mIsBound: Boolean = false
    private var mIsBAABound: Boolean = false
    private var mBaaCodeService: Messenger? = null
    private var mIsScaleBound: Boolean = false
    private var mScaleService: Messenger? = null
    private var current_sample_type_id: Int = 0
    private var sample_type_location: Int = 0
    private var lab_location: Int = 0
    private var current_test_id: Int = 0
    private var current_container_id: Int = 0
    private var current_container_type_id: Int = 0
    private lateinit var current_container_serial_number: String
    private lateinit var current_container_expiration: String
    private var id_animaltissuesampletakenid: Int = 0
    private var current_lab_name_id: Int = 0

    private var tissue_sample_lab_accession_id: String? = null
    private var tissue_test_results: String? = null
    private var tissue_test_results_date: String? = null
    private var tissue_test_results_time: String? = null
    private var id_tissue_test_results_id_animalexternalfileid: Int = 0
    private var mytoday: String? = null
    private var mytime: String? = null
    private lateinit var cursor: Cursor
    private lateinit var crsr: Any
    private var created: String? = null
    private var modified: String? = null

    private val mMessenger: Messenger = Messenger(IncomingHandler())

    private val bluetoothWatcher = BluetoothWatcher(this)

    private val binding: ActivityTissueSampleBinding by lazy {
        ActivityTissueSampleBinding.inflate(layoutInflater)
    }

    private lateinit var labNameSpinnerPresenter: ItemSelectionPresenter<Laboratory>
    private var selectedLab: Laboratory? = null

    private lateinit var sampleContainerTypeSpinnerPresenter: ItemSelectionPresenter<TissueSampleContainerType>
    private var selectedTissueSampleContainerType: TissueSampleContainerType? = null

    private lateinit var sampleTypeSpinnerPresenter: ItemSelectionPresenter<TissueSampleType>
    private var selectedTissueSampleType: TissueSampleType? = null

    private lateinit var sampleTestSpinnerPresenter: ItemSelectionPresenter<TissueTest>
    private var selectedTissueTest: TissueTest? = null

    private lateinit var eidReaderStatePresenter: EIDReaderStatePresenter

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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        LoadPreferences(true)
        sampleTypeSpinnerPresenter = tissueSampleTypeSelectionPresenter(
            binding.sampleTypeSpinner
        ) {
            selectedTissueSampleType = it
            sampleTypeSpinnerPresenter.displaySelectedItem(it)
        }

        sampleTestSpinnerPresenter = tissueTestSelectionPresenter(
            binding.sampleTestSpinner
        ) {
            selectedTissueTest = it
            sampleTestSpinnerPresenter.displaySelectedItem(it)
        }

        sampleContainerTypeSpinnerPresenter = tissueSampleContainerTypeSelectionPresenter(
            binding.sampleContainerTypeSpinner
        ) {
            selectedTissueSampleContainerType = it
            sampleContainerTypeSpinnerPresenter.displaySelectedItem(it)
        }

        labNameSpinnerPresenter = laboratorySelectionPresenter(
            binding.labNameSpinner
        ) {
            selectedLab = it
            labNameSpinnerPresenter.displaySelectedItem(it)
        }
    }

    override fun onResume() {
        super.onResume()
        bluetoothWatcher.startWatching()
    }

    public override fun onPause() {
        super.onPause()
        Log.i("Breeding", " OnPause")
        doUnbindService()
        doUnbindbaacodeService()
        bluetoothWatcher.stopWatching()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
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
        } else if (resultCode == RESULT_OK) {
            Log.i("MaleBreeding4", "zzz ")
        }
    }

    private fun CheckForPrint() {
        if (ReadyToPrint) {
            val print = Intent(this@TissueSampleActivity, StartMenu::class.java)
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

    private fun loadAnimalCarryOverFromMaleBreeding() {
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
    }

    private fun updateDatabaseCarryOverFromMaleBreeding() {
        var TV: TextView
        // todo get all data before checking for needs data
        Log.i("before checkbox", " getting ready to get tissue or not ")
        //	Go get which sample type was selected in the spinner
        //TODO: SpinnerUpdates - handle !!
        current_sample_type_id = selectedTissueSampleType?.id!!
        Log.i("Update Database ", "sample type position $current_sample_type_id")
        //	Go get which test was selected in the spinner
        //TODO: SpinnerUpdates - handle !!
        current_test_id = selectedTissueTest?.id!!
        Log.i("Update Database ", "sample test position $current_test_id")
        //	Go get which container was selected in the spinner
        //TODO: SpinnerUpdates - handle !!
        current_container_type_id = selectedTissueSampleContainerType?.id!!
        Log.i("Update Database ", "sample container type $current_container_type_id")
        // go get which lab was selected in the spinner
        //TODO: SpinnerUpdates - handle !!
        current_lab_name_id = selectedLab?.id!!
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
                binding.checkBoxTakeTissue.isChecked = true
                Log.i("MaleBreeding", " set to scan TSU ")
            } catch (e: RemoteException) {
                // In this case the service has crashed before we could even do anything with it
            }
        }
    }

    // use EID reader to look up an animal
    fun onEIDScanned(eid: String) {
        Log.i("in onEIDScanned ", "with eid of $eid")
        LastEID = eid
        //lookForAnimalByEID(eid)
    }

    // use BaaCode reader
    fun onBAAScanned(baacode: String) {
        // 	Display the BaaCode number
        val TV: TextView = binding.sampleContainerId
        TV.text = LastBAA
        Log.i("in gotBAA ", "with LastBAA of $LastBAA")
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
                    val bundle = msg.data
                    val eid = bundle.getString("info1")
                    // We have a good whole EID number
                    //TODO: Add format validation here.
                    if (eid != null) {
                        onEIDScanned(eid)
                    }
                }

                baacodeService.MSG_NEW_Baacode_FOUND -> {
                    val b4 = msg.data
                    LastBAA = b4.getString("info1") ?: ""
                    Log.i("MaleBreeding", "Got BaaCode.")
                    //				    We have a good baacode
                    onBAAScanned(LastBAA)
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
                    stopService(Intent(this@TissueSampleActivity, EIDReaderService::class.java))
                }

                baacodeService.MSG_THREAD_SUICIDE -> {
                    //				    Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindbaacodeService()
                    stopService(Intent(this@TissueSampleActivity, baacodeService::class.java))
                }

                scaleService.MSG_THREAD_SUICIDE -> {
                    //				Log.i("MaleBreeding", "Service informed Activity of Suicide.");
                    doUnbindScaleService()
                    stopService(Intent(this@TissueSampleActivity, scaleService::class.java))
                }

                else -> super.handleMessage(msg)
            }
        }
    }
}
