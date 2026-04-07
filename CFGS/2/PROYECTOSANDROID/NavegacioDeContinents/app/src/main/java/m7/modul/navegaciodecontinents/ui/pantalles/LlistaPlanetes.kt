package m7.modul.navegaciodecontinents.ui.pantalles

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dades.factoryDaoDePlaneta
import dades.factoryDaoDeSistemaPlanetari
import m7.modul.navegaciodecontinents.ui.componibles.cartaPlaneta
import model.Planeta

@Composable
fun PantallaLListaPlanetes(llistaPlanetes: List<Planeta>,
                           sistemesPlanetaris: Map<String, String>,
                           onNavigateToPlaneta: (Planeta) -> Unit
)
{
    LazyColumn {
        items(items = llistaPlanetes) { planeta ->
            cartaPlaneta(
                planeta = planeta,
                sistemaNom = sistemesPlanetaris.get(planeta.sistemaAlQuePertany)!!,
                onClick = { onNavigateToPlaneta(planeta) }
            )
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLlistaPlanetes() {

    val planetes =
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenTots()
    val sistemes =
        factoryDaoDeSistemaPlanetari.creaDao(factoryDaoDeSistemaPlanetari.Origen.MEMORY).obtenTots()
    val sistemesMap = sistemes.associateBy(keySelector = { it.id }, valueTransform = { it.nom })

    PantallaLListaPlanetes(
        llistaPlanetes = planetes,
        sistemesPlanetaris = sistemesMap,
        onNavigateToPlaneta = {}
    )
}