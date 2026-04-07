package org.example.Builders

import kotlinx.coroutines.runBlocking

fun main():Unit = runBlocking {
    println("Inici del main (Fil: ${Thread.currentThread().name})")
    
}