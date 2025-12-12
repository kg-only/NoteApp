package com.example.noteapp.di

import com.example.noteapp.presentation.alarm.AlarmViewModel
import com.example.noteapp.presentation.info.InfoViewModel
import com.example.noteapp.presentation.main.MainViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

object ViewModelInjector : KoinComponent {
    val mainViewModel: MainViewModel by inject()
    val infoViewModel: InfoViewModel by inject()
    val alarmViewModel: AlarmViewModel by inject()
}