package com.example.noteapp.ui.screens.alarms

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noteapp.di.ViewModelInjector
import com.example.noteapp.platform.weekdayName
import com.example.noteapp.presentation.alarm_info.AlarmInfoIntent
import com.example.noteapp.ui.screens.alarms.content.TimeWheelPicker
import com.example.noteapp.ui.base.Snackbar
import kotlinx.datetime.DayOfWeek
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalTime::class, ExperimentalMaterial3Api::class)
@Composable
fun AlarmInfoScreen(onBack: () -> Unit) {
	val viewModel = remember { ViewModelInjector().alarmInfoViewModel }
	val state by viewModel.state.collectAsState()
	var totalDrag by remember { mutableStateOf(0f) }

	Snackbar(state.snackBarError)
	LaunchedEffect(state.isPop) { if (state.isPop) onBack() }

	Column(
		Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally
	) {
		TimeWheelPicker(
			modifier = Modifier
				.fillMaxWidth()
				.padding(vertical = 20.dp)
				.clip(RoundedCornerShape(12.dp))
				.background(color = MaterialTheme.colorScheme.secondaryContainer),
			initialHour = state.selectedHour,
			initialMinute = state.selectedMinute,
			onTimeSelected = { hour, minute ->
				viewModel.onIntent(AlarmInfoIntent.UpdateTime(hour, minute))
			})
		// Weekday header
		LazyVerticalGrid(
			columns = GridCells.Fixed(7),
			modifier = Modifier.fillMaxWidth(),
			userScrollEnabled = false,
			horizontalArrangement = Arrangement.spacedBy(4.dp),
		) {
			items(DayOfWeek.entries) { weekDay ->
				val weekDates =
					state.daysInMonth.filter { it.dayOfWeek == weekDay && it >= state.now.date }
				val isSelected =
					weekDates.isNotEmpty() && weekDates.all { state.selectedDates.contains(it) }
				TextButton(
					colors = ButtonDefaults.textButtonColors(
						containerColor = if (isSelected) MaterialTheme.colorScheme.primary
						else Color.Transparent,
						contentColor = if (isSelected) MaterialTheme.colorScheme.primary
						else MaterialTheme.colorScheme.onSurface
					), onClick = {
						viewModel.onIntent(AlarmInfoIntent.UpdateDatesFromWeek(weekDay))
					}) {
					Text(
						text = weekdayName(weekDay),
						color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
					)
				}
			}
		}

		// Month navigation
		Row(
			Modifier.fillMaxWidth().padding(bottom = 6.dp),
			horizontalArrangement = Arrangement.SpaceBetween,
			verticalAlignment = Alignment.CenterVertically
		) {
			TextButton(
				onClick = {
					viewModel.onIntent(AlarmInfoIntent.UpdateCurrentMonth(false))
				}) { Text(text = "<", fontSize = 24.sp) }
			Text(
				text = state.monthNameText, fontWeight = FontWeight.Bold
			)
			TextButton(onClick = {
				viewModel.onIntent(AlarmInfoIntent.UpdateCurrentMonth(true))
			}) { Text(text = ">", fontSize = 24.sp) }
		}

		// Calendar grid
		LazyVerticalGrid(
			columns = GridCells.Fixed(7),
			modifier = Modifier
				.fillMaxWidth()
				.pointerInput(Unit) {
					detectHorizontalDragGestures(
						onHorizontalDrag = { _, dragAmount -> totalDrag += dragAmount },
						onDragEnd = {
							val isNext = totalDrag < 0
							viewModel.onIntent(AlarmInfoIntent.UpdateCurrentMonth(isNext))
							totalDrag = 0f
						},
					)
				},
			horizontalArrangement = Arrangement.spacedBy(6.dp),
			verticalArrangement = Arrangement.spacedBy(6.dp)
		) {

			// ⬅️ EMPTY CELLS FOR OFFSET
			items(state.startOffset) {
				Spacer(modifier = Modifier.aspectRatio(1f))
			}

			// ⬅️ ACTUAL DAYS
			items(state.daysInMonth) { date ->
				val isSelected = state.selectedDates.contains(date)
				val isPast = date < state.now.date
				val isToday = date == state.now.date

				Box(
					modifier = Modifier.aspectRatio(1f).clip(RoundedCornerShape(8.dp))
						.background(
							color = if (isSelected) MaterialTheme.colorScheme.primary else Color.Transparent
						).border(
							width = 1.dp, color = when {
								isSelected -> MaterialTheme.colorScheme.primary
								isToday -> MaterialTheme.colorScheme.onSurface
								else -> Color.Gray.copy(alpha = 0.3f)
							}, shape = RoundedCornerShape(8.dp)
						).clickable {
							viewModel.onIntent(AlarmInfoIntent.UpdateDatesFromDate(date))
						}, contentAlignment = Alignment.Center
				) {
					Text(
						text = date.day.toString(), color = when {
							isSelected -> MaterialTheme.colorScheme.onPrimary
							isPast -> Color.Gray.copy(alpha = 0.5f)
							else -> MaterialTheme.colorScheme.onSurface
						}
					)
				}
			}
		}

		Spacer(modifier = Modifier.weight(1f))

		TextField(
			value = state.description ?: "",
			onValueChange = {
				viewModel.onIntent(AlarmInfoIntent.UpdateDescription(it))
			},
		)

		Row(
			modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.SpaceEvenly
		) {
			Text(
				modifier = Modifier.padding(12.dp).clickable { onBack() }, text = "Otmena"
			)
			Text(
				modifier = Modifier.padding(12.dp).clickable {
					viewModel.onIntent(AlarmInfoIntent.Save)
				}, text = "Confirm"
			)
		}
	}
}