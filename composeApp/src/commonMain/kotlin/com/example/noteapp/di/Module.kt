package com.example.noteapp.di

import com.example.noteapp.api.Api
import com.example.noteapp.api.ApiImpl
import com.example.noteapp.presentation.alarm.AlarmViewModel
import com.example.noteapp.presentation.alarm_info.AlarmInfoViewModel
import com.example.noteapp.presentation.character_info.CharacterInfoViewModel
import com.example.noteapp.presentation.main.CharacterViewModel
import com.example.noteapp.repository.alarm.AlarmRepository
import com.example.noteapp.repository.alarm.AlarmRepositoryImpl
import com.example.noteapp.repository.characters.CharactersRepository
import com.example.noteapp.repository.characters.CharactersRepositoryImpl
import org.koin.dsl.module

val appModule = module {
	single<Api> { ApiImpl() }
	single<CharactersRepository> { CharactersRepositoryImpl(get(), get(), get()) }
	single<AlarmRepository> { AlarmRepositoryImpl(get(), get()) }

	factory { CharacterViewModel(get()) }
	factory { CharacterInfoViewModel(get()) }
	factory { AlarmViewModel(get()) }
	factory { AlarmInfoViewModel(get()) }
}