package m7.modul.bulbapedia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import m7.modul.bulbapedia.Caixeta
import m7.modul.bulbapedia.ui.theme.BulbapediaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BulbapediaTheme {
                Principal()
            }
        }
    }
}

@Preview(device = "id:pixel_tablet")
@Composable()
fun Principal(){
    Row(modifier = Modifier
        .fillMaxSize()){
        Column(modifier = Modifier
            .fillMaxHeight()
            .weight(8f)
            .background(Color(red = 0xE0, green = 0xF2, blue = 0xB6))
            .padding(32.dp, 16.dp)) {
            Portada()
            Row(modifier = Modifier
                .weight(4f)){}
        }
        BannerImatge()

    }
}

@Composable
private fun ColumnScope.Portada() {
    Column(
        modifier = Modifier
            .weight(6f)
            .clip(RoundedCornerShape(15.dp))
    )
    {
        Box(modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(15.dp))
            .background(Color.White)
            .weight(2f))
        {
            Text(text = "Lorem ipsum dolor sit amet ", modifier = Modifier.align(Alignment.Center))
        }
        Spacer(modifier = Modifier
            .height(25.dp))

        Column (modifier = Modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(15.dp))
            .weight(8f)){
            Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(red = 0xC4, green = 0xE6, blue = 0x73))
                .weight(2f)
        ) {}
            Column(modifier = Modifier
                .weight(8f)
                .background(Color.White)
            ) {
                Row(
                    modifier = Modifier
                        .background(Color.White)
                        .fillMaxSize()
                        .weight(9f)) { }
                Box(
                    modifier = Modifier
                        .padding(5.dp)
                        .background(Color(red = 0xC4, green = 0xE6, blue = 0x73))
                        .fillMaxSize()
                        .weight(0.9f)
                ){}
            }
        }


    }
    Spacer(modifier = Modifier
        .height(25.dp))
    Column(modifier = Modifier.weight(4f)) {
        FilaCaixetes()
        FilaCaixetes()
        FilaCaixetes()
    }

}

@Composable
private fun ColumnScope.FilaCaixetes() {
    Row(
        modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
    ) {
        for(card in caixetes){
            Caixeta(card.text, card.imatge, modifierCaixeta.weight(1f))
        }
    }
}

@Composable
private fun RowScope.Caixeta(text : String, imatge : ImageVector, modifier: Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            imageVector = imatge,
            contentDescription = "",
            modifier = Modifier
                .width(48.dp)
                .aspectRatio(1F)
                .clip(CircleShape)

                .border(1.dp, Color.Black, CircleShape)
                .background(Color.White)
                .padding(5.dp)

        )
        Spacer(modifier = Modifier.width(10.dp).height(0.dp))
        Text(
            text = text,
            textAlign = TextAlign.Center,
            fontSize = 25.sp
        )
    }
}


@Composable
private fun RowScope.BannerImatge() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .weight(2f)
    ) {
        Image(
            painter = painterResource(R.drawable.fondo),
            contentDescription = "Fondo",
            contentScale = ContentScale.Crop,
            alignment = Alignment.CenterEnd,
            modifier = Modifier.fillMaxSize()
        )
    }
}

data class Contingut(val text : String, val imatge : ImageVector)

val caixetes = listOf<Contingut>(
    Contingut("Current Events",Icons.Default.Edit),
    Contingut("TCG POCKET", Icons.Default.Call),
    Contingut("Games", Icons.Default.PlayArrow),
    Contingut("Animation", Icons.Default.Face)
)

val  modifierCaixeta : Modifier = Modifier
    .clip(RoundedCornerShape(15.dp))
    .background(Color.Yellow)
    .padding(7.dp)