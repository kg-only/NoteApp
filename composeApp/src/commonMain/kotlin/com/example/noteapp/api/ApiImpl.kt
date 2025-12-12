package com.example.noteapp.api

import com.example.noteapp.domain.CharacterResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class ApiImpl : Api {
	val client: HttpClient = com.example.noteapp.platform.client
	
	override suspend fun getCharacters(page: Int): CharacterResponse {
		return client.get("https://rickandmortyapi.com/api/character/?page=$page").body()
	}
}