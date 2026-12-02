package com.n1cks.core.domain.usecase

import com.n1cks.core.domain.model.HabitLog
import com.n1cks.core.domain.repository.HabitRepository
import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

class ObserveLogsForDateUseCase(
    private val repository: HabitRepository
) {
    operator fun invoke(date: LocalDate): Flow<List<HabitLog>> = repository.observeLogsForDate(date)
}