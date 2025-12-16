package com.example.noteapp.database.characters

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.noteapp.domain.Character
import com.example.noteapp.domain.Info
import kotlinx.coroutines.flow.Flow

@Dao
interface InfoDao {
	// Replace the existing row
	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insert(info: Info)
	
	// Get the stored info
	@Query("SELECT * FROM characterInfo")
	fun get(): Flow<Info?>
	
	// Optional: delete the existing info
	@Query("DELETE FROM characterInfo")
	suspend fun clear()
}