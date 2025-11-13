package com.example.leitwarte


import kotlinx.coroutines.*

class Watchdog(
    private val timeoutMillis: Long,
    private val scope: CoroutineScope,
    private val onTimeout: () -> Unit
) {
    private var job: Job? = null

    fun start() {
        stop()
        job = scope.launch {
            delay(timeoutMillis)
            onTimeout()
        }
    }

    fun reset() = start()
    fun stop() {
        job?.cancel()
        job = null
    }
}
