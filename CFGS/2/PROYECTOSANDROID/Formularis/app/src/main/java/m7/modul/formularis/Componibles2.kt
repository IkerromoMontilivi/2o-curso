package m7.modul.formularis

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import kotlin.toString

@Preview(showSystemUi = true)
@Composable
fun diesSetmana(){
    Column(modifier = Modifier.fillMaxSize()){
        var oDia = remember {
            mutableStateOf("")
        }
        Text("Escull un dia:")
        m7.modul.formularis.ComposableDiaSetmana(
            modifier = Modifier.fillMaxWidth(),
            alCanviarElDia = { dia ->
                oDia.value = dia.toString() }
        )
        Text("El dia triat és el ${oDia.value}")
    }
}


@Preview(showSystemUi = true)
@Composable
fun colorsSeleccionats(){
    Column(modifier = Modifier.fillMaxSize()){
        var colorsTriats = remember {
            mutableStateOf(setOf<String>())
        }
        m7.modul.formularis.ComposableSelectorMultipleColors(
            modifier = Modifier.fillMaxWidth(),
            alCanviarElsColors = { nouSetColors ->
                colorsTriats.value = nouSetColors
            }
        )
        Text("Els colors triats son: ${colorsTriats.value.joinToString(", ")}")
    }
}

