package m7.modul.navegaciodecontinents.ui.pantalles

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import dades.factoryDaoDeSistemaPlanetari
import model.SistemaPlanetari
import model.Planeta
import m7.modul.navegaciodecontinents.ui.componibles.CapsaleraDelSistemaPlanetari
import m7.modul.navegaciodecontinents.ui.componibles.LlistaPlanetesDeSistema
import m7.modul.navegaciodecontinents.ui.componibles.InformacioGeneralDelSistema

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetallDelSistemaPlanetari(
    sistema: SistemaPlanetari?,
    onNavigateToPlaneta: (Planeta) -> Unit,
    modifier: Modifier = Modifier
) {
    if (sistema == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Error: Sistema Planetari no Trobat.", color = MaterialTheme.colorScheme.error)
        }
    } else {
        var tabIndex by remember { mutableIntStateOf(0) }
        val tabs = listOf("Informació", "Relacions")

        Column(modifier = modifier.fillMaxSize()) {

            CapsaleraDelSistemaPlanetari(sistema = sistema)

            TabRow(selectedTabIndex = tabIndex) {
                tabs.forEachIndexed { index, titol ->
                    Tab(
                        text = { Text(titol) },
                        selected = tabIndex == index,
                        onClick = { tabIndex = index }
                    )
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                when (tabIndex) {
                    0 -> {
                        InformacioGeneralDelSistema(sistema = sistema)
                    }
                    1 -> {
                        LlistaPlanetesDeSistema(
                            sistema = sistema,
                            onNavigateToPlaneta = onNavigateToPlaneta
                        )
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Preview(showSystemUi = true, showBackground = true,
    wallpaper = Wallpapers.NONE
)
@Composable
fun VistaPreviaPantallaDetallDelSistemaPlanetari() {
    val sistemaDeProva =
        factoryDaoDeSistemaPlanetari.creaDao(factoryDaoDeSistemaPlanetari.Origen.MEMORY).obtenTots()[1]
    PantallaDetallDelSistemaPlanetari(
        sistema = sistemaDeProva,
        onNavigateToPlaneta = {}
    )
}