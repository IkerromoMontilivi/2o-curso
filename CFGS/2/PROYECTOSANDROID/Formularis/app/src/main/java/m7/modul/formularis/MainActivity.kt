package m7.modul.formularis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import m7.modul.formularis.ui.theme.FormularisTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FormularisTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showSystemUi = true)
@Composable
fun Formulari(){
    var oNom = remember {
        mutableStateOf("")
    }
    var oPreu = remember {
        mutableStateOf("")
    }

    var oSexe = remember {
        mutableStateOf("")
    }

    var oEdat = remember {
        mutableStateOf("")
    }

    var oNumero = remember {
        mutableStateOf("")
    }

    Column(modifier = Modifier.fillMaxSize()) {

        Text("Entra el preu:")
        m7.modul.formularis.ComposablePreu(
            modifier = Modifier.fillMaxWidth(),
            alCanviarElPreu = { preu ->
                oPreu.value = preu.toString()
            }
        )
        Text(text="Has inserit: ${oPreu.value}€")

        m7.modul.formularis.ComposableSexe(modifier = Modifier.fillMaxWidth(),
            alCanviarElSexe = { sexe ->
                oSexe.value = sexe.toString()
            }
        )
        Text("Sexe escollit: ${oSexe.value}")

        Text("Entra la edat:")
        m7.modul.formularis.ComposableEdat(
            modifier = Modifier.fillMaxWidth(),
            alCanviarLaEdat = { edat ->
                oEdat.value = edat.toString()
            }
        )
        Text(text="Has introduit: ${oEdat.value}")

        Text("Entra un numero:")
        m7.modul.formularis.ComposableNumero(
            modifier = Modifier.fillMaxWidth(),
            alCanviarElNumero = { numero ->
                oNumero.value = numero.toString()
            }
        )
        Text(text="Has introduit: ${oNumero.value}")


    }
}
