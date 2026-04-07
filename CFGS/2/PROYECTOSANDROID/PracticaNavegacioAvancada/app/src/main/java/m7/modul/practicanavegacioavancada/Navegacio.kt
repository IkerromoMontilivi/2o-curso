package m7.modul.practicanavegacioavancada

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hasRoute
import kotlinx.serialization.Serializable
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaBenvinguda
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaCaraCreuInici
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaCaraCreuResultat
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaFiRegistre
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaLogin
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaOracle
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaRegistre
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaSorteigConfig
import m7.modul.practicanavegacioavancada.ui.pantalles.PantallaSorteigResultat
import kotlin.reflect.KClass

@Serializable object DestiPantallaLogin
@Serializable object DestiPantallaRegistre
@Serializable object DestiPantallaFiRegistre
@Serializable object DestiPantallaBenvingut
@Serializable object DestiPantallaSorteigConfig
@Serializable data class DestiPantallaSorteigResultat(val minim: Int, val maxim: Int)
@Serializable object DestiPantallaCaraCreuInici
@Serializable data class DestiPantallaCaraCreuResultat(val esCara: Boolean)
@Serializable object DestiPantallaOracle

@Composable
fun NavController(
    navigationController: NavHostController,
    padding: PaddingValues
) {
    NavHost(
        navController = navigationController,
        startDestination = DestiPantallaLogin,
        modifier = Modifier.padding(padding)
    ) {
        composable<DestiPantallaLogin> {
            PantallaLogin(
                onLoginOk = { navigationController.navigate(DestiPantallaBenvingut) },
                onVullRegistrarme = { navigationController.navigate(DestiPantallaRegistre) }
            )
        }

        composable<DestiPantallaRegistre> {
            PantallaRegistre(
                onRegistrat = {
                    navigationController.navigate(DestiPantallaFiRegistre) {
                        popUpTo(DestiPantallaLogin) { inclusive = false }
                    }
                }
            )
        }

        composable<DestiPantallaFiRegistre> {
            PantallaFiRegistre(
                onContinuar = { navigationController.navigate(DestiPantallaBenvingut) }
            )
        }

        composable<DestiPantallaBenvingut> {
            PantallaBenvinguda()
        }

        composable<DestiPantallaSorteigConfig> {
            PantallaSorteigConfig(
                onSortear = { min, max ->
                    navigationController.navigate(DestiPantallaSorteigResultat(min, max))
                }
            )
        }

        composable<DestiPantallaSorteigResultat> { backstack ->
            val dades: DestiPantallaSorteigResultat = backstack.toRoute()
            PantallaSorteigResultat(
                minim = dades.minim,
                maxim = dades.maxim,
                onTornarAJugar = {
                    navigationController.popBackStack()
                }
            )
        }

        composable<DestiPantallaCaraCreuInici> {
            PantallaCaraCreuInici(
                onLlançarMoneda = {
                    val resultat = (0..1).random() == 0
                    navigationController.navigate(DestiPantallaCaraCreuResultat(resultat))
                }
            )
        }

        composable<DestiPantallaCaraCreuResultat> { backstack ->
            val dades: DestiPantallaCaraCreuResultat = backstack.toRoute()
            PantallaCaraCreuResultat(
                esCara = dades.esCara,
                onReintentar = { navigationController.popBackStack() }
            )
        }

        composable<DestiPantallaOracle> {
            PantallaOracle()
        }
    }
}

class HelperNavegacio {
    companion object {
        fun esticAlDesti(estatNavegacio: NavBackStackEntry?, desti: KClass<*>): Boolean {
            return estatNavegacio?.destination?.hasRoute(desti) ?: false
        }
    }
}