package m7.modul.memory

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import m7.modul.memory.components.CartaBlackJack
import m7.modul.memory.components.VisualitzacioCarta
import m7.modul.memory.components.obtenirBaralla

enum class EstatJoc {
    INICI,
    JUGADOR_TORN,
    BANQUER_TORN,
    FINALITZAT
}
data class BlackJackGameState(
    val baralla: List<CartaBlackJack> = obtenirBaralla().shuffled(),
    val maJugador: List<CartaBlackJack> = emptyList(),
    val maBanquer: List<CartaBlackJack> = emptyList(),
    val jocEstat: EstatJoc = EstatJoc.INICI
)

fun calcularPunts(ma: List<CartaBlackJack>): Int {
    var punts = 0
    var numAses = 0

    for (carta in ma) {
        punts += carta.valor
        if (carta.valor == 11) {
            numAses++
        }
    }

    while (punts > 21 && numAses > 0) {
        punts -= 10
        numAses--
    }
    return punts
}
@Composable
fun PantallaBlackJack(
    color: Color = Color(0xFF673AB7),
    cartesVariColor : Boolean = true,
    colorPiques: Color = Color.Black,
    colorTrevols : Color = Color(0xFF00BCD4),
    colorCors : Color = Color.Red,
    colorDiamants : Color = Color(0xFFFF9800)
) {

    var estatJoc by remember { mutableStateOf(BlackJackGameState()) }

    val puntsJugador = calcularPunts(estatJoc.maJugador)
    val puntsBanquer = calcularPunts(estatJoc.maBanquer)
    val jocFinalitzat = estatJoc.jocEstat == EstatJoc.FINALITZAT

    fun repartirInici() {
        val barallaRandom = obtenirBaralla().toMutableList().shuffled()
        val maJ = listOf(barallaRandom[0], barallaRandom[2])
        val maB = listOf(barallaRandom[1], barallaRandom[3])
        val restaBaralla = barallaRandom.subList(4, barallaRandom.size).toMutableList()

        val puntsJ = calcularPunts(maJ)

        estatJoc = BlackJackGameState(
            baralla = restaBaralla,
            maJugador = maJ,
            maBanquer = maB,
            jocEstat = if (puntsJ == 21)
                EstatJoc.FINALITZAT
            else EstatJoc.JUGADOR_TORN
        )
    }

    fun reiniciarJoc() {
        estatJoc = BlackJackGameState()
        repartirInici()
    }

    if (estatJoc.jocEstat == EstatJoc.INICI) {
        reiniciarJoc()
    }

    fun agafarCartaJugador() {
        if (estatJoc.jocEstat == EstatJoc.JUGADOR_TORN){
            val baralla = estatJoc.baralla.toMutableList()
            val novaCarta : CartaBlackJack = baralla.removeFirstOrNull()!!

            val novaMa = estatJoc.maJugador + novaCarta
            val nousPunts = calcularPunts(novaMa)

            estatJoc = estatJoc.copy(
                baralla = baralla,
                maJugador = novaMa,
                jocEstat = if (nousPunts > 21) EstatJoc.FINALITZAT else EstatJoc.JUGADOR_TORN
            )
        }
    }


    fun tornBanquer() {
        var baralla = estatJoc.baralla.toMutableList()
        var novaMa = estatJoc.maBanquer
        var punts = calcularPunts(novaMa)

        while (punts < 17) {
            val novaCarta : CartaBlackJack = baralla.removeFirstOrNull()!!
            novaMa = novaMa + novaCarta
            punts = calcularPunts(novaMa)
        }

        estatJoc = estatJoc.copy(
            baralla = baralla,
            maBanquer = novaMa,
            jocEstat = EstatJoc.FINALITZAT
        )
    }

    fun plantarSe() {
        if (estatJoc.jocEstat == EstatJoc.JUGADOR_TORN){
            estatJoc = estatJoc.copy(jocEstat = EstatJoc.BANQUER_TORN)
            tornBanquer()
        }
    }

    val missatgeResultat: String =
        if (puntsJugador > 21) {
        "Has perdut! Et passes."
    } else if (jocFinalitzat) {
        if (puntsBanquer > 21) {
            "Guanyes! El Banquer es passa!"
        } else if (puntsJugador == puntsBanquer) {
            "Empat!"
        } else if (puntsJugador > puntsBanquer) {
            "Guanyes!"
        } else {
            "El Banquer guanya!"
        }
    } else {
        ""
        }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Button(
            onClick = { reiniciarJoc() },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = color)
        ) {
            Text("Reiniciar joc", fontSize = 18.sp)
        }

        if (jocFinalitzat) {
            Text(
                text = missatgeResultat,
                fontSize = 24.sp,
                color = if (missatgeResultat.contains("Guanyes")) Color.Green else Color.Red,
                modifier = Modifier.padding(vertical = 10.dp)
            )
        }

        Spacer(Modifier.height(20.dp))

        Separador(
            etiqueta = "Jugador ($puntsJugador)",
            separadorColor = color
        )

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = { agafarCartaJugador() },
                enabled = estatJoc.jocEstat == EstatJoc.JUGADOR_TORN,
                modifier = Modifier.weight(1f).padding(end = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = color)
            ) {
                Text("Vull carta")
            }
            Button(
                onClick = { plantarSe() },
                enabled = estatJoc.jocEstat == EstatJoc.JUGADOR_TORN,
                modifier = Modifier.weight(1f).padding(start = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = color)
            ) {
                Text("Em planto")
            }
        }

        Spacer(Modifier.height(20.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            for (carta in estatJoc.maJugador) {
                VisualitzacioCarta(carta = carta, cartesVariColor, colorPiques, colorTrevols, colorCors, colorDiamants)
            }
        }

        Spacer(Modifier.weight(1f))

        Separador(
            etiqueta = "Banquer ($puntsBanquer)",
            separadorColor = color
        )

        Spacer(Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {

            for (carta in estatJoc.maBanquer) {
                VisualitzacioCarta(carta = carta, cartesVariColor, colorPiques, colorTrevols, colorCors, colorDiamants)
            }
        }

        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun Separador(etiqueta: String, separadorColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = separadorColor.copy(alpha = 0.5f)
        )
        Text(
            text = etiqueta,
            modifier = Modifier.padding(horizontal = 8.dp),
            color = separadorColor
        )
        HorizontalDivider(
            modifier = Modifier.weight(1f),
            thickness = 1.dp,
            color = separadorColor.copy(alpha = 0.5f)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun PrevisualitzacioBlackJack() {
    PantallaBlackJack(color = Color(0xFF673AB7), true)
}