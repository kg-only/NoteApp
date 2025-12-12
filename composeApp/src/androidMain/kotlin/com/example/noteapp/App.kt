package com.example.noteapp

import android.app.Application
import com.example.noteapp.di.appModule
import com.example.noteapp.di.initKoin
import com.example.noteapp.platform.platformModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class App : Application() {
	override fun onCreate() {
		super.onCreate()
		startKoin {
			androidContext(this@App)
			printLogger(Level.DEBUG)
			modules(platformModule(), appModule)
		}
	}
}