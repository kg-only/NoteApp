package com.example.noteapp.database.alarms

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.noteapp.database.DatabaseConstructor
import com.example.noteapp.database.characters.CharactersDao
import com.example.noteapp.database.characters.InfoDao
import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.domain.Character
import com.example.noteapp.domain.Info

@Database(
	entities = [AlarmModel::class, Character::class, Info::class],
	version = 2
)
@TypeConverters(Converters::class)
@ConstructedBy(DatabaseConstructor::class)
abstract class Database : RoomDatabase() {
	abstract fun AlarmsDao(): AlarmsDao
	abstract fun CharactersDao(): CharactersDao
	abstract fun InfoDao(): InfoDao
}