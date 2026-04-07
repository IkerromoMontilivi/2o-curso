package m7.modul.navegaciodecontinents.ui.common
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Contingut genèric per a una llista de strings.
 */
@Composable
fun LlistaDeStrings(
    items: List<String>,
    icona: ImageVector,
    color: Color,
    textSenseDades: String,
    modifier: Modifier=Modifier,
    titol: String = "",
) {
    Column(modifier = modifier.fillMaxWidth()) {
        TitolDeSeccio(titol = titol, color)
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
                            tint = color,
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


// --- Títol de Secció Reutilitzable ---

@Composable
fun TitolDeSeccio(titol: String, colorText: Color) {
    Text(
        text = titol.uppercase(),
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = colorText,
        letterSpacing = 1.1.sp
    )
}