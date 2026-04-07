package m7.modul.navegaciodecontinents.ui.componibles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import dades.factoryDaoDePlaneta
import dades.factoryDaoDeSistemaPlanetari
import model.Planeta
import model.SistemaPlanetari
import model.objecteCentral
import model.toAndroidColor
import m7.modul.navegaciodecontinents.ui.common.TitolDeSeccio

@Composable
fun CapsaleraDelSistemaPlanetari(sistema: SistemaPlanetari) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .padding(16.dp)
            .background(color = sistema.color.toAndroidColor().copy(alpha = 0.15f))
    ) {
        Row(modifier = Modifier.padding(0.dp, 8.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = sistema.foto,
                contentDescription = "Foto del Sistema Planetari ${sistema.nom}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(95.dp)
                    .clip(CircleShape)
                    .border(width = 2.dp, color = sistema.color.toAndroidColor(), shape = CircleShape)
                    .align(Alignment.CenterVertically),
                placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                error = painterResource(id = android.R.drawable.stat_notify_error)
            )
        }
        Text(
            text = sistema.nom,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                if (sistema.objecteCentral == objecteCentral.Estrella) Icons.Default.Star else Icons.Default.AutoAwesome,
                contentDescription = "Objecte Central",
                tint = sistema.color.toAndroidColor()
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = "Objecte Central: ${sistema.objecteCentral.toString()}",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Medium,
                color = sistema.color.toAndroidColor()
            )
        }
    }
}

@Composable
fun InformacioGeneralDelSistema(sistema: SistemaPlanetari) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = sistema.color.toAndroidColor().copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Informació General", colorText = sistema.color.toAndroidColor())
            Spacer(Modifier.height(8.dp))
            LiniaInfoSistema(titol = "ID", valor = sistema.id, icona = Icons.Default.Info, sistema)
            LiniaInfoSistema(
                titol = "Radi",
                valor = String.format("%,.2f UA", sistema.radiUnitatsAstronomiques),
                icona = Icons.Default.LocationOn,
                sistema
            )
            LiniaInfoSistema(
                titol = "Edat",
                valor = String.format("%,.0f Milions d'Anys", sistema.edatMilionsAnys),
                icona = Icons.Default.Timeline,
                sistema
            )
            LiniaInfoSistema(
                titol = "Nº Planetes",
                valor = sistema.numeroPlanetes.toString(),
                icona = Icons.Default.LocationOn,
                sistema
            )
        }
    }
}

@Composable
fun LiniaInfoSistema(titol: String, valor: String, icona: ImageVector, sistema : SistemaPlanetari) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icona, contentDescription = null, tint = sistema.color.toAndroidColor(), modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(titol + ":", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(8.dp))
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}


@Composable
fun LlistaPlanetesDeSistema(
    sistema: SistemaPlanetari,
    onNavigateToPlaneta: (Planeta) -> Unit
) {
    val colorPrincipal = sistema.color.toAndroidColor()

    val planetaDao = factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY)
    val planetes = sistema.planetes.mapNotNull { planetaDao.obtenPerId(it) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = colorPrincipal.copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Planetes del Sistema", colorText = colorPrincipal)
            Spacer(Modifier.height(4.dp))

            if (planetes.isEmpty()) {
                Text(
                    text = "Aquest sistema no conté planetes registrats.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    modifier = Modifier.heightIn(max = 500.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    items(planetes) { planeta ->
                        cartaPlaneta(
                            planeta = planeta,
                            sistemaNom = sistema.nom,
                            onClick = { onNavigateToPlaneta(planeta) }
                        )
                    }
                }
            }
        }
    }
}

