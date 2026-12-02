package com.n1cks.core.data.repository

import android.os.Build
import androidx.annotation.RequiresApi
import com.n1cks.core.data.local.dao.HabitDao
import com.n1cks.core.data.local.entity.HabitLogEntity
import com.n1cks.core.data.local.mapper.toDomain
import com.n1cks.core.data.local.mapper.toEntity
import com.n1cks.core.domain.model.Habit
import com.n1cks.core.domain.model.HabitLog
import com.n1cks.core.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate

class HabitRepositoryImpl(
    private val dao: HabitDao
): HabitRepository {

    override fun observeHabits(): Flow<List<Habit>> =
        dao.observeHabits().map { list ->
            list.map { it.toDomain() }
        }

    override fun observeHabit(id: Long): Flow<Habit?> =
        dao.observeHabit(id).map { it.toDomain() }

    override suspend fun addHabit(habit: Habit): Long =
        dao.insertHabit(habit.toEntity())

    override suspend fun updateHabit(habit: Habit) =
        dao.updateHabit(habit.toEntity())

    override suspend fun deleteHabit(id: Long) =
        dao.deleteHabit(id)

    @RequiresApi(Build.VERSION_CODES.O)
    override fun observeLogsForDate(date: LocalDate): Flow<List<HabitLog>> =
        dao.observeLogs(date.toEpochDay()).map { list ->
            list.map { it.toDomain() }
        }

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun setHabitCompleted(
        habitId: Long,
        date: LocalDate,
        completed: Boolean
    ) = dao.saveLog(HabitLogEntity(habitId = habitId, date = date.toEpochDay(), isCompleted = completed))

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun getHabitLog(
        habitId: Long,
        date: LocalDate
    ): HabitLog? = dao.getLog(habitId, date.toEpochDay())?.toDomain()

    @RequiresApi(Build.VERSION_CODES.O)
    override suspend fun updateHabitLog(log: HabitLog) =
        dao.saveLog(log.toEntity())

}