package org.example

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.example.Traca.TracaPlat

object MagatzemResultats {
    private val platsServits = mutableListOf<TracaPlat>()
    private val mutex = Mutex()

    suspend fun afegeixPlatAcabat(plat: TracaPlat) {
        withContext(Dispatchers.IO) {
            mutex.withLock {
                platsServits.add(plat)
            }
        }
    }

    fun obtenirResultats(): List<TracaPlat> {
        return platsServits.toList()
    }
}