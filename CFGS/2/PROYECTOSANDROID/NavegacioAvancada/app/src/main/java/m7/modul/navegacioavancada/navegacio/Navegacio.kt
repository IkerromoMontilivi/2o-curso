package m7.modul.navegacioavancada.navegacio

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable
import m7.modul.navegacioavancada.ui.theme.PantallaLogin

@Serializable
object DestiPantallaLogin

@Serializable
object DestiPantallaRegistre

@Serializable
object DestiPantallaFiRegistre

@Serializable
object DestiPantallaBenvingut


@Composable
fun HostNavegacio(
    modifier: Modifier = Modifier,
    controladorDeNavegacio: NavHostController
){
    NavHost(
        modifier = modifier,
        navController = controladorNavegacio,
        startDestination = DestiPantallaLogin
    ){
        composable<DestiPantallaLogin>{
            PantallaLogin(
                onMostrarRegistre = {},
                onFerLogin = {}
            )
        }
    }
}