package m7.modul.piedrapapeltijeralagartospock.model

import m7.modul.piedrapapeltijeralagartospock.model.enums.Eleccions


data class Rival(
    val victories: Int = 0,
    val derrotes: Int = 0,
    val eleccio: Eleccions = Eleccions.CAP,
    val nom: String = listOf(
        "Marc", "Laia", "Pau", "Julia", "Pol",
        "Anna", "Carla", "Nil", "Oriol", "Marta",
        "Arnau", "Silvia", "Enric", "Nuria", "Aleix", "Neus"
    ).random()
)