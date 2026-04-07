package m7.modul.navegaciodecontinents.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.navigation
import androidx.navigation.toRoute
import m7.modul.navegaciodecontinents.ui.pantalles.PantallaPortada
import m7.modul.navegaciodecontinents.ui.pantalles.PantallaPreferencies
import m7.modul.navegaciodecontinents.ui.pantalles.PantallaQuantA
import m7.modul.navegaciodecontinents.ui.pantalles.PantallaInstruccions
import cat.montilivi.ui.navigation.*
import dades.factoryDaoDeSistemaPlanetari
import dades.factoryDaoDePlaneta
import dades.factoryDaoDeContinent
import m7.modul.navegaciodecontinents.ui.pantalles.*

@Composable
fun GrafDeNavegacio(
    navigationController: NavHostController,
    padding: PaddingValues
) {
    NavHost(
        navController = navigationController,
        startDestination = SubGrafSistemes,
        modifier = Modifier.padding(padding)
    ) {
        composable<DestiPortada>{
            PantallaPortada()
        }

        navigation<SubGrafSistemes>(startDestination = NavigateSistemaListScreen){
            SubGrafSistemes(navigationController)
        }

        navigation<SubGrafPlanetes>(startDestination = NavigatePlanetaListScreen) {
            SubGrafPlanetes(navigationController)
        }

        navigation<SubGrafContinents>(startDestination = NavigateContinentListScreen){
            SubGrafContinents(navigationController)
        }
    }
}

fun NavGraphBuilder.SubGrafSistemes(navigationController: NavHostController) {
    composable<NavigateSistemaListScreen> {
        val sistemes = factoryDaoDeSistemaPlanetari.creaDao(factoryDaoDeSistemaPlanetari.Origen.MEMORY).obtenTots()
        PantallaLListaSistemesPlanetaris(
            llistaSistemes = sistemes,
            onNavigateToSistema = { navigationController.navigate(NavigateSistemaDetailsScreen(it.id)) }
        )
    }
    composable<NavigateSistemaDetailsScreen> { backstack ->
        val destination: NavigateSistemaDetailsScreen = backstack.toRoute()
        val sistema = factoryDaoDeSistemaPlanetari.creaDao(factoryDaoDeSistemaPlanetari.Origen.MEMORY).obtenPerId(destination.sistema)
        if (sistema != null) {
            PantallaDetallDelSistemaPlanetari(
                sistema = sistema,
                onNavigateToPlaneta = { navigationController.navigate(NavigatePlanetaDetailsScreen(it.id)) }
            )
        }
    }
}

fun NavGraphBuilder.SubGrafPlanetes(navigationController: NavHostController) {
    composable<NavigatePlanetaListScreen> {
        val planetes = factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenTots()
        val sistemesMap = factoryDaoDeSistemaPlanetari.creaDao(factoryDaoDeSistemaPlanetari.Origen.MEMORY).obtenTots().associateBy({ it.id }, { it.nom })
        PantallaLListaPlanetes(
            llistaPlanetes = planetes,
            sistemesPlanetaris = sistemesMap,
            onNavigateToPlaneta = { navigationController.navigate(NavigatePlanetaDetailsScreen(it.id)) }
        )
    }
    composable<NavigatePlanetaDetailsScreen> { backstack ->
        val destination: NavigatePlanetaDetailsScreen = backstack.toRoute()
        val planeta = factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenPerId(destination.planeta)
        if (planeta != null) {
            PantallaDetallDelPlaneta(
                planeta = planeta,
                onNavigateToContinent = { navigationController.navigate(NavigateContinentDetailsScreen(it.id)) }
            )
        }
    }
}

fun NavGraphBuilder.SubGrafContinents(navigationController: NavHostController) {
    composable<NavigateContinentListScreen> {
        val continents = factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY).obtenTots()
        val planetesMap = factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenTots().associateBy({ it.id }, { it.nom })
        PantallaLListaContinents(
            llistaContinents = continents,
            planetes = planetesMap,
            onNavigateToContinent = { navigationController.navigate(NavigateContinentDetailsScreen(it.id)) }
        )
    }
    composable<NavigateContinentDetailsScreen> { backstack ->
        val destination: NavigateContinentDetailsScreen = backstack.toRoute()
        val continent = factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY).obtenPerId(destination.continent)
        val daoPlaneta = factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY)
        if (continent != null) {
            PantallaDetallDelContinent(continent = continent, daoPlaneta = daoPlaneta)
        }
    }
}

@Composable
fun GrafDeNavegacioDelDrawer(
    navigationController: NavHostController,
    padding: PaddingValues = PaddingValues(0.dp)
) {
    NavHost(
        navController = navigationController,
        startDestination = DestiPortada
    ) {
        navigation<SubGrafSistemes>(startDestination = NavigateSistemaListScreen){
            SubGrafSistemes(navigationController)
        }

        navigation<SubGrafPlanetes>(startDestination = NavigatePlanetaListScreen) {
            SubGrafPlanetes(navigationController)
        }

        navigation<SubGrafContinents>(startDestination = NavigateContinentListScreen){
            SubGrafContinents(navigationController)
        }

        composable<DestiPortada>{
            PantallaPortada()
        }
        composable<DestiInstruccions>{
            PantallaInstruccions()
        }
        composable<DestiPreferencies>{
            PantallaPreferencies()
        }
        composable<DestiQuantA>{
            PantallaQuantA()
        }
    }
}

