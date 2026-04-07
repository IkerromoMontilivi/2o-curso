package org.example.Traca

import org.example.TipusRecurs

data class TracaIngredient(
    val nomIngredient: String,
    val recursUsat: TipusRecurs,
    val tempsTotal: Long,
    val nomCuiner: String
)
