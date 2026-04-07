package m7.modul.navegacioavancada.ui.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import m7.modul.navegacioavancada.navegacio.HostNavegacio

@Composable
fun ElMeuScaffold(controladorDeNavegacio: NavHostController, modifier: Modifier = Modifier){
    Scaffold(
        modifier = modifier.fillMaxSize()
    ){
        padding ->
        HostNavegacio(
            modifier = Modifier.padding(padding),
            controladorDeNavegacio = controladorDeNavegacio
        )
    }
}