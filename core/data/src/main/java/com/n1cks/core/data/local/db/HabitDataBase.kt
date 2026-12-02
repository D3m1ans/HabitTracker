package com.n1cks.core.data.local.db

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.n1cks.core.data.local.dao.HabitDao
import com.n1cks.core.data.local.entity.HabitEntity
import com.n1cks.core.data.local.entity.HabitLogEntity

@Database(entities = [HabitEntity::class, HabitLogEntity::class], version = 1, exportSchema = false)
abstract class HabitDataBase : RoomDatabase() {
    abstract fun habitDao(): HabitDao
}
