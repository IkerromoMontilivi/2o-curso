package org.example

import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import kotlin.random.Random

suspend fun fesLoginAsync(string: String, string2: String) : Usuari{

    delay(esperaParcial)
        val usuari = Usuari("usuari_${Random.nextInt(100)}")
        println("L'usuari ${usuari.id} ha fet login - Fil: ${Thread.currentThread().name}")
        return usuari

}

suspend fun obtenPerfilAsync(usuari: Usuari) : Perfil {

    delay(esperaParcial)
        val perfil = Perfil(usuari.id, info="Perfil de l'usuari ${usuari.id}")
        println("El perfil es: ${perfil} - Fil: ${Thread.currentThread().name}")
        return perfil

}

suspend fun obtenAmicsAsync(perfil: Perfil) : List<Amic> {

    delay(esperaParcial)
        val amics = listOf(Amic("amic_${Random.nextInt(100)}"), Amic("amic_${Random.nextInt(100)})"))
        println("Els amics son: ${amics} - Fil: ${Thread.currentThread().name}")
        return amics

}

fun main() = runBlocking {
    println("Inici de proces de login - Fil: ${Thread.currentThread().name}")
    val usuari = fesLoginAsync("usuari","motDePas")
    val perfil = obtenPerfilAsync(usuari)
    val amics = obtenAmicsAsync(perfil)
    println("Proces completat! Els amics son: ${amics} - Fil: ${Thread.currentThread().name}" ) 

}