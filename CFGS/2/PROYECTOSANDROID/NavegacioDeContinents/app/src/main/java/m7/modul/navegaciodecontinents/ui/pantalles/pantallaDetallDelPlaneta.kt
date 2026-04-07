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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import dades.factoryDaoDePlaneta
import model.Planeta
import model.Continent
import m7.modul.navegaciodecontinents.ui.componibles.CapsaleraDelPlaneta
import m7.modul.navegaciodecontinents.ui.componibles.CaracteristiquesFisiques
import m7.modul.navegaciodecontinents.ui.componibles.DetallComposicioAtmosfera
import m7.modul.navegaciodecontinents.ui.componibles.InformacioCientifica
import m7.modul.navegaciodecontinents.ui.componibles.EstatHabitabilitat
import m7.modul.navegaciodecontinents.ui.componibles.LlistaContinentsDePlaneta

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetallDelPlaneta(
    planeta: Planeta?,
    onNavigateToContinent: (Continent) -> Unit,
    modifier: Modifier = Modifier
) {
    if (planeta == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Error: Planeta no Trobat.", color = MaterialTheme.colorScheme.error)
        }
    } else {
        var tabIndex by remember { mutableIntStateOf(0) }
        val tabs = listOf("Informació", "Relacions")

        Column(modifier = modifier.fillMaxSize()) {

            CapsaleraDelPlaneta(planeta = planeta)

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
                        InformacioCientifica(planeta = planeta)
                        CaracteristiquesFisiques(planeta = planeta)
                        EstatHabitabilitat(planeta = planeta)
                        DetallComposicioAtmosfera(planeta = planeta)
                    }
                    1 -> {
                        LlistaContinentsDePlaneta(
                            planeta = planeta,
                            onNavigateToContinent = onNavigateToContinent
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
fun VistaPreviaPantallaDetallDelPlaneta() {
    val planeta =
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenTots().first()
    PantallaDetallDelPlaneta(
        planeta = planeta,
        onNavigateToContinent = {}
    )
}