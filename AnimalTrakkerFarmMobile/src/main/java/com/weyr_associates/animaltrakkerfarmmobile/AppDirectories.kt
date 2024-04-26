package com.weyr_associates.animaltrakkerfarmmobile

import android.content.Context
import android.os.Environment
import java.io.File

object AppDirectories {

    private const val DIR_NAME_ROOT = "AnimalTrakker"
    private const val DIR_NAME_DATABASES = "Databases"
    private const val DIR_NAME_BACKUPS = "Backups"
    private const val DIR_NAME_PRINTER = "Printer"
    private const val DIR_NAME_BARCODES = "Barcodes"
    private const val DIR_NAME_BAA_TAGS = "BAA-TAGS"
    private const val DIR_NAME_RAW_BAA_TAGS = "BAA-TAGS-RAW"
    private const val DIR_NAME_RACE_TAGS = "RACE-TAGS"
    private const val DIR_NAME_EID_TAGS = "EID-TAGS"

    @JvmStatic
    fun ensureAppDirectoriesExist(context: Context): Boolean {
        return listOf(
            rootDirectory(context),
            databasesDirectory(context),
            databaseBackupsDirectory(context),
            printerDirectory(context),
            barcodesDirectory(context),
            baaTagsDirectory(context),
            rawBaaTagsDirectory(context),
            raceTagsDirectory(context),
            eidTagsDirectory(context),
        ).map { file ->
            file.exists() || file.mkdirs()
        }.all { it } //we don't just do 'all' so we attempt to create each directory.
    }

    @JvmStatic
    fun rootDirectory(@Suppress("UNUSED_PARAMETER") context: Context): File {
        return Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
            .childAt(DIR_NAME_ROOT)
    }

    @JvmStatic
    fun databasesDirectory(context: Context): File {
        return rootDirectory(context)
            .childAt(DIR_NAME_DATABASES)
    }

    @JvmStatic
    fun databaseBackupsDirectory(context: Context): File {
        return databasesDirectory(context)
            .childAt(DIR_NAME_BACKUPS)
    }

    @JvmStatic
    fun printerDirectory(context: Context): File {
        return rootDirectory(context)
            .childAt(DIR_NAME_PRINTER)
    }

    @JvmStatic
    fun barcodesDirectory(context: Context): File {
        return rootDirectory(context)
            .childAt(DIR_NAME_BARCODES)
    }

    @JvmStatic
    fun baaTagsDirectory(context: Context): File {
        return rootDirectory(context)
            .childAt(DIR_NAME_BAA_TAGS)
    }

    @JvmStatic
    fun rawBaaTagsDirectory(context: Context): File {
        return rootDirectory(context)
            .childAt(DIR_NAME_RAW_BAA_TAGS)
    }

    @JvmStatic
    fun raceTagsDirectory(context: Context): File {
        return rootDirectory(context)
            .childAt(DIR_NAME_RACE_TAGS)
    }

    @JvmStatic
    fun eidTagsDirectory(context: Context): File {
        return rootDirectory(context)
            .childAt(DIR_NAME_EID_TAGS)
    }

    private fun File.childAt(path: String): File {
        return File(this, path)
    }
}
