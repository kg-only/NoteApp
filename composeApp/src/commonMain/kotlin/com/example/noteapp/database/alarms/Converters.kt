package com.example.noteapp.database.alarms

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDateTime

class Converters {

	@TypeConverter
	fun fromLocalDateTimeSet(value: Set<LocalDateTime>): String {
		return value.joinToString("|") { it.toString() }
	}

	@TypeConverter
	fun toLocalDateTimeSet(value: String): Set<LocalDateTime> {
		if (value.isBlank()) return emptySet()

		return value
			.split("|")
			.map(LocalDateTime::parse)
			.toSet()
	}
}
