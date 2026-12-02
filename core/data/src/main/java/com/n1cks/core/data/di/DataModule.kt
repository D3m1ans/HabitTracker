package com.n1cks.core.data.di

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.n1cks.core.data.local.dao.HabitDao
import com.n1cks.core.data.local.db.HabitDataBase
import com.n1cks.core.data.repository.HabitRepositoryImpl
import com.n1cks.core.domain.repository.HabitRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import jakarta.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): HabitDataBase =
        Room.databaseBuilder<HabitDataBase>(context, "habits.db")
            .setDriver(AndroidSQLiteDriver())
            .build()

    @Provides
    fun provideHabitDao(db: HabitDataBase): HabitDao = db.habitDao()

    @Provides
    @Singleton
    fun provideHabitRepository(dao: HabitDao): HabitRepository = HabitRepositoryImpl(dao)
}