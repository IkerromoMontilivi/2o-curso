package m7.modul.navegaciodecontinents.ui

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.window.core.layout.WindowWidthSizeClass
import cat.montilivi.ui.navigation.*
import m7.modul.navegaciodecontinents.ui.navigation.GrafDeNavegacio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Scaffold(navigationController: NavHostController) {
    val navigationState by navigationController.currentBackStackEntryAsState()
    val destinacioActual = navigationState?.destination
    val mainScreen = destinacioActual?.hasRoute<NavigateSistemaListScreen>() ?: false

    val windowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
    val usarRail = windowSizeClass.windowWidthSizeClass != WindowWidthSizeClass.COMPACT

    Row(modifier = Modifier.fillMaxSize()) {
        if (usarRail) {
            NavigationRail {
                botonsSubGrafDeNavegacio.forEach { boto ->
                    val seleccionat = destinacioActual?.hierarchy?.any { it.hasRoute(boto.ruta::class) } == true
                    NavigationRailItem(
                        selected = seleccionat,
                        onClick = { navegarA(navigationController, boto.ruta) },
                        icon = { Icon(if (seleccionat) boto.iconaSeleccionada else boto.iconaNoSeleccionada, null) },
                        label = { Text(boto.titol) }
                    )
                }
            }
        }

        Scaffold(
            modifier = Modifier.weight(1f),
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    title = { Text("Navegació de continents") },
                    navigationIcon = {
                        IconButton(onClick = { if (!mainScreen) navigationController.navigateUp() }) {
                            Icon(if (mainScreen) Icons.Default.BlurOn else Icons.AutoMirrored.Default.ArrowBack, null)
                        }
                    }
                )
            },
            bottomBar = {
                if (!usarRail) {
                    NavigationBar {
                        botonsSubGrafDeNavegacio.forEach { boto ->
                            val seleccionat = destinacioActual?.hierarchy?.any { it.hasRoute(boto.ruta::class) } == true
                            NavigationBarItem(
                                selected = seleccionat,
                                onClick = { navegarA(navigationController, boto.ruta) },
                                icon = { Icon(if (seleccionat) boto.iconaSeleccionada else boto.iconaNoSeleccionada, null) },
                                label = { Text(boto.titol) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            GrafDeNavegacio(navigationController, innerPadding)
        }
    }
}

private fun navegarA(navigationController: NavHostController, ruta: Any) {
    navigationController.navigate(ruta) {
        popUpTo(navigationController.graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Preview()
@Composable
fun previewScaffold(){
    Scaffold(rememberNavController())
}