package com.example.noteapp.repository.characters

import com.example.noteapp.api.Api
import com.example.noteapp.domain.Character
import com.example.noteapp.domain.CharacterResponse

class CharactersRepositoryImpl(private val api: Api) : CharactersRepository {
	private var character: Character? = null
	
	override fun saveCharacter(character: Character) {
		this.character = character
	}
	
	override fun getCharacter(): Character? {
		return character
	}
	
	override suspend fun getCharacters(page: Int): CharacterResponse {
		return api.getCharacters(page)
	}
}