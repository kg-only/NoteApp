package com.example.noteapp.platform

import com.example.noteapp.database.AlarmsDatabase
import com.example.noteapp.database.getAlarmDatabase
import com.example.noteapp.repository.alarm.AlarmScheduler
import com.example.noteapp.service.IosAlarmScheduler
import org.koin.dsl.module

actual fun platformModule() = module {
	single<AlarmScheduler> { IosAlarmScheduler() }
	single<AlarmsDatabase> { getAlarmDatabase() }
	single { get<AlarmsDatabase>().AlarmsDao() }
}