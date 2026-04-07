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
fun ComposableNumero(
    modifier: Modifier= Modifier,
    alCanviarElNumero:(Int)-> Unit
){
    val ICONA_CHECK = "\u2713"
    val ICONA_X = "\u2717"

    var observadorNumeroText = remember{
        mutableStateOf("")
    }
    var observadorNumero =remember{
        mutableStateOf(0)
    }
    var colorCaixa = Color.Black
    if(observadorNumeroText.value.toIntOrNull()==null)
        colorCaixa = Color.Red
    Row(
        modifier = modifier
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        TextField(
            value = observadorNumeroText.value,
            onValueChange = {
                observadorNumeroText.value = it
                val numero = it.toIntOrNull()
                if(numero!= null){
                    observadorNumero.value = numero
                    alCanviarElNumero(numero)
                }
            },
            modifier = Modifier
                .border(
                    width = 2.dp, colorCaixa, RectangleShape
                )
                .weight(8f)
        )
        var icona = ICONA_X
        if(observadorNumeroText.value.toIntOrNull() != null)
            icona = ICONA_CHECK


        Text(icona, fontSize = 10.em, modifier = Modifier.weight(2f))
    }
}