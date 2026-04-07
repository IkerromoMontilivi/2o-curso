package cat.montilivi.ui.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import cat.montilivi.data.factoryDaoEntities
import cat.montilivi.data.factoryDaoMissions
import cat.montilivi.data.factoryDaoZones
import cat.montilivi.model.Entity
import cat.montilivi.model.Mission
import cat.montilivi.model.Zone
import cat.montilivi.model.enums.Origin
import cat.montilivi.ui.pantalles.EntityDetailsScreen
import cat.montilivi.ui.pantalles.EntityListScreen
import cat.montilivi.ui.pantalles.MissionDetailsScreen
import cat.montilivi.ui.pantalles.MissionListScreen
import cat.montilivi.ui.pantalles.ZoneDetailsScreen
import cat.montilivi.ui.pantalles.ZoneListScreen
import kotlinx.serialization.Serializable


@Serializable
object NavigateZoneListScreen

@Serializable
object NavigateEntityListScreen

@Serializable
object NavigateMissionListScreen

@Serializable
data class NavigateZoneDetailsScreen(val zone: String)
@Serializable
data class NavigateEntityDetailsScreen(val entity: String)

@Serializable
data class NavigateMissionDetailsScreen(val mission: String)

@Composable
fun NavigationHost(
    navigationController: NavHostController,
    padding: PaddingValues = PaddingValues(0.dp)
){
    NavHost(
        navController = navigationController,
        startDestination = NavigateZoneListScreen,
        modifier = Modifier
            .padding(padding)
    ){
        composable<NavigateZoneListScreen>{
            ZoneListScreen(
                zoneList = factoryDaoZones.createDao(Origin.MEMORY).obtenTots(),
                onZoneClick = {
                    navigationController.navigate(NavigateZoneDetailsScreen(it.id.toString()))
                }
            )
        }

        composable<NavigateEntityListScreen> {
            val zones = factoryDaoZones.createDao(Origin.MEMORY).obtenTots();
            val entities = factoryDaoEntities.createDao(Origin.MEMORY).obtenTots();

            EntityListScreen(
                entityList = entities,
                zonesMap = zones.associateBy({it.id}, {it.name}),
                onEntityClick = {
                    navigationController.navigate(NavigateEntityDetailsScreen(it.id.toString()))
                },
            )
        }

        composable<NavigateMissionListScreen> {
            val entities = factoryDaoEntities.createDao(Origin.MEMORY).obtenTots();
            val missions = factoryDaoMissions.createDao(Origin.MEMORY).obtenTots();

            MissionListScreen(
                missionList = missions,
                entityMap = entities.associateBy({it.id}, {it.name}),
                onMissionClick = {
                    navigationController.navigate(NavigateMissionDetailsScreen(it.id.toString()))
                },
            )
        }

        composable<NavigateZoneDetailsScreen> { backstack ->
            val destination: NavigateZoneDetailsScreen = backstack.toRoute();

            ZoneDetailsScreen(
                zoneId = destination.zone,
                onNavigateToEntity = { entity ->
                    navigationController.navigate(NavigateEntityDetailsScreen(entity.id.toString()))
                }
            )
        }

        composable<NavigateEntityDetailsScreen> { backstack ->
            val destination: NavigateEntityDetailsScreen = backstack.toRoute();

            EntityDetailsScreen(
                entityId = destination.entity,
                onNavigateToMission = { mission ->
                    navigationController.navigate(NavigateMissionDetailsScreen(mission.id.toString()))
                },
            )
        }

        composable<NavigateMissionDetailsScreen> { backstack ->
            val destination: NavigateMissionDetailsScreen = backstack.toRoute();

            MissionDetailsScreen(
                missionId = destination.mission
            )
        }
    }
}
