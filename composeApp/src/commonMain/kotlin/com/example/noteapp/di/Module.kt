package com.example.noteapp.di

import com.example.noteapp.api.Api
import com.example.noteapp.api.ApiImpl
import com.example.noteapp.database.AlarmsDao
import com.example.noteapp.presentation.alarm.AlarmViewModel
import com.example.noteapp.presentation.info.InfoViewModel
import com.example.noteapp.presentation.main.MainViewModel
import com.example.noteapp.repository.alarm.AlarmRepository
import com.example.noteapp.repository.alarm.AlarmRepositoryImpl
import com.example.noteapp.repository.characters.CharactersRepository
import com.example.noteapp.repository.characters.CharactersRepositoryImpl
import org.koin.dsl.module

val appModule = module {
	single<Api> { ApiImpl() }
	single<CharactersRepository> { CharactersRepositoryImpl(get()) }
	single<AlarmRepository> { AlarmRepositoryImpl(get(), get()) }
	
	factory { MainViewModel(get()) }
	factory { InfoViewModel(get()) }
	factory { AlarmViewModel(get()) }
}