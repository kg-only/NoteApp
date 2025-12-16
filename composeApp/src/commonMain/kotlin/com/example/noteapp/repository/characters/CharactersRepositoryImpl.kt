package com.example.noteapp.repository.characters

import com.example.noteapp.api.Api
import com.example.noteapp.database.characters.CharactersDao
import com.example.noteapp.database.characters.InfoDao
import com.example.noteapp.domain.Character
import com.example.noteapp.domain.CharacterResponse
import com.example.noteapp.domain.Info
import kotlinx.coroutines.flow.Flow

class CharactersRepositoryImpl(
	private val api: Api,
	private val charactersDao: CharactersDao,
	private val infoDao: InfoDao
) : CharactersRepository {
	
	private var characterId: Int? = null
	
	override fun saveCharacterId(id: Int) {
		this.characterId = id
	}
	
	override fun getCharacterId() = characterId
	
	override suspend fun fetchCharacters(page: Int): CharacterResponse {
		return api.getCharacters(page)
	}
	
	override suspend fun getCharacterFromDao(id: Int): Character? {
		return charactersDao.getById(id)
	}
	
	override suspend fun saveCharactersToDao(list: List<Character>) {
		charactersDao.deleteAll()
		charactersDao.insertAll(list)
	}
	
	override fun getAllCharactersFromDao(): Flow<List<Character>> {
		return charactersDao.getAll()
	}
	
	override suspend fun saveInfoToDao(info: Info) {
		infoDao.clear()
		infoDao.insert(info)
	}
	
	override fun getInfoToDao(): Flow<Info?> {
		return infoDao.get()
	}
}