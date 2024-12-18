package com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system

import android.content.Context
import android.net.Uri
import com.weyr_associates.animaltrakkerfarmmobile.app.core.Result
import com.weyr_associates.animaltrakkerfarmmobile.app.core.versionName
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseBackupError.SourceDatabaseFileNotFound
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseBackupError.UnableToWriteBackupDatabaseFile
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseLoadError.LoadedDatabaseFailedQueryCheck
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseLoadError.UnableToReadFromDatabaseSourceFile
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseLoadError.UnableToWriteLoadedDatabaseFile
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseValidityCheckResult.DatabaseCheckFailed
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseValidityCheckResult.DatabaseCheckPassed
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseValidityCheckResult.DatabaseNotLoaded
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseValidityCheckResult.DatabaseVersionPatchRecommended
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.database.system.DatabaseValidityCheckResult.DatabaseVersionUnsupported
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.files.AppDirectories
import com.weyr_associates.animaltrakkerfarmmobile.app.storage.files.Files
import com.weyr_associates.animaltrakkerfarmmobile.database.AnimalTable
import com.weyr_associates.animaltrakkerfarmmobile.database.Sql
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.InputStream
import java.time.LocalDateTime

sealed interface DatabaseLoadError {
    data object UnableToReadFromDatabaseSourceFile : DatabaseLoadError
    data object UnableToWriteLoadedDatabaseFile : DatabaseLoadError
    data object LoadedDatabaseFailedQueryCheck : DatabaseLoadError
}

sealed interface DatabaseBackupError {
    data object SourceDatabaseFileNotFound : DatabaseBackupError
    data object UnableToWriteBackupDatabaseFile : DatabaseBackupError
}

sealed interface DatabaseValidityCheckResult {
    data object DatabaseCheckPassed : DatabaseValidityCheckResult
    data object DatabaseNotLoaded : DatabaseValidityCheckResult
    data class DatabaseCheckFailed(
        val failureMessage: String
    ) : DatabaseValidityCheckResult
    data class DatabaseVersionUnsupported(
        val databaseVersionString: String,
        val supportedDatabaseVersion: DatabaseVersion
    ) : DatabaseValidityCheckResult
    data class DatabaseVersionPatchRecommended(
        val databaseVersionString: String,
        val supportedDatabaseVersion: DatabaseVersion
    ) : DatabaseValidityCheckResult
}

class DatabaseManager(context: Context) {

    companion object {
        @JvmStatic
        fun getInstance(context: Context): DatabaseManager {
            if (INSTANCE == null) {
                synchronized(INSTANCE_LOCK) {
                    if (INSTANCE == null) {
                        INSTANCE = DatabaseManager(context)
                    }
                }
            }
            return requireNotNull(INSTANCE)
        }

        const val PREFS_NAME_DATABASE_MANAGEMENT = "DATABASE_MANAGEMENT"
        const val PREFS_KEY_LAST_APP_VERSION_SEEN = "PREFS_KEY_LAST_APP_VERSION_SEEN"
        const val PREFS_KEY_LAST_SELECTED_DATABASE_URI = "LAST_SELECTED_DATABASE_URI"
        const val PREFS_KEY_CONTINUED_ON_DIFFERENT_DB_PATCH_VERSION = "PREFS_KEY_CONTINUED_ON_DIFFERENT_DB_PATCH_VERSION"

        private var INSTANCE: DatabaseManager? = null
        private val INSTANCE_LOCK = Any()

        private const val FILE_NAME_ATRKKR_SEED_DATABASE = "AnimalTrakker_V5.4.2_Seed_Database.sqlite"

        private const val FILE_NAME_ATRKKR_WORKING_DATABASE = "animaltrakker_db.sqlite"
        private const val FILE_NAME_ATRKKR_WORKING_DATABASE_JOURNAL = "$FILE_NAME_ATRKKR_WORKING_DATABASE-journal"

        private const val REQUIRED_MAJOR_VERSION = 5
        private const val REQUIRED_MINOR_VERSION = 4
        private const val SUGGESTED_PATCH_VERSION = 2

        private val SUPPORTED_DATABASE_VERSION by lazy {
            DatabaseVersion(
                major = REQUIRED_MAJOR_VERSION,
                minor = REQUIRED_MINOR_VERSION,
                patch = SUGGESTED_PATCH_VERSION
            )
        }
    }

    private val appContext = context.applicationContext

    private val sharedPreferences by lazy {
        appContext.getSharedPreferences(PREFS_NAME_DATABASE_MANAGEMENT, Context.MODE_PRIVATE)
    }

    private val databaseFile: File get() = appContext.getDatabasePath(
        FILE_NAME_ATRKKR_WORKING_DATABASE
    )

    init {
        if (isLastAppVersionSeenSameAsCurrentAppVersion()) {
            resetDBPatchVersionDifferenceContinuanceTracking()
        }
        updateLastSeenAppVersion()
    }

