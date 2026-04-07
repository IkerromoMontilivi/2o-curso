package m7.modul.navegaciodecontinents.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@Composable
fun ContinentApp() {
    val navigationController = rememberNavController();
    Scaffold(navigationController);
}

@Preview()
@Composable
fun preview(){
    ContinentApp()
}