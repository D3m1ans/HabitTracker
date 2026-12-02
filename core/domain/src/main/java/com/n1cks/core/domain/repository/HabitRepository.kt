package com.n1cks.core.domain.repository

import com.n1cks.core.domain.model.Habit
import com.n1cks.core.domain.model.HabitLog
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

interface HabitRepository {
    fun observeHabits(): Flow<List<Habit>>
    fun observeHabit(id: Long): Flow<Habit?>

    suspend fun addHabit(habit: Habit): Long
    suspend fun updateHabit(habit: Habit)
    suspend fun deleteHabit(id: Long)

    fun observeLogsForDate(data: LocalDate): Flow<List<HabitLog>>
    suspend fun setHabitCompleted(habitId: Long, date: LocalDate, completed: Boolean)

    suspend fun getHabitLog(habitId: Long, date: LocalDate): HabitLog?
    suspend fun updateHabitLog(log: HabitLog)
}