package com.yan.rubotimer.ui.screen.timer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yan.rubotimer.data.local.entity.SolveHistory
import com.yan.rubotimer.domain.usecase.AddSolveUseCase
import com.yan.rubotimer.utils.ScrambleGenerator
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.DecimalFormat

class TimerViewModel(
    private val addSolveUseCase: AddSolveUseCase
) : ViewModel() {

    private val _time = MutableStateFlow(0L)
    val time = _time.asStateFlow()

    private val _isRunning = MutableStateFlow(false)
    val isRunning = _isRunning.asStateFlow()

    private val _scramble = MutableStateFlow(ScrambleGenerator.generate())
    val scramble = _scramble.asStateFlow()

    private var timerJob: Job? = null

    fun startTimer() {
        if (_isRunning.value) return
        _isRunning.value = true
        timerJob = viewModelScope.launch {
            while (_isRunning.value) {
                delay(10)
                _time.value += 10
            }
        }
    }

    fun stopTimer() {
        if (!_isRunning.value) return
        _isRunning.value = false
        timerJob?.cancel()

        val finalTime = _time.value
        val scrambleText = _scramble.value

        viewModelScope.launch {
            addSolveUseCase(
                SolveHistory(
                    id = 0,
                    scramble = scrambleText,
                    timeMillis = finalTime,
                    date = System.currentTimeMillis()
                )
            )
            _time.value = 0L
            _scramble.value = ScrambleGenerator.generate()
        }
    }

    fun toggleTimer() {
        if (_isRunning.value) stopTimer() else startTimer()
    }

    fun formatTime(): String {
        val seconds = _time.value / 1000.0
        val df = DecimalFormat("#0.00")
        return "${df.format(seconds)}s"
    }

    fun refreshScramble() {
        _scramble.value = ScrambleGenerator.generate()
    }
}
