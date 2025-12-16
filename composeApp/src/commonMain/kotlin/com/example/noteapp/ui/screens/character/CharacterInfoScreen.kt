package com.example.noteapp.ui.screens.character

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import com.example.noteapp.di.ViewModelInjector
import com.example.noteapp.presentation.character_info.CharacterInfoIntent
import com.example.noteapp.presentation.character_info.CharacterInfoState
import com.example.noteapp.presentation.character_info.CharacterInfoViewModel
import com.example.noteapp.ui.base.ContainerWithLoading

@Composable
fun InfoScreen() {
	val characterInfoViewModel: CharacterInfoViewModel = ViewModelInjector().characterInfoViewModel
	val state by characterInfoViewModel.state.collectAsState(initial = CharacterInfoState())
	
	ContainerWithLoading(isLoading = state.isLoading) {
		Column(horizontalAlignment = Alignment.CenterHorizontally) {
			state.character?.let {
				Text(text = it.name, fontSize = 40.sp)
				Text(text = it.gender, fontSize = 40.sp)
				Text(text = it.species ?: "", fontSize = 40.sp)
			}
		}
	}
}