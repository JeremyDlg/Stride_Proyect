package com.stride.app.domain.repository

import com.stride.app.domain.model.Habit
import kotlinx.coroutines.flow.Flow

interface IHabitRepository {
    fun getHabits(): Flow<List<Habit>>
    suspend fun getById(id: Int): Habit?
    suspend fun getByName(name: String): Habit?
    suspend fun addHabit(habit: Habit)
    suspend fun updateHabit(habit: Habit)
    suspend fun deleteHabit(id: Int)
}
