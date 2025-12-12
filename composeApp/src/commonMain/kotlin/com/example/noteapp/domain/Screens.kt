package com.example.noteapp.domain

sealed class ScreenSealed(val route: String) {
	data object Main : ScreenSealed("main")
	data object Info : ScreenSealed("detail")
	data object Alarm : ScreenSealed("alarm")
}