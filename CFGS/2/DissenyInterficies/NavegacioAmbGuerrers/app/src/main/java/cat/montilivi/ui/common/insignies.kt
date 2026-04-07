package cat.montilivi.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import cat.montilivi.model.Guerrer
import kotlin.collections.listOf


//region --- Formes Personalitzades
/**
 * Forma d'Hexàgon
 */
val HexagonShape = GenericShape { size, _ ->
    val width = size.width
    val height = size.height
    moveTo(width * 0.5f, 0f)
    lineTo(width, height * 0.25f)
    lineTo(width, height * 0.75f)
    lineTo(width * 0.5f, height)
    lineTo(0f, height * 0.75f)
    lineTo(0f, height * 0.25f)
    close()
}

/**
 * Forma de penó vertical
 */
val PendoShape = GenericShape { size, _ ->
    val width = size.width
    val height = size.height
    moveTo(0f, 0f)
    lineTo(width, 0f)
    lineTo(width, height)
    lineTo(width * 0.5f, height * 0.75f) // Punta central
    lineTo(0f, height)
    close()
}

/**
 * Forma d'estrella
 */
val EstrellaShape = GenericShape { size, _ ->
    val amplada = size.width
    val alsada = size.height

    // Comencem pel punt superior
    moveTo(amplada * 0.5f, alsada * 0.0f) // P1 (Top)

    // Vall superior dreta
    lineTo(amplada * 0.608f, alsada * 0.345f) // P2

    // Punta dreta
    lineTo(amplada * 0.976f, alsada * 0.345f) // P3

    // Vall inferior dreta
    lineTo(amplada * 0.68f, alsada * 0.56f) // P4

    // Punta inferior dreta
    lineTo(amplada * 0.794f, alsada * 0.9f) // P5

    // Vall inferior
    lineTo(amplada * 0.5f, alsada * 0.69f) // P6

    // Punta inferior esquerra
    lineTo(amplada * 0.206f, alsada * 0.9f) // P7

    // Vall inferior esquerra
    lineTo(amplada * 0.32f, alsada * 0.56f) // P8

    // Punta esquerra
    lineTo(amplada * 0.024f, alsada * 0.345f) // P9

    // Vall superior esquerra
    lineTo(amplada * 0.392f, alsada * 0.345f) // P10

    // Tanquem el traçat tornant al punt 1
    close()
}

/**
 * Forma d'esquitxada
 */
val EsquitxadaShape = GenericShape { size, _ ->
        val amplada = size.width
        val alsada = size.height

        // Comencem una mica més al centre
        moveTo(amplada * 0.25f, alsada * 0.35f)

        // 1. Pota superior esquerra (s'estira molt amunt i esquerra)
    quadraticTo(
        x1 = amplada * 0.0f, y1 = alsada * 0.05f,   // Control: Molt amunt-esquerra
        x2 = amplada * 0.4f, y2 = alsada * 0.25f    // Final: Més endins
    )

    // 2. Pota superior (s'estira FORA de la forma, per sobre)
    quadraticTo(
        x1 = amplada * 0.5f, y1 = -alsada * 0.15f,  // Control: Fora de la pantalla (negatiu)
        x2 = amplada * 0.7f, y2 = alsada * 0.3f     // Final
    )

    // 3. Pota dreta (s'estira FORA de la forma, a la dreta)
    quadraticTo(
        x1 = amplada * 1.15f, y1 = alsada * 0.5f,  // Control: Fora (més d'1.0)
        x2 = amplada * 0.8f, y2 = alsada * 0.6f    // Final
    )

    // 4. Pota inferior dreta
    quadraticTo(
        x1 = amplada * 0.9f, y1 = alsada * 0.9f,    // Control
        x2 = amplada * 0.65f, y2 = alsada * 0.85f   // Final
    )

    // 5. Pota inferior (s'estira FORA, per sota)
    quadraticTo(
        x1 = amplada * 0.5f, y1 = alsada * 1.15f,  // Control: Fora (més d'1.0)
        x2 = amplada * 0.3f, y2 = alsada * 0.8f    // Final
    )

    // 6. Pota esquerra (s'estira FORA, a l'esquerra)
    quadraticTo(
        x1 = -amplada * 0.15f, y1 = alsada * 0.7f,  // Control: Fora (negatiu)
        x2 = amplada * 0.25f, y2 = alsada * 0.35f   // Final (tancant al punt d'inici)
    )

    close()
}

//endregion


//region Insignies amb text

