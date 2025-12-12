package com.example.noteapp.presentation.alarm

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.repository.alarm.AlarmRepository
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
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
			is AlarmIntent.AddAlarm -> addAlarm()
			is AlarmIntent.RemoveAlarm -> removeAlarm(intent.id)
			is AlarmIntent.UpdateAlarmActivity -> updateAlarmActivity(intent.alarmId)
			is AlarmIntent.UpdateBottomSheet -> updateState { it.copy(showSheet = intent.show) }
			AlarmIntent.DeleteAllAlarms -> deleteAllAlarms()
		}
	}
	
	
	private fun collectAlarms() = launchWithoutLoading {
		repository.getAllAlarms().collect { alarms ->
			println("### alarms $alarms")
			updateState { it.copy(alarmModels = alarms) }
		}
	}
	
	@OptIn(ExperimentalTime::class)
	private fun addAlarm() = launchWithoutLoading {
		val now = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
		val newDate = LocalDateTime(
			hour = now.hour,
			month = now.month,
			minute = now.minute,
			year = now.year,
			day = now.day,
			second = now.second + 10,
			nanosecond = now.nanosecond,
		)
		val alarmId = stateValue.alarmModels.lastOrNull()?.id ?: 0
		val alarmModel = AlarmModel(
			date = newDate,
			description = "бип бип $alarmId",
			isActive = true
		)
		repository.addAlarm(alarmModel)
	}
	
	private fun updateAlarmActivity(alarmId: Int) = launchWithoutLoading {
		val alarm = stateValue.alarmModels.find { it.id == alarmId } ?: return@launchWithoutLoading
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