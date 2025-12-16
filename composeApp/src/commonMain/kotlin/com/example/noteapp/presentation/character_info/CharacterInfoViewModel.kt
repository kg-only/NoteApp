package com.example.noteapp.presentation.character_info

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.repository.characters.CharactersRepository

class CharacterInfoViewModel(
	private val charactersRepository: CharactersRepository
) : BaseViewModel<CharacterInfoState>(CharacterInfoState()) {
	
	init {
		showCharacter()
	}
	
	override fun updateLoading(isLoading: Boolean) {
		updateState { it.copy(isLoading = isLoading) }
	}
	
	fun onIntent(intent: CharacterInfoIntent) {
		when (intent) {
			CharacterInfoIntent.ShowPhoto -> {}
		}
	}
	
	private fun showCharacter() = launchWithoutLoading {
		val id = charactersRepository.getCharacterId() ?: return@launchWithoutLoading
		val character = charactersRepository.getCharacterFromDao(id) ?: return@launchWithoutLoading
		updateState { it.copy(character = character) }
	}
}