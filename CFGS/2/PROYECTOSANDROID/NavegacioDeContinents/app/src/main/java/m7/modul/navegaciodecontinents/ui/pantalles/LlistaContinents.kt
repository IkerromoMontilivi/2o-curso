package m7.modul.navegaciodecontinents.ui.pantalles

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import dades.factoryDaoDeContinent
import dades.factoryDaoDePlaneta
import m7.modul.navegaciodecontinents.ui.componibles.cartaContinent
import model.Continent

@Composable
fun PantallaLListaContinents(llistaContinents: List<Continent>,
                             planetes: Map<String, String>,
                             onNavigateToContinent: (Continent) -> Unit
)
{
    LazyColumn {

        items(items = llistaContinents) { continent ->
            cartaContinent(
                continent = continent,
                planetaNom = planetes.get(continent.planeta)!!,
                onClick = { onNavigateToContinent(continent) }
            )
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewLlistaContinents() {

    val continents =
        factoryDaoDeContinent.creaDao(factoryDaoDeContinent.Origen.MEMORY).obtenTots()
    val planetes =
        factoryDaoDePlaneta.creaDao(factoryDaoDePlaneta.Origen.MEMORY).obtenTots()

    PantallaLListaContinents(
        llistaContinents = continents,
        planetes = planetes.associateBy(keySelector = { it.id }, valueTransform = { it.nom }),
        onNavigateToContinent = {}
    )
}