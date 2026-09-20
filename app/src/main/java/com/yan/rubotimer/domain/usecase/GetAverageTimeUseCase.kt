package com.yan.rubotimer.domain.usecase

import com.yan.rubotimer.data.repository.SolveRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class GetAverageTimeUseCase(
    private val repository: SolveRepository
) {
    operator fun invoke(): Flow<Double> =
        repository.getAllSolves().map { list ->
            if (list.isNotEmpty()) list.map { it.timeMillis }.average() else 0.0
        }
}