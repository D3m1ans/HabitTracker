package com.n1cks.core.domain.usecase

import com.n1cks.core.domain.repository.HabitRepository
import java.time.LocalDate

class SetHabitCompletedUseCase(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habitId: Long, date: LocalDate, completed: Boolean) =
        repository.setHabitCompleted(habitId, date, completed)
}