package com.yan.rubotimer.data.local.dao


import androidx.room.*
import com.yan.rubotimer.data.local.entity.SolveHistory
import kotlinx.coroutines.flow.Flow

@Dao
interface SolveDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSolve(solve: SolveHistory)

    @Query("SELECT * FROM solve_history ORDER BY date DESC")
    fun getAllSolves(): Flow<List<SolveHistory>>

    @Query("SELECT * FROM solve_history WHERE cubeType = :cubeType ORDER BY date DESC")
    fun getSolvesByCubeType(cubeType: String): Flow<List<SolveHistory>>

    @Query("DELETE FROM solve_history")
    suspend fun clearAll()

    @Delete
    suspend fun deleteSolve(solve: SolveHistory)
}
