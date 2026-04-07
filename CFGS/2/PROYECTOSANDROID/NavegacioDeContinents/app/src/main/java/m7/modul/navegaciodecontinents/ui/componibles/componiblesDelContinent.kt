package m7.modul.navegaciodecontinents.ui.componibles

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Height
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import coil.compose.AsyncImage
import dades.interficies.IDaoDePlaneta
import m7.modul.navegaciodecontinents.ui.common.InsigniaRecurs
import m7.modul.navegaciodecontinents.ui.common.InsigniaTerreny
import m7.modul.navegaciodecontinents.ui.common.TitolDeSeccio
import m7.modul.navegaciodecontinents.ui.common.continent2Drawable
import m7.modul.navegaciodecontinents.ui.common.hexagon
import m7.modul.navegaciodecontinents.ui.common.recurs2Drawable
import model.Continent
import model.Planeta
import model.toAndroidColor


@Composable
fun CapsaleraDelContinent(continent: Continent, daoPlaneta: IDaoDePlaneta) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(280.dp)
            .padding(16.dp)
            .background(color = continent.color.toAndroidColor().copy(alpha = 0.15f))
    ) {
        Row(modifier = Modifier.padding(0.dp, 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Spacer(modifier = Modifier.width(125.dp))
            AsyncImage(
                model = continent.foto,
                contentDescription = "Foto del Continent",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(95.dp)
                    .clip(CircleShape)
                    .border(width = 2.dp, color = continent.color.toAndroidColor(), shape = CircleShape),
                placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                error = painterResource(id = android.R.drawable.stat_notify_error)
            )
            Spacer(modifier = Modifier.width(40.dp))
            InsigniaTerreny(painter = painterResource(continent2Drawable(continent.terraFormaDominant)),
                text = continent.terraFormaDominant.toString(),
                modifier = Modifier.width(95.dp)
                    .height(95.dp)
                    .align(Alignment.Top)
                    .padding(5.dp),
                Color.White,
                continent.color.toAndroidColor().copy(alpha = 0.60f))

        }
        Text(
            text = continent.nom,
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Planeta: ${daoPlaneta.obtenPerId(continent.planeta)!!.nom}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Medium,
            color = continent.color.toAndroidColor()
        )
    }
}

@Composable
fun InfoGeneralDelContinent(continent: Continent) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = continent.color.toAndroidColor().copy(alpha = 0.05f)),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Informació General", colorText = continent.color.toAndroidColor())
            Spacer(Modifier.height(8.dp))
            LiniaInfo(titol = "ID", valor = continent.id, icona = Icons.Default.Info, continent)
            LiniaInfo(titol = "Àrea", valor = String.format("%,.2f km²", continent.areaKm2), icona = Icons.Default.Terrain, continent)
            EstatSimic(continent.actividadSimicaFrequent, continent)
        }
    }
}

