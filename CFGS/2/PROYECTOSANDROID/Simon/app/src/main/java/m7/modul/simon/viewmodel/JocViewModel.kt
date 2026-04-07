package m7.modul.simon.viewModel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import m7.modul.simon.dades.Dades
import m7.modul.simon.model.ColorJoc
import m7.modul.simon.model.FaseJoc
import m7.modul.simon.preferences.PreferenciesDataStore
import m7.modul.simon.model.EstatJoc

class JocViewModel(application: Application) : AndroidViewModel(application) {

    private val preferenciesDataStore = PreferenciesDataStore(application.applicationContext)

    var estat by mutableStateOf(EstatJoc())
        private set

    init {
        viewModelScope.launch {
            preferenciesDataStore.preferencies.collect { (nom, tempsOn, tempsOff) ->
                estat = estat.copy(
                    nomJugador = nom,
                    tempsIluminat = tempsOn,
                    tempsEntreIluminacions = tempsOff
                )

                Dades.nomJugador = nom
                Dades.tempsIluminat = tempsOn
                Dades.tempsEntreIluminacions = tempsOff
            }
        }
    }

    fun guardarPreferencies(
        nomJugador: String,
        tempsIluminat: Long,
        tempsEntreIluminacions: Long
    ) {
        viewModelScope.launch {
            preferenciesDataStore.guardarNomJugador(nomJugador)
            preferenciesDataStore.guardarTempsIluminat(tempsIluminat)
            preferenciesDataStore.guardarTempsEntreIluminacions(tempsEntreIluminacions)
        }

        Dades.nomJugador = nomJugador
        Dades.tempsIluminat = tempsIluminat
        Dades.tempsEntreIluminacions = tempsEntreIluminacions

        estat = estat.copy(
            nomJugador = nomJugador,
            tempsIluminat = tempsIluminat,
            tempsEntreIluminacions = tempsEntreIluminacions
        )
    }

    fun iniciarPartida() {
        val primerColor = ColorJoc.entries.random()

        estat = estat.copy(
            sequencia = listOf(primerColor),
            rondaActual = 1,
            indexEntradaUsuari = 0,
            faseJoc = FaseJoc.MOSTRANT_SEQUENCIA,
            puntuacioFinal = 0,
            clauMostrarSequencia = estat.clauMostrarSequencia + 1,
            clauReiniciarTemps = estat.clauReiniciarTemps + 1
        )

        Dades.puntuacioFinal = 0
    }

    fun sequenciaMostrada() {
        if (estat.faseJoc == FaseJoc.MOSTRANT_SEQUENCIA) {
            estat = estat.copy(
                faseJoc = FaseJoc.TORN_USUARI,
                indexEntradaUsuari = 0,
                clauReiniciarTemps = estat.clauReiniciarTemps + 1
            )
        }
    }

    fun comprovarTapUsuari(colorPremut: ColorJoc) {
        if (estat.faseJoc != FaseJoc.TORN_USUARI) return
        if (estat.sequencia.isEmpty()) return

        val colorCorrecte = estat.sequencia[estat.indexEntradaUsuari]

        if (colorPremut != colorCorrecte) {
            perdrePartida()
            return
        }

        val nouIndex = estat.indexEntradaUsuari + 1

        if (nouIndex == estat.sequencia.size) {
            val novaSequencia = estat.sequencia + ColorJoc.entries.random()

            estat = estat.copy(
                faseJoc = FaseJoc.ESPERANT,
                indexEntradaUsuari = nouIndex
            )

            viewModelScope.launch {
                delay(1000)

                estat = estat.copy(
                    sequencia = novaSequencia,
                    rondaActual = estat.rondaActual + 1,
                    indexEntradaUsuari = 0,
                    faseJoc = FaseJoc.MOSTRANT_SEQUENCIA,
                    clauMostrarSequencia = estat.clauMostrarSequencia + 1,
                    clauReiniciarTemps = estat.clauReiniciarTemps + 1
                )
            }
        } else {
            estat = estat.copy(
                indexEntradaUsuari = nouIndex,
                clauReiniciarTemps = estat.clauReiniciarTemps + 1
            )
        }
    }

    fun tempsEsgotat() {
        if (estat.faseJoc == FaseJoc.TORN_USUARI) {
            perdrePartida()
        }
    }

    fun reiniciarJoc() {
        estat = estat.copy(
            sequencia = emptyList(),
            rondaActual = 0,
            indexEntradaUsuari = 0,
            faseJoc = FaseJoc.INICI,
            puntuacioFinal = 0,
            clauMostrarSequencia = 0,
            clauReiniciarTemps = 0
        )

        Dades.puntuacioFinal = 0
    }

    private fun perdrePartida() {
        val puntuacio = (estat.rondaActual - 1).coerceAtLeast(0)

        estat = estat.copy(
            faseJoc = FaseJoc.PERDUT,
            puntuacioFinal = puntuacio
        )

        Dades.puntuacioFinal = puntuacio
    }
}
