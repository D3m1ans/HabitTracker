package com.n1cks.core.domain.usecase

import com.n1cks.core.domain.model.Habit
import com.n1cks.core.domain.repository.HabitRepository

class UpdateHabitUseCase(
    private val repository: HabitRepository
) {
    suspend operator fun invoke(habit: Habit) {
        require(habit.title.isNotBlank()) { "Title cannot be empty" }
        require(habit.title.length <= 100) { "Title is too long" }
        repository.updateHabit(habit)
    }
}