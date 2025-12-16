package com.example.noteapp.presentation.main


sealed class CharacterIntent {
	data object LoadCharacters : CharacterIntent()
}
