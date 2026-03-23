package com.weyr_associates.animaltrakkerfarmmobile.app.animal.alert

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.core.widget.addTextChangedListener
import androidx.lifecycle.lifecycleScope
import com.weyr_associates.animaltrakkerfarmmobile.R
import com.weyr_associates.animaltrakkerfarmmobile.app.animal.action.alert.AddAlertAction
import com.weyr_associates.animaltrakkerfarmmobile.app.core.android.lifecycle.collectLatestOnStart
import com.weyr_associates.animaltrakkerfarmmobile.app.core.widget.TopButtonBar
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.AnimalRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.repository.database.DefaultSettingsRepositoryImpl
import com.weyr_associates.animaltrakkerfarmmobile.app.settings.ActiveDefaultSettings
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseManager
import com.weyr_associates.animaltrakkerfarmmobile.databinding.ActivityAddAnimalAlertBinding
import com.weyr_associates.animaltrakkerfarmmobile.model.EntityId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.util.UUID

class AddAnimalAlertActivity : AppCompatActivity() {

    //This activity is super simple, so we are not
    //bothering with a view model here.

    companion object {
        fun newIntentToAddForAnimal(context: Context, animalId: EntityId, animalName: String) =
            Intent(context, AddAnimalAlertActivity::class.java).apply {
                action = AddAnimalAlert.ACTION_ADD_ALERT_FOR_ANIMAL
                putExtra(AddAnimalAlert.EXTRA_ANIMAL_ID, animalId)
                putExtra(AddAnimalAlert.EXTRA_ANIMAL_NAME, animalName)
            }

        fun newIntentToConfigure(context: Context) =
            Intent(context, AddAnimalAlertActivity::class.java).apply {
                action = AddAnimalAlert.ACTION_NEW_CONFIGURATION
            }

        fun newIntentEditConfiguration(context: Context, actionId: UUID, configuration: AddAlertAction.Configuration) =
            Intent(context, AddAnimalAlertActivity::class.java).apply {
                action = AddAnimalAlert.ACTION_EDIT_CONFIGURATION
                putExtra(AddAnimalAlert.EXTRA_EDIT_ACTION_ID, actionId)
                putExtra(AddAnimalAlert.EXTRA_ALERT_CONFIGURATION, configuration)
            }
    }

    private val binding by lazy {
        ActivityAddAnimalAlertBinding.inflate(layoutInflater)
    }

    private val animalIdExtra: EntityId by lazy {
        requireNotNull(intent).getParcelableExtra<EntityId>(AddAnimalAlert.EXTRA_ANIMAL_ID)
            ?: throw IllegalArgumentException("No animal id specified.")
    }

    private val animalNameExtra by lazy {
        requireNotNull(intent).getStringExtra(AddAnimalAlert.EXTRA_ANIMAL_NAME)
    }

    private val actionIdExtra by lazy {
        requireNotNull(intent).getSerializableExtra(AddAnimalAlert.EXTRA_EDIT_ACTION_ID) as UUID
    }

    private val alertConfigurationExtra by lazy {
        requireNotNull(intent).getParcelableExtra<AddAlertAction.Configuration>(
            AddAnimalAlert.EXTRA_ALERT_CONFIGURATION
        )
    }

    private val alertText = MutableStateFlow("")
    private val isUpdatingDatabase = MutableStateFlow(false)

    private val canUpdateDatabase = combine(alertText, isUpdatingDatabase) { alertText, isUpdatingDatabase ->
        alertText.isNotBlank() && !isUpdatingDatabase
    }

