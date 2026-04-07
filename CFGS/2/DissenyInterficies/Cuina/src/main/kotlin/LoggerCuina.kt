package org.example

import io.github.aakira.napier.Antilog
import io.github.aakira.napier.LogLevel
import io.github.aakira.napier.Napier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class LoggerCuina : Antilog() {
    override fun performLog(priority: LogLevel, tag: String?, throwable: Throwable?, message: String?) {
        kotlinx.coroutines.runBlocking(Dispatchers.IO) {
            log(priority, tag, message)
        }
    }

    private suspend fun log(priority: LogLevel, tag: String?, message: String?) = withContext(Dispatchers.IO) {
        if (message != null) {
            val threadName = Thread.currentThread().name
            if (priority >= LogLevel.WARNING) {
                println("[$threadName] Problema: $message; Procedencia: $tag")
            } else {
                println("[$threadName] Avis de cuina: $message; Procedencia: $tag")
            }
        }
    }
}