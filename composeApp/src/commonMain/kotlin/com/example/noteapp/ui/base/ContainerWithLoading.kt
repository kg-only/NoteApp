package com.example.noteapp.ui.base

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ContainerWithLoading(isLoading: Boolean, content: @Composable () -> Unit) {
	Box {
		if (isLoading) {
			CircularLoader()
		}
		content()
	}
}

@Composable

private fun CircularLoader() {
	Box(
		modifier = Modifier
			.fillMaxSize()
			.background(Color.Black.copy(alpha = 0.5f))  // затемнение
			.wrapContentSize(Alignment.Center)
	) {
		CircularProgressIndicator(
			modifier = Modifier.size(64.dp),
			color = Color.Red,
			strokeWidth = 4.dp
		)
	}
}