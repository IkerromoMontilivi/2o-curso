package m7.modul.navegaciodecontinents.ui.componibles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.DeviceThermostat
import androidx.compose.material.icons.filled.Gavel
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import dades.factoryDaoDePlaneta
import model.Planeta
import model.toAndroidColor

@Composable
fun cartaPlaneta (
    planeta: Planeta,
    sistemaNom: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier)
{
    val colorPrincipal = planeta.color.toAndroidColor()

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
                    text = planeta.nom,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Sistema: $sistemaNom",
                    style = MaterialTheme.typography.titleSmall
                )

                Spacer(modifier = Modifier.height(4.dp))
                LiniaDetallPlaneta(
                    titol = "Gravetat",
                    valor = String.format("%.2f m/s²", planeta.acceleracioGravetatSuperficieMetresPerSegonQuadrat),
                    icona = Icons.Default.Gavel,
                    colorPrincipal = colorPrincipal
                )
                LiniaDetallPlaneta(
                    titol = "Temp. Mitjana",
                    valor = String.format("%.0f ºC", planeta.temperaturaMitjanaSuperficieCelsius),
                    icona = Icons.Default.DeviceThermostat,
                    colorPrincipal = colorPrincipal
                )
            }
            Row(
                modifier = Modifier.padding(8.dp)
            )
            {
                AsyncImage(
                    model = planeta.foto,
                    contentDescription = "Foto del Planeta ${planeta.nom}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(CircleShape)
                        .border(width = 2.dp, color = colorPrincipal, shape = CircleShape),
                    placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                    error = painterResource(id = android.R.drawable.stat_notify_error)
                )
            }
        }
    }
}

@Composable
fun LiniaDetallPlaneta(titol: String, valor: String, icona: ImageVector, colorPrincipal : Color) {
    Row(
        modifier = Modifier.padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icona, contentDescription = null, tint = colorPrincipal, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(3.dp))
        Text(titol + ":", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(3.dp))
        Text(valor, style = MaterialTheme.typography.titleSmall)
    }
}

@Preview
@Composable
fun previewCartaPlaneta(){
    val planeta =
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenTots().first()
    cartaPlaneta(
        planeta,
        onClick = {},
        sistemaNom = "Mec",
        modifier = Modifier
    )
}