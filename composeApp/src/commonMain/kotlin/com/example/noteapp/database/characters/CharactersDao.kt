package com.example.noteapp.database.characters

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.noteapp.domain.Character
import kotlinx.coroutines.flow.Flow

@Dao
interface CharactersDao {
	@Query("SELECT * FROM character")
	fun getAll(): Flow<List<Character>>
	
	@Query("SELECT * FROM character WHERE id = :id")
	suspend fun getById(id: Int): Character?
	
	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insertAll(list: List<Character>)
	
	@Query("DELETE FROM character")
	suspend fun deleteAll()
}