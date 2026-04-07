package cat.montilivi.ui.componibles

import android.R
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource // Necessitaries Coil o Glide per a URLs
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import cat.montilivi.VistaPrevia
import cat.montilivi.dades.factoryDaoDeGuerrer
import cat.montilivi.model.Guerrer
import cat.montilivi.model.toAndroidColor
import cat.montilivi.model.toColorDescomcomposat
import cat.montilivi.ui.common.InsigniaBala
import cat.montilivi.ui.common.InsigniaCantonadesTallades
import cat.montilivi.ui.common.InsigniaCorona
import cat.montilivi.ui.common.InsigniaEsquitxada
import cat.montilivi.ui.common.InsigniaEstrella
import cat.montilivi.ui.common.InsigniaHexagonal
import cat.montilivi.ui.common.InsigniaPeno
import cat.montilivi.ui.common.InsigniaRodona
import cat.montilivi.ui.common.LiniaDeValoracio
import cat.montilivi.ui.common.LlistaPaintersSuperposats
import cat.montilivi.ui.common.LlistaPainterssGraella
import cat.montilivi.ui.common.TitolDeSeccio
import cat.montilivi.ui.common.equipament2Drawable
import cat.montilivi.ui.common.habilitat2Drawable
import cat.montilivi.ui.common.rang2Drawable
import cat.montilivi.ui.theme.dimensions
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Preview(showBackground = false, showSystemUi = true)
@Composable
fun VistaPreviaCapsaleraDelCapsaleraDelGuerrer()
{
    val guerrer =
        factoryDaoDeGuerrer.creaDao(factoryDaoDeGuerrer.Origen.MEMORIA).obtenTots()[27]

    VistaPrevia {
        CapsaleraDelGuerrer(
            guerrer = guerrer
        )
    }
}

/**
 * Capçalera amb foto, nom, alias, clan i rang.
 */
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


/**
 * Mostra l'estat (En Missió) i la Reputació.
 */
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
                colorFons = "#CC2936".toColorDescomcomposat().toAndroidColor(),
                colorText = "#FAF3DD".toColorDescomcomposat().toAndroidColor()
            )
        }
        else{
            InsigniaPeno(
                painter = rememberVectorPainter(Icons.Default.Close),
                text = "Disponible",
                colorFons = "#4A7C59".toColorDescomcomposat().toAndroidColor(),
                colorText = "#FAF3DD".toColorDescomcomposat().toAndroidColor()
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
            colorDibuix =   "EEB902".toColorDescomcomposat().toAndroidColor()

        )

    }
}

/**
 * Mostra les estadístiques (Força, Atac, etc.) amb barres de progrés.
 */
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
            LiniaDeValoracio("Experiència", guerrer.experiencia, colorPrincipal) // Ex: Max 1000
        }
    }
}



/**
 * Secció per a la Motivació i la Història (expandible).
 */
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

/**
 * Secció per a Habilitats Especials amb insignies.
 */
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

/**
 * Secció per a Equipament amb Chips.
 */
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

