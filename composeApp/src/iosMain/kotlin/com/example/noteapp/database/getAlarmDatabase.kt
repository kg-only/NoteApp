package com.example.noteapp.database

import androidx.room.Room
import com.example.noteapp.database.Constants.DATABASE_NAME
import com.example.noteapp.database.alarms.Database
import kotlinx.cinterop.ExperimentalForeignApi
import platform.Foundation.NSFileManager
import platform.Foundation.NSDocumentDirectory
import platform.Foundation.NSUserDomainMask

fun getAlarmDatabase(): Database {
    val dbFilePath = directory() + "/$DATABASE_NAME"
    return Room.databaseBuilder<Database>(
        name = dbFilePath,
    )
        .setDriver(androidx.sqlite.driver.bundled.BundledSQLiteDriver())
        .fallbackToDestructiveMigration(true)
        .build()
}

@OptIn(ExperimentalForeignApi::class)
private fun directory(): String {
    val documentDirectory = NSFileManager.defaultManager.URLForDirectory(
        directory = NSDocumentDirectory,
        inDomain = NSUserDomainMask,
        appropriateForURL = null,
        create = false,
        error = null,
    )
    return requireNotNull(documentDirectory?.path)
}