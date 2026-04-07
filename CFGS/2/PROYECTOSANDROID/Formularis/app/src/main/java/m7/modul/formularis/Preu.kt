package m7.modul.formularis

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em

@Composable
fun ComposablePreu(
    modifier: Modifier= Modifier,
    alCanviarElPreu:(Int)-> Unit
){
    val ICONA_EURO = "\u20AC"

    var observadorPreuText = remember{
        mutableStateOf("0")
    }
    var observadorPreu =remember{
        mutableStateOf(0)
    }
    var colorCaixa = Color.Black
    if(observadorPreuText.value.toIntOrNull()==null)
        colorCaixa = Color.Red
    Row(
        modifier = modifier
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        TextField(
            value = observadorPreuText.value,
            onValueChange = {
                observadorPreuText.value = it
                val preu = it.toIntOrNull()
                if(preu!= null){
                    observadorPreu.value = preu
                    alCanviarElPreu(preu)
                }
            },
            modifier = Modifier
                .border(
                    width = 2.dp, colorCaixa, RectangleShape
                )
        )
        var icona = ICONA_EURO
        if(observadorPreu.value>= 100)
            icona += ICONA_EURO
        if(observadorPreu.value>=500)
            icona += ICONA_EURO

        Text(icona, fontSize = 10.em)
    }
}