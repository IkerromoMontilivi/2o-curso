package m7.modul.practicanavegacioavancada.ui.pantalles

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.Text
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import m7.modul.practicanavegacioavancada.NavController
import m7.modul.practicanavegacioavancada.DestiPantallaLogin
import m7.modul.practicanavegacioavancada.DestiPantallaRegistre
import m7.modul.practicanavegacioavancada.DestiPantallaFiRegistre
import m7.modul.practicanavegacioavancada.DestiPantallaBenvingut
import m7.modul.practicanavegacioavancada.DestiPantallaSorteigConfig
import m7.modul.practicanavegacioavancada.DestiPantallaCaraCreuInici
import m7.modul.practicanavegacioavancada.DestiPantallaOracle
import m7.modul.practicanavegacioavancada.HelperNavegacio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPrincipal() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()

    val pantallesSenseBarra = listOf(
        DestiPantallaLogin::class,
        DestiPantallaRegistre::class,
        DestiPantallaFiRegistre::class
    )

    val mostrarBarra = navBackStackEntry?.let { entry ->
        pantallesSenseBarra.none { HelperNavegacio.esticAlDesti(entry, it) }
    } ?: false

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    val titol = when {
                        HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaSorteigConfig::class) -> "Sorteig de Números"
                        HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaCaraCreuInici::class) -> "Cara o Creu"
                        HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaOracle::class) -> "L'Oracle"
                        else -> "Benvinguda"
                    }
                    Text(titol)
                },
                navigationIcon = {
                    val esPrincipal = HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaBenvingut::class)
                    val esLogin = HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaLogin::class)

                    if (!esPrincipal && !esLogin) {
                        IconButton(onClick = {
                            navController.navigate(DestiPantallaBenvingut) {
                                popUpTo(DestiPantallaBenvingut) { inclusive = true }
                            }
                        }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Tornar a l'inici"
                            )
                        }
                    }
                }
            )
        },
        bottomBar = {
            if (mostrarBarra) {
                NavigationBar {
                    NavigationBarItem(
                        selected = HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaSorteigConfig::class),
                        onClick = {
                            navController.navigate(DestiPantallaSorteigConfig) {
                                popUpTo(DestiPantallaBenvingut)
                                launchSingleTop = true
                            }
                        },
                        label = { Text("Sorteig") },
                        icon = { }
                    )
                    NavigationBarItem(
                        selected = HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaCaraCreuInici::class),
                        onClick = {
                            navController.navigate(DestiPantallaCaraCreuInici) {
                                popUpTo(DestiPantallaBenvingut)
                                launchSingleTop = true
                            }
                        },
                        label = { Text("Cara/Creu") },
                        icon = { }
                    )
                    NavigationBarItem(
                        selected = HelperNavegacio.esticAlDesti(navBackStackEntry, DestiPantallaOracle::class),
                        onClick = {
                            navController.navigate(DestiPantallaOracle) {
                                popUpTo(DestiPantallaBenvingut)
                                launchSingleTop = true
                            }
                        },
                        label = { Text("Oracle") },
                        icon = { }
                    )
                }
            }
        }
    ) { paddingValues ->
        NavController(navController, paddingValues)
    }
}