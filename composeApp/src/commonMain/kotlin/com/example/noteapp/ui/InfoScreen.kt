package com.example.noteapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.sp
import com.example.noteapp.di.ViewModelInjector
import com.example.noteapp.presentation.info.InfoViewModel
import com.example.noteapp.ui.base.ContainerWithLoading

@Composable
fun InfoScreen() {
	val infoViewModel: InfoViewModel = ViewModelInjector().infoViewModel
	val state by infoViewModel.state.collectAsState()
	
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