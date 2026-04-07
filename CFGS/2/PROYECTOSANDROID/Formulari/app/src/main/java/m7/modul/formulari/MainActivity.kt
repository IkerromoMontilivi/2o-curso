package m7.modul.formulari

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import m7.modul.formulari.ui.theme.FormulariTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            FormulariTheme {
                App()
            }
        }
    }
}

fun generarFrase() : String{
    val llVerbs = listOf("catna", "balla", "plora")
    val llAdv = listOf("perillosament", "fatalment", "fort", "millor")
    return llVerbs.random() + " " + llAdv.random()
}


@Composable
fun ComponentGeneradorFrases(){
    //Patro observer
    var observadorFrase = remember {
        mutableStateOf("Aixo és una frase...")
    }
    Log.e("DEBUG", "ESTIC REPINTANT")
    Column(){
        TextField(
            value = observadorFrase.value,
            onValueChange = {elQueEscrius ->
                observadorFrase.value = elQueEscrius
            }
        )
        Button(onClick = {
            observadorFrase.value= generarFrase()
        }) {
            Text(text="Genera frase")
        }
    }
}

    @Composable
    fun Formulari(){
        var oNom = remember {
            mutableStateOf("")
        }
        var oTemperatura = remember {
            mutableStateOf("")
        }

        Column {
            Text("Vull el teu nom:")
            TextField(
                value = oNom.value,
                onValueChange = {
                    oNom.value = it
                },
                modifier = Modifier.fillMaxWidth()
            )
            Text("Entra la temperatura de DAM2:")
            ComposableTermometre(
                modifier = Modifier.fillMaxWidth(),
                alCanviarLaTemperatura = {temp ->
                    oTemperatura.value = temp.toString()}
            )
            Text("Resultats Formulari:")
            Text(text="NOM: ${oNom.value}")
            Text(text="TEMPERATURA: ${oTemperatura.value}")

        }
    }

@Composable
fun App() {
    //ComponentGeneradorFrases()
    Formulari()
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FormulariTheme {
        App()
    }
}
@Composable
fun ComposableTermometre(
    modifier: Modifier= Modifier,
    alCanviarLaTemperatura:(Int)-> Unit
){
    val ICONA_GEL = "\u2744"
    val ICONA_SOL = "\u2600"
    val ICONA_SOL_NUBOL = "\u26C5"
    var observadorTemperaturaText = remember{
        mutableStateOf("0")
    }
    var observadorTemperatura =remember{
        mutableStateOf(0)
    }
    var colorCaixa = Color.Black
    if(observadorTemperaturaText.value.toIntOrNull()==null)
        colorCaixa = Color.Red
    Row(
        modifier = modifier
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        TextField(
            value = observadorTemperaturaText.value,
            onValueChange = {
                observadorTemperaturaText.value = it
                val temperatura = it.toIntOrNull()
                if(temperatura!= null){
                    observadorTemperatura.value = temperatura
                    //crida a la funcio externa
                    alCanviarLaTemperatura(temperatura)
                }
            },
            modifier = Modifier
                .border(
                    width = 2.dp, colorCaixa, RectangleShape
                )
                .weight(1F)
        )
        var icona = ICONA_GEL
        if(observadorTemperatura.value> 20)
            icona = ICONA_SOL
        else if(observadorTemperatura.value>10)
            icona = ICONA_SOL_NUBOL

        Text(icona, fontSize = 10.em)
    }
}
