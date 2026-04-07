package org.example.Model

data class Comanda(
    val id: Int,
    val plats: List<Plat>,
    val tempsMaximEspera: Long
)