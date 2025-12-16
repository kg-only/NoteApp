package com.example.noteapp.platform

import com.example.noteapp.database.alarms.Database
import com.example.noteapp.database.getAlarmDatabase
import com.example.noteapp.repository.alarm.AlarmScheduler
import com.example.noteapp.service.AndroidAlarmScheduler
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual fun platformModule() = module {
	single<AlarmScheduler> { AndroidAlarmScheduler(androidContext()) }
	single<Database> { getAlarmDatabase(androidContext()) }
	single { get<Database>().AlarmsDao() }
	single { get<Database>().CharactersDao() }
	single { get<Database>().InfoDao() }
}