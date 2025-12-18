package com.example.noteapp.presentation.alarm

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.repository.alarm.AlarmRepository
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
		val alarm = stateValue.alarmModels.find { it.id == alarmId } ?: return@launchWithoutLoading
		if (alarm.dates.isEmpty()) return@launchWithoutLoading
		//показать ошибку что нужно выбрать новые даты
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