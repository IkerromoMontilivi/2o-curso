package m7.modul.layoutsandroid

import android.graphics.Paint
import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import m7.modul.layoutsandroid.ui.theme.LayoutsAndroidTheme
import org.w3c.dom.Text
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaBotons() {
    Box(
        modifier = Modifier
            .padding(25.dp)
            .fillMaxSize()
            .background(Color(red = 0x2F, green = 0x30, blue = 0x50)),
        contentAlignment = Alignment.Center
    ) {
        Row(modifier = Modifier
            .padding(15.dp)
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.LightGray),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center)
        {
            Button(onClick = {},
                modifier = Modifier
                    .weight(1f)
                    .padding(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                shape = RoundedCornerShape(8.dp))
            {
                Text(  text = "Primer botó", fontSize = 13.sp, color = Color(red = 0x2F, green = 0x30, blue = 0x50), textAlign = TextAlign.Center)
            }
            Button(onClick = {},
                modifier = Modifier
                    .weight(1f)
                    .padding(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                shape = RoundedCornerShape(8.dp))
            {
                Text(  text = "Segon botó", fontSize = 13.sp, color = Color(red = 0x2F, green = 0x30, blue = 0x50), textAlign = TextAlign.Center)
            }
            Button(onClick = {},
                modifier = Modifier
                    .weight(1f)
                    .padding(6.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                shape = RoundedCornerShape(8.dp))
            {
                Text(  text = "Tercer botó", fontSize = 13.sp, color = Color(red = 0x2F, green = 0x30, blue = 0x50), textAlign = TextAlign.Center)
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Calculadora() {
    Column(modifier = Modifier.background(Color(red = 0x2E, green = 0x31, blue = 0x42))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(red = 0x62, green = 0x00, blue = 0xED))
                .weight(0.7f)
                .padding(10.dp), contentAlignment = Alignment.BottomStart
        )
        {
            Text("Calculadora", fontSize = 20.sp, color = Color.White, fontWeight = FontWeight.Bold)
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1.3f)
                .padding(10.dp)
                .background(Color(red = 0x4F, green = 0x5E, blue = 0x75))
                .padding(10.dp),
            contentAlignment = Alignment.CenterEnd
        )
        {
            Text("1.10", fontSize = 50.sp, color = Color(red = 0xEF, green = 0x83, blue = 0x54))
        }
        Row(modifier = Modifier
            .fillMaxWidth()
            .weight(7.5f)) {
            Column(modifier = Modifier
                .weight(7.5f)
                .fillMaxSize()) {
                Row(modifier = Modifier.weight(1f)) {
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "7", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "8", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "9", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                }
                Row(modifier = Modifier.weight(1f)) {
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "4", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "5", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "6", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                }
                Row(modifier = Modifier.weight(1f)) {
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "1", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "2", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                    Button(onClick = {}, modifier = Modifier
                        .padding(10.dp)
                        .weight(1f)
                        .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                        shape = RoundedCornerShape(8.dp)) {
                        Text(text = "3", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                    }
                }

                Button(onClick = {}, modifier = Modifier
                    .padding(10.dp)
                    .weight(1f)
                    .fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                    shape = RoundedCornerShape(8.dp)) {
                    Text(text = "0", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                }
            }
            Column(modifier = Modifier
                .weight(2.5f)
                .fillMaxSize()) {
                Button(onClick = {}, modifier = Modifier
                    .padding(10.dp)
                    .weight(1f)
                    .fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                    shape = RoundedCornerShape(8.dp)) {
                    Text(text = "C", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                }
                Button(onClick = {}, modifier = Modifier
                    .padding(10.dp)
                    .weight(1f)
                    .fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                    shape = RoundedCornerShape(8.dp)) {
                    Text(text = "+", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                }
                Button(onClick = {}, modifier = Modifier
                    .padding(10.dp)
                    .weight(1f)
                    .fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                    shape = RoundedCornerShape(8.dp)) {
                    Text(text = "=", fontSize = 50.sp, color = Color(red = 0x4F, green = 0x5E, blue = 0x75))
                }
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ImatgeIText() {
    Column(modifier = Modifier.background(Color(red = 0x2E, green = 0x31, blue = 0x42))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(red = 0x62, green = 0x00, blue = 0xED))
                .weight(0.7f)
                .padding(10.dp), contentAlignment = Alignment.BottomStart
        ) {
            Text("Imatge i Text", fontSize = 20.sp, color = Color.White, fontWeight = FontWeight.Bold)
        }
        Image(
            painter = painterResource(R.drawable.cat),
            contentDescription = "Gat",
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .weight(4.65f)
                .fillMaxSize()
                .padding(10.dp)
        )
        Box(modifier = Modifier
            .weight(weight = 4.65f)
            .padding(10.dp)) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Text(
                    text = "Lorem ipsum dolor sit amet. Sed exercitationem temporibus rem facere autem ab quaerat similique qui tenetur culpa et natus molestiae ut labore laboriosam? Est aliquam consequuntur est enim veniam aut veritatis aliquam ut facilis galisum ut voluptas enim eum numquam nisi. Id minus dolor non dicta distinctio aut sint quaerat qui sint voluptatum sed quis officiis.\n" +
                            "\n" +
                            "Eum sunt eaque in minima dolore sed enim distinctio ex consequatur voluptatum quo officiis quis ut pariatur obcaecati. Ut fugit quasi quo ipsam fugit vel Quis alias. Vel amet aperiam qui assumenda velit cum Quis assumenda rem perspiciatis natus et nulla totam et ullam minima. Et rerum officiis et similique illo et enim quia non eius nisi?\n" +
                            "\n" +
                            "A maiores labore eos enim modi nam deserunt nesciunt est tempore voluptatem ut quaerat iste qui rerum internos! Sed quia eveniet rem sunt aliquam aut dolor eius et minima dolorem et temporibus illum ex saepe minus et quaerat odit. Ex consectetur sunt eos soluta magnam et porro omnis rem natus optio sed quibusdam magnam.",
                    color = Color.White, fontSize = 16.sp
                )
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ObreActivitats() {
    Column(modifier = Modifier.background(Color(red = 0x2E, green = 0x31, blue = 0x42))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(red = 0x62, green = 0x00, blue = 0xED))
                .weight(0.7f)
                .padding(10.dp), contentAlignment = Alignment.BottomStart
        ) {
            Text(
                "Obre activitats",
                fontSize = 20.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Column(modifier = Modifier.weight(9.3f)) {
            Box(modifier = Modifier
                .padding(7.dp)
                .background(Color.White)
                .height(40.dp)
                .fillMaxSize()
                .padding(6.dp),
                contentAlignment = Alignment.CenterStart
                ){
                Text(text = "Nom (*)", color = Color.DarkGray)
            }
            Box(modifier = Modifier
                .padding(7.dp)
                .background(Color.White)
                .height(40.dp)
                .fillMaxSize()
                .padding(6.dp),
                contentAlignment = Alignment.CenterStart
            ){
                Text(text = "Cognom (*)", color = Color.DarkGray)
            }
            Box(modifier = Modifier
                .padding(7.dp)
                .background(Color.White)
                .height(40.dp)
                .fillMaxSize()
                .padding(6.dp),
                contentAlignment = Alignment.CenterStart
            ){
                Text(text = "Correu electronic (*)", color = Color.DarkGray)
            }
            Box(modifier = Modifier
                .padding(7.dp)
                .background(Color.White)
                .height(40.dp)
                .fillMaxSize()
                .padding(6.dp)
                .weight(1f)
            ){
                Text(text = "Missatge (*)", color = Color.DarkGray)
            }
            Row(modifier = Modifier
                .height(40.dp)
                .fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically

            ){
                Checkbox(checked = true, onCheckedChange = {})
                Text("Subscriu-me per correu", color = Color.White)
            }
            Box(modifier = Modifier
                .padding(7.dp)
                .background(Color.White)
                .height(40.dp)
                .fillMaxSize()
                .padding(6.dp),
                contentAlignment = Alignment.CenterStart
            ){
                Text(text = "Url del servidor (*)", color = Color.DarkGray)
            }
            Row(modifier = Modifier
                .height(70.dp)
                .fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically

            ){
                Button(onClick = {},
                    modifier = Modifier
                        .weight(1f)
                        .padding(6.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                    shape = RoundedCornerShape(8.dp))
                {
                    Text(  text = "Confirma", fontSize = 13.sp, color = Color(red = 0x2F, green = 0x30, blue = 0x50), textAlign = TextAlign.Center)
                }
                Button(onClick = {},
                    modifier = Modifier
                        .weight(1f)
                        .padding(6.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(red = 0xEF, green = 0x83, blue = 0x54)),
                    shape = RoundedCornerShape(8.dp))
                {
                    Text(  text = "Rebutja", fontSize = 13.sp, color = Color(red = 0x2F, green = 0x30, blue = 0x50), textAlign = TextAlign.Center)
                }
            }

        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Colors() {
    Column(modifier = Modifier.background(Color(red = 0x2E, green = 0x31, blue = 0x42))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(red = 0x62, green = 0x00, blue = 0xED))
                .weight(0.7f)
                .padding(10.dp), contentAlignment = Alignment.BottomStart
        ) {
            Text(
                "Obre activitats",
                fontSize = 20.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Column(modifier = Modifier.weight(9.3f)) {
            Row(modifier = Modifier
                .fillMaxSize()
                .weight(1.8f)){
                Column(modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
                    .weight(1f)){
                    Paraules("Paraula")
                    Spacer(modifier = Modifier.height(10.dp))
                    Paraules("Traducció")
                }
                Box(modifier = Modifier
                    .aspectRatio(1f)
                    .padding(7.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(Color(0xFFEF8354)),
                    contentAlignment = Alignment.Center
                    ) {
                    Text(text = "Esborra", color = Color.DarkGray, fontSize = 30.sp)
                }
            }
            Column(modifier = Modifier
                .fillMaxSize()
                .background(Color(red = 0x4F, green = 0x5E, blue = 0x75))
                .weight(8.2f)){
                Box(modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                    contentAlignment = Alignment.TopCenter){
                    Text(text = "Afegeix - Edita - Esborra", fontSize = 15.sp, color = Color.White)
                }
                Spacer(Modifier.height(5.dp))
                Column(modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())) {
                    for(parella in colors){
                        CaixaColors(parella.first, parella.second)
                    }

                }


            }

        }
    }
}

val colors = listOf(
    Pair("Rosa", 0xFFFFB6C1),
    Pair("Gris", 0xFF7F8C8D),
    Pair("Blanc", 0xFFFFFFFF),
    Pair("Verd", 0xFF6B8E23),
    Pair("Blau", 0xFF1E90FF),
    Pair("Groc", 0xFFFFFF00),
    Pair("Vermell", 0xFFB22222),
    Pair("Lila", 0xFF8A2BE2),
    Pair("Lavanda", 0xFFE6E6FA),
    Pair("Prèssec", 0xFFFFCC99),
    Pair("Blau cel", 0xFF87CEEB),
    Pair("Taronja", 0xFFFFA500),
    Pair("Marró", 0xFF8B4513),
    Pair("Turquesa", 0xFF40E0D0),
    Pair("Grana", 0xFF800000)
)
@Composable
private fun CaixaColors(nomColor : String, codiColor : Long) {
    Box(
        modifier = Modifier
            .padding(7.dp)
            .fillMaxWidth()
            .height(50.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(Color(codiColor)),
        contentAlignment = Alignment.Center
    ) {
        Text(text = nomColor, fontSize = 30.sp)
    }
}

@Composable
private fun Paraules(paraula : String) {
    Text(text = paraula, fontSize = 15.sp, color = Color.White)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(40.dp)
            .background(Color.White)
            .padding(5.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Text(text = "Paraula (max 20 lletres)", fontSize = 15.sp, color = Color.Gray)
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DuesColumnes() {
    Column(modifier = Modifier.background(Color(red = 0x2E, green = 0x31, blue = 0x42))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(red = 0x62, green = 0x00, blue = 0xED))
                .weight(0.7f)
                .padding(10.dp), contentAlignment = Alignment.BottomStart
        ) {
            Text(
                "Obre activitats",
                fontSize = 20.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
            contentAlignment = Alignment.Center){
            Text(text = "Dues Columnes", color = Color.White, fontSize = 35.sp)
        }
        Row(modifier = Modifier
            .fillMaxSize()
            .weight(8.3f)){
            Column (modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(5.dp)
                .background(Color(red = 0x4F, green = 0x5E, blue = 0x75))
                .verticalScroll(rememberScrollState())){
                for(i in 1..9){
                    TextColumna(i, if((i-1) % 2 == 0)textesPerColumnes[0] else textesPerColumnes[1] )
                }
                }
            Column (modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(5.dp)
                .background(Color(red = 0x4F, green = 0x5E, blue = 0x75))
                .verticalScroll(rememberScrollState())){
                for(i in 10..19){
                    TextColumna(i, if((i-1) % 2 == 0)textesPerColumnes[0] else textesPerColumnes[1] )
                }
            }
        }
    }
}

@Composable
fun TextColumna(numero : Int, text: String){
    Column {
        Box(modifier = Modifier
            .fillMaxWidth()
            , contentAlignment = Alignment.Center){
            Text("Article " + numero, fontSize = 20.sp, color = Color(red = 0xEF, green = 0x83, blue = 0x54))
        }
        Box(modifier = Modifier
            .fillMaxWidth()){
            Text(text, fontSize = 15.sp, color = Color.White)
        }
        Box(modifier = Modifier
            .fillMaxWidth()
            , contentAlignment = Alignment.Center){
            Text("---------------------", fontSize = 20.sp, color = Color(red = 0xEF, green = 0x83, blue = 0x54))
        }
    }

}

var textesPerColumnes = listOf(
    "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Nunc ornare tempus ex ut venenatis. Quisque eu rutrum mauris. Fusce placerat eget nisi vitae auctor. Suspendisse auctor iaculis diam, at efficitur orci fringilla vel. Quisque vitae dolor scelerisque, cursus lectus vel, tristique felis.",
    "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Nunc ornare tempus ex ut venenatis. Quisque eu rutrum mauris. Fusce placerat eget nisi vitae auctor",

)


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DuesColumnesIBotons() {
    Column(modifier = Modifier.background(Color(red = 0x2E, green = 0x31, blue = 0x42))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(red = 0x62, green = 0x00, blue = 0xED))
                .weight(0.7f)
                .padding(10.dp), contentAlignment = Alignment.BottomStart
        ) {
            Text(
                "Obre activitats",
                fontSize = 20.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
            contentAlignment = Alignment.Center){
            Text(text = "Dues Columnes", color = Color.White, fontSize = 35.sp)
        }
        Row(modifier = Modifier
            .fillMaxSize()
            .weight(1f)
            .padding(7.dp)
            .horizontalScroll(rememberScrollState()),
            verticalAlignment = Alignment.CenterVertically){
            for(text in textDelsBotons){
                CaixaBoto(text)
            }
        }
        Row(modifier = Modifier
            .fillMaxSize()
            .weight(8.3f)){
            Column (modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(5.dp)
                .background(Color(red = 0x4F, green = 0x5E, blue = 0x75))
                .verticalScroll(rememberScrollState())){
                for(i in 1..9){
                    TextColumna(i, if((i-1) % 2 == 0)textesPerColumnes[0] else textesPerColumnes[1] )
                }
            }
            Column (modifier = Modifier
                .fillMaxSize()
                .weight(1f)
                .padding(5.dp)
                .background(Color(red = 0x4F, green = 0x5E, blue = 0x75))
                .verticalScroll(rememberScrollState())){
                for(i in 10..19){
                    TextColumna(i, if((i-1) % 2 == 0)textesPerColumnes[0] else textesPerColumnes[1] )
                }
            }
        }
    }
}

@Composable
fun CaixaBoto(text : String) {
    Box(
        modifier = Modifier
            .background(
                color = Color(red = 0xEF, green = 0x83, blue = 0x54),
                shape = RoundedCornerShape(8.dp)
            )
            .defaultMinSize(minWidth = 100.dp)
            .padding(10.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
        )
    }
    Spacer(modifier = Modifier.width(8.dp))
}

var textDelsBotons = listOf(
    "INICI",
    "ACTUALITAT",
    "ESPORTS",
    "ECONOMIA",
    "TECNOLOGIA",
    "SOCIAL"
)