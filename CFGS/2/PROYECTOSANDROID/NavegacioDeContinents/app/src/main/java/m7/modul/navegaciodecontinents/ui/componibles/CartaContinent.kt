package m7.modul.navegaciodecontinents.ui.componibles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import dades.factoryDaoDeContinent
import dades.factoryDaoDePlaneta
import m7.modul.navegaciodecontinents.ui.common.InsigniaTerreny
import m7.modul.navegaciodecontinents.ui.common.continent2Drawable
import model.Continent
import model.toAndroidColor

@Composable
fun cartaContinent (
    continent: Continent,
    planetaNom: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier)
{
    val colorPrincipal = continent.color.toAndroidColor();

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(130.dp)
            .padding(8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
    {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .border(5.dp, colorPrincipal, RoundedCornerShape(10.dp))
                .background(colorPrincipal.copy(0.15F)),
            verticalAlignment = Alignment.CenterVertically
        )
        {
            Column(
                modifier = Modifier
                    .weight(1F)
                    .padding(start = 20.dp)
            )
            {

                Text(
                    text = continent.nom,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                LiniaArea(titol = "Àrea", valor = String.format("%,.2f km²", continent.areaKm2), icona = Icons.Default.Terrain, continent)
                LiniaDetallPlaneta(planetaNom)
            }
            Row(
                modifier = Modifier.padding(8.dp)
            )
            {
                InsigniaTerreny(painter = painterResource(continent2Drawable(continent.terraFormaDominant)),
                    text = continent.terraFormaDominant.toString(),
                    modifier = Modifier.width(75.dp)
                        .height(75.dp)
                        .align(Alignment.Top)
                        .padding(5.dp),
                    Color.White,
                    continent.color.toAndroidColor().copy(alpha = 0.60f),
                    style = MaterialTheme.typography.labelSmall)
                Spacer(modifier = Modifier.width(5.dp))
                AsyncImage(
                    model = continent.foto,
                    contentDescription = "Foto del Continent",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .border(width = 2.dp, color = continent.color.toAndroidColor(), shape = CircleShape),
                    placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                    error = painterResource(id = android.R.drawable.stat_notify_error)
                )
            }
        }
    }
}

@Composable
fun LiniaArea(titol: String, valor: String, icona: androidx.compose.ui.graphics.vector.ImageVector, continent : Continent) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icona, contentDescription = null, tint = continent.color.toAndroidColor(), modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(3.dp))
        Text(titol + ":", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(3.dp))
        Text(valor, style = MaterialTheme.typography.titleSmall)
    }
}

@Composable
fun LiniaDetallPlaneta(PlanetaNom: String) {
    Row(
        modifier = Modifier.padding(vertical = 2.dp),
    ) {
        Spacer(Modifier.width(3.dp))
        Text("Planeta :", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(3.dp))
        Text(PlanetaNom, style = MaterialTheme.typography.titleSmall)
    }
}

@Preview
@Composable
fun previewCartaContinent(){
    val continent =
        factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY).obtenTots()[1]
    val planetes =
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenTots()[1]
    cartaContinent(
        continent, planetes.nom,
        onClick = {},
        modifier = Modifier
    )
}