package m7.modul.simon.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import m7.modul.simon.Navigation.DestiJoc
import m7.modul.simon.dades.Dades

import m7.modul.simon.viewModel.JocViewModel

@Composable
fun PantallaInicial(navigationController: NavHostController) {

    val jocViewModel: JocViewModel = viewModel()
    val estat = jocViewModel.estat

    var nomJugador by remember { mutableStateOf("Jugador") }
    var tempsIluminat by remember { mutableLongStateOf(600L) }
    var tempsEntreIluminacions by remember { mutableLongStateOf(200L) }

    LaunchedEffect(estat.nomJugador, estat.tempsIluminat, estat.tempsEntreIluminacions) {
        nomJugador = estat.nomJugador
        tempsIluminat = estat.tempsIluminat
        tempsEntreIluminacions = estat.tempsEntreIluminacions
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "SIMON",
            style = MaterialTheme.typography.headlineLarge
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                OutlinedTextField(
                    value = nomJugador,
                    onValueChange = { nomJugador = it },
                    label = { Text("Nom del jugador") },
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Temps que romandrà il·luminat: ${tempsIluminat} ms")
                Slider(
                    value = tempsIluminat.toFloat(),
                    onValueChange = { tempsIluminat = it.toLong() },
                    valueRange = 200f..1500f
                )

                Text("Temps entre il·luminacions: ${tempsEntreIluminacions} ms")
                Slider(
                    value = tempsEntreIluminacions.toFloat(),
                    onValueChange = { tempsEntreIluminacions = it.toLong() },
                    valueRange = 100f..1000f
                )

                Button(
                    onClick = {
                        val nomFinal = nomJugador.ifBlank { "Jugador" }

                        jocViewModel.guardarPreferencies(
                            nomJugador = nomFinal,
                            tempsIluminat = tempsIluminat,
                            tempsEntreIluminacions = tempsEntreIluminacions
                        )

                        Dades.nomJugador = nomFinal
                        Dades.tempsIluminat = tempsIluminat
                        Dades.tempsEntreIluminacions = tempsEntreIluminacions
                        Dades.puntuacioFinal = 0

                        navigationController.navigate(DestiJoc)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(14.dp)
                ) {
                    Text("Anar al joc")
                }
            }
        }
    }
}