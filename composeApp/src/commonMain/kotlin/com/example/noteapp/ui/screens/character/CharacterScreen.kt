package com.example.noteapp.ui.screens.character

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.noteapp.di.ViewModelInjector
import com.example.noteapp.presentation.main.CharacterIntent
import com.example.noteapp.presentation.main.CharacterState
import com.example.noteapp.presentation.main.CharacterViewModel
import com.example.noteapp.ui.base.ContainerWithLoading

@Composable
fun CharacterScreen(onCharacterClick: () -> Unit) {
	val characterViewModel: CharacterViewModel = ViewModelInjector().characterViewModel
	val state by characterViewModel.state.collectAsState(initial = CharacterState())
	val listState = rememberLazyListState()

    LaunchedEffect(Unit){
        characterViewModel.onIntent(CharacterIntent.LoadCharacters)
    }
	
	OnLoadMore(
		listState = listState,
		state = state,
		onLoadMore = { characterViewModel.onIntent(CharacterIntent.LoadCharacters) }
	)
	
	ContainerWithLoading(isLoading = state.isLoading) {
		LazyColumn(state = listState) {
			items(state.characters) { item ->
				Box(
					modifier = Modifier
						.padding(vertical = 8.dp)
						.clip(RoundedCornerShape(16.dp))
						.background(Color.Green)
						.clickable {
							onCharacterClick()
						}
				) {
					Text(
						modifier = Modifier.padding(16.dp),
						text = item.name,
						fontSize = 20.sp
					)
				}
			}
		}
	}
}


@Composable
private fun OnLoadMore(listState: LazyListState, state: CharacterState, onLoadMore: () -> Unit) {
	LaunchedEffect(listState, state.characters.size) {
		snapshotFlow {
			val lastVisibleIndex = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
			lastVisibleIndex
		}.collect { lastVisibleIndex ->
			val threshold = 3
			if (!state.isLoading && lastVisibleIndex >= state.characters.size - threshold) {
				onLoadMore()
			}
		}
	}
}