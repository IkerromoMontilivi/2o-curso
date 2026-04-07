package m7.modul.piedrapapeltijeralagartospock.Navegacio

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import m7.modul.piedrapapeltijeralagartospock.ui.pantalles.PantallaFinal
import m7.modul.piedrapapeltijeralagartospock.ui.pantalles.PantallaJoc
import m7.modul.piedrapapeltijeralagartospock.ui.pantalles.PantallaNouRival
import m7.modul.piedrapapeltijeralagartospock.ui.pantalles.PreferenciesScreen
import m7.modul.piedrapapeltijeralagartospock.viewModel.JocViewModel

@Serializable
object DestiNouRival

@Serializable
object DestiJoc

@Serializable
object DestiFinal

@Serializable
object DestiPref
@Composable
fun NavigationHostController(
    navigationController: NavHostController
) {
    NavHost(
        navController = navigationController,
        startDestination = DestiPref,
        modifier = Modifier
    ) {
        composable<DestiNouRival> {
            PantallaNouRival(navigationController)
        }
        composable<DestiJoc> {
            PantallaJoc(navigationController)
        }
        composable<DestiFinal> {
            PantallaFinal(navigationController)
        }
        composable<DestiPref>
        {
            PreferenciesScreen(navigationController)
        }
    }
}