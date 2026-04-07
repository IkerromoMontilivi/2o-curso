package cat.montilivi.ui.pantalles

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import cat.montilivi.VistaPrevia
import cat.montilivi.dades.factoryDaoDeClan
import cat.montilivi.dades.factoryDaoDeGuerrer
import cat.montilivi.model.Guerrer
import cat.montilivi.ui.componibles.DestacatDelGuerrer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLlistaGuerrers(
    llistaGuerrers: List<Guerrer>,
    mapClans: Map<String, String>, // Passem un mapa id -> nom per resoldre el clan
    onGuerrerClick: (Guerrer) -> Unit,
    modifier:Modifier = Modifier,
) {

        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp), // Marges laterals
            verticalArrangement = Arrangement.spacedBy(12.dp), // Espai entre targetes
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),

        ) {
            stickyHeader () {
                Text(
                    text = "Llista de guerrers",
                    style = MaterialTheme.typography.headlineLarge,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.secondary)
                        .padding(8.dp),
                    color = MaterialTheme.colorScheme.onSecondary
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            items(llistaGuerrers) { guerrer ->
                DestacatDelGuerrer(
                    guerrer = guerrer,
                    nomClan = mapClans[guerrer.idClan] ?: "Clan Desconegut",
                    onClick = { onGuerrerClick(guerrer) }
                )
            }
        }
    }


@Preview(showSystemUi = true, showBackground = true,
    wallpaper = Wallpapers.NONE
)
@Composable
fun VistaPreviaPantallaLlistaDeGuerrers() {
    val guerrers =
        factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA).obtenTots()
    val clans = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA).obtenTots()

    VistaPrevia {
        PantallaLlistaGuerrers (
            guerrers,
            clans.associate { it.id to it.nom },
            {}
        )
    }
}

@Composable
fun PantallaLlistaGuerrersGrid(
    llistaGuerrers: List<Guerrer>,
    mapClans: Map<String, String>, // Passem un mapa id -> nom per resoldre el clan
    onGuerrerClick: (Guerrer) -> Unit
) {
    LazyVerticalGrid(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp), // Marges laterals
        contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp),
        columns = GridCells.Adaptive(100.dp),// .Fixed(2),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(llistaGuerrers) { guerrer ->
            DestacatDelGuerrer(
                guerrer = guerrer,
                nomClan = mapClans[guerrer.idClan] ?: "Clan Desconegut",
                onClick = { onGuerrerClick(guerrer) }
            )
        }
    }
}