package com.example.noteapp.domain

sealed class ScreenSealed(val route: String) {
	data object Character : ScreenSealed("character")
	data object Info : ScreenSealed("detail")
	data object Alarm : ScreenSealed("alarm")
	data object AlarmInfo : ScreenSealed("alarmInfo")
}