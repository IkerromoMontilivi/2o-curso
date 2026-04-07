package org.example

import io.github.aakira.napier.Napier
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.collect

fun main() = runBlocking {
    Napier.base(LoggerCuina())
    val restaurant = Restaurant()

    val jobEstadistiques = launch {
        restaurant.estadistiques.collect { estadistiques ->
            estadistiques.actualitzaUI()
        }
    }

    val jobMegafonia = launch {
        restaurant.megafonia.collect { missatge ->
            println("[MEGAFONIA] $missatge")
        }
    }

    val jobSubscripcioClients = launch {
        restaurant.obrePortes().collect { comanda ->
            launch {
                restaurant.rebreComanda(comanda)
            }
        }
    }

    delay(10000)

    println("\n---- TANCANT PORTES (No s'accepten mes clients) ----\n")
    jobSubscripcioClients.cancel()
0
    delay(5000)

    println("\n---- FINALITZANT JORNADA ----\n")
    jobEstadistiques.cancel()
    jobMegafonia.cancel()
    restaurant.tancar()
}