package m7.modul.practicanavegacioavancada.ui.pantalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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

@Composable
fun PantallaOracle() {
    var pregunta by remember { mutableStateOf("") }
    var resposta by remember { mutableStateOf("") }
    val respostes = listOf("Segur que sí", "No ho crec", "Potser", "Pregunta-ho demà", "Ni de broma")

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Text("Pregunta a l'Oracle", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = pregunta,
            onValueChange = { pregunta = it },
            label = { Text("La teva pregunta...") },
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        )
        Button(
            onClick = { if (pregunta.isNotEmpty()) resposta = respostes.random() },
            modifier = Modifier.padding(top = 16.dp).fillMaxWidth()
        ) {
            Text("Consultar")
        }
        if (resposta.isNotEmpty()) {
            Text(
                text = "L'Oracle diu: $resposta",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(top = 32.dp)
            )
        }
    }
}