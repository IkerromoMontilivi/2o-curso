package m7.modul.navegaciodecontinents.ui.pantalles

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import m7.modul.navegaciodecontinents.R

@Preview
@Composable
fun PantallaPortada (onClick:()->Unit = {})
{

    Column(
        Modifier
        .fillMaxSize()
        .background(color = MaterialTheme.colorScheme.surfaceVariant)
        .padding(48.dp),
    )
    {
        Icon(
            painter = painterResource(R.drawable.logomontilivi) ,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().aspectRatio(3F),
            tint = MaterialTheme.colorScheme.onSurfaceVariant)
//        Image (
//            painterResource(id = R.drawable.logomontilivi),
//            contentDescription = null,
//            modifier = Modifier.fillMaxWidth(),
//            contentScale = ContentScale.FillWidth)
        Spacer (Modifier.height(48.dp))
        HorizontalDivider(
            modifier = Modifier.height(15.dp),
            thickness = DividerDefaults.Thickness,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer (Modifier.weight(1F))
        Text(text = "Portada de l'aplicació",
            style = MaterialTheme.typography.displayLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center)
        Spacer (Modifier.weight(1F))
//        OutlinedButton (
//            onClick = onClick,
//            modifier = Modifier.align(Alignment.CenterHorizontally)
//        )
//        {
//            Text("Ves a la pantalla següent")
//        }
    }
}