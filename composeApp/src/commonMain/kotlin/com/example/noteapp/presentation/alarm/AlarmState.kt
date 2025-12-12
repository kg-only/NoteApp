package com.example.noteapp.presentation.alarm

import com.example.noteapp.base.UiState
import com.example.noteapp.domain.AlarmModel

data class AlarmState(
	override val isLoading: Boolean = false,
	val alarmModels: List<AlarmModel> = emptyList(),
	val showSheet: Boolean = false,
) : UiState