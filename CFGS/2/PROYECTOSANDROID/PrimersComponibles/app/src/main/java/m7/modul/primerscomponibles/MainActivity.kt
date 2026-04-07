package m7.modul.primerscomponibles

import android.media.Image
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.content.MediaType.Companion.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role.Companion.Image
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import m7.modul.primerscomponibles.ui.theme.PrimersComponiblesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimersComponiblesTheme {
                    Prova()

            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Caixa(){
    Box(
        modifier = Modifier
            .background(Color.LightGray)
            .fillMaxSize()
    ){
        Text(
            text = "Hola",
            fontSize = 45.sp,
            color = Color.White,
            modifier = Modifier
                .background(Color.DarkGray)
                .align(Alignment.BottomStart)
        )
    }
}


//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Prova() {
    Box(modifier = Modifier
        .width(400.dp)
        .height(300.dp)
        .background(Color.Cyan)
        .border(BorderStroke(3.dp,Color.Yellow))
        .padding(50.dp)
        .border(BorderStroke(3.dp,Color.Green))
        .background(Color.Red)
        .padding(25.dp)
        .background(Color.Gray)
    ){
        Image(
            painter = painterResource(R.drawable.cat),
            contentDescription = "Gat",
            contentScale = ContentScale.FillBounds
        )
    }


}

