package m7.modul.formularis

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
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
import androidx.compose.ui.unit.em

@Composable
fun ComposableSelectorMultipleColors(
    modifier: Modifier = Modifier,
    alCanviarElsColors: (Set<String>) -> Unit
) {
    val llistaColors = listOf(
        "Vermell",
        "Verd",
        "Blau",
        "Groc",
        "Taronja",
        "Lila",
        "Rosa",
        "Negre",
        "Blanc",
        "Gris"
    )

    var colorsTriats by remember { mutableStateOf(mutableSetOf<String>()) }

    val colorLilaFosc = Color(0xFF673AB7)
    val colorLineaTriat = Color(0x33673AB7)


    Column() {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(colorLilaFosc)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = null,
                tint = Color.White
            )
            Text(
                text = "Selector",
                modifier = Modifier.padding(start = 16.dp),
                color = Color.White,
                fontSize = 8.em
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {
            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "Tria els colors preferits",
                modifier = Modifier.padding(bottom = 8.dp)
            )

            llistaColors.forEach { nomColor ->
                val seleccionat = colorsTriats.contains(nomColor)

                val toggleSeleccionar = {
                    if (colorsTriats.contains(nomColor)) {
                        colorsTriats.remove(nomColor)
                    } else {
                        colorsTriats.add(nomColor)
                    }
                    alCanviarElsColors(colorsTriats.toSet())
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(if (seleccionat) colorLineaTriat else Color.Transparent)
                        .clickable { toggleSeleccionar() }
                        .padding(horizontal = 16.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = nomColor,
                        color = Color.Black
                    )
                    Switch(
                        checked = seleccionat,
                        onCheckedChange = { toggleSeleccionar() },
                        colors = SwitchDefaults.colors(
                            checkedTrackColor = colorLilaFosc,
                            checkedThumbColor = Color.White,
                            uncheckedTrackColor = Color.LightGray,
                            uncheckedThumbColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}