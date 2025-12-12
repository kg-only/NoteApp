package com.example.noteapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.noteapp.domain.ScreenSealed
import com.example.noteapp.ui.AlarmScreen
import com.example.noteapp.ui.InfoScreen
import com.example.noteapp.ui.MainScreen

@Composable
fun AppNavigation() {
	val navController = rememberNavController()
	
	NavHost(navController = navController, startDestination = ScreenSealed.Alarm.route) {
		composable(ScreenSealed.Main.route) {
			MainScreen(onCharacterClick = { navController.navigate(ScreenSealed.Alarm.route) })
		}
		composable(ScreenSealed.Info.route) { backStackEntry ->
			InfoScreen()
		}
		composable(ScreenSealed.Alarm.route) { backStackEntry ->
			AlarmScreen()
		}
	}
}