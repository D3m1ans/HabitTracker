package com.n1cks.core.domain.usecase

import com.n1cks.core.domain.repository.HabitRepository
import java.time.LocalDate

class ToggleHabitCompletedUseCase(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habitId: Long, date: LocalDate) {
        val log = repository.getHabitLog(habitId, date)
        if (log != null) {
            repository.updateHabitLog(log.copy(isCompleted = !log.isCompleted))
        } else {
            repository.setHabitCompleted(habitId, date, true)
        }
    }
}