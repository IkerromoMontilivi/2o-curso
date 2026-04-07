
-----

# Anàlisi dels Componibles i funcions d'utilitat


## 1\. Arxius d'Utilitats (No Componibles)

Aquests fitxers defineixen valors i funcions d'ajuda que donen suport als componibles.

### `dimensions.kt`

Aquest objecte (`object`) de Kotlin centralitza la definició de mides (`dp`) per a ser utilitzades de manera consistent a tota l'aplicació, especialment per a imatges i capçaleres.

```kotlin
package cat.montilivi.ui.theme

import androidx.compose.ui.unit.dp

object dimensions {
    //Capçalers
    val alsadaCapsalera = 280.dp


    //Imatges
    val midaImatgeXXL = 512.dp
    val midaImatgeXL = 256.dp
    val midaImatgeL = 128.dp
    val midaImatgeM = 96.dp
    val midaImatgeS = 48.dp
    val midaImatgeXS = 24.dp
}
```

### `enum2Drawable.kt`

Aquest fitxer proporciona funcions d'ajuda que mapegen (converteixen) els valors dels `Enum` del model (`Guerrer.Rang`, `Guerrer.Equipament`, `Guerrer.Habilitat`) als identificadors de recursos (`Int` o `R.drawable.X`) de les imatges corresponents.

```kotlin
package cat.montilivi.ui.common

import cat.montilivi.R
import cat.montilivi.model.Guerrer


//region enumeracions del Guerrer
fun rang2Drawable(rang: Guerrer.Rang): Int =
    when (rang){
        Guerrer.Rang.NOVELL -> R.drawable.novell
        Guerrer.Rang.SOLDAT -> R.drawable.soldat
        Guerrer.Rang.VETERA -> R.drawable.vetera
        Guerrer.Rang.OFICIAL -> R.drawable.oficial
        Guerrer.Rang.CAP -> R.drawable.cap
        Guerrer.Rang.GENERAL -> R.drawable.general
        Guerrer.Rang.LLEGENDA -> R.drawable.llegenda
    }

fun equipament2Drawable(equipament: Guerrer.Equipament): Int =
    when (equipament){
        Guerrer.Equipament.ESPASA -> R.drawable.espasa
        Guerrer.Equipament.DESTRAL -> R.drawable.destral
        Guerrer.Equipament.LLANSA ->R.drawable.llansa
        Guerrer.Equipament.ARC -> R.drawable.arc
        Guerrer.Equipament.ARMADURA -> R.drawable.armadura
        Guerrer.Equipament.ESCUT -> R.drawable.escut
        Guerrer.Equipament.CASC -> R.drawable.casc
        Guerrer.Equipament.CAVALL -> R.drawable.cavall
        Guerrer.Equipament.POCIO_CURACIO -> R.drawable.pocio_curacio
        Guerrer.Equipament.DAGA -> R.drawable.daga
        Guerrer.Equipament.MARTELL -> R.drawable.martell
        Guerrer.Equipament.FONDA -> R.drawable.fonda
    }

fun habilitat2Drawable (habilitat: Guerrer.Habilitat): Int =
    when (habilitat) {
        Guerrer.Habilitat.COMBAT -> R.drawable.combat
        Guerrer.Habilitat.ESTRATEGIA -> R.drawable.estrategia
        Guerrer.Habilitat.VIGILANCIA -> R.drawable.vigilancia
        Guerrer.Habilitat.ESPIONATGE -> R.drawable.espionatge
        Guerrer.Habilitat.EXPLORACIO -> R.drawable.exploracio
        Guerrer.Habilitat.MAGIA -> R.drawable.magia
        Guerrer.Habilitat.CURACIO -> R.drawable.curacio
        Guerrer.Habilitat.SIGIL -> R.drawable.sigil
    }
//endregion
```

-----

## 2\. Componibles Comuns (`componiblesComuns.kt`)

Aquests són componibles reutilitzables que es fan servir en diferents parts de l'aplicació.

### `TitolDeSeccio`

**Propòsit:** Mostra un títol de secció estilitzat. El text es mostra en majúscules, amb el color primari del tema i un espaiat entre lletres (tracking) lleugerament augmentat.

```kotlin
@Composable
fun TitolDeSeccio(titol: String) {
    Text(
        text = titol.uppercase(),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        letterSpacing = 1.1.sp // Una mica d'espaiat per a títols
    )
}
```

