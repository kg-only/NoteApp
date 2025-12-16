package com.example.noteapp.platform

import com.example.noteapp.database.alarms.Database
import com.example.noteapp.database.getAlarmDatabase
import com.example.noteapp.repository.alarm.AlarmScheduler
import com.example.noteapp.service.IosAlarmScheduler
import org.koin.dsl.module

actual fun platformModule() = module {
    single<AlarmScheduler> { IosAlarmScheduler() }
    single<Database> { getAlarmDatabase() }
    single { get<Database>().AlarmsDao() }
    single { get<Database>().CharactersDao() }
    single { get<Database>().InfoDao() }
}