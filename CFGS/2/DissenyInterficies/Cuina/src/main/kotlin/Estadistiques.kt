package org.example.Model

data class Estadistiques(
    val platsEnElaboracio: Int = 0,
    val ingredientsCremats: Int = 0,
    val platsCaiguts: Int = 0,
    val comandesServides: Int = 0
) {
    fun actualitzaUI() {
        println("\n[ESTAT ACTUAL] ---------------------------")
        println("Plats en cuina: $platsEnElaboracio")
        println("Ingredients cremats: $ingredientsCremats")
        println("Plats caiguts: $platsCaiguts")
        println("Comandes finalitzades: $comandesServides")
        println("------------------------------------------\n")
    }
}