### `LlistaDeStrings`

**Propòsit:** Mostra una llista vertical d'elements de text (`String`), cadascun precedit per una icona. Si la llista `items` està buida, mostra un missatge alternatiu (`textSenseDades`). També inclou un `TitolDeSeccio` opcional.

```kotlin
@Composable
fun LlistaDeStrings(
    items: List<String>,
    icona: ImageVector,
    colorIcona: Color,
    textSenseDades: String,
    modifier: Modifier=Modifier,
    titol: String = "",
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TitolDeSeccio(titol = titol)
        if (items.isEmpty()) {
            Text(
                text = textSenseDades,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            )
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items.forEach { item ->
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = icona,
                            contentDescription = item,
                            tint = colorIcona,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(text = item, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
```

-----

## 3\. Componibles d'Insígnies (`insignies.kt`)

Aquest fitxer defineix una varietat de componibles visuals petits, tipus "insígnia" o "badge", a més de les formes personalitzades (`Shape`) i contenidors per organitzar-los.

*(Nota: Les formes personalitzades com `HexagonShape`, `PendoShape`, etc., no són Componibles, sinó objectes `GenericShape` que s'utilitzen dins dels Componibles.)*

### Insígnies amb Text

Combinen una icona (`Painter`) i un text opcional dins d'una forma.

#### `InsigniaCantonadesTallades`

Una insígnia rectangular amb les cantonades superior esquerra i inferior dreta tallades (`CutCornerShape`).

```kotlin
@Composable
fun InsigniaCantonadesTallades(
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
                painter = painter,
                contentDescription = text,
                tint = colorText,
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
```

#### `InsigniaBala`

Una insígnia amb cantonades arrodonides, semblant a una "bala" o "píndola" horitzontal.

```kotlin
@Composable
fun InsigniaBala(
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
                painter = painter,
                contentDescription = text,
                tint = colorText,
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
```

#### `InsigniaPeno`

Una insígnia vertical que utilitza la forma personalitzada `PendoShape` (forma de penó o estendard).

```kotlin
@Composable
fun InsigniaPeno(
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
                painter = painter,
                contentDescription = null,
                modifier = Modifier.weight(1f)
            )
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
```

### Insígnies d'Icona

Mostren una única icona (`Painter`) dins d'una forma decorativa.

* `InsigniaRodona`: Icona dins un cercle amb fons degradat radial i vora.
* `InsigniaHexagonal`: Icona dins la `HexagonShape` amb fons transparent i vora.
* `InsigniaCorona`: Icona dins un cercle amb vora de degradat "sweep".
* `InsigniaEsquitxada`: Icona dins la `EsquitxadaShape` amb vora de degradat.
* `InsigniaEstrella`: Icona dins la `EstrellaShape` amb vora de degradat.

<!-- end list -->

```kotlin
// InsigniaRodona
@Composable
fun InsigniaRodona(
    painter: Painter,
    modifier: Modifier = Modifier,
    colorsFons: List<Color> = listOf(Color(0xFFD4AF37), Color(0xFFB08D2D)),
    colorDibuix: Color = Color.White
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
            painter = painter,
            contentDescription = "null",
            tint = colorDibuix.copy(alpha = 0.8f),
        )
    }
}

// InsigniaHexagonal
@Composable
fun InsigniaHexagonal(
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
            painter = painter,
            contentDescription = null,
            tint = color,
        )
    }
}

// InsigniaCorona
@Composable
fun InsigniaCorona(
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
                shape = CircleShape
            )
            .padding(6.dp) // Espai interior
            .background(colorFons.copy(alpha = 0.7f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painter,
            contentDescription = null,
            tint = colorDibuix,
        )
    }
}

// InsigniaEsquitxada
@Composable
fun InsigniaEsquitxada(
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
            painter = painter,
            contentDescription = null,
            tint = colorDibuix,
            modifier = Modifier.size(32.dp)
        )
    }
}

// InsigniaEstrella
@Composable
fun InsigniaEstrella(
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
            painter = painter,
            contentDescription = null,
            tint = colorDibuix,
            modifier = Modifier.size(32.dp)
        )
    }
}
```

### Contenidors d'Insígnies

Organitzen una llista de `Painter`s de diferents maneres.

#### `LlistaPaintersFlux`

Mostra una llista de `Painter`s (com a `Image`) utilitzant un `FlowRow`. Els elements flueixen a la línia següent si no hi caben.

```kotlin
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
```

#### `LlistaPaintersSuperposats`

Mostra `Painter`s superposats horitzontalment. Mostra un màxim de `maxMostrats` i, si n'hi ha més, un comptador (ex: "+5").

```kotlin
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
```

#### `LlistaPainterssGraella`

Mostra una llista de `Painter`s en una graella (`LazyVerticalGrid`) que s'adapta a la mida de la pantalla (`GridCells.Adaptive`).

```kotlin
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
```

-----

## 4\. Componibles Específics del Guerrer (`componiblesDelGuerrer.kt`)

Aquests són componibles d'alt nivell que construeixen seccions específiques de la pantalla de detall del guerrer.

### `CapsaleraDelGuerrer`

**Propòsit:** Mostra la secció de capçalera principal. Inclou la imatge del guerrer (carregada amb `AsyncImage`), el seu nom, àlies (si en té), el nom del clan i el seu rang militar (utilitzant `InsigniaBala`). Fa servir el color del guerrer per al fons i la vora de la imatge.

```kotlin
@Composable
fun CapsaleraDelGuerrer(
    guerrer: Guerrer,
    nomClan:String = ""

) {
    val colorPrincipal = guerrer.color.toAndroidColor()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(dimensions.alsadaCapsalera) // Alçada fixa per a la capçalera
            .background(colorPrincipal.copy(alpha = 0.2f)), // Fons suau amb el color del guerrer
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
            // Foto de perfil carregada amb Coil
            AsyncImage(
                model = guerrer.foto, // La URL de la imatge
                contentDescription = "Foto de ${guerrer.nom}",
                contentScale = ContentScale.Crop, // Perquè ompli el cercle
                modifier = Modifier
                    .size(dimensions.midaImatgeL)
                    .clip(CircleShape)
                    .border(4.dp, colorPrincipal, CircleShape),
                // Opcional: imatge de càrrega
                placeholder = painterResource(id = android.R.drawable.ic_menu_camera),
                // Opcional: imatge si hi ha un error
                error = painterResource(id = android.R.drawable.ic_menu_close_clear_cancel)
            )
                Spacer(Modifier.width(16.dp))
                InsigniaBala(
                    painter = painterResource(rang2Drawable( guerrer.rangMilitar)),
                    text = guerrer.rangMilitar.toString(),
                    colorFons = MaterialTheme.colorScheme.primary,
                    colorText = MaterialTheme.colorScheme.onPrimary
                )
            }

            // Nom
                Text(
                    text = guerrer.nom,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )

            // Alias (condicional)
            if (guerrer.teAlias && guerrer.alias.isNotBlank()) {
                Text(
                    text = "\"${guerrer.alias}\"",
                    style = MaterialTheme.typography.titleMedium,
                    fontStyle = FontStyle.Italic,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Informació de Clan i Rang
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Clan
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Outlined.Shield,
                        contentDescription = "Clan",
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Clan: ${nomClan}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
```

### `EstatDelGuerrer`

**Propòsit:** Mostra l'estat de missió del guerrer (utilitzant `InsigniaPeno` amb diferents colors i icones) i la seva reputació (utilitzant `LlistaPaintersSuperposats` per mostrar icones d'estrella).

