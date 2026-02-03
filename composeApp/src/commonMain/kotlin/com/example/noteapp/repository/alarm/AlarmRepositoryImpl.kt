package com.example.noteapp.repository.alarm

import com.example.noteapp.database.alarms.AlarmsDao
import com.example.noteapp.domain.AlarmModel
import kotlinx.coroutines.flow.firstOrNull

class AlarmRepositoryImpl(private val scheduler: AlarmScheduler, private val dao: AlarmsDao) :
    AlarmRepository {

    private var alarm: AlarmModel? = null

    override fun getAllAlarms() = dao.getAll()
    override suspend fun addAlarm(alarmModel: AlarmModel) {
        println("### ddd1")

        dao.insert(alarmModel)
        println("### ddd2")
        scheduler.schedule(alarmModel)
        println("### ddd3")
    }

    override suspend fun updateAlarm(alarmModel: AlarmModel) {
        dao.updateAlarm(alarmModel)
        scheduler.schedule(alarmModel)
    }

    override suspend fun setNextAlarm(alarmId: Int) {
        val alarm = dao.getById(alarmId) ?: return
        val allDates = alarm.dates.toMutableList()
        allDates.removeFirstOrNull() ?: return

        val alarmToReplace = alarm.copy(
            dates = allDates.toSet(),
            isActive = allDates.isNotEmpty()
        )
        updateAlarm(alarmToReplace)
    }

    override suspend fun getAlarmById(alarmId: Int) = dao.getById(alarmId)

    override suspend fun removeAlarm(alarmId: Int) {
        dao.deleteById(alarmId)
        scheduler.cancel(alarmId)
    }

    override suspend fun deleteAll() {
        dao.getAll().firstOrNull()?.let { alarms ->
            alarms.forEach { scheduler.cancel(it.id) }
        }
        dao.deleteAll()
        dao.resetAutoIncrement()
    }

    override suspend fun updateAlarmActivity(alarm: AlarmModel) {
        dao.updateAlarm(alarm)
        if (alarm.isActive) scheduler.schedule(alarm)
        else scheduler.cancel(alarm.id)
    }

    override fun saveAlarm(alarm: AlarmModel) {
        this.alarm = alarm
    }

    override fun getSavedAlarm(): AlarmModel? {
        val data = alarm
        alarm = null
        return data
    }
}