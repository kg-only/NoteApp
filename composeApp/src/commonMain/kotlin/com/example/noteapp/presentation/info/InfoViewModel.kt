package com.example.noteapp.presentation.info

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.repository.characters.CharactersRepository

class InfoViewModel(
	private val charactersRepository: CharactersRepository
) : BaseViewModel<InfoState>(InfoState()) {
	
	init {
		showCharacter()
	}
	
	override fun updateLoading(isLoading: Boolean) {
		updateState { it.copy(isLoading = isLoading) }
	}
	
	fun onIntent(mainIntent: InfoIntent) {
		when (mainIntent) {
			InfoIntent.ShowCharacter -> {
			
			}
		}
	}
	
	private fun showCharacter() {
		val character = charactersRepository.getCharacter()
		if (character != null) {
			updateState { it.copy(character = character) }
		}
	}
}