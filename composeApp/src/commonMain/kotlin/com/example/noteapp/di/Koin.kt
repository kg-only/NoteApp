package com.example.noteapp.di

import com.example.noteapp.platform.platformModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.core.logger.Level

fun initKoin() {
	startKoin {
		printLogger(Level.DEBUG)
		modules(platformModule(), appModule)
	}
}

fun stopKoin() {
	stopKoin()
}