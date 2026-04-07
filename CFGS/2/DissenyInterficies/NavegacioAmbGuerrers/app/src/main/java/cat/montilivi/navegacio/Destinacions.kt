package cat.montilivi.navegacio

import kotlinx.serialization.Serializable

@Serializable
object DestLlistaDeTerritoris

@Serializable
data class DetallDelTerritori(val idTerritori: String)

@Serializable
data class DetallDelGuerrer(val idGuerrer: String)

@Serializable
data class DetallDelClan(val idClan: String)



