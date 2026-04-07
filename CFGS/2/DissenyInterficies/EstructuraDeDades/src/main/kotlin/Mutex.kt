package org.example

import kotlinx.coroutines.delay
import kotlinx.coroutines.sync.Mutex

class GestorDeSessio{
    private val mutex = Mutex()
    private var usuarisActius = 0

    suspend fun registrarUsuaris(){
        val usuarisActuals = usuarisActius
        delay(2000)
        usuarisActius = usuarisActuals + 1
    }
}