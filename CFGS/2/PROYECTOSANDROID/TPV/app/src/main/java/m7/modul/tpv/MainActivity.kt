package m7.modul.tpv

import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import m7.modul.tpv.ui.theme.TPVTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TPVTheme {
                App()
            }
        }
    }
}

@Composable
fun ComponenteTaulaComanda(_modifier: Modifier)
{
    Column(modifier = _modifier) {
        Row() {
            Spacer(Modifier.weight(0.8f))
            Text("Article", Modifier.weight(2f), textAlign = TextAlign.Right)
            Text("Preu", Modifier.weight(2f), textAlign = TextAlign.Right)
            Text("% Desc", Modifier.weight(2f), textAlign = TextAlign.Right)
            Text("Quantitat", Modifier.weight(2f), textAlign = TextAlign.Right)
            Text("C", Modifier.weight(2f), textAlign = TextAlign.Center)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Entrepa de pernil", Modifier.weight(2f), textAlign = TextAlign.Right)
            Text("3", Modifier.weight(2f), textAlign = TextAlign.Right)
            Text("10", Modifier.weight(1f), textAlign = TextAlign.Right)
            Text("", Modifier.weight(1f), textAlign = TextAlign.Right)
            Text("1", Modifier.weight(1f), textAlign = TextAlign.Right)
            Checkbox(checked = true, onCheckedChange = {}, Modifier.weight(1f))
        }
    }


}
@Composable
fun App(){
    Column(modifier = Modifier.fillMaxSize().background(Color.Red).padding(15.dp)) {
        Row(modifier = Modifier.weight(6f)){
            ComponenteTaulaComanda(_modifier = Modifier.weight(70f).background(Color.Yellow).fillMaxHeight())
            Text("Calculadora", Modifier.weight(30f).background(Color.Green).fillMaxHeight())
        }
        Text("Botonera", modifier = Modifier
            .weight(4f)
            .background(Color.Blue)
            .fillMaxWidth())
    }
}

@Preview(showBackground = true, showSystemUi = true,
    device = "spec:parent=pixel_5,orientation=landscape"
)
@Composable
fun GreetingPreview() {
    TPVTheme {
        App()

    }
}