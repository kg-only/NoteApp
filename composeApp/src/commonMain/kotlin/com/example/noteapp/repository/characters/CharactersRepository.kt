package com.example.noteapp.repository.characters

import com.example.noteapp.domain.Character
import com.example.noteapp.domain.CharacterResponse
import com.example.noteapp.domain.Info
import kotlinx.coroutines.flow.Flow

interface CharactersRepository {
	
	fun saveCharacterId(id: Int)
	fun getCharacterId(): Int?
	suspend fun fetchCharacters(page: Int): CharacterResponse
	suspend fun getCharacterFromDao(id: Int): Character?
	suspend fun saveCharactersToDao(list: List<Character>)
	fun getAllCharactersFromDao(): Flow<List<Character>>
	suspend fun saveInfoToDao(info: Info)
	fun getInfoToDao() : Flow<Info?>
}