    private val canSaveConfiguration = alertText.map {
        it.isNotBlank() && (intent.action == AddAnimalAlert.ACTION_NEW_CONFIGURATION ||
            intent.action == AddAnimalAlert.ACTION_EDIT_CONFIGURATION)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        if (savedInstanceState == null) {
            binding.inputAnimalAlert.requestFocus()
        }
        title = when (intent.action) {
            AddAnimalAlert.ACTION_ADD_ALERT_FOR_ANIMAL -> "$title - $animalNameExtra"
            else -> getString(R.string.title_configure_animal_alert)
        }
        binding.buttonPanelTop.show(TopButtonBar.UI_ACTION_UPDATE_DATABASE)
        binding.buttonPanelTop.mainActionButton.setOnClickListener { updateDatabase() }
        binding.buttonPanelTop.isVisible = intent.action == AddAnimalAlert.ACTION_ADD_ALERT_FOR_ANIMAL
        binding.inputAnimalAlert.addTextChangedListener { alertText.value = it.toString() }
        binding.groupConfigurationControls.isVisible = intent.action == AddAnimalAlert.ACTION_NEW_CONFIGURATION ||
                intent.action == AddAnimalAlert.ACTION_EDIT_CONFIGURATION
        binding.buttonConfigureAlert.setOnClickListener { saveConfiguration() }
        if (intent.action == AddAnimalAlert.ACTION_EDIT_CONFIGURATION) {
            binding.inputAnimalAlert.setText(alertConfigurationExtra?.alertText ?: "")
            binding.inputAnimalAlert.setSelection(binding.inputAnimalAlert.text.length)
            binding.checkboxAutoSelectAlert.isChecked = alertConfigurationExtra?.shouldAutomaticallyAdd ?: false
        }
        collectLatestOnStart(canUpdateDatabase) { binding.buttonPanelTop.mainActionButton.isEnabled = it }
        collectLatestOnStart(canSaveConfiguration) { binding.buttonConfigureAlert.isEnabled = it }
    }

    private fun updateDatabase() {
        lifecycleScope.launch {
            isUpdatingDatabase.value = true
            try {
                DatabaseManager.getInstance(this@AddAnimalAlertActivity)
                    .createDatabaseHandler().use { databaseHandler ->
                        val defaultSettingsRepo = DefaultSettingsRepositoryImpl(
                            databaseHandler, ActiveDefaultSettings.from(this@AddAnimalAlertActivity)
                        )
                        AnimalRepositoryImpl(databaseHandler, defaultSettingsRepo).run {
                            addAlertForAnimal(
                                animalIdExtra,
                                binding.inputAnimalAlert.text.toString().trim(),
                                LocalDateTime.now())
                        }
                    }
                setResult(
                    RESULT_OK,
                    Intent().apply {
                        putExtra(
                            AddAnimalAlert.EXTRA_ANIMAL_ID,
                            animalIdExtra
                        )
                    }
                )
                finish()
            } catch(_: Exception) {
                Toast.makeText(
                    this@AddAnimalAlertActivity,
                    R.string.text_add_animal_alert_failed,
                    Toast.LENGTH_SHORT
                ).show()
            } finally {
                isUpdatingDatabase.value = false
            }
        }
    }

    private fun saveConfiguration() {
        when (intent.action) {
            AddAnimalAlert.ACTION_NEW_CONFIGURATION -> {
                setResult(
                    RESULT_OK,
                    Intent().putExtra(
                        AddAnimalAlert.EXTRA_ALERT_CONFIGURATION,
                        AddAlertAction.Configuration(
                            alertText = alertText.value,
                            shouldAutomaticallyAdd = binding.checkboxAutoSelectAlert.isChecked
                        )
                    )
                )
            }
            AddAnimalAlert.ACTION_EDIT_CONFIGURATION -> {
                setResult(
                    RESULT_OK,
                    Intent().apply {
                        putExtra(
                            AddAnimalAlert.EXTRA_EDIT_ACTION_ID,
                            actionIdExtra
                        )
                        putExtra(
                            AddAnimalAlert.EXTRA_ALERT_CONFIGURATION,
                            AddAlertAction.Configuration(
                                alertText = alertText.value,
                                shouldAutomaticallyAdd = binding.checkboxAutoSelectAlert.isChecked
                            )
                        )
                    }
                )
            }
        }
        finish()
    }
}
