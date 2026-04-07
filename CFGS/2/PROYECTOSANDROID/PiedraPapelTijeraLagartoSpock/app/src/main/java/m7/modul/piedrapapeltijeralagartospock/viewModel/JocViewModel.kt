package m7.modul.piedrapapeltijeralagartospock.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import m7.modul.piedrapapeltijeralagartospock.model.Dades.rivals
import m7.modul.piedrapapeltijeralagartospock.model.Rival
import m7.modul.piedrapapeltijeralagartospock.model.enums.Eleccions
import m7.modul.piedrapapeltijeralagartospock.preferences.PreferencesDataStore

class JocViewModel : ViewModel() {

    var rondesPerGuanyar by mutableStateOf(3)
    var modeDeJoc by mutableStateOf("CLASSIC")
    var nomJugador by mutableStateOf("Tu")
    var estat by mutableStateOf(JocEstat())

    fun inicialitzarPreferencies(preferences: PreferencesDataStore) {
        viewModelScope.launch {
            rondesPerGuanyar = preferences.roundsToWinFlow().first()
            modeDeJoc = preferences.gameModeFlow().first()
            nomJugador = preferences.playerNameFlow().first()
            estat = estat.copy(nom = nomJugador)
        }
    }

    fun Jugar(eleccio: Eleccions) {
        estat = estat.copy(
            eleccioJugador = eleccio,
            resultatPartida = 3
        )

        viewModelScope.launch(Dispatchers.IO) {
            delay(1000)

            val limit = if (modeDeJoc == "CLASSIC") 3 else 5
            val eleccioRival = Eleccions.entries.take(limit).random()

            var pGuanyats = estat.partidesGuanyades
            var pJugades = estat.partidesJugades
            var nouResultat = 2

            var rivalActualitzat = estat.rival.copy(eleccio = eleccioRival)

            if (eleccio == eleccioRival) {
                nouResultat = 2
            } else {
                pJugades++
                val guanya = determinarGuanyador(eleccio, eleccioRival)
                if (guanya) {
                    pGuanyats++
                    rivalActualitzat = rivalActualitzat.copy(derrotes = rivalActualitzat.derrotes + 1)
                    nouResultat = 0
                } else {
                    rivalActualitzat = rivalActualitzat.copy(victories = rivalActualitzat.victories + 1)
                    nouResultat = 1
                }
            }

            withContext(Dispatchers.Main) {
                estat = estat.copy(
                    rival = rivalActualitzat,
                    partidesGuanyades = pGuanyats,
                    partidesJugades = pJugades,
                    resultatPartida = nouResultat
                )

                if (estat.partidesGuanyades >= rondesPerGuanyar) {
                    rivals.add(estat.rival)
                    estat = estat.copy(botoContinuar = true)
                } else if (estat.rival.victories >= rondesPerGuanyar) {
                    rivals.add(estat.rival)
                    estat = estat.copy(botoFinalitzar = true)
                }
            }
        }
    }

    private fun determinarGuanyador(jugador: Eleccions, rival: Eleccions): Boolean {
        return when (jugador) {
            Eleccions.TISSORES -> rival == Eleccions.PAPER || rival == Eleccions.LAGARTO
            Eleccions.PAPER -> rival == Eleccions.PEDRA || rival == Eleccions.SPOCK
            Eleccions.PEDRA -> rival == Eleccions.LAGARTO || rival == Eleccions.TISSORES
            Eleccions.SPOCK -> rival == Eleccions.TISSORES || rival == Eleccions.PEDRA
            Eleccions.LAGARTO -> rival == Eleccions.SPOCK || rival == Eleccions.PAPER
            Eleccions.CAP -> false
        }
    }

    fun resetPerNouRival() {
        estat = estat.copy(
            partidesGuanyades = 0,
            partidesJugades = 0,
            botoContinuar = false,
            botoFinalitzar = false,
            resultatPartida = 2,
            rival = Rival()
        )
    }
}

data class JocEstat(
    val resultatPartida: Int = 2,
    val eleccioJugador: Eleccions = Eleccions.CAP,
    val partidesJugades: Int = 0,
    val partidesGuanyades: Int = 0,
    val rival: Rival = Rival(),
    val botoContinuar: Boolean = false,
    val botoFinalitzar: Boolean = false,
    val nom: String = "Tu"
)