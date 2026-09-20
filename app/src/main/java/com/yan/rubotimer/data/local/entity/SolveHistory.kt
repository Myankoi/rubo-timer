package com.yan.rubotimer.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "solve_history")
data class SolveHistory(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val timeMillis: Long,
    val scramble: String,
    val cubeType: String = "3x3",
    val date: Long = System.currentTimeMillis(),
    val sessionName: String = "Default"
)
