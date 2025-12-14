package com.example.noteapp.presentation.alarm_info

import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate


sealed class AlarmInfoIntent {
	data object Save : AlarmInfoIntent()
	data class UpdateDescription(val description: String) : AlarmInfoIntent()
	data class UpdateCurrentMonth(val isNext: Boolean) : AlarmInfoIntent()
	data class UpdateDatesFromWeek(val dayOfWeek : DayOfWeek) : AlarmInfoIntent()
	data class UpdateDatesFromDate( val date : LocalDate) : AlarmInfoIntent()
	data class UpdateTime(val hour: Int, val minutes: Int) : AlarmInfoIntent()
}
