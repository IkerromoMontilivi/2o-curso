package m7.modul.memory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import m7.modul.memory.components.Carta

data class Carta(var valor:Int, var cartaAixecada:Boolean)
fun generadorCartes(nCartes: Int): List<Carta> {
    if(nCartes%2!=0)
        throw Exception("el numero de cartes a generar ha de ser parell")
    val novesCartes = mutableListOf<Carta>()
    for(i in 1..nCartes/2){
        novesCartes.add(Carta(i,false))
        novesCartes.add(Carta(i,false))
    }
    novesCartes.shuffle()
    return novesCartes
}

fun copiaArrayCartes(cartes:List<Carta>):List<Carta>{
    val nouArrayCartes= cartes.map {
            carta-> Carta( carta.valor, carta.cartaAixecada)
    }
    return nouArrayCartes
}
@Composable
fun TextFieldNumeroParell(modifier:Modifier=Modifier, color: Color):String {
    var text by remember { mutableStateOf("") }
    TextField(
        value = text,
        onValueChange = {noutext-> text=noutext},
        modifier= modifier
            .background(color.copy(alpha = 0.2f)),
    )
    return text
}
enum class Estat{
    INICIAL, PRIMERA_CARTA_SELECCIONADA, SEGONA_CARTA_SELECCIONADA
}
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Memory(innerPadding: PaddingValues, color: Color = Color(0xFF673AB7)) {
    val oEstat= remember{ mutableStateOf(Estat.INICIAL)}
    val oIndexPrimeraCarta= remember{ mutableStateOf(-1)}
    val oIndexsegonaCarta= remember{ mutableStateOf(-1)}
    val cartes=  remember {
        mutableStateOf(listOf<Carta>())
    }
    var intents= remember { mutableStateOf(0) }
    val guanyat = cartes.value.isNotEmpty() && cartes.value.all { it.cartaAixecada }

    Column(modifier = Modifier
        .padding(innerPadding)
        .fillMaxSize()
    )
    {
        Row(modifier = Modifier.weight(1f)) {
            var num = TextFieldNumeroParell(Modifier.weight(1f), color)
            Spacer(Modifier.padding(1.dp))
            Button(
                onClick={
                    val nCartes = num.toIntOrNull()
                    if (nCartes != null && nCartes > 0 && nCartes % 2 == 0) {
                        cartes.value=generadorCartes(nCartes)
                        intents.value = 0
                        oEstat.value = Estat.INICIAL
                        oIndexPrimeraCarta.value = -1
                        oIndexsegonaCarta.value = -1
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = color)
            ) {
                Text("Generar")

            }
        }
        Column(modifier = Modifier
            .weight(8f)
            .verticalScroll(rememberScrollState())){
            FlowRow (Modifier.fillMaxWidth()) {
                cartes.value.forEachIndexed { index, carta ->
                    Carta(carta, onFerClickACarta = {
                        if (!cartes.value[index].cartaAixecada && !guanyat) {

                            val novesCartes = copiaArrayCartes(cartes.value).toMutableList()

                            if (oEstat.value == Estat.INICIAL) {
                                novesCartes[index].cartaAixecada = true
                                oIndexPrimeraCarta.value = index
                                oEstat.value = Estat.PRIMERA_CARTA_SELECCIONADA

                            } else if (oEstat.value == Estat.PRIMERA_CARTA_SELECCIONADA) {
                                novesCartes[index].cartaAixecada = true
                                oIndexsegonaCarta.value = index
                                oEstat.value = Estat.SEGONA_CARTA_SELECCIONADA
                                intents.value++

                            } else if (oEstat.value == Estat.SEGONA_CARTA_SELECCIONADA) {
                                val ipc = oIndexPrimeraCarta.value
                                val isc = oIndexsegonaCarta.value

                                if (novesCartes[ipc].valor != novesCartes[isc].valor) {
                                    novesCartes[ipc].cartaAixecada = false
                                    novesCartes[isc].cartaAixecada = false
                                }

                                novesCartes[index].cartaAixecada = true
                                oIndexPrimeraCarta.value = index
                                oEstat.value = Estat.PRIMERA_CARTA_SELECCIONADA

                            }
                            cartes.value = novesCartes
                        }
                    }, cardColor = color)
                }
            }

        }
        Spacer(Modifier.padding(10.dp))
        Row(modifier = Modifier
            .fillMaxWidth()
            .weight(1f)){

            if (guanyat) {
                Text("Felicitats! Has guanyat en ${intents.value/2} intents.")
            } else {
                Text("Intents: ${intents.value/2}")
            }
        }
    }
}


@Composable
@Preview(showSystemUi = true)
fun MemoryPreview(){
    Memory(PaddingValues(10.dp,30.dp), color = Color(0xFF4CAF50))
}