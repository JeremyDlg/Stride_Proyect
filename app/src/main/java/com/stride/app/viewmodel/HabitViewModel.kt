package com.stride.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.stride.app.StrideApp
import com.stride.app.domain.model.Habit
import com.stride.app.domain.repository.IHabitRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HabitViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: IHabitRepository = (application as StrideApp).habitRepository

    val habits: StateFlow<List<Habit>> = repository.getHabits()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    suspend fun getHabitById(id: Int): Habit? {
        return repository.getById(id)
    }

    suspend fun getHabitByName(name: String): Habit? {
        return repository.getByName(name)
    }

    fun saveHabit(habit: Habit, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.addHabit(habit)
            onComplete()
        }
    }

    fun updateHabit(habit: Habit, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.updateHabit(habit)
            onComplete()
        }
    }

    fun removeHabit(id: Int, onComplete: () -> Unit) {
        viewModelScope.launch {
            repository.deleteHabit(id)
            onComplete()
        }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(HabitViewModel::class.java)) {
                return HabitViewModel(application) as T
            } else {
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }
}
