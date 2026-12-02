package com.n1cks.core.domain.usecase

import com.n1cks.core.domain.model.Habit
import com.n1cks.core.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow

class ObserveHabitUseCase(
    private val repository: HabitRepository
) {
    operator fun invoke(id: Long): Flow<Habit?> = repository.observeHabit(id)
}