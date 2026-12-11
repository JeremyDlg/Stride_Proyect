package com.stride.app.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface HabitDao {
    @Query("SELECT * FROM habits")
    fun getAllHabits(): Flow<List<HabitEntity>>

    @Query("SELECT * FROM habits WHERE id = :idHabit")
    suspend fun getHabitById(idHabit: Int): HabitEntity?

    @Query("SELECT * FROM habits WHERE LOWER(name) = LOWER(:habitName) LIMIT 1")
    suspend fun getHabitByName(habitName: String): HabitEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHabit(habit: HabitEntity)

    @Update
    suspend fun updateHabit(habit: HabitEntity)

    @Query("DELETE FROM habits WHERE id = :idHabit")
    suspend fun deleteHabitById(idHabit: Int)
}
