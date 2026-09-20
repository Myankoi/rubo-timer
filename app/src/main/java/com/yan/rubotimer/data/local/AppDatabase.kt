package com.yan.rubotimer.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.yan.rubotimer.data.local.dao.SolveDao
import com.yan.rubotimer.data.local.entity.SolveHistory

@Database(
    entities = [SolveHistory::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun solveDao(): SolveDao
}