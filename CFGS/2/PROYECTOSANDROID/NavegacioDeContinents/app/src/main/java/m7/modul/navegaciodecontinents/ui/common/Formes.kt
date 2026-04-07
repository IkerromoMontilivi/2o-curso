package m7.modul.navegaciodecontinents.ui.common

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.w3c.dom.Text

@Composable
fun InsigniaTerreny(painter: Painter,
                 text : String,
                 modifier: Modifier = Modifier,
                 colorText : Color = MaterialTheme.colorScheme.onPrimary,
                 colorFons : Color = MaterialTheme.colorScheme.primary,
                    style : TextStyle = MaterialTheme.typography.bodyLarge
)
{
    Surface(
        modifier = modifier,
        color = colorFons,
        contentColor = colorText,
        shape = RoundedCornerShape(29.dp, 29.dp, 8.dp, 8.dp)
    ) {
        Column (modifier = modifier,horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
            Icon(painter = painter, contentDescription = text)
            Text(text = text, style = style, fontWeight = FontWeight.Bold, color = colorText)
        }
    }
}

val hexagon = GenericShape(builder = { size, layout ->
    val w = size.width
    val h = size.height
    moveTo(1.00F * w, 0.50F * h)
    lineTo(0.75F * w, 0.93F * h)
    lineTo(0.25F * w, 0.93F * h)
    lineTo(0.00F * w, 0.50F * h)
    lineTo(0.25F * w, 0.07F * h)
    lineTo(0.75F * w, 0.07F * h)
    close()
})

@Composable
fun InsigniaRecurs(painter: Painter,
                   text : String,
                   modifierBox: Modifier = Modifier,
                   modifierSurface: Modifier = Modifier,
                   colorDibuix : Color = MaterialTheme.colorScheme.onPrimary,
                   colorFons : Color = MaterialTheme.colorScheme.primary)
{
    Box(
        modifier = modifierBox,
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = modifierSurface,
            color = colorFons,
            contentColor = colorDibuix,
            shape = hexagon
        ) {
            Icon(painter = painter, contentDescription = text, modifier = Modifier
                .padding(22.dp))
        }
    }

}

