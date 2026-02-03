package com.example.noteapp.domain

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.datetime.LocalDateTime

@Entity(tableName = "alarms")
data class AlarmModel(
	@PrimaryKey(autoGenerate = true) val id: Int = 0,
	val dates: Set<LocalDateTime>,
	val datesConst: Set<LocalDateTime>,
	val description: String,
	val isActive: Boolean = true
)