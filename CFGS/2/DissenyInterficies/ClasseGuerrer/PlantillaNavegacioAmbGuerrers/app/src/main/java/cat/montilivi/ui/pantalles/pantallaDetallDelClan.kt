package cat.montilivi.ui.pantalles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Handshake
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import cat.montilivi.VistaPrevia
import cat.montilivi.dades.factoryDaoDeClan
import cat.montilivi.dades.factoryDaoDeGuerrer
import cat.montilivi.dades.factoryDaoDeTerritori
import cat.montilivi.model.Clan
import cat.montilivi.model.Guerrer
import cat.montilivi.ui.componibles.CapsaleraClan
import cat.montilivi.ui.componibles.ContingutEstadistiques
import cat.montilivi.ui.componibles.ContingutGeneral
import cat.montilivi.ui.componibles.LlistaDeClans
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetallDeClan(
    idClan: String,
    onTorna: () -> Unit,
    onNavegaAGuerrer: (String) -> Unit, // Per navegar al líder o membres
    onNavegaAClan: (String) -> Unit, // Per navegar a altres clans
    modifier: Modifier = Modifier
) {
    // Estats de càrrega
    var clanCarregat by remember { mutableStateOf<Clan?>(null) }
    var nomTerritori by remember { mutableStateOf("Carregant...") }
    var nomLider by remember { mutableStateOf("Carregant...") }
    var errorDeCarrega by remember { mutableStateOf(false) }
    val aliats = remember{ mutableListOf<Clan>()}
    val enemics = remember {mutableListOf<Clan>()}
    val guerrers = remember {mutableListOf<Guerrer>()}


    // Estat de les pestanyes
    var tabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf("General", "Estadístiques", "Relacions")

    // Càrrega de dades
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val clan = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA).obtenPerId(idClan)

            if (clan == null) {
                errorDeCarrega = true
            } else {
                // Resolem el nom del territori
                val territori = factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA)
                    .obtenPerId(clan.idTerritori)
                nomTerritori = territori?.nom ?: "Territori Desconegut"

                // Resolem el nom del líder (si existeix)
                if (clan.lider.isNotBlank()) {
                    val lider = factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA)
                        .obtenPerId(clan.lider)
                    nomLider = lider?.nom ?: "Líder Desconegut"
                } else {
                    nomLider = "Sense Líder"
                }
                for (idAliat in clan.aliats){
                    val clan = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA)
                        .obtenPerId(idAliat)
                    if (clan != null)
                        aliats.add(clan)
                }
                for (idEnemic in clan.enemics){
                    val clan = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA)
                        .obtenPerId(idEnemic)
                    if (clan != null)
                        enemics.add(clan)
                }

                for (idGuerrer in clan.membres){
                    val guerrer = factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA)
                        .obtenPerId(idGuerrer)
                    if (guerrer != null)
                        guerrers.add(guerrer)
                }
                clanCarregat = clan
            }
        }
    }

    if (errorDeCarrega) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Error: Clan no trobat", color = MaterialTheme.colorScheme.error)
            Button(onClick = onTorna) { Text("Tornar") }
        }
    } else {
        val clan = clanCarregat
        if (clan == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            // UI PRINCIPAL
            Column(modifier = modifier.fillMaxSize()) {

                // 1. CAPÇALERA FIXA
                CapsaleraClan(clan = clan, nomTerritori = nomTerritori)

                // 2. TAB ROW
                TabRow(selectedTabIndex = tabIndex) {
                    tabs.forEachIndexed { index, titol ->
                        Tab(
                            text = { Text(titol) },
                            selected = tabIndex == index,
                            onClick = { tabIndex = index }
                        )
                    }
                }

                // 3. CONTINGUT SCROLLABLE
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    when (tabIndex) {
                        0 -> ContingutGeneral(clan, nomLider, onNavegaAGuerrer)
                        1 -> ContingutEstadistiques(clan)
                        2 -> ContingutRelacions(aliats, enemics, guerrers,
                            onNavegaAClan=onNavegaAClan,  onNavegaAGuerrer = onNavegaAGuerrer)
                    }
                    Spacer(Modifier.height(32.dp))
                }
            }
        }
    }
}


@Composable
fun ContingutRelacions(aliats:List<Clan>,
                       enemics:List<Clan>,
                       guerrers:List<Guerrer>,
                       onNavegaAClan: (String) -> Unit,
                       onNavegaAGuerrer: (String) -> Unit) {

    // Aliats
    LlistaDeClans(
        items = aliats,
        titol = "Aliats",
        icona = Icons.Outlined.Handshake,
        onNavegaAClan = onNavegaAClan,
        colorIcona = Color(0xFF4CAF50), // Verd
        textSenseDades = "Sense aliats coneguts"
    )

    Spacer(Modifier.height(16.dp))

    // Enemics
    LlistaDeClans(
        items = enemics,
        titol = "Enemics",
        icona = Icons.Outlined.Shield,
        onNavegaAClan = onNavegaAClan,
        colorIcona = MaterialTheme.colorScheme.error,
        textSenseDades = "Sense enemics declarats"
    )

    Spacer(Modifier.height(16.dp))

    // Membres del clan (Llista d'IDs, idealment es carregarien noms)
    Text("Membres Destacats", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    Spacer(Modifier.height(8.dp))

    if (guerrers.isEmpty()) {
        Text("No hi ha guerrers en aquest clan.", style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic)
    } else {
        guerrers.forEach { guerrer ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clickable { onNavegaAGuerrer(guerrer.id) },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Person, contentDescription = null)
                    Spacer(Modifier.width(16.dp))
                    // Aquí només mostrem l'ID, idealment carregaríem el nom al LaunchedEffect
                    Text(guerrer.nom, style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Default.ChevronRight, contentDescription = null)
                }
            }
        }
    }
}





@Composable
fun StatBar(label: String, value: Int, max: Int = 100) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(label, style = MaterialTheme.typography.bodySmall)
            Text("$value", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
        }
        LinearProgressIndicator(
            progress = { (value.toFloat() / max.toFloat()).coerceIn(0f, 1f) },
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.primaryContainer
        )
    }
}


@Preview(showSystemUi = true, showBackground = true, wallpaper = Wallpapers.NONE)
@Composable
fun VistaPreviaPantallaDetallDeClan() {
    val clan = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA).obtenTots()[0]

    VistaPrevia {
        PantallaDetallDeClan(
            idClan = clan.id,
            onTorna = {},
            onNavegaAClan={},
            onNavegaAGuerrer = {}
        )
    }
}