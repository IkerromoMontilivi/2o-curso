package cat.montilivi.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import cat.montilivi.data.factoryDaoMissions
import cat.montilivi.model.enums.Origin
import cat.montilivi.ui.pantalles.MissionDetailsScreen

@Composable
fun MissionsApp() {
    val navigationController = rememberNavController();
    Scaffold(navigationController);
}