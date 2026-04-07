package m7.modul.piedrapapeltijeralagartospock.ui.pantalles

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import m7.modul.piedrapapeltijeralagartospock.Navegacio.DestiFinal
import m7.modul.piedrapapeltijeralagartospock.Navegacio.DestiNouRival
import m7.modul.piedrapapeltijeralagartospock.model.enums.Eleccions
import m7.modul.piedrapapeltijeralagartospock.viewModel.JocViewModel
import m7.modul.piedrapapeltijeralagartospock.preferences.PreferencesDataStore

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PantallaJoc(navigationController: NavHostController, viewModel: JocViewModel = viewModel()) {
    val context = LocalContext.current
    val estat = viewModel.estat

    LaunchedEffect(Unit) {
        viewModel.inicialitzarPreferencies(PreferencesDataStore(context))
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "RIVAL: ${estat.rival.nom}",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = estat.nom, fontWeight = FontWeight.Bold)

                Text(text = estat.eleccioJugador.name)
            }

            Text("VS", style = MaterialTheme.typography.titleLarge)

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Rival", fontWeight = FontWeight.Bold)

                Text(text = if (estat.resultatPartida == 3) "?" else estat.rival.eleccio.name)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        val derrotes = estat.partidesJugades - estat.partidesGuanyades

        var colorMarcador = Color.Gray
        if (estat.resultatPartida == 0) {
            colorMarcador = Color.Green
        } else if (estat.resultatPartida == 1) {
            colorMarcador = Color.Red
        }

        Text(
            text = "${estat.partidesGuanyades} - $derrotes",
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Black,
            color = colorMarcador
        )

        Spacer(modifier = Modifier.height(48.dp))

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val limitOpcions = if (viewModel.modeDeJoc == "CLASSIC") 3 else 5

            Eleccions.entries.take(limitOpcions).forEach { eleccio ->
                Button(
                    onClick = { viewModel.Jugar(eleccio) },
                    modifier = Modifier.width(125.dp).padding(4.dp),
                    enabled = !estat.botoContinuar && !estat.botoFinalitzar && estat.resultatPartida != 3
                ) {
                    Text(eleccio.name)
                }
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        Box(contentAlignment = Alignment.Center, modifier = Modifier.height(100.dp)) {
            if (estat.botoContinuar) {
                Button(onClick = {
                    navigationController.navigate(DestiNouRival)
                    viewModel.resetPerNouRival()
                }) {
                    Text("CONTINUAR (NOU RIVAL)")
                }
            }

            if (estat.botoFinalitzar) {
                Button(onClick = {
                    navigationController.navigate(DestiFinal)
                }) {
                    Text("FINALITZAR JOC")
                }
            }
        }
    }
}