@Composable
fun LiniaInfo(titol: String, valor: String, icona: androidx.compose.ui.graphics.vector.ImageVector, continent : Continent) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icona, contentDescription = null, tint = continent.color.toAndroidColor(), modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(8.dp))
        Text(titol + ":", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(8.dp))
        Text(valor, style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun EstatSimic(actividadSimica: Boolean, continent: Continent) {
    val colorAdvertencia = Color(0xFFF44336)
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            if (actividadSimica) Icons.Default.Warning else Icons.Default.Info,
            contentDescription = "Activitat Sísmica",
            tint = if (actividadSimica) colorAdvertencia else continent.color.toAndroidColor(),
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(
            "Activitat Sísmica:",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.width(8.dp))
        Text(
            if (actividadSimica) "Frequent" else "Rara",
            style = MaterialTheme.typography.bodyLarge,
            color = if (actividadSimica) colorAdvertencia else MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun ElevacioMaxima(elevacio: Int, continent: Continent) {
    Column(modifier = Modifier.padding(16.dp)) {
        TitolDeSeccio("Elevació Màxima", colorText = continent.color.toAndroidColor())
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Height, contentDescription = "Elevació", tint = continent.color.toAndroidColor(), modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(16.dp))
            Text(
                text = "$elevacio metres",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = continent.color.toAndroidColor()
            )
        }
        Spacer(Modifier.height(8.dp))
        val maxElevacio = 15000
        val progress = elevacio.toFloat() / maxElevacio.toFloat()
        LinearProgressIndicator(
            progress = {progress},
            modifier = Modifier.fillMaxWidth().height(12.dp).clip(RoundedCornerShape(6.dp)),
            color = continent.color.toAndroidColor().copy(alpha = 0.8f),
            trackColor = continent.color.toAndroidColor().copy(alpha = 0.2f),
            strokeCap = StrokeCap.Round
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Escala de $maxElevacio m",
            style = MaterialTheme.typography.bodySmall,
            textAlign = TextAlign.End,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Composable
fun BlocHistoria(titol: String, contingut: String, esExpandible: Boolean = true, continent: Continent) {
    var expandit by remember { mutableStateOf(!esExpandible) }
    Column(modifier = Modifier.padding(16.dp).animateContentSize()) {
        TitolDeSeccio(titol, colorText = continent.color.toAndroidColor())
        Spacer(Modifier.height(8.dp))
        Text(
            text = contingut,
            style = MaterialTheme.typography.bodyLarge,
            maxLines = if (esExpandible && !expandit) 4 else Int.MAX_VALUE,
            overflow = TextOverflow.Ellipsis
        )
        if (esExpandible && contingut.length > 200) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = { expandit = !expandit }) {
                    Text(if (expandit) "Llegir Menys..." else "Llegir Més...", color = continent.color.toAndroidColor())
                }
            }
        }
    }
}


@Composable
fun Coordenades(continent: Continent) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = continent.color.toAndroidColor().copy(alpha = 0.05f)),
    ){
    Column(modifier = Modifier.padding(16.dp)) {
        TitolDeSeccio("Localització Geogràfica", colorText = continent.color.toAndroidColor())
        Spacer(Modifier.height(16.dp))
        val longitudProgress = ((continent.longitudCentro + 180.0) / 360.0).toFloat()

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Oest", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.width(8.dp))
            LinearProgressIndicator(
                progress = { longitudProgress },
                modifier = Modifier
                    .weight(1f)
                    .height(10.dp)
                    .padding(horizontal = 4.dp),
                color = continent.color.toAndroidColor().copy(alpha = 0.8f),
                trackColor = continent.color.toAndroidColor().copy(alpha = 0.3f),
                strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )
            Spacer(Modifier.width(8.dp))
            Text(text = "Est", style = MaterialTheme.typography.labelMedium)
        }
        Text(
            text = "Longitud: ${String.format("%.2f", continent.longitudCentro)}º",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.align(Alignment.End).padding(top = 4.dp)
        )

        Spacer(Modifier.height(16.dp))

        val latitudProgress = ((continent.latitudCentro + 90.0) / 180.0).toFloat()

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Sud", style = MaterialTheme.typography.labelMedium)
            Spacer(Modifier.width(8.dp))
            LinearProgressIndicator(
                progress = { latitudProgress },
                modifier = Modifier
                    .weight(1f)
                    .height(10.dp)
                    .padding(horizontal = 4.dp),
                color = continent.color.toAndroidColor().copy(alpha = 0.8f),
                trackColor = continent.color.toAndroidColor().copy(alpha = 0.3f),
                strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
            )
            Spacer(Modifier.width(8.dp))
            Text(text = "Nord", style = MaterialTheme.typography.labelMedium)
        }
        Text(
            text = "Latitud: ${String.format("%.2f", continent.latitudCentro)}º",
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.align(Alignment.End).padding(top = 4.dp)
        )
    }
}}


@Composable
fun PuntsInteres(puntsInteres: List<String>, continent: Continent) {
    val colorPrincipal = continent.color.toAndroidColor()
    val colorFons = colorPrincipal.copy(alpha = 0.05f)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
                shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = colorFons),
    ){
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Punts d'Interès", colorText = colorPrincipal)
            Spacer(Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                puntsInteres.forEach { punt ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(colorPrincipal)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(punt, style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Recursos(recursos: Set<Continent.TipusRecurs>, continent: Continent) {
    val colorPrincipal = continent.color.toAndroidColor()
    val colorText = colorPrincipal.copy(alpha = 0.9f)
    val colorFons = colorPrincipal.copy(alpha = 0.05f)
    val colorFonsHexagon = colorPrincipal.copy(alpha = 0.2f)
    val colorBorderHexagon = colorPrincipal.copy(alpha = 0.4f)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .border(0.5.dp, Color.Gray.copy(alpha = 0.5f),
            shape = RoundedCornerShape(8.dp)),
        colors = CardDefaults.cardColors(containerColor = colorFons),
    ){
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio("Recursos Clau", colorText = colorPrincipal)
            Spacer(Modifier.height(8.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                recursos.toList().forEach { recurs ->
                    InsigniaRecurs(
                        painter = painterResource(id = recurs2Drawable(recurs)),
                        text = recurs.toString(),
                        modifierBox = Modifier.size(100.dp),
                        modifierSurface = Modifier.size(100.dp)
                            .border(5.dp, colorBorderHexagon, hexagon),
                        colorDibuix = colorText,
                        colorFons = colorFonsHexagon,
                    )
                }
            }
        }
    }
}