package com.example.noteapp.presentation.info

import com.example.noteapp.base.UiState
import com.example.noteapp.domain.Character

data class InfoState(
	override val isLoading: Boolean = false,
	val character: Character? = null
) : UiState