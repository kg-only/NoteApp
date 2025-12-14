package com.example.noteapp.presentation.alarm_info

import com.example.noteapp.base.UiState
import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.platform.monthName
import com.example.noteapp.presentation.utils.daysInMonth
import kotlinx.datetime.LocalDate
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toLocalDateTime
import kotlin.time.Clock
import kotlin.time.ExperimentalTime

data class AlarmInfoState @OptIn(ExperimentalTime::class) constructor(
	override val isLoading: Boolean = false,
	val alarm: AlarmModel? = null,
	val description: String? = null,
	val isEdit: Boolean = false,
	val now: LocalDateTime = Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault()),
	val currentMonth: LocalDate = now.date,
	val selectedDates: Set<LocalDate> = setOf(),
	val selectedHour: Int = now.hour,
	val selectedMinute: Int = now.minute,
	val snackBarError: String? = null,
	val isPop: Boolean = false,
) : UiState {
	val startOffset by lazy { firstDayOfMonth.dayOfWeek.ordinal }
	val firstDayOfMonth by lazy { LocalDate(currentMonth.year, currentMonth.month, 1) }
	val daysInMonth by lazy {
		(1..currentMonth.daysInMonth).map { day ->
			LocalDate(currentMonth.year, currentMonth.month, day)
		}
	}
	val monthNameText by lazy { "${monthName(currentMonth)} ${currentMonth.year}" }
}