```kotlin
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EstatDelGuerrer(
    enMissio: Boolean,
    reputacio: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Estat
        if (enMissio)
        {
            InsigniaPeno(
                painter = rememberVectorPainter(Icons.Default.Check),
                text = "En missió",
                colorFons = "#CC2936".toColorDescomposat().toAndroidColor(),
                colorText = "#FAF3DD".toColorDescomposat().toAndroidColor()
            )
        }
        else{
            InsigniaPeno(
                painter = rememberVectorPainter(Icons.Default.Close),
                text = "Disponible",
                colorFons = "#4A7C59".toColorDescomposat().toAndroidColor(),
                colorText = "#FAF3DD".toColorDescomposat().toAndroidColor()
            )
        }

        // Reputació
        LlistaPaintersSuperposats(
            painters = (0..reputacio)
                .map{
                    rememberVectorPainter(Icons.Default.Star)
                }.toList(),
            maxMostrats = 10,
            colorFons = Color.Transparent,
            colorDibuix =   "EEB902".toColorDescomposat().toAndroidColor()
        )
    }
}
```

### `EstadistiquesDelGuerrer`

**Propòsit:** Mostra un `Card` que conté les estadístiques del guerrer. Utilitza `TitolDeSeccio` per al títol i `LiniaDeValoracio` per a cada estadística individual.

