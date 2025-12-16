package com.example.noteapp.database

import androidx.room.RoomDatabaseConstructor
import com.example.noteapp.database.alarms.Database

@Suppress("KotlinNoActualForExpect")
expect object DatabaseConstructor : RoomDatabaseConstructor<Database> {
    override fun initialize(): Database
}