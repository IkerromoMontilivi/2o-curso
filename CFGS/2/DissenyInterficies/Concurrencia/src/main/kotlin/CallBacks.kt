package org.example

import kotlin.random.Random

fun main(){
    println("Fil: ${Thread.currentThread().name} - Inici de proces de login")
    fesLogin("usuari","motDePas"){usuari ->
        obtenPerfil(usuari){perfil ->
            obtenAmics(perfil){amics ->
                println("Llista d'amics: ${amics} - Fil: ${Thread.currentThread().name}")
            }
            println("Proces completat! El perfil de l'usuari ${usuari.id} es: ${perfil} - Fil: ${Thread.currentThread().name}" )
        }
        println("Login completat! - Fil: ${Thread.currentThread().name}")
    }
}

fun fesLogin(string: String, string2: String, onSucces: (Usuari) -> Unit) {
    Thread{
        Thread.sleep(esperaParcial)
        val usuari = Usuari("usuari_${Random.nextInt(100)}")
        println("L'usuari ${usuari.id} ha fet login - Fil: ${Thread.currentThread().name}")
        onSucces(usuari)
    }.start()
}

fun obtenPerfil(usuari: Usuari, onSucces: (Perfil) -> Unit) {
    Thread{
        Thread.sleep(esperaParcial)
        val perfil = Perfil(usuari.id, info="Perfil de l'usuari ${usuari.id}")
        println("El perfil es: ${perfil} - Fil: ${Thread.currentThread().name}")
        onSucces(perfil)
    }.start()
}

fun obtenAmics(perfil: Perfil, onSucces: (List<Amic>) -> Unit) {
    Thread{
        Thread.sleep(esperaParcial)
        val amics = listOf(Amic("amic_${Random.nextInt(100)}"), Amic("amic_${Random.nextInt(100)})"))
        println("Els amics son: ${amics} - Fil: ${Thread.currentThread().name}")
        onSucces(amics)
    }.start()
}
