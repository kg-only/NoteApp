package com.example.noteapp.platform

import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

expect fun httpClientEngine(): HttpClientEngine

val client = HttpClient(httpClientEngine()) {
	install(ContentNegotiation) {
		json(Json {
			ignoreUnknownKeys = true
			isLenient = true
		})
	}
}