@Composable
fun DestacatDelGuerrer(
    guerrer: Guerrer,
    nomClan: String,
    onClick: () -> Unit
) {
    // Convertim el color del model a color d'Android
    val colorBase = guerrer.color.toAndroidColor()

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp) // Alçada fixa per uniformitat
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            // Utilitzem el color del guerrer molt suau com a fons
            containerColor = MaterialTheme.colorScheme.surface,
        )
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 1. BARRA DE COLOR LATERAL
            // Això ajuda a identificar el color del guerrer ràpidament
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(16.dp)
                    .background(colorBase)
            )

            // 2. FOTO
            Box(
                modifier = Modifier
                    .padding(12.dp)
                    .size(80.dp)
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(guerrer.foto)
                        .crossfade(3000)
                        .build(),
                    placeholder = painterResource(android.R.drawable.ic_menu_camera),
                    error = painterResource(android.R.drawable.ic_menu_report_image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                )

                // Indicador de RANG (petit badge sobreposat a la cantonada de la foto)
                Surface(
                    modifier = Modifier.align(Alignment.BottomEnd),
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary,
                    border = androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.surface)
                ) {
                    InsigniaRodona(
                        painterResource(rang2Drawable(guerrer.rangMilitar)),
                        modifier = Modifier.size(36.dp).padding(4.dp),
                        colorsFons = listOf(colorBase, MaterialTheme.colorScheme.onSurface, colorBase)
                    )
                }
            }

            // 3. INFORMACIÓ
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 12.dp, horizontal = 4.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = guerrer.nom,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                if (guerrer.teAlias && guerrer.alias.isNotBlank()) {
                    Text(
                        text = "\"${guerrer.alias}\"",
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = MaterialTheme.colorScheme.secondary
                    )
                } else {
                    Spacer(Modifier.height(4.dp)) // Per mantenir espaiat si no té àlies
                }

                Spacer(Modifier.weight(1f))

                // Clan i Info extra
                Text(
                    text = nomClan,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
            }

            // 4. ESTAT (Icona a la dreta del tot)
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Icona d'estat
                InsigniaEsquitxada(
                    painter = if(guerrer.enMissio)
                        rememberVectorPainter(Icons.Default.Check)
                                else
                        rememberVectorPainter(Icons.Default.Radio),
                    modifier = Modifier.size(36.dp),
                    colorsCorona = if(guerrer.enMissio)
                        listOf(colorBase, Color.Green ,colorBase)
                    else
                        listOf(colorBase, Color.Red,colorBase),
                    colorFons = if(guerrer.enMissio)
                        Color.Red.copy(alpha = 0.1F)
                    else
                        Color.Green.copy(alpha = 0.1F),
                    colorDibuix = if(guerrer.enMissio)
                        Color.White
                    else
                       Color.Black,
                )

                InsigniaCorona(
                    painter = null,
                    modifier = Modifier,
                    colorsCorona = listOf(colorBase, MaterialTheme.colorScheme.primary ,colorBase),
                    colorFons = colorBase,
                    colorDibuix = Color.LightGray
                ) {
                    Text(
                        text = guerrer.reputacio.toString(),
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(4.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                    )
                }
            }
        }
    }
}

///**
// * Pestanyes per a informació addicional (Debilitats i Historial).
// */
//@Composable
//fun InformacioExtraDelGuerrer(
//    debilitats: List<String>,
//    historial: List<String>,
//    colorPrincipal: Color
//) {
//    var indexPestanyaSeleccionada by remember { mutableIntStateOf(0) }
//    val pestanyes = listOf("Debilitats", "Historial de Batalles")
//
//
//        TabRow(
//            selectedTabIndex = indexPestanyaSeleccionada,
//            containerColor = colorPrincipal.copy(alpha = 0.1f),
//            contentColor = colorPrincipal
//        ) {
//            pestanyes.forEachIndexed { index, titol ->
//                Tab(
//                    selected = indexPestanyaSeleccionada == index,
//                    onClick = { indexPestanyaSeleccionada = index },
//                    text = { Text(titol, fontWeight = if (indexPestanyaSeleccionada == index) FontWeight.Bold else FontWeight.Normal) },
//                    selectedContentColor = colorPrincipal,
//                    unselectedContentColor = MaterialTheme.colorScheme.onSurfaceVariant
//                )
//            }
//        }
//
//        // Contingut de les pestanyes
//        Box(modifier = Modifier.padding(16.dp)) {
//            when (indexPestanyaSeleccionada) {
//                0 -> LlistaDeStrings(
//                    items = debilitats,
//                    icona = Icons.Rounded.Warning,
//                    colorIcona = MaterialTheme.colorScheme.error,
//                    textSenseDades = "Cap debilitat coneguda.",
//                )
//                1 -> LlistaDeStrings(
//                    items = historial,
//                    icona = Icons.Rounded.History,
//                    colorIcona = MaterialTheme.colorScheme.secondary,
//                    textSenseDades = "Cap batalla registrada.",
//                )
//            }
//        }
//    }