@Composable
fun InsigniaCantonadesTallades(
    //@DrawableRes drawable:Int,
    painter:Painter,
    text: String = "",
    modifier: Modifier = Modifier,
    colorFons: Color = MaterialTheme.colorScheme.primaryContainer,
    colorText: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    Surface(
        modifier = modifier,
        shape = CutCornerShape(topStartPercent = 20, bottomEndPercent = 20),
        color = colorFons,
        shadowElevation = 4.dp,
        border = BorderStroke(1.dp, colorText.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painter, // painterResource(drawable),
                contentDescription = text,
                tint = colorText,
               // modifier = Modifier.size(16.dp)
            )
            if(text.isNotEmpty()) {
                Spacer(Modifier.width(8.dp))
                Text(
                    text = text.uppercase(),
                    color = colorText,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun InsigniaBala(
    //@DrawableRes idDrawable:Int,
    painter:Painter,
    text: String = "",
    modifier: Modifier = Modifier,
    colorFons: Color = MaterialTheme.colorScheme.secondaryContainer,
    colorText: Color = MaterialTheme.colorScheme.onSecondaryContainer
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp, topStart = 2.dp, bottomStart = 2.dp),
        color = colorFons
    ) {
        Row(
            modifier = Modifier.padding(start = 8.dp, end = 10.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painter, //painterResource(idDrawable),
                contentDescription = text,
                tint = colorText,
                //modifier = Modifier.size(14.dp)
            )
            if(text.isNotEmpty()) {
                Spacer(Modifier.width(6.dp))
                Text(
                    text = text,
                    color = colorText,
                    fontWeight = FontWeight.Medium,
                    fontSize =12.sp
                )
            }
        }
    }
}

@Composable
fun InsigniaPeno(
    //@DrawableRes idDrawable: Int,
    painter: Painter,
    text: String,
    modifier: Modifier = Modifier,
    colorFons: Color = MaterialTheme.colorScheme.tertiary,
    colorText: Color = MaterialTheme.colorScheme.onTertiary
) {
    Surface(
        modifier = modifier.size(width = 64.dp, height = 72.dp),
        shape = PendoShape,
        color = colorFons,
        contentColor = colorText,
        shadowElevation = 6.dp
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(top = 4.dp, bottom = 18.dp) // Més padding a baix per la forma
        ) {
            Icon(
                painter = painter, //painterResource(id = idDrawable),
                contentDescription = null,
                modifier = Modifier.weight(1f)
            )
            if (text.isNotEmpty()) {
                Spacer(Modifier.height(4.dp))
                Text(
                    text = text,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(4.dp))
            }
        }
    }
}
//endregion

//region Insignies Icona
@Composable
fun InsigniaRodona(
    //@DrawableRes idDrawable:Int,
    painter: Painter,
    modifier: Modifier = Modifier,
    colorsFons: List<Color> = listOf(Color(0xFFD4AF37), Color(0xFFB08D2D)),
    colorDibuix: Color = Color.White
    // Or
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(CircleShape)
            .background(Brush.radialGradient(colorsFons))
            .border(2.dp, colorDibuix.copy(alpha = 0.3f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painter, //painterResource(idDrawable),
            contentDescription = "null",
            tint = colorDibuix.copy(alpha = 0.8f),
            //modifier = Modifier.size(36.dp)
        )
    }
}

@Composable
fun InsigniaHexagonal(
    //@DrawableRes idDrawable: Int, // Rep un Drawable
    painter: Painter,
    modifier: Modifier = Modifier,
    color: Color = Color(0xFF00BCD4) // Blau Cian
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .clip(HexagonShape)
            .background(color.copy(alpha = 0.2f))
            .border(2.dp, color, HexagonShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painter, //painterResource(id = idDrawable),
            contentDescription = null,
            tint = color,
            //modifier = Modifier.size(36.dp)
        )
    }
}

@Composable
fun InsigniaCorona(
    //@DrawableRes idDrawable: Int,
    painter: Painter?,
    modifier: Modifier = Modifier,
    colorsCorona: List<Color> = listOf(Color.Green, Color.Magenta, Color.Green),
    colorFons: Color = Color.White,
    colorDibuix: Color = Color.DarkGray,
    content: @Composable BoxScope.()->Unit = {},
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .border(
                width = 2.dp,
                brush = Brush.sweepGradient(colorsCorona),
                shape = CircleShape
            )
            .padding(6.dp) // Espai interior
            .background(colorFons.copy(alpha = 0.7f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        if (painter != null)
        {
        Icon(
            painter = painter, // painterResource(id = idDrawable),
            contentDescription = null,
            tint = colorDibuix,
            //modifier = Modifier.size(32.dp)
        )
        }
        else
            content()
    }
}

@Composable
fun InsigniaEsquitxada(
    //@DrawableRes idDrawable: Int,
    painter: Painter,
    modifier: Modifier = Modifier,
    colorsCorona: List<Color> = listOf(Color.Green, Color.Magenta, Color.Green),
    colorFons: Color = Color.White,
    colorDibuix: Color = Color.DarkGray
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .border(
                width = 2.dp,
                brush = Brush.sweepGradient(colorsCorona),
                shape = EsquitxadaShape
            )
            .background(colorFons.copy(alpha = 0.7f), EsquitxadaShape)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painter, // painterResource(id = idDrawable),
            contentDescription = null,
            tint = colorDibuix,
            modifier = Modifier.size(32.dp)
        )
    }
}

