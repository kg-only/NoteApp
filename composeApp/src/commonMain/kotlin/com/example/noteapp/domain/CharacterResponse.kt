package com.example.noteapp.domain

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
data class CharacterResponse(
	val info: Info,
	val results: List<Character>
)

@Serializable
@Entity(tableName = "characterInfo")
data class Info(
	@PrimaryKey val count: Int,
	val pages: Int,
	val next: String? = null,
	val prev: String? = null
)

@Serializable
@Entity(tableName = "character")
data class Character(
	@PrimaryKey val id: Int,
	val name: String,
	val status: String?,
	val species: String?,
	val type: String,
	val gender: String,
//	@Embedded
//	val origin: Location?,
//	@Embedded
//	val location: Location?,
	val image: String,
//	val episode: List<String>,
	val url: String,
	val created: String
)

@Serializable
data class Location(
	val name: String,
	val url: String
)
