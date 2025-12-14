package com.example.noteapp.presentation.main

import com.example.noteapp.base.UiState
import com.example.noteapp.domain.Character

data class CharacterState(
	override val isLoading: Boolean = false,
	val characters: List<Character> = emptyList(),
	val screen: List<Character> = emptyList(),
	val page: Int = 1, //by default
	val allPages: Int = 1, //by default
) : UiState