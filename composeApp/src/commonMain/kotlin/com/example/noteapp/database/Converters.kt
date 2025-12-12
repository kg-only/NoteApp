package com.example.noteapp.database

import androidx.room.TypeConverter
import kotlinx.datetime.LocalDateTime
import kotlinx.datetime.TimeZone
import kotlinx.datetime.toInstant
import kotlinx.datetime.toLocalDateTime
import kotlin.time.ExperimentalTime

class Converters {
	
	@OptIn(ExperimentalTime::class)
	@TypeConverter
	fun fromLocalDateTime(ldt: LocalDateTime?): Long? {
		return ldt?.toInstant(TimeZone.UTC)?.toEpochMilliseconds()
	}
	
	@OptIn(ExperimentalTime::class)
	@TypeConverter
	fun toLocalDateTime(millis: Long?): LocalDateTime? {
		return millis?.let {
			kotlin.time.Instant.fromEpochMilliseconds(it).toLocalDateTime(TimeZone.UTC)
		}
	}
}