    fun checkDatabaseValidity(): DatabaseValidityCheckResult {
        if (!isDatabaseFilePresent()) {
            return DatabaseNotLoaded
        }
        if (!isDatabasePresent()) {
            return DatabaseCheckFailed(
                "Unable to execute basic queries against database."
            )
        }
        val databaseVersionString = createDatabaseHandler().use { dbh ->
            dbh.queryAnimalTrakkerDBVersion()
        }
        val databaseVersion = DatabaseVersion.fromString(databaseVersionString)
            ?: return DatabaseCheckFailed("Database version is invalid: \"${databaseVersionString}\"")
        if (databaseVersion.major != REQUIRED_MAJOR_VERSION ||
            databaseVersion.minor != REQUIRED_MINOR_VERSION) {
            return DatabaseVersionUnsupported(
                databaseVersionString,
                SUPPORTED_DATABASE_VERSION
            )
        }
        if (databaseVersion.patch != SUGGESTED_PATCH_VERSION) {
            return DatabaseVersionPatchRecommended(
                databaseVersionString,
                SUPPORTED_DATABASE_VERSION
            )
        }
        return DatabaseCheckPassed
    }

    fun isDatabasePresent(): Boolean {
        createDatabaseHandler().use { dbh ->
            try {
                dbh.readableDatabase.rawQuery(Sql.DB_PRESENCE_CHECK_SQL, arrayOf()).use { cursor ->
                    return cursor.moveToFirst()
                }
            } catch (ex: Exception) {
                return false
            }
        }
    }

    fun isDatabaseFilePresent(): Boolean {
        return databaseFile.exists()
    }

    fun createDatabaseHandler(): DatabaseHandler {
        return DatabaseHandler.create(appContext, FILE_NAME_ATRKKR_WORKING_DATABASE)
    }

    suspend fun loadSeedDatabase(): Result<Long, DatabaseLoadError> {
        return withContext(Dispatchers.IO) {
            try {
                appContext.assets.open(FILE_NAME_ATRKKR_SEED_DATABASE).use { inputStream ->
                    loadDatabaseFromInputStream(inputStream)
                }
            } catch(ex: Exception) {
                Result.Failure(UnableToReadFromDatabaseSourceFile)
            }
        }
    }

    suspend fun loadDatabaseFromUri(uri: Uri): Result<Long, DatabaseLoadError> {
        return withContext(Dispatchers.IO) {
            try {
                appContext.contentResolver.openInputStream(uri)?.use { inputStream ->
                    loadDatabaseFromInputStream(inputStream)
                } ?: Result.Failure(UnableToReadFromDatabaseSourceFile)
            } catch (ex: Exception) {
                return@withContext Result.Failure(UnableToReadFromDatabaseSourceFile)
            }
        }
    }

    suspend fun backupDatabaseToDocuments(): Result<File, DatabaseBackupError> {
        return withContext(Dispatchers.IO) {
            if (!databaseFile.exists()) {
                return@withContext Result.Failure(SourceDatabaseFileNotFound)
            }
            val dstFile = AppDirectories.databaseBackupsDirectory(appContext)
                .childAt(getDatabaseBackupFileName())
            try {
                databaseFile.copyTo(dstFile, overwrite = true)
                return@withContext Result.Success(dstFile)
            } catch(ex: Exception) {
                return@withContext Result.Failure(
                    when (ex) {
                        is NoSuchFileException -> SourceDatabaseFileNotFound
                        else -> UnableToWriteBackupDatabaseFile
                    }
                )
            }
        }
    }

    private fun loadDatabaseFromInputStream(inputStream: InputStream): Result<Long, DatabaseLoadError> {
        try {
            databaseFile.outputStream().use { outputStream ->
                inputStream.copyTo(outputStream)
            }
        } catch (ex: Exception) {
            return Result.Failure(UnableToWriteLoadedDatabaseFile)
        }
        try {
            createDatabaseHandler().use { databaseHandler ->
                databaseHandler.readableDatabase.rawQuery(
                    AnimalTable.Sql.QUERY_COUNT_ALL_ANIMALS,
                    emptyArray()
                ).use { cursor ->
                    if (!cursor.moveToFirst()) {
                        return Result.Failure(LoadedDatabaseFailedQueryCheck)
                    }
                    resetDBPatchVersionDifferenceContinuanceTracking()
                    return Result.Success(cursor.getLong(0))
                }
            }
        } catch (ex: Exception) {
            return Result.Failure(LoadedDatabaseFailedQueryCheck)
        }
    }

    private fun isLastAppVersionSeenSameAsCurrentAppVersion(): Boolean {
        val currentAppVersion = appContext.versionName
        val lastAppVersionSeen = sharedPreferences.getString(
            PREFS_KEY_LAST_APP_VERSION_SEEN, null
        )
        return currentAppVersion == lastAppVersionSeen
    }

    private fun updateLastSeenAppVersion() {
        sharedPreferences.edit()
            .putString(PREFS_KEY_LAST_APP_VERSION_SEEN, appContext.versionName)
            .apply()
    }

    private fun resetDBPatchVersionDifferenceContinuanceTracking() {
        sharedPreferences.edit()
            .putBoolean(PREFS_KEY_CONTINUED_ON_DIFFERENT_DB_PATCH_VERSION, false)
            .apply()
    }

    private fun getDatabaseBackupFileName(): String {
        val appVersion = appContext.versionName
        val timeStamp = LocalDateTime.now().format(Files.TIME_STAMP_FORMAT_IN_FILE_NAME)
        return buildString {
            append(timeStamp)
            append("_VER_${appVersion}.sqlite")
        }
    }

    private fun File.childAt(path: String): File {
        return File(this, path)
    }
}
