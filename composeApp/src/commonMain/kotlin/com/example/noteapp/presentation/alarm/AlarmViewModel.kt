package com.example.noteapp.presentation.alarm

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.repository.alarm.AlarmRepository
import kotlinx.datetime.DateTimeUnit
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

class AlarmViewModel(
    private val repository: AlarmRepository,
) : BaseViewModel<AlarmState>(AlarmState()) {

    init {
        collectAlarms()
    }

    override fun updateLoading(isLoading: Boolean) {
        updateState { it.copy(isLoading = isLoading) }
    }

    fun onIntent(intent: AlarmIntent) {
        when (intent) {
            is AlarmIntent.RemoveAlarm -> removeAlarm(intent.id)
            is AlarmIntent.UpdateAlarmActivity -> updateAlarmActivity(intent.alarmId)
            is AlarmIntent.OnSaveLocalAlarm -> repository.saveAlarm(intent.alarm)
            AlarmIntent.DeleteAllAlarms -> deleteAllAlarms()
        }
    }


    private fun collectAlarms() = launchWithoutLoading {
        repository.getAllAlarms().collect { alarms ->
            updateState { it.copy(alarmModels = alarms) }
        }
    }

    @OptIn(ExperimentalTime::class)
    private fun updateAlarmActivity(alarmId: Int) = launchWithoutLoading {
        var alarm = stateValue.alarmModels.find { it.id == alarmId } ?: return@launchWithoutLoading

        if (alarm.dates.isEmpty() && alarm.datesConst.size > 1) {
            //показать ошибку что нужно выбрать новые даты
            return@launchWithoutLoading
        }

        if (alarm.dates.isEmpty() && alarm.datesConst.size == 1) {
            val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
            val newDates = alarm.datesConst.map {
                val newDate = if (now > it) it.date.plus(1, DateTimeUnit.DAY) else it.date
                LocalDateTime(date = newDate, time = it.time)
            }

            alarm = alarm.copy(dates = newDates.toSet())
        }

        val updatedAlarm = alarm.copy(isActive = !alarm.isActive)
        repository.updateAlarmActivity(updatedAlarm)
    }

    private fun removeAlarm(alarmId: Int) = launchWithoutLoading {
        repository.removeAlarm(alarmId)
    }

    private fun deleteAllAlarms() = launchWithoutLoading {
        repository.deleteAll()
    }
}