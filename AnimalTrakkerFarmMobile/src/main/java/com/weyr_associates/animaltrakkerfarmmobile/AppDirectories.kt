package com.weyr_associates.animaltrakkerfarmmobile

import android.os.Environment
import java.io.File

object AppDirectories {

    private const val DIR_NAME_ROOT = "AnimalTrakker"
    private const val DIR_NAME_DATABASES = "Databases"
    private const val DIR_NAME_BACKUPS = "Backups"
    private const val DIR_NAME_PRINTER = "Printer"
    private const val DIR_NAME_BARCODE_SCANNER = "BarcodeScanner"
    private const val DIR_NAME_BARCODES = "Barcodes"
    private const val DIR_NAME_BAA_TAGS = "BAA-TAGS"
    private const val DIR_NAME_RAW_BAA_TAGS = "BAA-TAGS-RAW"
    private const val DIR_NAME_RACE_TAGS = "RACE-TAGS"
    private const val DIR_NAME_EID_TAGS = "EID-TAGS"

    @JvmStatic
    fun ensureAppDirectoriesExist(): Boolean {
        return listOf(
            rootDirectory,
            databasesDirectory,
            databaseBackupsDirectory,
            printerDirectory,
            barcodeScannerDirectory,
            barcodesDirectory,
            baaTagsDirectory,
            rawBaaTagsDirectory,
            raceTagsDirectory,
            eidTagsDirectory

        ).map { file ->
            file.exists() || file.mkdirs()
        }.all { it } //we don't just do 'all' so we attempt to create each directory.
    }

    @JvmStatic
    val rootDirectory: File by lazy {
        Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
            .childAt(DIR_NAME_ROOT)
    }

    @JvmStatic
    val databasesDirectory: File by lazy {
        rootDirectory.childAt(DIR_NAME_DATABASES)
    }

    @JvmStatic
    val databaseBackupsDirectory: File by lazy {
        databasesDirectory.childAt(DIR_NAME_BACKUPS)
    }

    @JvmStatic
    val printerDirectory: File by lazy {
        rootDirectory.childAt(DIR_NAME_PRINTER)
    }

    @JvmStatic
    val barcodeScannerDirectory: File by lazy {
        rootDirectory.childAt(DIR_NAME_BARCODE_SCANNER)
    }

    @JvmStatic
    val barcodesDirectory: File by lazy {
        barcodeScannerDirectory.childAt(DIR_NAME_BARCODES)
    }

    @JvmStatic
    val baaTagsDirectory: File by lazy {
        rootDirectory.childAt(DIR_NAME_BAA_TAGS)
    }

    @JvmStatic
    val rawBaaTagsDirectory: File by lazy {
        rootDirectory.childAt(DIR_NAME_RAW_BAA_TAGS)
    }

    @JvmStatic
    val raceTagsDirectory: File by lazy {
        rootDirectory.childAt(DIR_NAME_RACE_TAGS)
    }

    @JvmStatic
    val eidTagsDirectory: File by lazy {
        rootDirectory.childAt(DIR_NAME_EID_TAGS)
    }

    private fun File.childAt(path: String): File {
        return File(this, path)
    }
}
