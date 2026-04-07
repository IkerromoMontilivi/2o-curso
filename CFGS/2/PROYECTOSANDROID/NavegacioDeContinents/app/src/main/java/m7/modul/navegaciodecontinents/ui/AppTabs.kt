package m7.modul.navegaciodecontinents.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import dades.factoryDaoDeContinent
import dades.factoryDaoDePlaneta
import kotlinx.coroutines.launch
import m7.modul.navegaciodecontinents.ui.pantalles.PantallaDetallDelContinent
import cat.montilivi.ui.navigation.DrawerTags

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTabs() {
    val coroutineScope = rememberCoroutineScope()

    val llistaContinents = remember {
        factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY)
            .obtenTots()
            .take(5)
    }
    val daoPlaneta = remember {
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY)
    }

    val pagerState = rememberPagerState(pageCount = { llistaContinents.size })

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    ),
                    title = { Text("Navegació de continents") },
                    navigationIcon = {
                        IconButton(onClick = { }) {
                            Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = null
                            )
                        }
                    }
                )

                ScrollableTabRow(
                    selectedTabIndex = pagerState.currentPage,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    edgePadding = 16.dp,
                    divider = {}
                ) {
                    llistaContinents.forEachIndexed { index, continent ->
                        val selected = pagerState.currentPage == index
                        Tab(
                            selected = selected,
                            onClick = {
                                coroutineScope.launch {
                                    pagerState.animateScrollToPage(index)
                                }
                            },
                            text = {
                                Text(
                                    text = continent.nom,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            userScrollEnabled = true
        ) { page ->
            PantallaDetallDelContinent(
                continent = llistaContinents[page],
                daoPlaneta = daoPlaneta
            )
        }
    }
}