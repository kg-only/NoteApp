package com.example.noteapp

import androidx.compose.ui.window.ComposeUIViewController
import com.example.noteapp.navigation.AppNavigation

fun MainViewController() = ComposeUIViewController {
	AppNavigation()
}