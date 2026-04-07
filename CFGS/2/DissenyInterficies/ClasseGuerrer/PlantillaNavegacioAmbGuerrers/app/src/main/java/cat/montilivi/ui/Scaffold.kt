package cat.montilivi.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.AddToHomeScreen
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import cat.montilivi.dades.factoryDaoDeClan
import cat.montilivi.dades.factoryDaoDeTerritori
import cat.montilivi.dades.factoryDaoDeTerritori.Origen
import cat.montilivi.ui.navegacio.DestiPantallaLlistaTerritoris
import cat.montilivi.ui.navegacio.HostNavegacio
import cat.montilivi.ui.pantalles.PantallaLlistaDeTerritoris
import cat.montilivi.ui.pantalles.PantallaLlistaDeTerritorisGrid
import cat.montilivi.ui.pantalles.PantallaLlistaGuerrers


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElMeuScaffold(controladorNavegacio: NavHostController) {
    val estatNavegacio = controladorNavegacio.currentBackStackEntryAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.primaryContainer
                ),
                navigationIcon = {
                    val esticPantallaPrincipal = estatNavegacio.value?.destination?.hasRoute(DestiPantallaLlistaTerritoris::class) ?:false
                    var dibuixIcona = Icons.Default.ArrowBack
                    if(esticPantallaPrincipal)
                        dibuixIcona = Icons.Default.Home

                    IconButton(onClick = {
                        if(!esticPantallaPrincipal)
                        controladorNavegacio.navigateUp()
                    }) {
                        Icon(
                            imageVector = dibuixIcona,
                            contentDescription = "Home"
                        )
                    }
                },
                title = { Text("Guerrers App...") },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = "")
            }
        },
        bottomBar = {
            BottomAppBar {
                IconButton(onClick = {}) {
                    Icon(
                        Icons.Filled.Groups,
                        contentDescription = "",
                        tint = Color(0xFFFF0000)
                    )
                }
                IconButton(onClick = {}) {
                    Icon(
                        Icons.Filled.Person,
                        contentDescription = "",
                        tint = Color(0xFFFF0000)
                    )
                }
            }
        }
    ) { innerPadding ->
        HostNavegacio(
            controlNavegacio = controladorNavegacio,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
