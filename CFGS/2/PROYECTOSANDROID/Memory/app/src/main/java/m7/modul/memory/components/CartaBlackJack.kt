package m7.modul.memory.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class CartaBlackJack(
    val nom: String,
    val unicode: String,
    val valor: Int
)
@Composable
fun VisualitzacioCarta(carta: CartaBlackJack, cartaVariColor : Boolean = true,
                       colorPiques: Color = Color.Black,
                       colorTrevols : Color = Color(0xFF00BCD4),
                       colorCors : Color = Color.Red,
                       colorDiamants : Color = Color(0xFFFF9800)) {

    val codiHex = carta.unicode.substringAfter("U+").toInt(16)
    val caracter = String(Character.toChars(codiHex))

    Text(
        text = caracter,
        fontSize = 100.sp,
        color =
            if(cartaVariColor){
                if (carta.nom.contains("Piques"))
                    colorPiques
                else if (carta.nom.contains("Trevol"))
                    colorTrevols
                else if (carta.nom.contains("Cor"))
                    colorCors
                else
                    colorDiamants

            }
                    else
                        Color.Black,

        modifier = Modifier.padding(4.dp)
    )
}

fun obtenirBaralla(): List<CartaBlackJack> {

    val llista: List<CartaBlackJack> = listOf(

        CartaBlackJack("As de Piques", "U+1F0A1", 11),
        CartaBlackJack("As de Cors", "U+1F0B1", 11),
        CartaBlackJack("As de Diamants", "U+1F0C1", 11),
        CartaBlackJack("As de Trevols", "U+1F0D1", 11),


        CartaBlackJack("Dos de Piques", "U+1F0A2", 2),
        CartaBlackJack("Dos de Cors", "U+1F0B2", 2),
        CartaBlackJack("Dos de Diamants", "U+1F0C2", 2),
        CartaBlackJack("Dos de Trevols", "U+1F0D2", 2),

        CartaBlackJack("Tres de Piques", "U+1F0A3", 3),
        CartaBlackJack("Tres de Cors", "U+1F0B3", 3),
        CartaBlackJack("Tres de Diamants", "U+1F0C3", 3),
        CartaBlackJack("Tres de Trevols", "U+1F0D3", 3),

        CartaBlackJack("Quatre de Piques", "U+1F0A4", 4),
        CartaBlackJack("Quatre de Cors", "U+1F0B4", 4),
        CartaBlackJack("Quatre de Diamants", "U+1F0C4", 4),
        CartaBlackJack("Quatre de Trevols", "U+1F0D4", 4),

        CartaBlackJack("Cinc de Piques", "U+1F0A5", 5),
        CartaBlackJack("Cinc de Cors", "U+1F0B5", 5),
        CartaBlackJack("Cinc de Diamants", "U+1F0C5", 5),
        CartaBlackJack("Cinc de Trevols", "U+1F0D5", 5),

        CartaBlackJack("Sis de Piques", "U+1F0A6", 6),
        CartaBlackJack("Sis de Cors", "U+1F0B6", 6),
        CartaBlackJack("Sis de Diamants", "U+1F0C6", 6),
        CartaBlackJack("Sis de Trevols", "U+1F0D6", 6),

        CartaBlackJack("Set de Piques", "U+1F0A7", 7),
        CartaBlackJack("Set de Cors", "U+1F0B7", 7),
        CartaBlackJack("Set de Diamants", "U+1F0C7", 7),
        CartaBlackJack("Set de Trevols", "U+1F0D7", 7),

        CartaBlackJack("Vuit de Piques", "U+1F0A8", 8),
        CartaBlackJack("Vuit de Cors", "U+1F0B8", 8),
        CartaBlackJack("Vuit de Diamants", "U+1F0C8", 8),
        CartaBlackJack("Vuit de Trevols", "U+1F0D8", 8),

        CartaBlackJack("Nou de Piques", "U+1F0A9", 9),
        CartaBlackJack("Nou de Cors", "U+1F0B9", 9),
        CartaBlackJack("Nou de Diamants", "U+1F0C9", 9),
        CartaBlackJack("Nou de Trevols", "U+1F0D9", 9),

        CartaBlackJack("Deu de Piques", "U+1F0AA", 10),
        CartaBlackJack("Deu de Cors", "U+1F0BA", 10),
        CartaBlackJack("Deu de Diamants", "U+1F0CA", 10),
        CartaBlackJack("Deu de Trevols", "U+1F0DA", 10),

        CartaBlackJack("Jota de Piques", "U+1F0AB", 10),
        CartaBlackJack("Jota de Cors", "U+1F0BB", 10),
        CartaBlackJack("Jota de Diamants", "U+1F0CB", 10),
        CartaBlackJack("Jota de Trevols", "U+1F0DB", 10),

        CartaBlackJack("Reina de Piques", "U+1F0AD", 10),
        CartaBlackJack("Reina de Cors", "U+1F0BD", 10),
        CartaBlackJack("Reina de Diamants", "U+1F0CD", 10),
        CartaBlackJack("Reina de Trevols", "U+1F0DD", 10),

        CartaBlackJack("Rei de Piques", "U+1F0AE", 10),
        CartaBlackJack("Rei de Cors", "U+1F0BE", 10),
        CartaBlackJack("Rei de Diamants", "U+1F0CE", 10),
        CartaBlackJack("Rei de Trevols", "U+1F0DE", 10),
    )
    return llista
}