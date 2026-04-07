package cat.montilivi.ui.pantalles

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import cat.montilivi.VistaPrevia
import cat.montilivi.dades.factoryDaoDeClan
import cat.montilivi.dades.factoryDaoDeGuerrer
import cat.montilivi.model.Guerrer
import cat.montilivi.ui.common.LlistaDeStrings
import cat.montilivi.ui.componibles.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetallDelGuerrer(
    guerrer: Guerrer,
    modifier: Modifier = Modifier,
    nomClan: String = "Clan"
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // 1. Capçalera amb foto, nom, alias (si el té) i rang
        CapsaleraDelGuerrer(
                guerrer = guerrer,
                nomClan = nomClan
        )

        // Separador
        Spacer(Modifier.height(16.dp))
        // 2. Estat actual (En Missió / Disponible) i Reputació

            EstatDelGuerrer(
                enMissio = guerrer.enMissio,
                reputacio = guerrer.reputacio,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

        // Separador
        Spacer(Modifier.height(16.dp))

        // 3. Estadístiques (Força, Atac, Vida...) amb barres de progrés

            EstadistiquesDelGuerrer(
                guerrer = guerrer,
                modifier = Modifier.padding(horizontal = 16.dp)
            )


        // Separador
        Spacer(Modifier.height(16.dp))

        // 4. Biografia (Motivació i Història)

            BiografiaDelGuerrer(
                motivacio = guerrer.motivacio,
                historia = guerrer.historia,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

        // Separador
        Spacer(Modifier.height(16.dp))

         //5. Habilitats (amb insiginies)

            HabilitatsDelGuerrer(
                habilitats = guerrer.habilitatsEspecials,
                modifier = Modifier.padding(horizontal = 16.dp)
            )


        // Separador
        Spacer(Modifier.height(16.dp))

        // 6. Equipament (amb Chips)
        EquipamentDelGuerrer(
                equipament = guerrer.equipament,
                modifier = Modifier.padding(horizontal = 16.dp)
            )


        // Separador
        Spacer(Modifier.height(16.dp))

        // 7.Debilitats

            LlistaDeStrings(
                items = guerrer.debilitats,
                modifier = Modifier.padding(horizontal = 16.dp),
                icona = Icons.Default.Warning,
                colorIcona = MaterialTheme.colorScheme.error,
                textSenseDades = "Cap debilitat coneguda",
                titol = "Debilitats",
            )
        // Separador
        Spacer(Modifier.height(16.dp))

        // 8. Historial de Batalles

        LlistaDeStrings(
            items = guerrer.historialBatalles,
            modifier = Modifier.padding(horizontal = 16.dp),
            icona = Icons.Default.History,
            colorIcona = MaterialTheme.colorScheme.secondary,
            textSenseDades = "Cap batalla registrda",
            titol = "Historial de batalles",
        )

        // Espai final
         Spacer(Modifier.height(32.dp))
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetallDelGuerrerTabulada(
    idGuerrer: String,
    onTorna: ()-> Unit = {},
    modifier: Modifier = Modifier,
) {
    // Estats de càrrega
    var guerrerCarregat by remember { mutableStateOf<Guerrer?>(null) }
    var nomClan by remember { mutableStateOf("Carregant...") }
    var errorDeCarrega by remember { mutableStateOf(false) }

    // Estat per saber quina pestanya està seleccionada (0, 1 o 2)
    var tabIndex by remember { mutableStateOf(0) }
    // Els títols de les pestanyes
    val tabs = listOf("General", "Capacitats", "Historial")

    // Càrrega de dades
    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val guerrer = factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA).obtenPerId(idGuerrer)

            if (guerrer == null) {
                errorDeCarrega = true
            } else {
                // Resolem el nom del Clan
                val clan = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA)
                    .obtenPerId(guerrer.idClan)
                nomClan = clan?.nom ?: "Clan Desconegut"
                guerrerCarregat = guerrer
            }
        }
    }


    if (errorDeCarrega) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Error: Clan no trobat", color = MaterialTheme.colorScheme.error)
            Button(onClick = onTorna ) { Text("Tornar") }
        }
    } else {
        val guerrer = guerrerCarregat
        if (guerrer == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = modifier.fillMaxSize()
            ) {
                // ---------------------------------------------------------
                // 1. ZONA FIXA (No fa scroll)
                // ---------------------------------------------------------

                // La capçalera sempre visible a dalt
                CapsaleraDelGuerrer(
                    guerrer = guerrer,
                    nomClan = nomClan
                )

                // La barra de pestanyes just a sota de la capçalera
                SecondaryTabRow (selectedTabIndex = tabIndex) {
                    tabs.forEachIndexed { index, titol ->
                        Tab(
                            text = { Text(titol) },
                            selected = tabIndex == index,
                            onClick = { tabIndex = index }
                        )
                    }
                }

                // ---------------------------------------------------------
                // 2. ZONA DE CONTINGUT (Fa scroll independentment)
                // ---------------------------------------------------------

                // Column amb weight(1f) perquè ocupi tot l'espai restant de la pantalla
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(16.dp) // Marge general per al contingut
                        .verticalScroll(rememberScrollState()) // Scroll dins de la pestanya
                ) {
                    when (tabIndex) {
                        // PESTANYA 0: GENERAL (Estat, Stats, Bio)
                        0 -> {
                            Spacer(Modifier.height(8.dp))

                            EstatDelGuerrer(
                                enMissio = guerrer.enMissio,
                                reputacio = guerrer.reputacio
                            )

                            Spacer(Modifier.height(16.dp))

                            EstadistiquesDelGuerrer(
                                guerrer = guerrer
                            )

                            Spacer(Modifier.height(16.dp))

                            BiografiaDelGuerrer(
                                motivacio = guerrer.motivacio,
                                historia = guerrer.historia
                            )
                        }

                        // PESTANYA 1: CAPACITATS (Habilitats, Equipament)
                        1 -> {
                            Spacer(Modifier.height(8.dp))

                            HabilitatsDelGuerrer(
                                habilitats = guerrer.habilitatsEspecials
                            )

                            Spacer(Modifier.height(16.dp))

                            EquipamentDelGuerrer(
                                equipament = guerrer.equipament
                            )
                        }

                        // PESTANYA 2: HISTORIAL (Debilitats, Batalles)
                        2 -> {
                            Spacer(Modifier.height(8.dp))

                            LlistaDeStrings(
                                items = guerrer.debilitats,
                                icona = Icons.Default.Warning,
                                colorIcona = MaterialTheme.colorScheme.error,
                                textSenseDades = "Cap debilitat coneguda",
                                titol = "Debilitats"
                            )

                            Spacer(Modifier.height(16.dp))

                            LlistaDeStrings(
                                items = guerrer.historialBatalles,
                                icona = Icons.Default.History,
                                colorIcona = MaterialTheme.colorScheme.secondary,
                                textSenseDades = "Cap batalla registrada",
                                titol = "Historial de batalles"
                            )
                        }
                    }

                    // Espai extra al final perquè no quedi tallat amb la navegació del mòbil
                    Spacer(Modifier.height(32.dp))
                }
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true,
    wallpaper = Wallpapers.NONE)
@Composable
fun VistaPreviaPantallaDetallDelGuerrer() {
    val guerrer =
        factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA).obtenTots()[4]

    VistaPrevia {
        PantallaDetallDelGuerrerTabulada(
            idGuerrer = guerrer.id
        )
    }
}