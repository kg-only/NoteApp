package com.example.noteapp.platform

import androidx.compose.runtime.Composable

@Composable
expect fun RequestPermission(onResult: (Boolean) -> Unit)