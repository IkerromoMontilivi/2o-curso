package m7.modul.simon.model

data class EstatJoc(
    val nomJugador: String = "Jugador",
    val tempsIluminat: Long = 600L,
    val tempsEntreIluminacions: Long = 200L,
    val sequencia: List<ColorJoc> = emptyList(),
    val rondaActual: Int = 0,
    val indexEntradaUsuari: Int = 0,
    val faseJoc: FaseJoc = FaseJoc.INICI,
    val puntuacioFinal: Int = 0,
    val clauMostrarSequencia: Int = 0,
    val clauReiniciarTemps: Int = 0
)