package m7.modul.simon.ui.pantalles

import android.media.AudioManager
import android.media.ToneGenerator
import android.view.HapticFeedbackConstants
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay
import m7.modul.simon.Navigation.DestiFinal
import m7.modul.simon.dades.Dades
import m7.modul.simon.model.ColorJoc
import m7.modul.simon.model.FaseJoc
import m7.modul.simon.viewModel.JocViewModel

@Composable
fun PantallaJoc(navigationController: NavHostController) {

    val jocViewModel: JocViewModel = viewModel()
    val estat = jocViewModel.estat
    val view = LocalView.current

    var colorIluminat by remember { mutableStateOf<ColorJoc?>(null) }
    var progresTemps by remember { mutableFloatStateOf(1f) }

    val generadorSo = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 100) }

    DisposableEffect(Unit) {
        onDispose {
            generadorSo.release()
        }
    }

    fun reproduirFeedback(colorJoc: ColorJoc) {
        view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)

        when (colorJoc) {
            ColorJoc.VERMELL -> generadorSo.startTone(ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 150)
            ColorJoc.BLAU -> generadorSo.startTone(ToneGenerator.TONE_CDMA_ABBR_ALERT, 150)
            ColorJoc.VERD -> generadorSo.startTone(ToneGenerator.TONE_PROP_BEEP, 150)
            ColorJoc.GROC -> generadorSo.startTone(ToneGenerator.TONE_PROP_ACK, 150)
        }
    }

    LaunchedEffect(Unit) {
        jocViewModel.reiniciarJoc()
    }

    LaunchedEffect(estat.clauMostrarSequencia, estat.faseJoc) {
        if (estat.faseJoc == FaseJoc.MOSTRANT_SEQUENCIA && estat.sequencia.isNotEmpty()) {
            colorIluminat = null
            delay(250)

            estat.sequencia.forEach { color ->
                colorIluminat = color
                delay(50)
                reproduirFeedback(color)
                delay(estat.tempsIluminat)
                colorIluminat = null
                delay(estat.tempsEntreIluminacions)
            }

            jocViewModel.sequenciaMostrada()
        }
    }

    LaunchedEffect(estat.faseJoc, estat.clauReiniciarTemps) {
        if (estat.faseJoc == FaseJoc.TORN_USUARI) {
            val tempsTotal = 3000L
            val pas = 50L
            var tempsActual = 0L

            progresTemps = 1f

            while (tempsActual < tempsTotal && jocViewModel.estat.faseJoc == FaseJoc.TORN_USUARI) {
                delay(pas)
                tempsActual += pas
                progresTemps = 1f - (tempsActual.toFloat() / tempsTotal.toFloat())
            }

            if (progresTemps <= 0f) {
                jocViewModel.tempsEsgotat()
            }
        } else {
            progresTemps = 1f
        }
    }

    LaunchedEffect(colorIluminat) {
        if (colorIluminat != null && estat.faseJoc == FaseJoc.TORN_USUARI) {
            delay(180)
            colorIluminat = null
        }
    }

    LaunchedEffect(estat.faseJoc) {
        if (estat.faseJoc == FaseJoc.PERDUT) {
            Dades.puntuacioFinal = estat.puntuacioFinal
            navigationController.navigate(DestiFinal)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Jugador: ${estat.nomJugador}",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Ronda: ${estat.rondaActual}",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.size(10.dp))

                if (estat.faseJoc == FaseJoc.TORN_USUARI) {
                    Text("Temps per prémer el següent color")
                    LinearProgressIndicator(
                        progress = { progresTemps.coerceIn(0f, 1f) },
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    Text(
                        text = when (estat.faseJoc) {
                            FaseJoc.INICI -> "Prem START per començar"
                            FaseJoc.MOSTRANT_SEQUENCIA -> "Observa la seqüència..."
                            FaseJoc.TORN_USUARI -> "Repeteix la seqüència"
                            FaseJoc.ESPERANT -> "Correcte!"
                            FaseJoc.PERDUT -> "Has perdut"
                        }
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BotoColorSimon(
                        colorJoc = ColorJoc.VERMELL,
                        estaIluminat = colorIluminat == ColorJoc.VERMELL,
                        habilitat = estat.faseJoc == FaseJoc.TORN_USUARI,
                        alClick = {
                            colorIluminat = ColorJoc.VERMELL
                            reproduirFeedback(ColorJoc.VERMELL)
                            jocViewModel.comprovarTapUsuari(ColorJoc.VERMELL)
                        }
                    )

                    BotoColorSimon(
                        colorJoc = ColorJoc.BLAU,
                        estaIluminat = colorIluminat == ColorJoc.BLAU,
                        habilitat = estat.faseJoc == FaseJoc.TORN_USUARI,
                        alClick = {
                            colorIluminat = ColorJoc.BLAU
                            reproduirFeedback(ColorJoc.BLAU)
                            jocViewModel.comprovarTapUsuari(ColorJoc.BLAU)
                        }
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BotoColorSimon(
                        colorJoc = ColorJoc.VERD,
                        estaIluminat = colorIluminat == ColorJoc.VERD,
                        habilitat = estat.faseJoc == FaseJoc.TORN_USUARI,
                        alClick = {
                            colorIluminat = ColorJoc.VERD
                            reproduirFeedback(ColorJoc.VERD)
                            jocViewModel.comprovarTapUsuari(ColorJoc.VERD)
                        }
                    )

                    BotoColorSimon(
                        colorJoc = ColorJoc.GROC,
                        estaIluminat = colorIluminat == ColorJoc.GROC,
                        habilitat = estat.faseJoc == FaseJoc.TORN_USUARI,
                        alClick = {
                            colorIluminat = ColorJoc.GROC
                            reproduirFeedback(ColorJoc.GROC)
                            jocViewModel.comprovarTapUsuari(ColorJoc.GROC)
                        }
                    )
                }
            }

            Card(
                modifier = Modifier.size(120.dp),
                shape = CircleShape
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    if (estat.faseJoc == FaseJoc.MOSTRANT_SEQUENCIA) {
                        CircularProgressIndicator()
                    } else if (estat.faseJoc == FaseJoc.INICI) {
                        Button(onClick = { jocViewModel.iniciarPartida() }) {
                            Text("START")
                        }
                    } else {
                        Text(
                            text = "SIMON",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BotoColorSimon(
    colorJoc: ColorJoc,
    estaIluminat: Boolean,
    habilitat: Boolean,
    alClick: () -> Unit
) {
    val colorMostrat = when (colorJoc) {
        ColorJoc.VERMELL ->
            if (estaIluminat) Color(0xFFFF6B6B) else Color(0xFFD32F2F)

        ColorJoc.BLAU ->
            if (estaIluminat) Color(0xFF64B5F6) else Color(0xFF1976D2)

        ColorJoc.VERD ->
            if (estaIluminat) Color(0xFF81C784) else Color(0xFF388E3C)

        ColorJoc.GROC ->
            if (estaIluminat) Color(0xFFFFEE58) else Color(0xFFFBC02D)
    }

    Box(
        modifier = Modifier
            .size(150.dp)
            .aspectRatio(1f)
            .clip(MaterialTheme.shapes.large)
            .background(colorMostrat)
            .clickable(enabled = habilitat, onClick = alClick)
    )
}