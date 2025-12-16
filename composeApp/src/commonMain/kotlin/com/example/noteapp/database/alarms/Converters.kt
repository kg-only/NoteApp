package com.example.noteapp.database.alarms

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDateTime

class Converters {

	// Convert Set<LocalDateTime> to String
	@TypeConverter
	fun fromLocalDateTimeSet(value: Set<LocalDateTime>?): String? {
		return value?.joinToString(",") { it.toString() }
	}

	// Convert String back to Set<LocalDateTime>
	@TypeConverter
	fun toLocalDateTimeSet(value: String?): Set<LocalDateTime>? {
		return value
			?.split(",")
			?.map { LocalDateTime.parse(it) }
			?.toSet()
	}
}