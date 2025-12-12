package com.example.noteapp.presentation.alarm


sealed class AlarmIntent {
	data object AddAlarm : AlarmIntent()
	data class UpdateBottomSheet(val show: Boolean) : AlarmIntent()
	data object DeleteAllAlarms : AlarmIntent()
	data class RemoveAlarm(val id: Int) : AlarmIntent()
	data class UpdateAlarmActivity(val alarmId: Int) : AlarmIntent()
}
