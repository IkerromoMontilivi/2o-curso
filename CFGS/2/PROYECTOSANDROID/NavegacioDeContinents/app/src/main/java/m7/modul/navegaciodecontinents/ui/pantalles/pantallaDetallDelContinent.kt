package m7.modul.navegaciodecontinents.ui.pantalles

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import androidx.compose.ui.unit.dp
import dades.factoryDaoDeContinent
import dades.factoryDaoDePlaneta
import dades.interficies.IDaoDePlaneta
import m7.modul.navegaciodecontinents.ui.componibles.CapsaleraDelContinent
import m7.modul.navegaciodecontinents.ui.componibles.InfoGeneralDelContinent
import m7.modul.navegaciodecontinents.ui.componibles.ElevacioMaxima
import m7.modul.navegaciodecontinents.ui.componibles.BlocHistoria
import m7.modul.navegaciodecontinents.ui.componibles.Coordenades
import m7.modul.navegaciodecontinents.ui.componibles.Recursos
import m7.modul.navegaciodecontinents.ui.componibles.PuntsInteres
import model.Continent
import model.toAndroidColor

@Composable
fun PantallaDetallDelContinent(
    continent: Continent?,
    daoPlaneta : IDaoDePlaneta,
    modifier: Modifier = Modifier
) {
    if (continent == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Error: Continent no Trobat.", color = MaterialTheme.colorScheme.error)
        }
    } else {
        val scrollState = rememberScrollState()
        Column(modifier = modifier.fillMaxSize().verticalScroll(scrollState)) {
            CapsaleraDelContinent(continent = continent, daoPlaneta)


            InfoGeneralDelContinent(continent = continent)

            ElevacioMaxima(
                elevacio = continent.elevacioMaximaMetres,
                continent
            )

            BlocHistoria("Descripció", continent.descripcio, esExpandible = false, continent)

            BlocHistoria(
                titol = "Història",
                contingut = continent.historia,
                esExpandible = true,
                continent
            )

            Coordenades(continent = continent)

            Recursos(recursos = continent.recursos, continent)


            PuntsInteres(puntsInteres = continent.puntsInteres, continent)

            Spacer(modifier = Modifier.height(32.dp))

        }
    }
}

@Preview(showSystemUi = true, showBackground = true,
    wallpaper = Wallpapers.NONE
)
@Composable
fun VistaPreviaPantallaDetallDelContinent() {
    val continent =
        factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY).obtenTots()[1]
    val daoPlaneta =
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY)
    PantallaDetallDelContinent(continent, daoPlaneta)

}