```kotlin
@Composable
fun EstadistiquesDelGuerrer(
    guerrer: Guerrer,
    modifier: Modifier = Modifier
) {
    val colorPrincipal = guerrer.color.toAndroidColor()

    Card(
        modifier = modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            TitolDeSeccio(titol = "Estadístiques")
            Spacer(Modifier.height(8.dp))

            // Llista d'estadístiques
            LiniaDeValoracio("Força", guerrer.forsa, colorPrincipal)
            LiniaDeValoracio("Resistència", guerrer.resistencia, colorPrincipal)
            LiniaDeValoracio("Atac", guerrer.atac, colorPrincipal)
            LiniaDeValoracio("Defensa", guerrer.defensa, colorPrincipal)
            LiniaDeValoracio("Vida", guerrer.vida, colorPrincipal)
            LiniaDeValoracio("Agilitat", guerrer.agilitat, colorPrincipal)
            LiniaDeValoracio("Experiència", guerrer.experiencia, colorPrincipal)
        }
    }
}
```

### `LiniaDeValoracio`

**Propòsit:** Un componible d'ajuda utilitzat per `EstadistiquesDelGuerrer`. Mostra una fila amb una etiqueta (ex: "Força"), un valor numèric (ex: "80 / 100") i un `LinearProgressIndicator` que representa visualment aquest valor.

```kotlin
@Composable
fun LiniaDeValoracio(
    etiqueta: String,
    valor: Int,
    color: Color,
    max: Int = 100 // Assumim un màxim de 100 per defecte
) {
    val progress = (valor.toFloat() / max.toFloat()).coerceIn(0f, 1f)

    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = etiqueta, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
            Text(text = "$valor / $max", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(CircleShape),
            color = color,
            trackColor = color.copy(alpha = 0.3f)
        )
    }
}
```

### `BiografiaDelGuerrer`

**Propòsit:** Mostra la motivació (com una cita en un `Box`) i la història del guerrer. La secció d'història és expandible: inicialment només mostra 5 línies i un text "Llegir més..."; en fer-hi clic (`clickable`), s'expandeix per mostrar el text complet, amb una animació (`animateContentSize`).

```kotlin
@Composable
fun BiografiaDelGuerrer(
    motivacio: String,
    historia: String,
    modifier: Modifier = Modifier
) {
    var expandit by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        // Motivació (com una cita)
        if (motivacio.isNotBlank()) {
            TitolDeSeccio(titol = "Motivació")
            Spacer(Modifier.height(8.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f),
                        RoundedCornerShape(8.dp)
                    )
                    .padding(12.dp)
            ) {
                Text(
                    text = "\"$motivacio\"",
                    style = MaterialTheme.typography.bodyLarge,
                    fontStyle = FontStyle.Italic
                )
            }
            Spacer(Modifier.height(16.dp))
        }

        // Història (expandible)
        TitolDeSeccio(titol = "Història")
        Spacer(Modifier.height(8.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .animateContentSize() // Anima l'expansió
                .clickable { expandit = !expandit }
        ) {
            Text(
                text = historia,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = if (expandit) Int.MAX_VALUE else 5, // Mostra 5 línies
                overflow = TextOverflow.Ellipsis
            )
            if (!expandit) {
                Text(
                    text = "Llegir més...",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}
```

### `HabilitatsDelGuerrer`

**Propòsit:** Mostra la llista d'habilitats especials del guerrer. Utilitza un `FlowRow` per col·locar les insígnies, de manera que s'ajusten a la línia següent si cal. Cada habilitat es representa amb una `InsigniaCantonadesTallades`.

```kotlin
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun HabilitatsDelGuerrer(
    habilitats: List<Guerrer.Habilitat>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TitolDeSeccio(titol = "Habilitats Especials")
        Spacer(Modifier.height(8.dp))
        if (habilitats.isEmpty()) {
            Text("Cap habilitat especial.", style = MaterialTheme.typography.bodyMedium)
        } else {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                habilitats.forEach { habilitat ->
                    InsigniaCantonadesTallades(
                        painter = painterResource(habilitat2Drawable(habilitat)),
                        text = habilitat.toString(),
                    )
                }
            }
        }
    }
}
```

