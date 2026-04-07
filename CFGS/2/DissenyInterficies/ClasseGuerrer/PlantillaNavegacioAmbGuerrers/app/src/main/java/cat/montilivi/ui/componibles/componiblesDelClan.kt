package cat.montilivi.ui.componibles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cat.montilivi.model.Clan
import cat.montilivi.model.toAndroidColor
import cat.montilivi.model.toColorDescomcomposat
import cat.montilivi.ui.common.FilaInfo
import cat.montilivi.ui.common.InsigniaCorona
import cat.montilivi.ui.common.LiniaDeValoracio
import cat.montilivi.ui.common.LlistaPaintersSuperposats
import cat.montilivi.ui.common.TitolDeSeccio
import cat.montilivi.ui.common.filosofia2Drawable
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun CapsaleraClan(clan: Clan, nomTerritori: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(16.dp)
        ) {
            // Escut
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(clan.escut)
                    .crossfade(true)
                    .build(),
                contentDescription = "Escut de ${clan.nom}",
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(16.dp))
                    .background(Color.White),
                placeholder = painterResource(android.R.drawable.ic_menu_gallery),
                error = painterResource(android.R.drawable.ic_menu_help),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = clan.nom,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Territori: $nomTerritori",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun ContingutGeneral(clan: Clan, nomLider: String, onNavegaALider: (String) -> Unit) {
    // Lema
    if (clan.lema.isNotBlank()) {
        Card(
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "\"${clan.lema}\"",
                style = MaterialTheme.typography.titleMedium,
                fontStyle = FontStyle.Italic,
                modifier = Modifier.padding(16.dp),
                color = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
        Spacer(Modifier.height(16.dp))
    }

    // Informació Bàsica
    Text("Informació", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    Spacer(Modifier.height(8.dp))
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            FilaInfo("Fundat", "${clan.anyDeFundacio}")
            FilaInfo("Origen", clan.origen)
            FilaInfo("Idioma", clan.idiomaPrincipal)
            FilaInfo("Religió", clan.religioPredominant)

            Divider(Modifier.padding(vertical = 8.dp))

            // Líder (Clickable)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Líder Actual:", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                TextButton(onClick = { if (clan.lider.isNotBlank()) onNavegaALider(clan.lider) }) {
                    Text(nomLider)
                }
            }
        }
    }

    Spacer(Modifier.height(16.dp))

    // Filosofia
    Text("Filosofia i Tradicions", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    Spacer(Modifier.height(8.dp))
    Row(verticalAlignment = Alignment.CenterVertically) {
        InsigniaCorona(
            painter = painterResource(filosofia2Drawable(clan.filosofia)),
            colorFons = MaterialTheme.colorScheme.primaryContainer,
            colorDibuix = MaterialTheme.colorScheme.onPrimaryContainer,
            colorsCorona = listOf("#2D3142".toColorDescomcomposat().toAndroidColor(),
                "#4F5D75".toColorDescomcomposat().toAndroidColor(),
                "#BFC0C0".toColorDescomcomposat().toAndroidColor(),
                "#DADDD8".toColorDescomcomposat().toAndroidColor(),
                "#EF8354 ".toColorDescomcomposat().toAndroidColor(),
                "#2D3142".toColorDescomcomposat().toAndroidColor(),),
            modifier = Modifier.size(36.dp)
        )
        Spacer(Modifier.width(8.dp))
        Text(clan.filosofia.name, style = MaterialTheme.typography.titleMedium)
    }

    Spacer(Modifier.height(8.dp))

    // Chips de Tradicions
    OptIn(ExperimentalLayoutApi::class)
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        clan.tradicions.forEach { tradicio ->
            SuggestionChip(
                onClick = {},
                label = { Text(tradicio.name.lowercase().replaceFirstChar { it.uppercase() }) }
            )
        }
    }

    Spacer(Modifier.height(16.dp))

    // Història
    Text("Història", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
    Spacer(Modifier.height(4.dp))
    Text(clan.historia, style = MaterialTheme.typography.bodyMedium)
}

@Composable
fun ContingutEstadistiques(clan: Clan) {
    Text("Reputació Global", style = MaterialTheme.typography.titleMedium)
    LlistaPaintersSuperposats(
        painters = (0..clan.reputacioGlobal)
            .map{
                rememberVectorPainter(Icons.Default.Star)
            }.toList(),
        maxMostrats = 10,
        colorFons = Color.Transparent,
        colorDibuix =   "EEB902".toColorDescomcomposat().toAndroidColor()

    )

    LinearProgressIndicator(
        progress = { clan.reputacioGlobal / 100f },
        modifier = Modifier.fillMaxWidth().height(12.dp).clip(CircleShape),
    )
    Text("${clan.reputacioGlobal}/100", style = MaterialTheme.typography.bodySmall, modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.End)

    Spacer(Modifier.height(16.dp))

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            LiniaDeValoracio("Influència Política", clan.influenciaPolitica, color = MaterialTheme.colorScheme.tertiary)
            LiniaDeValoracio("Capacitat Militar", clan.capacitatMilitar, color = MaterialTheme.colorScheme.tertiary)
            LiniaDeValoracio("Nivell Tecnològic", clan.nivellTecnologic, color = MaterialTheme.colorScheme.tertiary)
            LiniaDeValoracio("Estabilitat Econòmica", clan.estabilitatEconomica, color = MaterialTheme.colorScheme.tertiary)
            LiniaDeValoracio("Desenvolupament Cultural", clan.desenvolupamentCultural, color = MaterialTheme.colorScheme.tertiary)
            LiniaDeValoracio("Benestar General", clan.benestarGeneral, color = MaterialTheme.colorScheme.tertiary)
            LiniaDeValoracio("Habilitat Diplomàtica", clan.habilitatDiplomatica, color = MaterialTheme.colorScheme.tertiary)
            LiniaDeValoracio("Recursos Econòmics", clan.recursosEconomics, color = MaterialTheme.colorScheme.tertiary)
        }
    }

    Spacer(Modifier.height(16.dp))

    if (clan.tecnologiesAvancades) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Science, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
            Spacer(Modifier.width(8.dp))
            Text("Aquest clan disposa de Tecnologies Avançades", color = MaterialTheme.colorScheme.tertiary, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun LlistaDeClans(
    items: List<Clan>,
    icona: ImageVector,
    onNavegaAClan: (String)->Unit,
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
                            contentDescription = item.nom,
                            tint = colorIcona,
                            modifier = Modifier.padding(top = 2.dp)
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(
                            text = item.nom,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = modifier.clickable(
                                onClick = {onNavegaAClan(item.id)}
                            )
                        )
                    }
                }
            }
        }
    }
}