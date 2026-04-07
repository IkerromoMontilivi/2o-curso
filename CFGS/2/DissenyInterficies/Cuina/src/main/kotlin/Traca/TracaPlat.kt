package org.example.Traca

data class TracaPlat(
    val nomPlat: String,
    val tempsTotalPreparacio: Long,
    val detallIngredients: List<TracaIngredient>,
    val serveixPer: Int,
    val nomCuinerEmplatador: String
)