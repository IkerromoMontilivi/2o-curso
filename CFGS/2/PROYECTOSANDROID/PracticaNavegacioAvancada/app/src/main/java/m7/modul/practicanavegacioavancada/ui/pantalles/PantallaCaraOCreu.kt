package m7.modul.practicanavegacioavancada.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun PantallaCaraCreuInici(onLlançarMoneda: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Joc de la Moneda", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onLlançarMoneda, modifier = Modifier.padding(top = 16.dp)) {
            Text("Llançar moneda")
        }
    }
}

@Composable
fun PantallaCaraCreuResultat(esCara: Boolean, onReintentar: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Ha sortit...", style = MaterialTheme.typography.titleLarge)
        Text(if (esCara) "CARA" else "CREU", style = MaterialTheme.typography.displayMedium)
        Button(onClick = onReintentar, modifier = Modifier.padding(top = 16.dp)) {
            Text("Tornar a llançar")
        }
    }
}