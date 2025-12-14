package com.example.noteapp.presentation.alarm

import com.example.noteapp.domain.AlarmModel


sealed class AlarmIntent {
	data object DeleteAllAlarms : AlarmIntent()
	data class RemoveAlarm(val id: Int) : AlarmIntent()
	data class UpdateAlarmActivity(val alarmId: Int) : AlarmIntent()
	data class OnSaveLocalAlarm(val alarm: AlarmModel) : AlarmIntent()
}
