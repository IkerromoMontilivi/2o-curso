package cat.montilivi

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
import androidx.navigation.compose.rememberNavController
import cat.montilivi.ui.AppGuerrers
import cat.montilivi.ui.theme.NavegacioDeGuerrersTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacioDeGuerrersTheme {
                AppGuerrers()
            }
        }
    }
}



//@Preview(showBackground = true)
@Composable
fun VistaPrevia(content: @Composable () -> Unit = {}) {
    NavegacioDeGuerrersTheme {
         content()
    }
}

@Preview(showSystemUi = true)
@Composable
fun VistaPreviaNavegacio(){
    VistaPrevia(content = {
        AppGuerrers()
    })
}