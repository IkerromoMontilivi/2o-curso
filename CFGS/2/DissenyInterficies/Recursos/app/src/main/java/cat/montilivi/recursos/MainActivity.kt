package cat.montilivi.recursos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cat.montilivi.recursos.ui.App
import cat.montilivi.recursos.ui.theme.RecursosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecursosTheme {
                App()
            }
        }
    }
}

//@Preview(showBackground = true)
@Composable
fun VistaPrevia(content: @Composable () -> Unit = {}) {
    RecursosTheme {
        content()
    }
}