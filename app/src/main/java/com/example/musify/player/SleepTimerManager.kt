package com.example.musify.player

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

object SleepTimerManager {

    private val scope = CoroutineScope(Dispatchers.Default)
    private var timerJob: Job? = null
    private var onFinishedCallback: (() -> Unit)? = null

    private val _totalSeconds = MutableStateFlow(0)
    val totalSeconds: StateFlow<Int> = _totalSeconds.asStateFlow()

    private val _remainingSeconds = MutableStateFlow(0)
    val remainingSeconds: StateFlow<Int> = _remainingSeconds.asStateFlow()

    private val _isPaused = MutableStateFlow(false)
    val isPaused: StateFlow<Boolean> = _isPaused.asStateFlow()

    private val _volumeFactor = MutableStateFlow(1.0f)
    val volumeFactor: StateFlow<Float> = _volumeFactor.asStateFlow()

    fun startTimer(minutes: Int, onFinished: () -> Unit) {
        timerJob?.cancel()
        if (minutes <= 0) {
            cancelTimer()
            return
        }

        onFinishedCallback = onFinished
        _totalSeconds.value = minutes * 60
        _remainingSeconds.value = minutes * 60
        _isPaused.value = false
        _volumeFactor.value = 1.0f

        startJob()
    }

    fun pauseTimer() {
        _isPaused.value = true
    }

    fun resumeTimer() {
        if (_remainingSeconds.value > 0) {
            _isPaused.value = false
        }
    }

    fun cancelTimer() {
        timerJob?.cancel()
        _totalSeconds.value = 0
        _remainingSeconds.value = 0
        _isPaused.value = false
        _volumeFactor.value = 1.0f
        onFinishedCallback = null
    }

    private fun startJob() {
        timerJob?.cancel()
        timerJob = scope.launch {
            while (isActive) {
                delay(1000L)
                if (!_isPaused.value && _remainingSeconds.value > 0) {
                    _remainingSeconds.value -= 1

                    // Gradual volume reduction during final 60 seconds
                    val rem = _remainingSeconds.value
                    if (rem in 1..60) {
                        _volumeFactor.value = rem / 60.0f
                    } else if (rem == 0) {
                        _volumeFactor.value = 0.0f
                        onFinishedCallback?.invoke()
                        cancelTimer()
                        break
                    }
                }
            }
        }
    }
}