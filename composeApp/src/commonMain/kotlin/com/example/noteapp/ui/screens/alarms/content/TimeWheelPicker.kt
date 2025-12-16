package com.example.noteapp.ui.screens.alarms.content

import androidx.compose.animation.Animatable
import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.abs

@Composable
fun TimeWheelPicker(
	modifier: Modifier = Modifier,
	initialHour: Int,
	initialMinute: Int,
	onTimeSelected: (hour: Int, minute: Int) -> Unit
) {
	val hoursRange = remember { (0..23) }
	val minutesRange = remember { (0..59) }
	var selectedHour by remember { mutableStateOf(initialHour - 1) }
	var selectedMinute by remember { mutableStateOf(initialMinute) }

	Box(modifier = modifier) {
		Row(modifier = Modifier.align(Alignment.Center).padding(vertical = 20.dp)) {
			// Часы
			WheelColumnInfinite(
				items = hoursRange.toList(), selectedItem = selectedHour, onItemSelected = {
					selectedHour = it
					onTimeSelected(selectedHour, selectedMinute)
				})

			Spacer(modifier = Modifier.width(16.dp))

			// Минуты
			WheelColumnInfinite(
				items = minutesRange.toList(), selectedItem = selectedMinute, onItemSelected = {
					selectedMinute = it
					onTimeSelected(selectedHour, selectedMinute)
				})
		}
	}
}

@Composable
fun WheelColumnInfinite(
	items: List<Int>, selectedItem: Int, onItemSelected: (Int) -> Unit
) {
	val itemHeight = remember { 40.dp }
	val repetitions = remember { 100 }
	val infiniteItems = remember { List(items.size * repetitions) { items[it % items.size] } }

	val state =
		rememberLazyListState(infiniteItems.indexOf(selectedItem) + items.size * (repetitions / 2))

	Box(
		modifier = Modifier.height(itemHeight * 3).width(60.dp).clip(RoundedCornerShape(8.dp)),
		contentAlignment = Alignment.Center
	) {
		LazyColumn(
			state = state,
			modifier = Modifier.fillMaxSize(),
			horizontalAlignment = Alignment.CenterHorizontally,
			flingBehavior = rememberSnapFlingBehavior(lazyListState = state)
		) {
			items(infiniteItems) { item ->
				val isSelected = item == selectedItem
				val fontSize by animateFloatAsState(
					targetValue = if (isSelected) 24f else 16f,
					animationSpec = tween(durationMillis = 100)
				)
				val color by animateColorAsState(
					targetValue = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray,
					animationSpec = tween(durationMillis = 100)
				)

				Box(
					modifier = Modifier.height(itemHeight).fillMaxWidth(),
					contentAlignment = Alignment.Center
				) {
					Text(
						text = item.toString().padStart(2, '0'),
						fontSize = fontSize.sp,
						color = color
					)
				}
			}
		}
	}

	// Обновляем выбранный элемент при остановке прокрутки с плавной анимацией
	LaunchedEffect(state) {
		snapshotFlow { state.layoutInfo.visibleItemsInfo }.collect { visibleItems ->
			if (visibleItems.isEmpty()) return@collect

			val centerY =
				state.layoutInfo.viewportStartOffset + state.layoutInfo.viewportEndOffset / 2

			val closestItem = visibleItems.minByOrNull { item ->
				abs(
					(item.offset + item.size / 2) - centerY
				)
			} ?: return@collect

			val value = infiniteItems[closestItem.index]

			if (value != selectedItem) {
				onItemSelected(value)
			}
		}
	}
}

// Анимация цвета
@Composable
fun animateColorAsState(
	targetValue: Color, animationSpec: AnimationSpec<Color> = tween(durationMillis = 100)
): State<Color> {
	val color = remember { Animatable(targetValue) }
	LaunchedEffect(targetValue) {
		color.animateTo(targetValue, animationSpec)
	}
	return color.asState()
}