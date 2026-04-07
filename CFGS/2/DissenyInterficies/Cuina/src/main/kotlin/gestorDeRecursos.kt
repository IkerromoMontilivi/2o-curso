package org.example

import Model.Cuiner
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.sync.Semaphore

object GestorDeRecursos {
    val canalCuiners = Channel<Cuiner>(5)

    init {
        val noms = listOf("Jordi", "Marta", "Pere", "Anna", "Lluís")
        noms.forEachIndexed { index, nom ->
            canalCuiners.trySend(Cuiner(index + 1, nom))
        }
    }
    private val semaforFogons = Semaphore(2)
    private val semaforForn = Semaphore(1)
    private val semaforTaulesDeTall = Semaphore(3)
    private val semaforBatidora = Semaphore(1)
    private val semaforNevera = Semaphore(5)
    private val semaforBarbacoa = Semaphore(1)

    fun getEinaSemafor(recurs: TipusRecurs): Semaphore {
        return when (recurs) {
            TipusRecurs.FOGONS -> semaforFogons
            TipusRecurs.FORN -> semaforForn
            TipusRecurs.TAULA -> semaforTaulesDeTall
            TipusRecurs.BATIDORA -> semaforBatidora
            TipusRecurs.NEVERA -> semaforNevera
            TipusRecurs.BARBACOA -> semaforBarbacoa
        }
    }
}





