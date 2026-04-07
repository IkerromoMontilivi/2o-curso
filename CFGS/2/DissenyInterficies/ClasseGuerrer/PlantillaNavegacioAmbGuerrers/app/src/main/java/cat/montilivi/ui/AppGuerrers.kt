package cat.montilivi.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import cat.montilivi.dades.factoryDaoDeGuerrer


@Composable
fun AppGuerrers() {

    val guerrer =
        factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA).obtenTots().first()
    //PantallaDetallDelGuerrer(guerrer)

    //Exemple 1: Només navegació.
    //HostNavegacio(navController = rememberNavController())

    //Exemple2: Ara amb Scaffold.
    val controladorNavegacio = rememberNavController()
    ElMeuScaffold(controladorNavegacio)
}