package com.n1cks.core.domain.usecase

import com.n1cks.core.domain.model.Habit
import com.n1cks.core.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ObserveHabitsUseCase(
    private val repository: HabitRepository
) {
    operator fun invoke(): Flow<List<Habit>> =
        repository.observeHabits().map { habits ->
            habits.sortedByDescending { it.createdAt }
        }
}