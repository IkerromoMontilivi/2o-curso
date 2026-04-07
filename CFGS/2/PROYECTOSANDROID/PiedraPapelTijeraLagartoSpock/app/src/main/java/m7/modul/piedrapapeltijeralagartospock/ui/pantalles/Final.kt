package m7.modul.piedrapapeltijeralagartospock.ui.pantalles

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import m7.modul.piedrapapeltijeralagartospock.Navegacio.DestiNouRival
import m7.modul.piedrapapeltijeralagartospock.model.Dades
import m7.modul.piedrapapeltijeralagartospock.model.Dades.rivals
import m7.modul.piedrapapeltijeralagartospock.viewModel.JocViewModel

@Composable
fun PantallaFinal(navigationController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "CLASSIFICACIÓ",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold,
            modifier = Modifier.padding(vertical = 20.dp)
        )

        HorizontalDivider(thickness = 2.dp)

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            items(rivals.reversed()) { rival ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp, horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = rival.nom,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium
                    )

                    Text(
                        text = "${rival.victories} - ${rival.derrotes}",
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                Dades.rivals.clear()
                navigationController.navigate(DestiNouRival)
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
        ) {
            Text(text = "TORNAR A JUGAR", fontWeight = FontWeight.Bold)
        }
    }
}