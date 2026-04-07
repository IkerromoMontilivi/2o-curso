package cat.montilivi.ui.pantalles

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import cat.montilivi.VistaPrevia
import cat.montilivi.dades.factoryDaoDeClan
import cat.montilivi.dades.factoryDaoDeTerritori
import cat.montilivi.model.Clan
import coil.compose.AsyncImage
import coil.request.ImageRequest
import androidx.compose.ui.platform.LocalContext
import cat.montilivi.model.toAndroidColor
import cat.montilivi.model.toColorDescomcomposat
import cat.montilivi.ui.common.InsigniaCorona
import cat.montilivi.ui.common.InsigniaRodona
import cat.montilivi.ui.common.filosofia2Drawable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLlistaDeClans(
    llistaClans: List<Clan>,
    mapTerritoris: Map<String, String>, // Map idTerritori -> nomTerritori
    onClanClick: (Clan) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
    ) {
        stickyHeader {
            Text(
                text = "Clans",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.secondary)
                    .padding(8.dp),
                color = MaterialTheme.colorScheme.onSecondary
            )
        }
        items(llistaClans) { clan ->
            DestacatDelClan(
                clan = clan,
                nomTerritori = mapTerritoris[clan.idTerritori] ?: "Territori Desconegut",
                onClick = { onClanClick(clan) }
            )
        }
    }
}

@Composable
fun DestacatDelClan(
    clan: Clan,
    nomTerritori: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp) // Una mica més alt per encabir el lema i l'escut
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        )
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            //region Imatge
            Box(
                modifier = Modifier
                    .padding(12.dp)
                    .size(80.dp) // Mida de l'escut
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(clan.escut)
                        .crossfade(true)
                        .build(),
                    placeholder = painterResource(android.R.drawable.ic_menu_gallery),
                    error = painterResource(android.R.drawable.ic_menu_help),
                    contentDescription = "Escut de ${clan.nom}",
                    contentScale = ContentScale.Fit, // Fit perquè l'escut es vegi sencer
                    modifier = Modifier.fillMaxSize()
                )
            }
            //endregion
            //region informació
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 12.dp),
                verticalArrangement = Arrangement.Center
            ) {
                // Nom del Clan
                Text(
                    text = clan.nom,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                // Lema (en cursiva)
                if (clan.lema.isNotBlank()) {
                    Text(
                        text = "\"${clan.lema}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                // Origen i Territori
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "${nomTerritori} (${clan.origen})",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            //endregion

            // region insignies
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(60.dp) // Amplada fixa per la columna dreta
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceAround
            ) {
                // Icona de Filosofia
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    InsigniaCorona(
                        painter = painterResource(filosofia2Drawable(clan.filosofia)),
                        colorFons = MaterialTheme.colorScheme.primaryContainer,
                        colorDibuix = MaterialTheme.colorScheme.onPrimaryContainer,
                        colorsCorona = listOf("#2D3142".toColorDescomcomposat().toAndroidColor(),
                            "#4F5D75".toColorDescomcomposat().toAndroidColor(),
                            "#BFC0C0".toColorDescomcomposat().toAndroidColor(),
                            "#DADDD8".toColorDescomcomposat().toAndroidColor(),
                            "#EF8354 ".toColorDescomcomposat().toAndroidColor(),
                            "#2D3142".toColorDescomcomposat().toAndroidColor(),),
                        modifier = Modifier.size(36.dp)
                    )
//                    Text(
//                        text = clan.filosofia.name.take(3), // Abreviatura (HON, POD...)
//                        style = MaterialTheme.typography.labelSmall,
//                        fontWeight = FontWeight.Bold,
//                        color = MaterialTheme.colorScheme.primary
//                    )
                }

                // Reputació
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    InsigniaRodona(
                        painter = rememberVectorPainter(Icons.Default.Star),
                        modifier = Modifier.size(36.dp)
                    )
                    Text(
                        text = "${clan.reputacioGlobal}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            //endregion
        }
    }
}

// Funció Helper per triar icona segons la filosofia
@Composable
fun getIconaFilosofia(filosofia: Clan.Filosofia): ImageVector {
    return when (filosofia) {
        Clan.Filosofia.HONOR -> Icons.Outlined.Shield
        Clan.Filosofia.PODER -> Icons.Default.Bolt
        Clan.Filosofia.SAVIESA -> Icons.Default.Lightbulb
        Clan.Filosofia.LLEIALTAT -> Icons.Default.Handshake
        Clan.Filosofia.LLIBERTAT -> Icons.Default.Air // O Flight
        Clan.Filosofia.JUSTICIA -> Icons.Default.Balance
        Clan.Filosofia.VALOR -> Icons.Default.MilitaryTech
        Clan.Filosofia.COMPASSIO -> Icons.Default.Favorite
    }
}

// Versió GRID (Opcional, per coherència)
@Composable
fun PantallaLlistaDeClansGrid(
    llistaClans: List<Clan>,
    mapTerritoris: Map<String, String>,
    onClanClick: (Clan) -> Unit
) {
    LazyVerticalGrid(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
        columns = GridCells.Adaptive(160.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(llistaClans) { clan ->
            DestacatDelClan(
                clan = clan,
                nomTerritori = mapTerritoris[clan.idTerritori] ?: "Desconegut",
                onClick = { onClanClick(clan) }
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, wallpaper = Wallpapers.NONE)
@Composable
fun VistaPreviaPantallaLlistaDeClans() {
    val clans = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA).obtenTots()
    val territoris = factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA).obtenTots()

    // Creem el mapa id -> nom per a la preview
    val mapaTerritoris = territoris.associate { it.id to it.nom }

    VistaPrevia {
        PantallaLlistaDeClans(
            llistaClans = clans,
            mapTerritoris = mapaTerritoris,
            onClanClick = {}
        )
    }
}