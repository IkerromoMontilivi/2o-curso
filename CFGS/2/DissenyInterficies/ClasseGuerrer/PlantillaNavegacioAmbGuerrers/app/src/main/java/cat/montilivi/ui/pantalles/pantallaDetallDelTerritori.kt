package cat.montilivi.ui.pantalles

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.FilterHdr
import androidx.compose.material.icons.filled.Forest
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.VistaPrevia
import cat.montilivi.dades.factoryDaoDeTerritori
import cat.montilivi.model.Territori
import cat.montilivi.R
import cat.montilivi.dades.factoryDaoDeClan
import cat.montilivi.model.Clan
import cat.montilivi.ui.common.InsigniaCantonadesTallades
import cat.montilivi.ui.common.InsigniaHexagonal
import cat.montilivi.ui.common.InsigniaRodona
import cat.montilivi.ui.common.clima2Drawable
import cat.montilivi.ui.common.tipusTerritori2Drawable
import cat.montilivi.ui.theme.dimensions
import coil.compose.AsyncImage
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.math.roundToInt

@Composable
fun PantallaDetallDelTerritori(
    idTerritori: String,
    onTorna: () -> Unit,
    onNavegaAlClan: (String) -> Unit,
    modifier:Modifier = Modifier,
) {
    var territoriCarregat by remember { mutableStateOf<Territori?>(null) }
    var clans by remember { mutableStateOf<List<Clan>>(emptyList()) }
    var errorDeCarrega by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) { //Es pot fer sense fils, pero pot donar error ANR
            val territori = factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA)
                .obtenPerId(idTerritori)
            if ( territori == null) {
                errorDeCarrega = true
            } else {
                val totsElsClans =
                    factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA).obtenTots()
                val clansFiltrats = totsElsClans.filter { clan -> clan.id in territori.clans }

                // Actualitzem l'estat (això dispararà la recomposició)
                territoriCarregat = territori
                clans = clansFiltrats
            }
        }
    }


    if (errorDeCarrega) {
        Text("Error: Territori no trobat")
    } else
    {
        // ncessiterm el territori en un val o si no haurem de posar !! tota l'estona
        val territori = territoriCarregat
        if (territori == null) {
            // Mostrem loading mentre sigui null
            CircularProgressIndicator()
        } else {
            Box(
                modifier = modifier
                    .padding(4.dp)
                    .fillMaxWidth()
            ) {
                //region Fons
                // Foto de perfil carregada amb Coil
                AsyncImage(
                    model = territori.foto, // La URL de la imatge
                    contentDescription = "Foto de ${territori.nom}",
                    contentScale = ContentScale.Crop, // Perquè ompli el cercle
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(30.dp))
                        .border(1.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(30.dp))
                        .alpha(0.3F),
                    // Opcional: imatge de càrrega
                    placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                    // Opcional: imatge si hi ha un error
                    error = painterResource(id = android.R.drawable.ic_menu_close_clear_cancel)
                )
                //endregion
                //region contingut
                Column(
                    modifier = Modifier
                        .padding(12.dp)
                        .fillMaxWidth()
                ) {
                    //region Títol
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        InsigniaRodona(
                            painter = painterResource(clima2Drawable(territori.clima)),
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(text = territori.nom, style = MaterialTheme.typography.headlineLarge)
                    }
                    //endregion
                    Spacer(modifier = Modifier.height(16.dp))
                    //region dades bàsiques
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .alpha(0.7F),
                        elevation = CardDefaults.cardElevation(4.dp),
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(4.dp),
                        ) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Ubicació: ${territori.ubicacioGeografica}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Grandària: ${(territori.grandariaKm2).roundToInt()} km²",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = "Població: ${territori.poblacio}",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceEvenly,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                InsigniaCantonadesTallades(
                                    painter = painterResource(clima2Drawable(territori.clima)),
                                    text = territori.clima.toString(),
                                    modifier = Modifier.height(48.dp)
                                )
                                InsigniaCantonadesTallades(
                                    painter = painterResource(tipusTerritori2Drawable(territori.tipus)),
                                    text = territori.tipus.toString(),
                                    modifier = Modifier.height(48.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }
                    //endregion
                    Spacer(modifier = Modifier.height(16.dp))

                    Text(text = "Recursos naturals:", style = MaterialTheme.typography.titleMedium)
                    territori.recursosNaturals.forEach { recurs ->
                        Text(text = "- $recurs", style = MaterialTheme.typography.bodyMedium)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Clans de ${territori.nom}:", style = MaterialTheme.typography.titleMedium)
                    territori.clans.forEach { clan ->
                        Text(
                            text = "${clans.firstOrNull { it.id == clan }?.nom}",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 8.dp, end = 8.dp)
                                .clip(MaterialTheme.shapes.medium)
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.primary,
                                    shape = MaterialTheme.shapes.medium
                                )
                                .padding(4.dp)
                                .clickable(onClick = { onNavegaAlClan(clan) }),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(2.dp))

                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Història:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(text = territori.historia, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(16.dp))


                }
                //endregion
            }
        }
    }

}

@Composable
fun IconaTerritori(tipus: Territori.TipusTerritori) {
    val icona: ImageVector = when (tipus) {
        Territori.TipusTerritori.MUNTANYA -> Icons.Default.FilterHdr
        Territori.TipusTerritori.PLA -> Icons.Default.Landscape
        Territori.TipusTerritori.COSTA -> Icons.Default.Terrain
        Territori.TipusTerritori.DESERT -> Icons.Default.WbSunny
        Territori.TipusTerritori.SELVA -> Icons.Default.Forest
        Territori.TipusTerritori.GLACIAR -> Icons.Default.AcUnit
    }
    Image(
        imageVector = icona,
        contentDescription = "Icona del tipus de territori",
        modifier = Modifier.size(40.dp)
    )
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPreviaPantallaDetallDelTerritori() {
    val territori = factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA).obtenTots()[1].id
    VistaPrevia {
        PantallaDetallDelTerritori(idTerritori = territori, onTorna = {}, onNavegaAlClan = {})
    }
}
