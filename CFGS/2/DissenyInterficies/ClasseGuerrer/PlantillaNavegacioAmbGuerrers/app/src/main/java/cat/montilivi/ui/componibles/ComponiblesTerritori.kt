package cat.montilivi.ui.componibles

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cat.montilivi.R
import cat.montilivi.model.Guerrer
import cat.montilivi.model.Territori
import cat.montilivi.model.toAndroidColor
import cat.montilivi.ui.common.InsigniaCorona
import cat.montilivi.ui.common.InsigniaEsquitxada
import cat.montilivi.ui.common.InsigniaRodona
import cat.montilivi.ui.common.rang2Drawable
import cat.montilivi.ui.common.tipusTerritori2Drawable
import coil.compose.AsyncImage
import coil.request.ImageRequest

fun tipusTerritori2Color(tipus: Territori.TipusTerritori): Color {
    if (tipus == Territori.TipusTerritori.MUNTANYA)
        return Color.Green
    else if (tipus == Territori.TipusTerritori.PLA)
        return Color.Yellow
    else if (tipus == Territori.TipusTerritori.GLACIAR)
        return Color.White
    else
        return Color.Magenta
}

@Composable
fun DestacatTerritori(
    territori: Territori,
    onClick: () -> Unit
) {
    // Convertim el color del model a color d'Android
    val colorBase = tipusTerritori2Color(territori.tipus)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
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
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(16.dp)
                    .background(colorBase)
            )

            Box(
                modifier = Modifier
                    .padding(12.dp)
                    .size(80.dp)
            ) {
                Image(
                    painter = painterResource(
                        tipusTerritori2Drawable(territori.tipus)),
                    contentDescription = territori.nom,
                    modifier = Modifier.fillMaxSize().clip(CircleShape)
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = 12.dp, horizontal = 4.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = territori.nom,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.weight(1f))

                Text(
                    text = territori.tipus.toString(),
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.weight(1f))
            }
        }
    }
}