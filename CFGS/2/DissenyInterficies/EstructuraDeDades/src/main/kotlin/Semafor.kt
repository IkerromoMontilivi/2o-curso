package org.example

import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlin.random.Random

class ProcessadorLimitat(val maxConcurrencia: Int){
    private val semafor = Semaphore(maxConcurrencia)

    private suspend fun intentaProcessar(id:Int){
        semafor.withPermit {
            println("La tasca $id està processant...")
            delay(Random.nextLong(500,1000))
            println("La tasca $id ha acabat de processar.")
        }
    }

    suspend fun processaLot(tasques : List<Int>){
        coroutineScope {
            println("Iniciem el lot de ${tasques.size} tasques")

            tasques.map{ idTasca ->
            launch { intentaProcessar(idTasca) } }
        }
    }
}

suspend fun main(){
    val processador = ProcessadorLimitat(maxConcurrencia = 3)
    processador.processaLot((1..10).toList())
}