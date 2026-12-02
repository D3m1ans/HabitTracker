package com.n1cks.core.domain.usecase

import com.n1cks.core.domain.repository.HabitRepository

class DeleteHabitUseCase(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(id: Long) = repository.deleteHabit(id)
}