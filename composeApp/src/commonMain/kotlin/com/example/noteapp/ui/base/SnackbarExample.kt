package com.example.noteapp.ui.base

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember

@Composable
fun SnackbarExample(snackBarError: String?) {
	val snackbarHostState = remember { SnackbarHostState() }

	// launch in coroutine
	LaunchedEffect(snackBarError) {
		if (!snackBarError.isNullOrBlank()) {
			snackbarHostState.showSnackbar(
				message = snackBarError,
				duration = SnackbarDuration.Short
			)
		}
	}

	// The host for Snackbars
	SnackbarHost(hostState = snackbarHostState)
}
