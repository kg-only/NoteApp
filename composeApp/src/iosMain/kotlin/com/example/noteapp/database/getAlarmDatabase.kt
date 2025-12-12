package com.example.noteapp.database

import androidx.room.Room
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import com.example.noteapp.database.Constants.DATABASE_NAME
import platform.Foundation.NSHomeDirectory

fun getAlarmDatabase(): AlarmsDatabase {
	val dbFile = NSHomeDirectory() + "/$DATABASE_NAME"
	return Room.databaseBuilder<AlarmsDatabase>(
		name = dbFile,
		factory = { AlarmsDatabase::class.instantiateImpl() }
	)
		.setDriver(BundledSQLiteDriver())
		.build()
}