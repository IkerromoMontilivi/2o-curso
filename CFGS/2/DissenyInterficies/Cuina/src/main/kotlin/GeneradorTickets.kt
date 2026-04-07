package org.example

import java.util.concurrent.atomic.AtomicInteger

object GeneradorTickets {
    private val ultimIdGenerat = AtomicInteger(0)

    fun generaNouId(): Int {
        return ultimIdGenerat.incrementAndGet()
    }
}