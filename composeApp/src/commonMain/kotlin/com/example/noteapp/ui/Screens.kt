package com.example.noteapp.ui

sealed class ScreenSealed(val route: String) {
	data object Characters : ScreenSealed("character")
	object CharacterInfo : ScreenSealed("character_info/{$CHARACTER_ID}")
//	data object Alarm : ScreenSealed("alarm")
//	data object AlarmInfo : ScreenSealed("alarmInfo")
	companion object{
		const val CHARACTER_ID = "characterId"
	}
}