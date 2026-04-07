package cat.montilivi.ui.navegacio

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.internal.composableLambda
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import cat.montilivi.dades.factoryDaoDeClan
import cat.montilivi.dades.factoryDaoDeGuerrer
import cat.montilivi.dades.factoryDaoDeTerritori
import cat.montilivi.ui.common.llistaCurta
import cat.montilivi.ui.pantalles.PantallaDetallDeClan
import cat.montilivi.ui.pantalles.PantallaDetallDelTerritori
import cat.montilivi.ui.pantalles.PantallaLlistaDeTerritorisGrid
import cat.montilivi.ui.pantalles.PantallaLlistaGuerrers
import kotlinx.serialization.Serializable


@Serializable
object DestiPantallaLlistaTerritoris
@Serializable
object DestiPantallaLlistaGuerrers

@Serializable
data class DestiPantallaDetallDelTerritori(val idTerritori: String)
@Serializable
data class DestiPantallaDetallClan(val idClan: String)

@Composable
fun HostNavegacio(
    controlNavegacio: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(
        navController = controlNavegacio,
        startDestination = DestiPantallaLlistaTerritoris,
        modifier = modifier
    ){
        composable<DestiPantallaLlistaTerritoris>{
            PantallaLlistaDeTerritorisGrid(
                factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA).obtenTots(),
                onTerritoriClick = {
                    controlNavegacio.navigate(DestiPantallaDetallDelTerritori(it.id))
                }
            )
        }

        composable<DestiPantallaLlistaGuerrers> {
            val guerrers = factoryDaoDeGuerrer.creaDao(
                factoryDaoDeGuerrer.Origen.MEMORIA).obtenTots()

            val clans = factoryDaoDeClan.creaDao(
                factoryDaoDeClan.Origen.MEMORIA).obtenTots()

            PantallaLlistaGuerrers(
                llistaGuerrers = guerrers,
                mapClans = clans.associate { it.id to it.nom },
                onGuerrerClick = {},
            )
        }

        composable<DestiPantallaDetallDelTerritori> { backstack ->
            val desti: DestiPantallaDetallDelTerritori = backstack.toRoute()

            PantallaDetallDelTerritori(
                idTerritori = desti.idTerritori,
                onTorna = { controlNavegacio.popBackStack() },
                onNavegaAlClan = { idClan ->
                    controlNavegacio.navigate(DestiPantallaDetallClan(idClan))
                }
            )
        }

        composable<DestiPantallaDetallClan> { backstack ->
            val desti: DestiPantallaDetallClan = backstack.toRoute()

            PantallaDetallDeClan(
                idClan = desti.idClan,
                onTorna = { controlNavegacio.popBackStack() },
                onNavegaAGuerrer = {},
                onNavegaAClan = {}
            )
        }
    }
}
