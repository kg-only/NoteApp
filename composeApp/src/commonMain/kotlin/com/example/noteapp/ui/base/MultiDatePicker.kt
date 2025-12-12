package com.example.noteapp.ui.base

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.datetime.DatePeriod
import kotlinx.datetime.DayOfWeek
import kotlinx.datetime.LocalDate
import kotlinx.datetime.Month
import kotlinx.datetime.TimeZone
import kotlinx.datetime.minus
import kotlinx.datetime.plus
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime


@OptIn(ExperimentalTime::class, ExperimentalMaterial3Api::class)
@Composable
fun MultiSelectDatePicker(
	onDatesSelected: (Set<LocalDate>) -> Unit
) {
	val today = kotlin.time.Clock.System.now().toLocalDateTime(TimeZone.currentSystemDefault())
	var currentMonth by remember { mutableStateOf(today.date) }
	var selectedDates by remember { mutableStateOf(mutableSetOf<LocalDate>()) }
	var selectedWeekDay by remember { mutableStateOf<DayOfWeek?>(null) }
	
	
	// Skip months before current year
	val daysInMonth = if (currentMonth.year < today.year) emptyList()
	else (0 until currentMonth.daysInMonth).map { currentMonth.plus(DatePeriod(days = it)) }
	
	Column(
		Modifier
			.fillMaxWidth()
			.padding(16.dp),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		// Month navigation
		Row(
			Modifier.fillMaxWidth(),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			TextButton(
				onClick = {
					val prev = currentMonth.minus(DatePeriod(months = 1))
					if (prev.year >= today.year) currentMonth = prev
				}
			) { Text("<") }
			
			Text("${currentMonth.month.name} ${currentMonth.year}", fontWeight = FontWeight.Bold)
			
			TextButton(onClick = {
				currentMonth = currentMonth.plus(DatePeriod(months = 1))
			}) { Text(">") }
		}
		
		Spacer(Modifier.height(16.dp))
		
		// Weekday header
		Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
			DayOfWeek.entries.forEach { day ->
				Text(
					text = day.name.take(3),
					fontWeight = if (selectedDates.any { it.dayOfWeek == day }) FontWeight.Bold else FontWeight.Normal,
					color = if (selectedDates.any { it.dayOfWeek == day }) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
					modifier = Modifier.clickable {
						val weekDates =
							daysInMonth.filter { it.dayOfWeek == day && it >= today.date }
						if (weekDates.isEmpty()) return@clickable
						
						selectedDates = if (selectedDates.any { it.dayOfWeek == day }) {
							// Unselect this weekday
							selectedDates.filter { it.dayOfWeek != day }.toMutableSet()
						} else {
							// Select this weekday
							(selectedDates + weekDates).toMutableSet()
						}
					}
				)
			}
		}
		
		Spacer(Modifier.height(16.dp))
		
		// Calendar grid
		val firstDayWeekIndex =
			if (daysInMonth.isNotEmpty()) daysInMonth.first().dayOfWeek.ordinal else 0
		
		LazyVerticalGrid(
			columns = GridCells.Fixed(7),
			modifier = Modifier.height(300.dp),
			horizontalArrangement = Arrangement.spacedBy(4.dp),
			verticalArrangement = Arrangement.spacedBy(4.dp)
		) {
			// Empty cells for alignment
			items(firstDayWeekIndex) { Box(Modifier.aspectRatio(1f)) {} }
			
			// Days
			items(daysInMonth) { date ->
				val isSelected = selectedDates.contains(date)
				val isPast = date < today.date
				Box(
					modifier = Modifier
						.aspectRatio(1f)
						.background(
							color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
							shape = RoundedCornerShape(8.dp)
						)
						.border(
							1.dp,
							color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray.copy(
								alpha = 0.3f
							),
							shape = RoundedCornerShape(8.dp)
						)
						.then(
							if (!isPast) Modifier.clickable {
								if (selectedWeekDay != null && date.dayOfWeek != selectedWeekDay) {
									selectedDates =
										selectedDates.filter { it.dayOfWeek != selectedWeekDay }
											.toMutableSet()
									selectedWeekDay = null
								}
								
								selectedDates = if (selectedDates.contains(date)) {
									selectedDates - date // create new set without this date
								} else {
									selectedDates + date // create new set with this date
								}.toMutableSet()
							} else Modifier
						),
					contentAlignment = Alignment.Center
				) {
					Text(
						text = date.day.toString(),
						color = when {
							isSelected -> MaterialTheme.colorScheme.onPrimary
							isPast -> Color.Gray.copy(alpha = 0.5f) // past dates gray
							else -> MaterialTheme.colorScheme.onSurface
						}
					)
				}
			}
		}
		
		Spacer(Modifier.height(16.dp))
		
		Text(
			"Selected: ${selectedDates.sorted().joinToString { it.toString() }}",
			style = MaterialTheme.typography.bodyMedium
		)
		
		Spacer(Modifier.height(16.dp))
		
		Button(onClick = { onDatesSelected(selectedDates) }) {
			Text("Confirm")
		}
	}
}

// Helpers for days in month
private val LocalDate.daysInMonth: Int
	get() = this.month.run {
		when (this) {
			Month.JANUARY, Month.MARCH, Month.MAY, Month.JULY, Month.AUGUST, Month.OCTOBER, Month.DECEMBER -> 31
			Month.APRIL, Month.JUNE, Month.SEPTEMBER, Month.NOVEMBER -> 30
			Month.FEBRUARY -> if (isLeapYear(year)) 29 else 28
		}
	}

private fun isLeapYear(year: Int): Boolean = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
