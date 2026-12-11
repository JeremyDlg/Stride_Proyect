package com.stride.app.data.local

import com.stride.app.domain.model.Habit
import com.stride.app.domain.repository.IHabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HabitRoomRepository(private val habitDao: HabitDao) : IHabitRepository {
    override fun getHabits(): Flow<List<Habit>> {
        return habitDao.getAllHabits().map { entities -> entities.map { it.toDomain() } }
    }

    override suspend fun getById(id: Int): Habit? {
        return habitDao.getHabitById(id)?.toDomain()
    }

    override suspend fun getByName(name: String): Habit? {
        return habitDao.getHabitByName(name.trim())?.toDomain()
    }

    override suspend fun addHabit(habit: Habit) {
        habitDao.insertHabit(habit.toEntity())
    }

    override suspend fun updateHabit(habit: Habit) {
        habitDao.updateHabit(habit.toEntity())
    }

    override suspend fun deleteHabit(id: Int) {
        habitDao.deleteHabitById(id)
    }
}
