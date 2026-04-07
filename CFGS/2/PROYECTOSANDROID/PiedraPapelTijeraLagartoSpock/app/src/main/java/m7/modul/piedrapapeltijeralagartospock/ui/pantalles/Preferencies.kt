package m7.modul.piedrapapeltijeralagartospock.ui.pantalles

import m7.modul.piedrapapeltijeralagartospock.preferences.PreferencesDataStore
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import m7.modul.piedrapapeltijeralagartospock.Navegacio.DestiNouRival


@Composable
fun PreferenciesScreen(navigationController: NavHostController) {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val preferences = remember { PreferencesDataStore(context) }

    val playerName by preferences.playerNameFlow().collectAsState(initial = "Jugador")
    val gameMode by preferences.gameModeFlow().collectAsState(initial = "CLASSIC")
    val rounds by preferences.roundsToWinFlow().collectAsState(initial = 3)

    var nameText by remember { mutableStateOf("") }

    LaunchedEffect(playerName) {
        nameText = playerName
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Text("Preferències", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = nameText,
            onValueChange = { nameText = it },
            label = { Text("Nom del jugador") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                coroutineScope.launch {
                    preferences.setPlayerName(nameText)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar nom")
        }

        HorizontalDivider()

        Text("Mode de joc", style = MaterialTheme.typography.titleMedium)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    coroutineScope.launch { preferences.setGameMode("CLASSIC") }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (gameMode == "CLASSIC") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = if (gameMode == "CLASSIC") MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                )
            ) {
                Text("Clàssic")
            }

            Button(
                onClick = {
                    coroutineScope.launch { preferences.setGameMode("EXTENDED") }
                },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (gameMode == "EXTENDED") MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = if (gameMode == "EXTENDED") MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer
                )
            ) {
                Text("Llangardaix + Spock")
            }
        }

        Text("Rondes per eliminar rival: $rounds", style = MaterialTheme.typography.titleMedium)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = {
                    coroutineScope.launch { preferences.setRoundsToWin(rounds + 1) }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("+")
            }

            Button(
                onClick = {
                    coroutineScope.launch {
                        if (rounds > 1) preferences.setRoundsToWin(rounds - 1)
                    }
                },
                modifier = Modifier.weight(1f)
            ) {
                Text("-")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navigationController.navigate(DestiNouRival)
            },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium
        ) {
            Text("Continuar")
        }
    }
}
