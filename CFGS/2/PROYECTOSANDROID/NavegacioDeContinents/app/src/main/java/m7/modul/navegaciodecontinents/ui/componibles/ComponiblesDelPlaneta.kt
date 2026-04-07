package m7.modul.navegaciodecontinents.ui.componibles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DeviceThermostat
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Polyline
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.WaterDrop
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
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import m7.modul.navegaciodecontinents.ui.common.TitolDeSeccio
import model.Planeta
import model.toAndroidColor
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import dades.factoryDaoDeContinent
import dades.factoryDaoDePlaneta
import model.Continent
import m7.modul.navegaciodecontinents.ui.componibles.cartaContinent

@Composable
fun CapsaleraDelPlaneta(planeta: Planeta) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .padding(16.dp)
            .background(color = planeta.color.toAndroidColor().copy(alpha = 0.15f))
    ) {
        Row(modifier = Modifier.padding(0.dp, 8.dp), horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = planeta.foto,
                contentDescription = "Foto del Planeta ${planeta.nom}",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(95.dp)
                    .clip(CircleShape)
                    .border(width = 2.dp, color = planeta.color.toAndroidColor(), shape = CircleShape)
                    .align(Alignment.CenterVertically),
                placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                error = painterResource(id = android.R.drawable.stat_notify_error)
            )
        }
        Text(
            text = planeta.nom,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Sistema: ${planeta.sistemaAlQuePertany}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Medium,
            color = planeta.color.toAndroidColor()
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Tipus de Temperatura: ${planeta.tipusTemperatura.toString()}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
@Composable
fun InformacioCientifica(planeta: Planeta) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = planeta.color.toAndroidColor().copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Informació Científica", colorText = planeta.color.toAndroidColor())
            Spacer(Modifier.height(8.dp))
            LiniaInfoPlaneta(titol = "ID", valor = planeta.id, icona = Icons.Default.Info, planeta)
            LiniaInfoPlaneta(titol = "Massa", valor = "${planeta.massa.toString()}", icona = Icons.Default.Science, planeta)
            LiniaInfoPlaneta(titol = "Radi", valor = String.format("%,d km", planeta.radiKm), icona = Icons.Default.Polyline, planeta)
        }
    }
    DetallDescubridors(planeta = planeta)
}

@Composable
fun DetallDescubridors(planeta: Planeta) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = planeta.color.toAndroidColor().copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Descubridors", colorText = planeta.color.toAndroidColor())
            Spacer(Modifier.height(4.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(planeta.descubridors) { descubridor ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = planeta.color.toAndroidColor().copy(alpha = 0.2f),
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ) {
                        Text(
                            text = descubridor,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CaracteristiquesFisiques(planeta: Planeta) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = planeta.color.toAndroidColor().copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Característiques Físiques", colorText = planeta.color.toAndroidColor())
            Spacer(Modifier.height(8.dp))

            LiniaInfoPlaneta(
                titol = "Temperatura Mitjana",
                valor = String.format("%.2f ºC", planeta.temperaturaMitjanaSuperficieCelsius),
                icona = Icons.Default.DeviceThermostat,
                planeta
            )

            LiniaInfoPlaneta(
                titol = "Gravetat Superficial",
                valor = "${planeta.acceleracioGravetatSuperficieMetresPerSegonQuadrat.toString()} m/s^2",
                icona = Icons.Default.Gavel,
                planeta
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DetallComposicioAtmosfera(planeta: Planeta) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = planeta.color.toAndroidColor().copy(alpha = 0.05f)),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            TitolDeSeccio("Composició Atmosfèrica", colorText = planeta.color.toAndroidColor())
            Spacer(Modifier.height(4.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 4.dp)
            ) {
                planeta.composicioAtmosfera.forEach { atom ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = planeta.color.toAndroidColor().copy(alpha = 0.2f),
                        contentColor = MaterialTheme.colorScheme.onSurface
                    ) {
                        Text(
                            text = atom.toString(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}
@Composable
fun LiniaInfoPlaneta(titol: String, valor: String, icona: androidx.compose.ui.graphics.vector.ImageVector, planeta : Planeta) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icona, contentDescription = null, tint = planeta.color.toAndroidColor(), modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(titol + ":", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(8.dp))
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun EstatHabitabilitat(planeta: Planeta) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = planeta.color.toAndroidColor().copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Estat d'Habitabilitat", colorText = planeta.color.toAndroidColor())
            Spacer(Modifier.height(8.dp))

            EstatBoolea(
                titol = "Presència d'Aigua",
                estat = planeta.conteAigua,
                icona = Icons.Default.WaterDrop,
                planeta.color.toAndroidColor()
            )
            EstatBoolea(
                titol = "Colònies Humanes",
                estat = planeta.coloniesHumanes,
                icona = Icons.Default.LocalHospital,
                planeta.color.toAndroidColor()
            )
        }
    }
}

@Composable
fun EstatBoolea(titol: String, estat: Boolean, icona: ImageVector, colorPrincipal: Color) {
    val colorEstat = if (estat) Color(0xFF4CAF50) else Color(0xFFF44336)
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icona, contentDescription = null, tint = colorPrincipal, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(titol + ":", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(8.dp))
        Text(
            if (estat) "Sí" else "No",
            style = MaterialTheme.typography.bodyLarge,
            color = colorEstat
        )
        Spacer(Modifier.width(8.dp))
        Icon(
            if (estat) Icons.Default.CheckCircle else Icons.Default.Close,
            contentDescription = null,
            tint = colorEstat,
            modifier = Modifier.size(20.dp)
        )
    }
}
@Composable
fun LlistaContinentsDePlaneta(
    planeta: Planeta,
    onNavigateToContinent: (Continent) -> Unit
) {
    val colorPrincipal = planeta.color.toAndroidColor()

    val continentDao = factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY)
    val continents = planeta.continents.mapNotNull { continentDao.obtenPerId(it) }
    val planetaNom = planeta.nom

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(500.dp)
            .padding(horizontal = 8.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = colorPrincipal.copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            TitolDeSeccio("Continents del Planeta", colorText = colorPrincipal)
            Spacer(Modifier.height(4.dp))

            if (continents.isEmpty()) {
                Text(
                    text = "Aquest planeta no conté continents registrats.",
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    items(continents) { continent ->
                        cartaContinent(
                            continent = continent,
                            planetaNom = planetaNom,
                            onClick = { onNavigateToContinent(continent) }
                        )
                    }
                }
            }
        }
    }
}
