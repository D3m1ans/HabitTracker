package com.n1cks.core.data.local.mapper

import android.os.Build
import androidx.annotation.RequiresApi
import com.n1cks.core.data.local.entity.HabitEntity
import com.n1cks.core.data.local.entity.HabitLogEntity
import com.n1cks.core.domain.model.Habit
import com.n1cks.core.domain.model.HabitLog
import java.time.LocalDate

fun HabitEntity.toDomain() = Habit(
    id = id,
    title = title,
    description = description,
    emoji = emoji,
    createdAt = createdAt,
    targetDays = targetDays
)

fun Habit.toEntity() = HabitEntity(
    id = id,
    title = title,
    description = description,
    emoji = emoji,
    createdAt = createdAt,
    targetDays = targetDays
)

@RequiresApi(Build.VERSION_CODES.O)
fun HabitLogEntity.toDomain() = HabitLog(
    id = id,
    habitId = habitId,
    date = LocalDate.ofEpochDay(date),
    isCompleted = isCompleted
)

@RequiresApi(Build.VERSION_CODES.O)
fun HabitLog.toEntity() = HabitLogEntity(
    id = id,
    habitId = habitId,
    date = date.toEpochDay(),
    isCompleted = isCompleted
)