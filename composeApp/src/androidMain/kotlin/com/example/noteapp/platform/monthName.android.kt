package com.example.noteapp.platform// androidMain
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.number
import kotlinx.datetime.plus
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

actual fun monthName(
	date: LocalDate,
	style: MonthNameStyle
): String {
	val cal = Calendar.getInstance()
	cal.set(date.year, date.month.number - 1, date.day, 0, 0, 0)
	cal.set(Calendar.MILLISECOND, 0)

	val formatter = SimpleDateFormat("LLLL", Locale("ru"))
	return formatter.format(date.toDate()).replaceFirstChar { it.uppercase() }
}

fun LocalDate.toDate(): Date {
	val cal = Calendar.getInstance()
	cal.set(year, month.number - 1, day, 0, 0, 0)
	cal.set(Calendar.MILLISECOND, 0)
	return cal.time
}

actual fun weekdayName(
	day: DayOfWeek,
	style: WeekdayNameStyle
): String {
	val locale = Locale("ru")
	val pattern = if (style == WeekdayNameStyle.FULL) "EEEE" else "EEE"

	// Monday base date: 2024-01-01 (Monday)
	val baseDate = LocalDate(2024, 1, 1)
		.plus(DatePeriod(days = day.ordinal))

	val cal = Calendar.getInstance(locale).apply {
		set(
			baseDate.year,
			baseDate.month.number - 1,
			baseDate.day,
			0, 0, 0
		)
		set(Calendar.MILLISECOND, 0)
	}

	val formatter = SimpleDateFormat(pattern, locale)

	return formatter.format(cal.time)
		.replaceFirstChar { it.uppercase() }
}