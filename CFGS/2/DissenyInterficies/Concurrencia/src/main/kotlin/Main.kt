package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Fil: ${Thread.currentThread().name} - Inici de peticio de dades")
    val dades =  descarregarDadesBloquejant("www.joquese.cat")
    println("Fil: ${Thread.currentThread().name} - Mec1")
    println("Dades: $dades")
}

fun descarregarDadesBloquejant(string: String) : String {
    val esperaTotal: Long = 8000
    val intervals = 8

    for(i in 1..intervals) {
        Thread.sleep(esperaTotal / intervals)
        println("Fil: ${Thread.currentThread().name}" +
                " - Descarregant: ${i * 100 / intervals}%")
    }
    return "Dades descarregades"
}
