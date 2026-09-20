package com.yan.rubotimer.di


import android.content.Context
import androidx.room.Room
import com.yan.rubotimer.data.local.AppDatabase
import com.yan.rubotimer.data.local.dao.SolveDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "cube_timer_db"
        ).build()

    @Provides
    fun provideSolveDao(db: AppDatabase): SolveDao = db.solveDao()
}