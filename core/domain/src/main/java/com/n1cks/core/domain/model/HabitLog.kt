package com.n1cks.core.domain.model

import java.time.LocalDate

data class HabitLog(
    val id: Long = 0,
    val habitId: Long,
    val date: LocalDate,
    val isCompleted: Boolean = false
)
