package com.example.noteapp.presentation.main

import com.example.noteapp.domain.Character

sealed class MainIntent {
	data object LoadCharacters : MainIntent()
	data class CharacterClick(val character: Character) : MainIntent()
}
