package com.example.noteapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.noteapp.domain.ScreenSealed
import com.example.noteapp.ui.alarms.AlarmInfoScreen
import com.example.noteapp.ui.alarms.AlarmScreen
import com.example.noteapp.ui.InfoScreen
import com.example.noteapp.ui.CharacterScreen

@Composable
fun AppNavigation() {
	val navController = rememberNavController()

	NavHost(navController = navController, startDestination = ScreenSealed.Alarm.route) {
		composable(route = ScreenSealed.Character.route) {
			CharacterScreen { navController.navigate(ScreenSealed.Alarm.route) }
		}
		composable(route = ScreenSealed.Info.route) {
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