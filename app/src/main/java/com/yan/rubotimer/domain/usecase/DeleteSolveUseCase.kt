package com.yan.rubotimer.domain.usecase

import com.yan.rubotimer.data.local.entity.SolveHistory
import com.yan.rubotimer.data.repository.SolveRepository

class DeleteSolveUseCase(
    private val repository: SolveRepository
) {
    suspend operator fun invoke(solve: SolveHistory) {
        repository.deleteSolve(solve)
    }
}