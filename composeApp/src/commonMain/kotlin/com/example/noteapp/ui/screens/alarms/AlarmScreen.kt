package com.example.noteapp.ui.screens.alarms

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noteapp.di.ViewModelInjector
import com.example.noteapp.domain.AlarmModel
import com.example.noteapp.platform.RequestPermission
import com.example.noteapp.presentation.alarm.AlarmIntent
import noteapp.composeapp.generated.resources.Res
import noteapp.composeapp.generated.resources.ic_add
import org.jetbrains.compose.resources.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlarmScreen(onAlarmInfoNavigate: () -> Unit) {
	val viewModel = remember { ViewModelInjector().alarmViewModel }
	val state by viewModel.state.collectAsState()

	RequestPermission { granted ->
		// действие на разрешение
		if (granted) {
		}
	}

	Column(
		modifier = Modifier.fillMaxSize().background(color = Color.LightGray),
		horizontalAlignment = Alignment.CenterHorizontally
	) {
		Row(modifier = Modifier.padding(20.dp).padding(top = 16.dp)) {
			Text(modifier = Modifier.weight(1f), text = "")
			Icon(
				modifier = Modifier.clip(RoundedCornerShape(50.dp))
					.clickable { viewModel.onIntent(AlarmIntent.DeleteAllAlarms) }
					.size(40.dp),
				painter = painterResource(Res.drawable.ic_add),
				contentDescription = null,
				tint = Color.Gray, // or any color you want
			)
		}
		LazyColumn(modifier = Modifier.padding(20.dp).weight(1f)) {
			items(state.alarmModels) { alarm ->
				AlarmItem(
					alarm = alarm,
					onAlarmClick = {
						viewModel.onIntent(AlarmIntent.OnSaveLocalAlarm(alarm))
						onAlarmInfoNavigate()
					},
					onChangeStatus = { viewModel.onIntent(AlarmIntent.UpdateAlarmActivity(alarm.id)) }
				)
			}
		}

		Box(modifier = Modifier.weight(0.2f)) {
			Icon(
				modifier = Modifier.clip(RoundedCornerShape(50.dp))
					.clickable {
						onAlarmInfoNavigate()
					}.size(80.dp),
				painter = painterResource(Res.drawable.ic_add),
				contentDescription = null,
				tint = Color.Gray, // or any color you want
			)
		}
	}
}

@Composable
private fun AlarmItem(
	alarm: AlarmModel,
	onAlarmClick: (AlarmModel) -> Unit,
	onChangeStatus: () -> Unit
) {
	Box(
		modifier = Modifier
			.padding(bottom = 12.dp)
			.clip(RoundedCornerShape(12.dp))
			.background(color = Color.White)
			.clickable { onAlarmClick(alarm) }
	) {
		Row(
			modifier = Modifier.padding(12.dp),
			verticalAlignment = Alignment.CenterVertically
		) {
			Column(modifier = Modifier.padding(12.dp).weight(1f)) {
				Text(
					text = "kkkk",
					color = Color.Black,
					fontSize = 30.sp
				)
				Text(
					modifier = Modifier.padding(top = 12.dp),
					color = Color.DarkGray,
					text = alarm.description,
				)
			}
			Switch(
				checked = alarm.isActive,
				onCheckedChange = { onChangeStatus() }
			)
		}
	}
}