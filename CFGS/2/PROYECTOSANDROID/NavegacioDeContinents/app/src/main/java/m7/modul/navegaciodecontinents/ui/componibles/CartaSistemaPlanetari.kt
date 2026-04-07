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
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Star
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
import dades.factoryDaoDeSistemaPlanetari
import model.SistemaPlanetari
import model.objecteCentral
import model.toAndroidColor

@Composable
fun cartaSistemaPlanetari (
    sistemaPlanetari: SistemaPlanetari,
    onClick: () -> Unit)
{
    val colorPrincipal = sistemaPlanetari.color.toAndroidColor()

    Card(modifier = Modifier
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
                    text = sistemaPlanetari.nom,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Tipus: ${sistemaPlanetari.objecteCentral.name}",
                    style = MaterialTheme.typography.titleSmall
                )

                Spacer(modifier = Modifier.height(4.dp))
                LiniaDetallSistemaPlanetari(
                    titol = "Nº Planetes",
                    valor = sistemaPlanetari.numeroPlanetes.toString(),
                    icona = Icons.Default.Public,
                    colorPrincipal = colorPrincipal
                )
                LiniaDetallSistemaPlanetari(
                    titol = "Radi",
                    valor = String.format("%.2f UA", sistemaPlanetari.radiUnitatsAstronomiques),
                    icona = Icons.Default.BlurOn,
                    colorPrincipal = colorPrincipal
                )
            }
            Row(
                modifier = Modifier.padding(8.dp)
            )
            {
                AsyncImage(
                    model = sistemaPlanetari.foto,
                    contentDescription = "Foto del Sistema Planetari ${sistemaPlanetari.nom}",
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
fun LiniaDetallSistemaPlanetari(titol: String, valor: String, icona: ImageVector, colorPrincipal : Color) {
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
fun previewCartaSistemaPlanetari(){
    val sistema = SistemaPlanetari(
        id = "sol",
        nom = "Sistema Solar",
        planetes = listOf("mercuri", "venus", "terra", "mart", "jupier", "saturn", "ura", "neptu"),
        foto = "https://example.com/solar_system.jpg",
        color = model.ColorDescomposat(255, 165, 0, 255),
        objecteCentral = objecteCentral.Estrella,
        radiUnitatsAstronomiques = 100.0,
        edatMilionsAnys = 4600.0,
        numeroPlanetes = 8
    )
    cartaSistemaPlanetari(
        sistema,
        onClick = {}
    )
}