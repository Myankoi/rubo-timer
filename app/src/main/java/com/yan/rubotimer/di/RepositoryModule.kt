package com.yan.rubotimer.di

import android.content.Context
import com.yan.rubotimer.data.datastore.PreferencesManager
import com.yan.rubotimer.data.local.dao.SolveDao
import com.yan.rubotimer.data.repository.SolveRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun providePreferencesManager(@ApplicationContext context: Context): PreferencesManager =
        PreferencesManager(context)

    @Provides
    @Singleton
    fun provideSolveRepository(
        solveDao: SolveDao,
        preferencesManager: PreferencesManager
    ): SolveRepository = SolveRepository(solveDao, preferencesManager)
}