package com.example.noteapp.database

import android.content.Context
import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.noteapp.database.Constants.DATABASE_NAME

fun getAlarmDatabase(context: Context): AlarmsDatabase {
	val dbFile = context.getDatabasePath(DATABASE_NAME)
	return Room.databaseBuilder<AlarmsDatabase>(
		context = context.applicationContext,
		name = dbFile.absolutePath
	)
		.setDriver(BundledSQLiteDriver())
		.build()
}