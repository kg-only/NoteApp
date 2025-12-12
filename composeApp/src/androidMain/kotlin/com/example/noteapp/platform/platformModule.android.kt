package com.example.noteapp.platform

import com.example.noteapp.database.AlarmsDatabase
import com.example.noteapp.database.getAlarmDatabase
import com.example.noteapp.repository.alarm.AlarmScheduler
import com.example.noteapp.service.AndroidAlarmScheduler
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

actual fun platformModule() = module {
	single<AlarmScheduler> { AndroidAlarmScheduler(androidContext()) }
	single<AlarmsDatabase> { getAlarmDatabase(androidContext()) }
	single { get<AlarmsDatabase>().AlarmsDao() }
}