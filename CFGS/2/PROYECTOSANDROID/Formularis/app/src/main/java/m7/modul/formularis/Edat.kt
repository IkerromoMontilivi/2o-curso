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
fun ComposableEdat(
    modifier: Modifier= Modifier,
    alCanviarLaEdat:(Int)-> Unit
){
    val ICONA_NEN = "\uD83E\uDDD2"
    val ICONA_ADULT = "\uD83E\uDDD1"
    val ICONA_VELL = "\uD83E\uDDD3"

    var observadorEdatText = remember{
        mutableStateOf("0")
    }
    var observadorEdat =remember{
        mutableStateOf(-1)
    }
    var colorCaixa = Color.Black
    if(observadorEdatText.value.toIntOrNull()==null)
        colorCaixa = Color.Red
    Row(
        modifier = modifier
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        TextField(
            value = observadorEdatText.value,
            onValueChange = {
                observadorEdatText.value = it
                val preu = it.toIntOrNull()
                if(preu!= null){
                    observadorEdat.value = preu
                    alCanviarLaEdat(preu)
                }
            },
            modifier = Modifier
                .border(
                    width = 2.dp, colorCaixa, RectangleShape
                )
                .weight(8f)
        )
        var icona = ""
        if(observadorEdat.value <= 15 && observadorEdat.value >= 0)
            icona = ICONA_NEN
        else if(observadorEdat.value <= 60)
            icona  = ICONA_ADULT
        else if(observadorEdat.value <= 150)
            icona  = ICONA_VELL

        Text(icona, fontSize = 10.em, modifier = Modifier.weight(2f))
    }
}