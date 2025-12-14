package com.example.noteapp.platform

import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate

// commonMain
expect fun monthName(
	date: LocalDate,
	style: MonthNameStyle = MonthNameStyle.SHORT
): String

expect fun weekdayName(
	day: DayOfWeek,
	style: WeekdayNameStyle = WeekdayNameStyle.SHORT
): String

enum class MonthNameStyle { FULL, SHORT }
enum class WeekdayNameStyle { FULL, SHORT }
