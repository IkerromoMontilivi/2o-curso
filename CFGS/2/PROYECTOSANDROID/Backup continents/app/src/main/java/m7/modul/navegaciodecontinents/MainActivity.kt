package m7.modul.navegaciodecontinents

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.Wallpapers
import dades.factoryDaoDeContinent
import dades.factoryDaoDePlaneta
import m7.modul.navegaciodecontinents.ui.pantalles.PantallaDetallDelContinent
import m7.modul.navegaciodecontinents.ui.theme.NavegacioDeContinentsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacioDeContinentsTheme {
                VistaPreviaPantallaDetallDelContinent()
            }
        }
    }
}


@Composable
fun VistaPreviaPantallaDetallDelContinent() {
    val continent =
        factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY).obtenTots()[0]
    val daoPlaneta =
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY)
    PantallaDetallDelContinent(continent, daoPlaneta)

}