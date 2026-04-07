package m7.modul.memory.components

import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import m7.modul.memory.Carta

@Composable
fun Carta(
    carta: Carta,
    onFerClickACarta:(Carta)->Unit,
    cardColor: Color
) {
    Box(modifier= Modifier
        .padding(4.dp)
        .size(70.dp, 100.dp)
        .clickable(onClick = {onFerClickACarta(carta)})
        .background(cardColor)
        , contentAlignment = Alignment.Center){

        Text(text=if (carta.cartaAixecada) {carta.valor.toString() }else {"?"},
            color=MaterialTheme.colorScheme.onPrimary,
            fontSize = 8.em)
    }
}