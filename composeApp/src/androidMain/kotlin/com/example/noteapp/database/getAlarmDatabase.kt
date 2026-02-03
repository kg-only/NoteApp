package com.example.noteapp.database

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.noteapp.database.Constants.DATABASE_NAME
import com.example.noteapp.database.alarms.Database

fun getAlarmDatabase(context: Context): Database {
	val dbFile = context.getDatabasePath(DATABASE_NAME)
	return Room.databaseBuilder<Database>(
        context = context.applicationContext,
        name = dbFile.absolutePath
    )
        .setDriver(BundledSQLiteDriver())
        .fallbackToDestructiveMigration(true)
		.build()
}