@Composable
fun InsigniaEstrella(
    //@DrawableRes idDrawable: Int,
    painter: Painter,
    modifier: Modifier = Modifier,
    colorsCorona: List<Color> = listOf(Color.Green, Color.Magenta, Color.Green),
    colorFons: Color = Color.White,
    colorDibuix: Color = Color.DarkGray
) {
    Box(
        modifier = modifier
            .size(48.dp)
            .border(
                width = 2.dp,
                brush = Brush.sweepGradient(colorsCorona),
                shape = EstrellaShape
            )
            .background(colorFons.copy(alpha = 0.7f), EstrellaShape)
            .padding(18.dp),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painter, // painterResource(id = idDrawable),
            contentDescription = null,
            tint = colorDibuix,
            modifier = Modifier.size(32.dp)
        )
    }
}
//endregion

//region Contenidors d'insigines
//val llistaPaintersLlarga = listOf(
//    painterResource(Guerrer.Habilitat.COMBAT),
//    painterResource(Guerrer.Habilitat.ESTRATEGIA),
//    painterResource(Guerrer.Habilitat.MAGIA),
//    painterResource(Guerrer.Habilitat.ESPIONATGE),
//    painterResource(Guerrer.Habilitat.EXPLORACIO),
//    painterResource(Guerrer.Habilitat.CURACIO),
//    painterResource(Guerrer.Habilitat.MAGIA),
//    painterResource(Guerrer.Habilitat.SIGIL),
//    painterResource(Guerrer.Habilitat.VIGILANCIA),
//
//    )
val llistaLlarga = listOf(
    habilitat2Drawable(Guerrer.Habilitat.COMBAT),
    habilitat2Drawable(Guerrer.Habilitat.ESTRATEGIA),
    habilitat2Drawable(Guerrer.Habilitat.MAGIA),
    habilitat2Drawable(Guerrer.Habilitat.ESPIONATGE),
    habilitat2Drawable(Guerrer.Habilitat.EXPLORACIO),
    habilitat2Drawable(Guerrer.Habilitat.CURACIO),
    habilitat2Drawable(Guerrer.Habilitat.MAGIA),
    habilitat2Drawable(Guerrer.Habilitat.SIGIL),
    habilitat2Drawable(Guerrer.Habilitat.VIGILANCIA),

)

val llistaMitjana = listOf(
    equipament2Drawable(Guerrer.Equipament.LLANSA),
    equipament2Drawable(Guerrer.Equipament.ESCUT),
    equipament2Drawable(Guerrer.Equipament.CASC),
    equipament2Drawable(Guerrer.Equipament.DESTRAL)
)

val llistaCurta = listOf(
    rang2Drawable(Guerrer.Rang.OFICIAL),
    rang2Drawable(Guerrer.Rang.LLEGENDA)
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LlistaPaintersFlux(
    painters: List<Painter>,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        painters.forEach { painter ->
            Image(
                painter = painter,
                contentDescription = null,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.inverseOnSurface)
                    .padding(6.dp),
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onSurface)
            )
        }
    }
}

@Composable
fun LlistaPaintersSuperposats(
    painters: List<Painter>,
    modifier: Modifier = Modifier,
    maxMostrats: Int = 4,
    colorFons: Color = MaterialTheme.colorScheme.primaryContainer,
    colorDibuix: Color = MaterialTheme.colorScheme.onPrimaryContainer
) {
    Box(
        modifier = modifier.height(40.dp), // Alçada fixa per controlar la superposició
        contentAlignment = Alignment.CenterStart
    ) {
        val insigniesAMostrar = painters.take(maxMostrats).reversed() // Invertim per a l'ordre de pintat

        insigniesAMostrar.forEachIndexed { index, drawableId ->
            Image(
                painter = painters[index],
                contentDescription = null,
                modifier = Modifier
                    .padding(start = (index * 24).dp) // Desplaçament
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(colorFons)
                    //.border(2.dp, MaterialTheme.colorScheme.background, CircleShape)
                    //.padding(6.dp)
                    .zIndex(index.toFloat()), // Assegura que l'últim estigui a sobre
                colorFilter = ColorFilter.tint(colorDibuix)
            )
        }

        // Opcional: Comptador si n'hi ha més
        if (painters.size > maxMostrats) {
            Box(
                modifier = Modifier
                    .padding(start = (maxMostrats * 24).dp)
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer)
                    .zIndex(maxMostrats.toFloat()),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "+${painters.size - maxMostrats}",
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}


@Composable
fun LlistaPainterssGraella(
    painters: List<Painter>,
    modifier: Modifier = Modifier,
    content: @Composable (paninter: Painter) -> Unit )
{
    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 48.dp), // Mida mínima de cada cel·la
        modifier = modifier.heightIn(max = 200.dp), // Limita l'alçada màxima
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(painters.size) { index ->
            content(painters[index])
        }
    }
}



