package m7.modul.navegaciodecontinents.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import cat.montilivi.ui.navigation.*
import kotlinx.coroutines.launch
import m7.modul.navegaciodecontinents.R
import m7.modul.navegaciodecontinents.ui.navigation.GrafDeNavegacioDelDrawer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppDrawer() {
    val controladorDeNavegacio = rememberNavController()
    val rutaActual by controladorDeNavegacio.currentBackStackEntryAsState()
    val destinacioActual = rutaActual?.destination
    val estatDrawer = rememberDrawerState(DrawerValue.Closed)
    val ambitCorrutina = rememberCoroutineScope()

    val mainScreen = destinacioActual?.hasRoute(DestiPortada::class) ?: true

    val llistaRutesSenseGestos = listOf(
        NavigateSistemaListScreen::class,
        NavigatePlanetaListScreen::class,
        NavigateContinentListScreen::class
    )

    val esRutaProhibida = llistaRutesSenseGestos.any { classeRuta ->
        destinacioActual?.hasRoute(classeRuta) ?: false
    }

    val gesturesActivats = !esRutaProhibida

    ModalNavigationDrawer(
        drawerState = estatDrawer,
        gesturesEnabled = gesturesActivats,
        drawerContent = {
            ModalDrawerSheet(
                drawerShape = ShapeDefaults.Small,
                drawerContainerColor = MaterialTheme.colorScheme.background,
                drawerContentColor = MaterialTheme.colorScheme.onBackground,
                drawerTonalElevation = 8.dp,
                windowInsets = WindowInsets(24.dp, 24.dp, 24.dp, 24.dp),
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.logomontilivi),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(3F)
                )
                Spacer(Modifier.height(48.dp))
                HorizontalDivider(color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(48.dp))

                DrawerTags.forEach { tag ->
                    val selected = destinacioActual?.hierarchy?.any { it.hasRoute(tag.ruta::class) } == true
                    NavigationDrawerItem(
                        label = {
                            Text(
                                text = tag.titol,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal
                            )
                        },
                        selected = selected,
                        icon = {
                            Icon(
                                imageVector = if (selected) tag.iconaSeleccionada else tag.iconaNoSeleccionada,
                                contentDescription = null
                            )
                        },
                        badge = {
                            if (tag.teBadge) {
                                Icon(
                                    imageVector = tag.iconaInsignia,
                                    contentDescription = null,
                                    tint = tag.tintInsignia
                                )
                            }
                        },
                        onClick = {
                            ambitCorrutina.launch { estatDrawer.close() }
                            controladorDeNavegacio.navigate(tag.ruta) {
                                popUpTo(controladorDeNavegacio.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    title = { Text("Navegació de continents") },
                    navigationIcon = {
                        IconButton(onClick = {
                            if (mainScreen) {
                                ambitCorrutina.launch { estatDrawer.open() }
                            } else {
                                controladorDeNavegacio.popBackStack()
                            }
                        }) {
                            Icon(
                                imageVector = if (mainScreen) Icons.Default.Menu else Icons.AutoMirrored.Default.ArrowBack,
                                contentDescription = null
                            )
                        }
                    }
                )
            }
        ) { innerPadding ->
            Box(modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)) {
                GrafDeNavegacioDelDrawer(
                    navigationController = controladorDeNavegacio
                )
            }
        }
    }
}