package com.example.noteapp.presentation.character_info

sealed class CharacterInfoIntent {
	data object ShowPhoto : CharacterInfoIntent()
}
