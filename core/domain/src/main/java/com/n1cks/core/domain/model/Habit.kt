package com.n1cks.core.domain.model

data class Habit(
    val id: Long = 0,
    val title: String,
    val description: String? = null,
    val emoji: String = "✅",
    val createdAt: Long = System.currentTimeMillis(),
    val targetDays: Int? = null
)
