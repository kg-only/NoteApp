package com.example.noteapp.repository.alarm

import com.example.noteapp.database.AlarmsDao
import com.example.noteapp.domain.AlarmModel
import kotlinx.coroutines.flow.firstOrNull

class AlarmRepositoryImpl(private val scheduler: AlarmScheduler, private val dao: AlarmsDao) :
	AlarmRepository {
	
	override fun getAllAlarms() = dao.getAll()
	override suspend fun addAlarm(alarmModel: AlarmModel) {
		println("### alarm $alarmModel")
		dao.insert(alarmModel)
		scheduler.schedule(alarmModel)
	}
	
	override suspend fun removeAlarm(alarmId: Int) {
		dao.deleteById(alarmId)
		scheduler.cancel(alarmId)
	}
	
	override suspend fun deleteAll() {
		dao.getAll().firstOrNull()?.let { alarms ->
			alarms.forEach { scheduler.cancel(it.id) }
		}
		dao.deleteAll()
	}
	
	override suspend fun updateAlarmActivity(alarm: AlarmModel) {
		dao.updateAlarm(alarm)
		if (alarm.isActive) scheduler.schedule(alarm)
		else scheduler.cancel(alarm.id)
	}
}