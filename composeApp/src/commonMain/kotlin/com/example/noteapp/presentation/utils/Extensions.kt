package com.example.noteapp.presentation.utils

import kotlinx.datetime.DatePeriod
import kotlinx.datetime.LocalDate
import kotlinx.datetime.Month
import kotlinx.datetime.plus

fun datesBetween(
	start: LocalDate, end: LocalDate
): List<LocalDate> {
	val result = mutableListOf<LocalDate>()
	var date = start
	while (date <= end) {
		result.add(date)
		date = date.plus(DatePeriod(days = 1))
	}
	return result
}

// Helpers for days in month
val LocalDate.daysInMonth: Int
	get() = this.month.run {
		when (this) {
			Month.JANUARY, Month.MARCH, Month.MAY, Month.JULY, Month.AUGUST, Month.OCTOBER, Month.DECEMBER -> 31
			Month.APRIL, Month.JUNE, Month.SEPTEMBER, Month.NOVEMBER -> 30
			Month.FEBRUARY -> if (isLeapYear(year)) 29 else 28
		}
	}

private fun isLeapYear(year: Int): Boolean = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)