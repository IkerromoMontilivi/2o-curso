package m7.modul.piedrapapeltijeralagartospock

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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import m7.modul.piedrapapeltijeralagartospock.Navegacio.NavigationHostController
import m7.modul.piedrapapeltijeralagartospock.ui.pantalles.PantallaJoc
import m7.modul.piedrapapeltijeralagartospock.ui.pantalles.PantallaNouRival
import m7.modul.piedrapapeltijeralagartospock.ui.theme.PiedraPapelTijeraLagartoSpockTheme
import m7.modul.piedrapapeltijeralagartospock.viewModel.JocViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PiedraPapelTijeraLagartoSpockTheme {
                val navigationController = rememberNavController()
                NavigationHostController(
                    navigationController = navigationController
                )
            }
        }
    }
}