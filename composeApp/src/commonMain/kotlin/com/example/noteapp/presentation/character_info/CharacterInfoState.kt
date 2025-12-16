package com.example.noteapp.presentation.character_info

import com.example.noteapp.base.UiState
import com.example.noteapp.domain.Character

data class CharacterInfoState(
	override val isLoading: Boolean = false,
	val character: Character? = null
) : UiState