package com.example.noteapp.repository.alarm

import com.example.noteapp.domain.AlarmModel
import kotlinx.coroutines.flow.Flow

interface AlarmRepository {

    fun getAllAlarms(): Flow<List<AlarmModel>>
    suspend fun addAlarm(alarmModel: AlarmModel)
    suspend fun updateAlarm(alarmModel: AlarmModel)
    suspend fun setNextAlarm(alarmId: Int)
    suspend fun getAlarmById(alarmId: Int): AlarmModel?
    suspend fun removeAlarm(alarmId: Int)
    suspend fun deleteAll()
    suspend fun updateAlarmActivity(alarm: AlarmModel)
    fun saveAlarm(alarm: AlarmModel)
    fun getSavedAlarm(): AlarmModel?
}