### `EquipamentDelGuerrer`

**Propòsit:** Mostra l'equipament del guerrer. Utilitza `LlistaPainterssGraella` per organitzar l'equipament en una graella adaptativa. Cada peça d'equipament es representa amb una `InsigniaHexagonal`.

```kotlin
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EquipamentDelGuerrer(
    equipament: List<Guerrer.Equipament>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TitolDeSeccio(titol = "Equipament")
        Spacer(Modifier.height(8.dp))
        if (equipament.isEmpty()) {
            Text("Sense equipament.", style = MaterialTheme.typography.bodyMedium)
        } else {
            LlistaPainterssGraella(
                equipament
                    .map{painterResource(equipament2Drawable(it))}) {
                InsigniaHexagonal(it)
            }
        }
    }
}
```

-----

## 5\. Pantalla Principal (`pantallaDetallDelGuerrer.kt`)

Aquest és el componible principal que construeix la pantalla completa.

### `PantallaDetallDelGuerrer`

**Propòsit:** És el componible que unifica totes les seccions anteriors per construir la pantalla de detall d'un guerrer. És una `Column` vertical amb `verticalScroll` per permetre desplaçar-se si el contingut és massa llarg.

**Estructura:**

1.  Mostra `CapsaleraDelGuerrer`.
2.  Mostra `EstatDelGuerrer`.
3.  Mostra `EstadistiquesDelGuerrer`.
4.  Mostra `BiografiaDelGuerrer`.
5.  Mostra `HabilitatsDelGuerrer`.
6.  Mostra `EquipamentDelGuerrer`.
7.  Mostra `LlistaDeStrings` per a les "Debilitats".
8.  Mostra `LlistaDeStrings` per a l'"Historial de batalles".

<!-- end list -->

```kotlin
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaDetallDelGuerrer(
    guerrer: Guerrer,
    modifier: Modifier = Modifier,
    nomClan: String = "Clan"
) {
    // Convertim el nostre ColorDescomposat a un Color de Jetpack Compose
    val colorGuerrer = guerrer.color.toAndroidColor()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // 1. Capçalera amb foto, nom, alias (si el té) i rang
        CapsaleraDelGuerrer(
                guerrer = guerrer,
                nomClan = nomClan
        )

        // Separador
        Spacer(Modifier.height(16.dp))
        // 2. Estat actual (En Missió / Disponible) i Reputació
            EstatDelGuerrer(
                enMissio = guerrer.enMissio,
                reputacio = guerrer.reputacio,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

        // Separador
        Spacer(Modifier.height(16.dp))

        // 3. Estadístiques (Força, Atac, Vida...) amb barres de progrés
            EstadistiquesDelGuerrer(
                guerrer = guerrer,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

        // Separador
        Spacer(Modifier.height(16.dp))

        // 4. Biografia (Motivació i Història)
            BiografiaDelGuerrer(
                motivacio = guerrer.motivacio,
                historia = guerrer.historia,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

        // Separador
        Spacer(Modifier.height(16.dp))

         //5. Habilitats (amb insiginies)
            HabilitatsDelGuerrer(
                habilitats = guerrer.habilitatsEspecials,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

        // Separador
        Spacer(Modifier.height(16.dp))

        // 6. Equipament (amb Chips)
        EquipamentDelGuerrer(
                equipament = guerrer.equipament,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

        // Separador
        Spacer(Modifier.height(16.dp))

        // 7.Debilitats
            LlistaDeStrings(
                items = guerrer.debilitats,
                modifier = Modifier.padding(horizontal = 16.dp),
                icona = Icons.Default.Warning,
                colorIcona = MaterialTheme.colorScheme.error,
                textSenseDades = "Cap debilitat coneguda",
                titol = "Debilitats",
            )
        // Separador
        Spacer(Modifier.height(16.dp))

        // 8. Historial de Batalles
        LlistaDeStrings(
            items = guerrer.historialBatalles,
            modifier = Modifier.padding(horizontal = 16.dp),
            icona = Icons.Default.History,
            colorIcona = MaterialTheme.colorScheme.secondary,
            textSenseDades = "Cap batalla registrda",
            titol = "Historial de batalles",
        )

        // Espai final
         Spacer(Modifier.height(32.dp))
    }
}
```