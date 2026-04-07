package m7.modul.simon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import m7.modul.simon.Navigation.NavigationHostController
import m7.modul.simon.ui.theme.SimonTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            SimonTheme {
                val navigationController = rememberNavController()
                NavigationHostController(navigationController)
            }
        }
    }
}