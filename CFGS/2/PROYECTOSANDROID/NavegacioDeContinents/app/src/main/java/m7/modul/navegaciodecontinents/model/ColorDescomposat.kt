package model

import androidx.compose.ui.graphics.Color

class ColorDescomposat(
    val vermell : Int,
    val verd : Int,
    val blau : Int,
    val transparencia : Int = 255
){
    override fun toString(): String {
        return "RGBA(${vermell}, ${verd}, ${blau}, ${transparencia})"
    }

}

fun ColorDescomposat.toAndroidColor(): Color {
    require(vermell in 0..255 && verd in 0..255 && blau in 0..255 && transparencia in 0..255) {
        "Els valors RGB i alpha han d'estar entre 0 i 255"
    }
    return  Color(
        red = vermell,
        green = verd,
        blue = blau,
        alpha = transparencia
    )
}