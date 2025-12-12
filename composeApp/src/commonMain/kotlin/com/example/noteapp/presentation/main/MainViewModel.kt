package com.example.noteapp.presentation.main

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.domain.Character
import com.example.noteapp.repository.characters.CharactersRepository

class MainViewModel(
	private val charactersRepository: CharactersRepository,
) : BaseViewModel<MainState>(MainState()) {
	
	init {
		loadCharacters()
	}
	
	override fun updateLoading(isLoading: Boolean) {
		updateState { it.copy(isLoading = isLoading) }
	}
	
	fun onIntent(intent: MainIntent) {
		when (intent) {
			is MainIntent.CharacterClick -> saveCharacter(intent.character)
			is MainIntent.LoadCharacters -> loadCharacters()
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