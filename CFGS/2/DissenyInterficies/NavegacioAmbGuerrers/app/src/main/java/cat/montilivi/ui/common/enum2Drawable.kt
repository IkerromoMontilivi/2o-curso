package cat.montilivi.ui.common

import cat.montilivi.R
import cat.montilivi.model.Clan
import cat.montilivi.model.Guerrer
import cat.montilivi.model.Territori


//region enumeracions del Guerrer
fun rang2Drawable(rang: Guerrer.Rang): Int =
    when (rang){
        Guerrer.Rang.NOVELL -> R.drawable.novell
        Guerrer.Rang.SOLDAT -> R.drawable.soldat
        Guerrer.Rang.VETERA -> R.drawable.vetera
        Guerrer.Rang.OFICIAL -> R.drawable.oficial
        Guerrer.Rang.CAP -> R.drawable.cap
        Guerrer.Rang.GENERAL -> R.drawable.general
        Guerrer.Rang.LLEGENDA -> R.drawable.llegenda
    }

fun equipament2Drawable(equipament: Guerrer.Equipament): Int =
    when (equipament){
        Guerrer.Equipament.ESPASA -> R.drawable.espasa
        Guerrer.Equipament.DESTRAL -> R.drawable.destral
        Guerrer.Equipament.LLANSA ->R.drawable.llansa
        Guerrer.Equipament.ARC -> R.drawable.arc
        Guerrer.Equipament.ARMADURA -> R.drawable.armadura
        Guerrer.Equipament.ESCUT -> R.drawable.escut
        Guerrer.Equipament.CASC -> R.drawable.casc
        Guerrer.Equipament.CAVALL -> R.drawable.cavall
        Guerrer.Equipament.POCIO_CURACIO -> R.drawable.pocio_curacio
        Guerrer.Equipament.DAGA -> R.drawable.daga
        Guerrer.Equipament.MARTELL -> R.drawable.martell
        Guerrer.Equipament.FONDA -> R.drawable.fonda
    }

fun habilitat2Drawable (habilitat: Guerrer.Habilitat): Int =
    when (habilitat) {
        Guerrer.Habilitat.COMBAT -> R.drawable.combat
        Guerrer.Habilitat.ESTRATEGIA -> R.drawable.estrategia
        Guerrer.Habilitat.VIGILANCIA -> R.drawable.vigilancia
        Guerrer.Habilitat.ESPIONATGE -> R.drawable.espionatge
        Guerrer.Habilitat.EXPLORACIO -> R.drawable.exploracio
        Guerrer.Habilitat.MAGIA -> R.drawable.magia
        Guerrer.Habilitat.CURACIO -> R.drawable.curacio
        Guerrer.Habilitat.SIGIL -> R.drawable.sigil
    }
//endregion

//region enumeracions del Clan
fun filosofia2Drawable(filosofia: Clan.Filosofia): Int =
    when (filosofia) {
        Clan.Filosofia.HONOR -> R.drawable.honor
        Clan.Filosofia.PODER -> R.drawable.poder
        Clan.Filosofia.SAVIESA -> R.drawable.saviesa
        Clan.Filosofia.LLEIALTAT -> R.drawable.lleialtat
        Clan.Filosofia.LLIBERTAT -> R.drawable.llibertat
        Clan.Filosofia.JUSTICIA -> R.drawable.justicia
        Clan.Filosofia.VALOR -> R.drawable.valor
        Clan.Filosofia.COMPASSIO -> R.drawable.compassio
    }

fun tradicio2Drawable(tradicio: Clan.Tradicio): Int =
    when (tradicio) {
        Clan.Tradicio.RELIGIOSA -> R.drawable.religiosa
        Clan.Tradicio.MILITAR -> R.drawable.militar
        Clan.Tradicio.SOCIAL -> R.drawable.social
        Clan.Tradicio.CULTURAL -> R.drawable.cultural
        Clan.Tradicio.FESTIVA -> R.drawable.festiva
    }
//endregion
//region enumeracions del Territori
fun clima2Drawable (clima: Territori.Clima): Int =
    when(clima){
        Territori.Clima.TEMPLAT -> R.drawable.templat
        Territori.Clima.CONTINENTAL -> R.drawable.continental
        Territori.Clima.MEDITERRANI -> R.drawable.mediterrani
        Territori.Clima.POLAR -> R.drawable.polar
        Territori.Clima.TROPICAL -> R.drawable.tropical
        Territori.Clima.DESERTIC -> R.drawable.desertic
        Territori.Clima.MUNTANYOS -> R.drawable.muntanyos
    }

fun tipusTerritori2Drawable(tipusTerritori: Territori.TipusTerritori):Int =
    when (tipusTerritori){
        Territori.TipusTerritori.COSTA -> R.drawable.costa
        Territori.TipusTerritori.DESERT -> R.drawable.desert
        Territori.TipusTerritori.GLACIAR -> R.drawable.glaciar
        Territori.TipusTerritori.MUNTANYA -> R.drawable.muntanya
        Territori.TipusTerritori.PLA -> R.drawable.pla
        Territori.TipusTerritori.SELVA -> R.drawable.selva
    }

//endregion