package com.stride.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.stride.app.domain.model.Habit
import com.stride.app.domain.model.HabitFrequency
import java.time.LocalDate

@Entity(tableName = "habits")
data class HabitEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val name: String,
    val icon: String,
    val color: String,
    val frequency: HabitFrequency,
    val createdAt: LocalDate,
    val placeName: String?,
    val latitude: Double?,
    val longitude: Double?
)

fun HabitEntity.toDomain(): Habit {
    return Habit(
        id = id,
        name = name,
        icon = icon,
        color = color,
        frequency = frequency,
        createdAt = createdAt,
        placeName = placeName,
        latitude = latitude,
        longitude = longitude
    )
}

fun Habit.toEntity(): HabitEntity {
    return HabitEntity(
        id = id,
        name = name,
        icon = icon,
        color = color,
        frequency = frequency,
        createdAt = createdAt,
        placeName = placeName,
        latitude = latitude,
        longitude = longitude
    )
}
