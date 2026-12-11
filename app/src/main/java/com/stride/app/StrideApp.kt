package com.stride.app

import android.app.Application
import com.stride.app.data.local.AppDatabase
import com.stride.app.data.local.HabitRoomRepository
import com.stride.app.domain.repository.IHabitRepository

class StrideApp : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val habitRepository: IHabitRepository by lazy {
        HabitRoomRepository(database.habitDao())
    }
}
