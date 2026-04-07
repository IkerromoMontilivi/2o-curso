package cat.montilivi.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import cat.montilivi.ui.navigation.NavigateEntityListScreen
import cat.montilivi.ui.navigation.NavigateMissionListScreen
import cat.montilivi.ui.navigation.NavigateZoneListScreen
import cat.montilivi.ui.navigation.NavigationHost

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Scaffold(navigationController: NavHostController) {
    val navigationState = navigationController.currentBackStackEntryAsState();

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.primaryContainer
                ),
                navigationIcon = {
                    val mainScreen = navigationState.value?.destination?.hasRoute(NavigateZoneListScreen::class) ?:false
                    IconButton(onClick = {
                        if(!mainScreen)
                            navigationController.navigateUp()
                    }) {
                        Icon(
                            imageVector = if(mainScreen)
                                Icons.Default.Home
                                        else
                                Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = "Home"
                        )
                    }
                },
                title = { Text(
                    text = "Missions App",
                    modifier = Modifier
                        .clickable(
                            enabled = true,
                            onClick = {
                                navigationController.navigate(NavigateZoneListScreen)
                            }
                        )) }
            )
        },
        bottomBar = {
            BottomAppBar {
                IconButton(onClick = {
                    navigationController.navigate(NavigateEntityListScreen)
                }) {
                    Icon(
                        Icons.Filled.Person,
                        contentDescription = "Entities",
                    )
                }
                IconButton(onClick = {
                    navigationController.navigate(NavigateMissionListScreen)
                }) {
                    Icon(
                        Icons.Filled.TaskAlt,
                        contentDescription = "Missions",
                    )
                }
            }
        }
    ) { innerPadding ->
        NavigationHost(
            navigationController = navigationController,
            padding = innerPadding
        )
    }
}
