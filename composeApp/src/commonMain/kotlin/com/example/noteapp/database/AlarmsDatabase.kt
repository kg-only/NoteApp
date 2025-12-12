package com.example.noteapp.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.noteapp.domain.AlarmModel

@Database(
	entities = [AlarmModel::class],
	version = 1
)
@TypeConverters(Converters::class)
abstract class AlarmsDatabase : RoomDatabase() {
	abstract fun AlarmsDao(): AlarmsDao
}