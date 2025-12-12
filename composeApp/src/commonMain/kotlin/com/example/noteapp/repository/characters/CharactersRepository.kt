package com.example.noteapp.repository.characters

import com.example.noteapp.domain.Character
import com.example.noteapp.domain.CharacterResponse

interface CharactersRepository {
	fun saveCharacter(character: Character)
	fun getCharacter(): Character?
	suspend fun getCharacters(page: Int): CharacterResponse
}