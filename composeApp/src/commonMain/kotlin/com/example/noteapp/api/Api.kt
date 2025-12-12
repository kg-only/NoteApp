package com.example.noteapp.api

import com.example.noteapp.domain.CharacterResponse

interface Api {
	suspend fun getCharacters(page: Int): CharacterResponse
}