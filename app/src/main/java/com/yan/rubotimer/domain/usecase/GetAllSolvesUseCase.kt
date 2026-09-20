package com.yan.rubotimer.domain.usecase

import com.yan.rubotimer.data.local.entity.SolveHistory
import com.yan.rubotimer.data.repository.SolveRepository
import kotlinx.coroutines.flow.Flow

class GetAllSolvesUseCase(
    private val repository: SolveRepository
) {
    operator fun invoke(): Flow<List<SolveHistory>> = repository.getAllSolves()
}