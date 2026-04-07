package m7.modul.navegaciodecontinents.ui.common

import m7.modul.navegaciodecontinents.R
import model.Continent


fun continent2Drawable(forma: Continent.TerraFormaDominant): Int =
    when (forma){
        Continent.TerraFormaDominant.Plana -> R.drawable.plains
        Continent.TerraFormaDominant.Altiplà -> R.drawable.plateau
        Continent.TerraFormaDominant.Arxipèlag -> R.drawable.arxipelag
        Continent.TerraFormaDominant.Conca -> R.drawable.conca
        Continent.TerraFormaDominant.Serralada -> R.drawable.montanya
    }

fun recurs2Drawable(recurs: Continent.TipusRecurs): Int=
    when (recurs){
        Continent.TipusRecurs.Minerals -> R.drawable.mineral
        Continent.TipusRecurs.AiguaDolça -> R.drawable.aigua
        Continent.TipusRecurs.EnergiaGeotèrmica -> R.drawable.energia
        Continent.TipusRecurs.GasNatural -> R.drawable.gas
        Continent.TipusRecurs.Flora -> R.drawable.flora
        Continent.TipusRecurs.Petroli -> R.drawable.petroli
        Continent.TipusRecurs.Radiació -> R.drawable.radiacio
    }