//endregion



//region Previews

// --- Previews de les Insígnies  ---

@Preview(name = "Tallada")
@Composable
fun PreviewInsigniaCantonadesTallades() {
    InsigniaCantonadesTallades(
        painter = painterResource(rang2Drawable(Guerrer.Rang.SOLDAT)),
        text = Guerrer.Rang.SOLDAT.toString())
}

@Preview(name = "Rodona")
@Composable
fun PreviewInsigniaRodona() {
    InsigniaRodona(
        painter = painterResource( equipament2Drawable(Guerrer.Equipament.ESCUT)),
        colorsFons = listOf(Color.Gray, Color.Black),
        colorDibuix = Color.Red)
}

@Preview(name = "Bala")
@Composable
fun PreviewInsigniaBala() {
    InsigniaBala(
        painter =  painterResource(rang2Drawable(Guerrer.Rang.OFICIAL)),
        text = Guerrer.Rang.OFICIAL.toString())
}

@Preview(name = "Hexagonal")
@Composable
fun PreviewInsigniaHexagonal() {
    InsigniaHexagonal(
        painter = painterResource( equipament2Drawable(Guerrer.Equipament.ESCUT)),
        color = Color.Cyan,
    )
}

@Preview(name = "Penó")
@Composable
fun PreviewInsigniaPeno() {
    InsigniaPeno(
      painter = painterResource( habilitat2Drawable(Guerrer.Habilitat.COMBAT)),
        text = "Nivell 8",
      colorFons = Color.DarkGray,
        colorText = Color.White
    )
}

@Preview(name = "Corona")
@Composable
fun PreviewInsigniaCorona() {
    InsigniaCorona(
        painter = painterResource( equipament2Drawable(Guerrer.Equipament.ESCUT)),
        colorsCorona = listOf(Color.Red, Color.Blue, Color.Red),
        colorFons = Color.LightGray,
        colorDibuix = Color.DarkGray
    )
}

@Preview(name = "Esquitxada")
@Composable
fun PreviewInsigniaEsquitxada() {
    InsigniaEsquitxada(
        painter = painterResource( equipament2Drawable(Guerrer.Equipament.ESCUT)),
        colorsCorona = listOf(Color.Red, Color.Blue, Color.Red),
        colorFons = Color.LightGray,
        colorDibuix = Color.DarkGray
    )
}
@Preview(name = "Estrella")
@Composable
fun PreviewInsigniaEstrella() {
    InsigniaEstrella(
        painter = painterResource( equipament2Drawable(Guerrer.Equipament.ESCUT)),
        colorsCorona = listOf(Color.Red, Color.Blue, Color.Red),
        colorFons = Color.LightGray,
        colorDibuix = Color.DarkGray
    )
}

@Preview(name = "Llista: Flux")
@Composable
fun PreviewLlistaPaintersFlux() {
    LlistaPaintersFlux(painters = listOf(
        painterResource(habilitat2Drawable(Guerrer.Habilitat.COMBAT)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.ESTRATEGIA)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.MAGIA)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.ESPIONATGE)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.EXPLORACIO)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.CURACIO)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.MAGIA)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.SIGIL)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.VIGILANCIA)),

        ))
}

@Preview(name = "Llista: Superposades")
@Composable
fun PreviewLlistaInsigniesSuperposades() {
    LlistaPainterssGraella (painters = listOf(
        painterResource(habilitat2Drawable(Guerrer.Habilitat.COMBAT)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.ESTRATEGIA)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.MAGIA)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.ESPIONATGE)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.EXPLORACIO)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.CURACIO)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.MAGIA)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.SIGIL)),
        painterResource(habilitat2Drawable(Guerrer.Habilitat.VIGILANCIA)),

        ))
    {
        InsigniaHexagonal(painter = it)
    }
}

@Preview(name = "Llista: Superposades")
@Composable
fun PreviewLlistaPaintersSuperposades() {
    LlistaPaintersSuperposats(painters =  listOf(
            painterResource(habilitat2Drawable(Guerrer.Habilitat.COMBAT)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.ESTRATEGIA)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.MAGIA)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.ESPIONATGE)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.EXPLORACIO)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.CURACIO)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.MAGIA)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.SIGIL)),
            painterResource(habilitat2Drawable(Guerrer.Habilitat.VIGILANCIA)),
    ))
}
