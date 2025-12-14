package com.example.noteapp.presentation.main

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.domain.Character
import com.example.noteapp.repository.characters.CharactersRepository

class CharacterViewModel(
	private val charactersRepository: CharactersRepository,
) : BaseViewModel<CharacterState>(CharacterState()) {
	
	init {
		loadCharacters()
	}
	
	override fun updateLoading(isLoading: Boolean) {
		updateState { it.copy(isLoading = isLoading) }
	}
	
	fun onIntent(intent: CharacterIntent) {
		when (intent) {
			is CharacterIntent.CharacterClick -> saveCharacter(intent.character)
			is CharacterIntent.LoadCharacters -> loadCharacters()
		}
	}
	
	private fun loadCharacters() = launchWithLoading {
		if (stateValue.allPages < stateValue.page) return@launchWithLoading
		
		val page = stateValue.page + 1
		val response = charactersRepository.getCharacters(page)
		val allPages = response.info.pages
		val characters = stateValue.characters + response.results
		updateState { it.copy(characters = characters, allPages = allPages, page = page) }
	}
	
	private fun saveCharacter(character: Character) {
		charactersRepository.saveCharacter(character)
	}
}