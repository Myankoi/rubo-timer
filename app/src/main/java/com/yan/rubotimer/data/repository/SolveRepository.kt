package com.yan.rubotimer.data.repository

import com.yan.rubotimer.data.datastore.PreferencesManager
import com.yan.rubotimer.data.local.dao.SolveDao
import com.yan.rubotimer.data.local.entity.SolveHistory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SolveRepository @Inject constructor(
    private val solveDao: SolveDao,
    private val preferencesManager: PreferencesManager
) {

    // 🔹 Room Operations
    fun getAllSolves(): Flow<List<SolveHistory>> = solveDao.getAllSolves()

    fun getSolvesByCubeType(cubeType: String): Flow<List<SolveHistory>> =
        solveDao.getSolvesByCubeType(cubeType)

    suspend fun insertSolve(solve: SolveHistory) = solveDao.insertSolve(solve)

    suspend fun deleteSolve(solve: SolveHistory) = solveDao.deleteSolve(solve)

    suspend fun clearAll() = solveDao.clearAll()

    // 🔹 DataStore Operations
    val isDarkMode = preferencesManager.isDarkMode
    val lastCubeType = preferencesManager.lastCubeType
    val bestTime = preferencesManager.bestTime

    suspend fun setDarkMode(enabled: Boolean) = preferencesManager.setDarkMode(enabled)

    suspend fun setLastCubeType(type: String) = preferencesManager.setLastCubeType(type)

    suspend fun setBestTime(timeMillis: Long) = preferencesManager.setBestTime(timeMillis)
}