package cat.montilivi.navegacio

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import cat.montilivi.dades.factoryDaoDeGuerrer
import cat.montilivi.dades.factoryDaoDeTerritori
import cat.montilivi.model.Guerrer
import cat.montilivi.ui.pantalles.PantallaDetallDelClan
import cat.montilivi.ui.pantalles.PantallaDetallDelGuerrerTabulada
import cat.montilivi.ui.pantalles.PantallaDetallDelTerritori
import cat.montilivi.ui.pantalles.PantallaLlistaDeTerritoris

@Composable
fun GrafDeNavegacio (
    controladorDeNavegacio: NavHostController = rememberNavController(),
    paddingValues: PaddingValues = PaddingValues(0.dp))
{
    NavHost(
        navController = controladorDeNavegacio,
        startDestination = DestLlistaDeTerritoris,
        modifier = Modifier.padding(paddingValues)
    )
    {
        composable<DestLlistaDeTerritoris>{
            val llistaDeTerritoris = factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA).obtenTots()
            PantallaLlistaDeTerritoris(
                llistaTerritoris = llistaDeTerritoris,
                onTerritoriClick = { controladorDeNavegacio.navigate(DetallDelTerritori(it.id)) }
            )
        }

        composable<DetallDelTerritori>{backStackEntry ->
            val parametre = backStackEntry.toRoute<DetallDelTerritori>()
            PantallaDetallDelTerritori(
                idTerritori = parametre.idTerritori,
                onTorna = {controladorDeNavegacio.navigateUp() },
                onNavegaAlTerritori = {controladorDeNavegacio.navigate(DetallDelClan(it))
                    {
                        popUpTo<DestLlistaDeTerritoris>(){
                            inclusive = false
                        }
                    }
                }
            )
        }

        composable<DetallDelClan>{backStackEntry ->
            val parametre = backStackEntry.toRoute<DetallDelClan>()
            PantallaDetallDelClan(
                idClan = parametre.idClan,
                onTorna = {controladorDeNavegacio.navigateUp() },
                onNavegaAGuerrer = {controladorDeNavegacio.navigate(DetallDelGuerrer(it))},
                onNavegaAClan = {controladorDeNavegacio.navigate(DetallDelClan(it))
                    {
                        popUpTo<DestLlistaDeTerritoris>(){
                            inclusive = false
                        }
                    }
                }
            )
        }

        composable<DetallDelGuerrer>{backStackEntry ->
            val parametre = backStackEntry.toRoute<DetallDelGuerrer>()
            val guerrer: Guerrer?  = factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA).obtenPerId(parametre.idGuerrer)
            PantallaDetallDelGuerrerTabulada(
                idGuerrer = guerrer!!.id,
                onTorna = {controladorDeNavegacio.navigateUp() }
            )
        }
    }
}