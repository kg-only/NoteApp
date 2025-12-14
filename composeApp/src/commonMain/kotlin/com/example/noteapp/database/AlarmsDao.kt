package com.example.noteapp.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import androidx.room.Upsert
import com.example.noteapp.domain.AlarmModel
import kotlinx.coroutines.flow.Flow

@Dao
interface AlarmsDao {
	@Query("SELECT * FROM alarms")
	fun getAll(): Flow<List<AlarmModel>>
	
	@Query("SELECT * FROM alarms WHERE id = :alarmId")
	suspend fun getById(alarmId: Int): AlarmModel?
	
	@Query("DELETE FROM alarms WHERE id = :alarmId")
	suspend fun deleteById(alarmId: Int)
	
	@Update
	suspend fun updateAlarm(alarm: AlarmModel)
	
	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insert(alarm: AlarmModel)
	
	@Query("DELETE FROM alarms")
	suspend fun deleteAll()

	@Query("DELETE FROM sqlite_sequence WHERE name='alarms'")
	suspend fun resetAutoIncrement()
}