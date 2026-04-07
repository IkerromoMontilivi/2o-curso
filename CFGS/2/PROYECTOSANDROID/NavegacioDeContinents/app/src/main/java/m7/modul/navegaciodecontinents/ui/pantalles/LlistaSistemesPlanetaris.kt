package m7.modul.navegaciodecontinents.ui.pantalles

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dades.factoryDaoDeSistemaPlanetari
import m7.modul.navegaciodecontinents.ui.componibles.cartaSistemaPlanetari
import model.SistemaPlanetari

@Composable
fun PantallaLListaSistemesPlanetaris(
    llistaSistemes: List<SistemaPlanetari>,
    onNavigateToSistema: (SistemaPlanetari) -> Unit
)
{
    LazyColumn {
        items(items = llistaSistemes) { sistema ->
            cartaSistemaPlanetari(
                sistemaPlanetari = sistema,
                onClick = { onNavigateToSistema(sistema) }
            )
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLlistaSistemesPlanetaris() {

    val sistemes =
        factoryDaoDeSistemaPlanetari.creaDao(factoryDaoDeSistemaPlanetari.Origen.MEMORY).obtenTots()

    PantallaLListaSistemesPlanetaris(
        llistaSistemes = sistemes,
        onNavigateToSistema = {}
    )
}