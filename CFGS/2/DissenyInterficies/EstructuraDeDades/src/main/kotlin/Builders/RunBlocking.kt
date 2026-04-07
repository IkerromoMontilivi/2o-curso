package org.example.Builders

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking

suspend fun descarregaFitxer(url : String): String {
    println("Iniciant descàrrega de: $url")
    delay(1000)
    println("Descàrrega completada de: $url")
    return "Contingut de $url"
}

suspend fun descarregaDosFitxers(){
    val fitxer1 = descarregaFitxer("http://exemple.com/fitxer1")
    val fitxer2 = descarregaFitxer("http://exemple.com/fitxer2")
    println("Tots els fitxers descarregats:")
}

fun Main(){
    println("Inici del programa")
    runBlocking {
        println("Entrant al runBlocking (Fil: ${Thread.currentThread().name})")
        descarregaDosFitxers()
        println("Sortint del runBlocking (Fil: ${Thread.currentThread().name})")
    }
    println("Fi del programa")
}