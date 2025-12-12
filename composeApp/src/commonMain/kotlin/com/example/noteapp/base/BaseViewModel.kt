package com.example.noteapp.base

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent

abstract class BaseViewModel<STATE : UiState>(initialState: STATE) : KoinComponent {
	protected val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
	
	private val _state = MutableStateFlow(initialState)
	val state: StateFlow<STATE> get() = _state
	
	protected val stateValue: STATE get() = state.value
	
	protected fun updateState(state: (STATE) -> STATE) {
		_state.update { state(_state.value) }
	}
	
	protected fun launchWithLoading(block: suspend () -> Unit) = scope.launch {
		updateLoading(true)
		try {
			block()
		} finally {
			updateLoading(false)
		}
	}
	
	protected fun launchWithoutLoading(block: suspend () -> Unit) = scope.launch {
		try {
			block()
		} catch (e: Exception) {
		
		}
	}
	
	protected open fun updateLoading(isLoading: Boolean) = Unit
}
