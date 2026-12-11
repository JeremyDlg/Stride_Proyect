package com.stride.app.data.local

import androidx.room.TypeConverter
import com.stride.app.domain.model.HabitFrequency
import java.time.LocalDate

class Converters {
    @TypeConverter
    fun fromLocalDate(value: LocalDate?): String? {
        return value?.toString()
    }

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? {
        return value?.let { LocalDate.parse(it) }
    }

    @TypeConverter
    fun fromHabitFrequency(value: HabitFrequency?): String? {
        return value?.name
    }

    @TypeConverter
    fun toHabitFrequency(value: String?): HabitFrequency? {
        return value?.let { HabitFrequency.valueOf(it) }
    }
}
