package cat.montilivi.ui.pantalles

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import cat.montilivi.VistaPrevia
import cat.montilivi.dades.factoryDaoDeTerritori
import cat.montilivi.model.Territori
import cat.montilivi.ui.common.InsigniaHexagonal
import cat.montilivi.ui.common.InsigniaRodona
import cat.montilivi.ui.common.clima2Drawable
import cat.montilivi.ui.common.tipusTerritori2Drawable
import coil.compose.AsyncImage


@Composable
fun DestacatDelTerritori(
    territori: Territori,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp) // Alçada consistent amb la de guerrers
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            //region foto
            Box(
                modifier = Modifier
                    .padding(8.dp)
                    .size(94.dp) // Una mica més gran per lluir el paisatge
            ) {
                AsyncImage(
                    model = territori.foto,
                    contentDescription = "Imatge de ${territori.nom}",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(12.dp)),
                    placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                    error = painterResource(id = android.R.drawable.ic_menu_close_clear_cancel)
                )
            }
            //endregion
            //region INFORMACIÓ
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 12.dp, horizontal = 8.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = territori.nom,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = territori.ubicacioGeografica,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.weight(1f))

                // Dades extra (població o grandària)
                Text(
                    text = "Població: ${territori.poblacio}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            //endregion
            //region insignies
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                //
                InsigniaHexagonal(
                    painter = painterResource(id = clima2Drawable(territori.clima)),
                    modifier = Modifier.size(36.dp)
                )

                // Icona de Tipus
                InsigniaRodona(
                    painter = painterResource(id = tipusTerritori2Drawable(territori.tipus)),
                    modifier = Modifier.size(36.dp)
                )
            }
            //endregion
        }
    }
}

// Versió GRID (Opcional, per si la vols fer servir també com als guerrers)
@Composable
fun PantallaLlistaDeTerritorisGrid(
    llistaTerritoris: List<Territori>,
    modifier:Modifier = Modifier,
    onTerritoriClick: (Territori) -> Unit
) {
    LazyVerticalGrid(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
        columns = GridCells.Adaptive(150.dp), // Més ample que els guerrers per veure millor la foto
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(llistaTerritoris) { territori ->
            // Reutilitzem la mateixa targeta, o en podríem fer una versió "Vertical"
            DestacatDelTerritori(
                territori = territori,
                onClick = { onTerritoriClick(territori) }
            )
        }
    }
}

@Preview(showSystemUi = true, showBackground = true, wallpaper = Wallpapers.NONE)
@Composable
fun VistaPreviaPantallaLlistaDeTerritoris() {
    val territoris = factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA).obtenTots()

    VistaPrevia {
        PantallaLlistaDeTerritorisGrid(
            llistaTerritoris = territoris,
            onTerritoriClick = {}
        )
    }
}

@Composable
fun PantallaLlistaDeTerritoris(llistaTerritoris: List<Territori>, onTerritoriClick: () -> Unit) {
    TODO("Not yet implemented")
}

/**
 *
 * Versió XT.
 * @OptIn(ExperimentalMaterial3Api::class)
 * @Composable
 * fun PantallaLlistaTerritoris(
 *     llistaTerritoris: List<Territori>,
 *     onTerritoriClick: (Territori) -> Unit
 * ) {
 *         LazyColumn(
 *             modifier = Modifier
 *                 .fillMaxSize()
 *                 .padding(horizontal = 16.dp), // Marges laterals
 *             verticalArrangement = Arrangement.spacedBy(12.dp), // Espai entre targetes
 *             contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
 *
 *             ) {
 *             items(llistaTerritoris) { territori ->
 *                 DestacatTerritori(
 *                     territori = territori,
 *                     onClick = { onTerritoriClick(territori) }
 *                 )
 *             }
 *         }
 * }
 */