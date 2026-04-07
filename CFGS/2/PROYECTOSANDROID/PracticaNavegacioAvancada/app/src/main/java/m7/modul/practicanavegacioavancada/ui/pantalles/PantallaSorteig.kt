package m7.modul.practicanavegacioavancada.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.random.Random

@Composable
fun PantallaSorteigConfig(onSortear: (Int, Int) -> Unit) {
    var min by remember { mutableStateOf("1") }
    var max by remember { mutableStateOf("100") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Configura el Sorteig", style = MaterialTheme.typography.titleLarge)
        OutlinedTextField(
            value = min,
            onValueChange = { min = it },
            label = { Text("Mínim") }
        )
        OutlinedTextField(
            value = max,
            onValueChange = { max = it },
            label = { Text("Màxim") }
        )
        Button(
            onClick = { onSortear(min.toIntOrNull() ?: 0, max.toIntOrNull() ?: 100) },
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Sortear número")
        }
    }
}

@Composable
fun PantallaSorteigResultat(minim: Int, maxim: Int, onTornarAJugar: () -> Unit) {
    val resultat = remember { Random.nextInt(minim, maxim + 1) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Número sortejat entre $minim i $maxim:")
        Text("$resultat", style = MaterialTheme.typography.displayLarge)
        Button(onClick = onTornarAJugar, modifier = Modifier.padding(top = 16.dp)) {
            Text("Tornar a provar")
        }
    }
}