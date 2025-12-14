package com.example.noteapp.presentation.main

import com.example.noteapp.domain.Character

sealed class CharacterIntent {
	data object LoadCharacters : CharacterIntent()
	data class CharacterClick(val character: Character) : CharacterIntent()
}
