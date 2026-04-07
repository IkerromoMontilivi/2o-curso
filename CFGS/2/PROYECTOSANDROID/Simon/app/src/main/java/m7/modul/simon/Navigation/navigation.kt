package m7.modul.simon.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import m7.modul.simon.ui.pantalles.PantallaFinal
import m7.modul.simon.ui.pantalles.PantallaInicial
import m7.modul.simon.ui.pantalles.PantallaJoc

@Serializable
object DestiInicial

@Serializable
object DestiJoc

@Serializable
object DestiFinal

@Composable
fun NavigationHostController(
    navigationController: NavHostController
) {
    NavHost(
        navController = navigationController,
        startDestination = DestiInicial,
        modifier = Modifier
    ) {
        composable<DestiInicial> {
            PantallaInicial(navigationController)
        }

        composable<DestiJoc> {
            PantallaJoc(navigationController)
        }

        composable<DestiFinal> {
            PantallaFinal(navigationController)
        }
    }
}