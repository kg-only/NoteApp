package com.example.noteapp.di

import com.example.noteapp.presentation.alarm.AlarmViewModel
import com.example.noteapp.presentation.alarm_info.AlarmInfoViewModel
import com.example.noteapp.presentation.info.InfoViewModel
import com.example.noteapp.presentation.main.CharacterViewModel
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class ViewModelInjector : KoinComponent {
    val characterViewModel: CharacterViewModel by inject()
    val infoViewModel: InfoViewModel by inject()
    val alarmViewModel: AlarmViewModel by inject()
    val alarmInfoViewModel: AlarmInfoViewModel by inject()
}