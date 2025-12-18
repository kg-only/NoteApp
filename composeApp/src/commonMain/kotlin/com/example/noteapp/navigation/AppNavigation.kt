package com.example.noteapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.noteapp.ui.ScreenSealed
import com.example.noteapp.ui.screens.alarms.AlarmInfoScreen
import com.example.noteapp.ui.screens.alarms.AlarmScreen
import com.example.noteapp.ui.screens.character.CharacterScreen
import com.example.noteapp.ui.screens.character.InfoScreen

@Composable
fun AppNavigation() {
	val navController = rememberNavController()
	
	NavHost(navController = navController, startDestination = ScreenSealed.Alarm.route) {
		composable(route = ScreenSealed.Characters.route) {
			CharacterScreen { navController.navigate(ScreenSealed.CharacterInfo.route) }
		}
		composable(route = ScreenSealed.CharacterInfo.route) { backStackEntry ->
			InfoScreen()
		}
		composable(route = ScreenSealed.Alarm.route) {
			AlarmScreen { navController.navigate(ScreenSealed.AlarmInfo.route) }
		}
		composable(route = ScreenSealed.AlarmInfo.route) {
			AlarmInfoScreen { navController.popBackStack() }
		}
	}
}