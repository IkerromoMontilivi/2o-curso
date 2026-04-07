package m7.modul.formularis

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Checkbox
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em

@Composable
fun ComposableSexe(
    modifier: Modifier= Modifier,
    alCanviarElSexe:(String)-> Unit
){
    var obsevadorSexe =remember{
        mutableStateOf(Sexe.NINGUN)
    }
    var observadorChecked = remember { mutableStateOf(false) }

    Column(){

        Row(
            modifier = modifier
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ){

            Checkbox(
                checked = obsevadorSexe.value == Sexe.DONA,
                onCheckedChange = {if(obsevadorSexe.value != Sexe.DONA) obsevadorSexe.value = Sexe.DONA},
            )

            Text("Dona")

        }
        Row(
            modifier = modifier
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ){

            Checkbox(
                checked = obsevadorSexe.value == Sexe.HOME,
                onCheckedChange = {if(obsevadorSexe.value != Sexe.HOME) obsevadorSexe.value = Sexe.HOME},
            )
            Text("Home")
        }
        if(obsevadorSexe.value == Sexe.HOME)
            alCanviarElSexe("Home")
        else if(obsevadorSexe.value == Sexe.DONA)
            alCanviarElSexe("Dona")

    }

}

enum class Sexe {
    DONA,
    HOME,
    NINGUN
}