package com.example.noteapp.presentation.main

import com.example.noteapp.base.BaseViewModel
import com.example.noteapp.repository.characters.CharactersRepository

class CharacterViewModel(
    private val charactersRepository: CharactersRepository,
) : BaseViewModel<CharacterState>(CharacterState()) {

    init {
//        loadCharacters()
//        observeCharacters()
    }

    override fun updateLoading(isLoading: Boolean) {
        updateState { it.copy(isLoading = isLoading) }
    }

    fun onIntent(intent: CharacterIntent) {
        when (intent) {
            is CharacterIntent.LoadCharacters -> loadCharacters()
        }
    }

    private fun observeCharacters() {
        launchWithoutLoading {
            charactersRepository.getAllCharactersFromDao().collect { characters ->
//                println("### aaaafafafafafaf")
                updateState { it.copy(characters = characters) }
            }
        }

        launchWithoutLoading {
            charactersRepository.getInfoToDao().collect { info ->
//                println("### aaaafafafafafaf3333333")
                info?.let {
//                    updateState { it.copy(allPages = it.allPages, page = it.page) }
                }
            }
        }
    }

    private fun loadCharacters() = launchWithLoading {
        println("### dddd loadCharacters")
        if (stateValue.allPages < stateValue.page) return@launchWithLoading

        val page = stateValue.page + 1
        println("### dddd 2loadCharacters $page")

        val response = charactersRepository.fetchCharacters(page)
        val characters = stateValue.characters + response.results
//        charactersRepository.saveCharactersToDao(characters)
//        charactersRepository.saveInfoToDao(response.info)

        updateState { it.copy(characters = characters, allPages = it.allPages, page = it.page) }

    }
}