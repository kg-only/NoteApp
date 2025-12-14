package com.example.noteapp.platform// iosMain
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.atStartOfDayIn
import kotlinx.datetime.plus
import kotlinx.datetime.toNSDate
import platform.Foundation.NSDateFormatter
import platform.Foundation.NSLocale
import platform.Foundation.localeWithLocaleIdentifier
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class)
actual fun monthName(
	date: LocalDate,
	style: MonthNameStyle
): String {
	val formatter = NSDateFormatter()
	formatter.locale = NSLocale.localeWithLocaleIdentifier("ru_RU")
	formatter.dateFormat = if (style == MonthNameStyle.FULL) "LLLL" else "LLL"

	val nsDate = date
		.atStartOfDayIn(TimeZone.currentSystemDefault())
		.toNSDate()

	return formatter.stringFromDate(nsDate).replaceFirstChar { it.uppercase() }
}

@OptIn(ExperimentalTime::class)
actual fun weekdayName(
	day: DayOfWeek,
	style: WeekdayNameStyle
): String {
	val formatter = NSDateFormatter()
	formatter.locale = NSLocale.localeWithLocaleIdentifier("ru_RU")
	formatter.dateFormat = if (style == WeekdayNameStyle.FULL) "EEEE" else "EEE"

	// 2024-01-01 is Monday
	val baseDate = LocalDate(2024, 1, 1)
		.plus(DatePeriod(days = day.ordinal))

	val nsDate = baseDate
		.atStartOfDayIn(TimeZone.currentSystemDefault())
		.toNSDate()

	return formatter.stringFromDate(nsDate).replaceFirstChar { it.uppercase() }
}
