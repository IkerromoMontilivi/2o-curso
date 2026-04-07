package m7.modul.formularis

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ComposableDiaSetmana(
    modifier: Modifier = Modifier,
    alCanviarElDia: (String) -> Unit
) {
    val diesSetmana = listOf(
        "Diumenge", "Dilluns", "Dimarts", "Dimecres",
        "Dijous menja ous", "Divendres", "Dissabte"
    )

    var diaSeleccionat by remember { mutableStateOf(diesSetmana[0]) }
    var expanded by remember { mutableStateOf(false) }

    val colorLilaFosc = Color(0xFF673AB7)
    val colorLilaClar = Color(0xFFEDE7F6)

    val scrollState = rememberScrollState()

    Column(modifier = modifier.padding(10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colorLilaFosc)
                .clickable { expanded = !expanded }
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = diaSeleccionat,
                modifier = Modifier.weight(1f),
                color = Color.White
            )
            IconButton(onClick = { expanded = !expanded }) {
                Icon(
                    imageVector = if (expanded) Icons.Default.KeyboardArrowUp
                    else Icons.Default.KeyboardArrowDown,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        }

        if (expanded) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(top = 2.dp)
                    .background(colorLilaClar)
            ) {
                diesSetmana.forEach { dia ->
                    val isSelected = dia == diaSeleccionat
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                diaSeleccionat = dia
                                expanded = false
                                alCanviarElDia(dia)
                            }
                            .background(if (isSelected) colorLilaFosc else Color.Transparent)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = dia,
                            color = if (isSelected) Color.White else Color.Black
                        )
                    }
                }
            }
        }
    }
}