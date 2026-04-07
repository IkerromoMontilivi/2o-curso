package dades.dadesgenerades
import model.*

fun obtenLlistaSistemesPlanetaris(): MutableList<SistemaPlanetari> {
    return mutableListOf(
        SistemaPlanetari(
    id = "S0",
    nom = "Draconis Sigma",
    planetes = listOf(
        "P0",
        "P1",
        "P2",
        "P3",
        "P4",
        "P5",
        "P6",
        "P7"
    ),
    foto = "https://picsum.photos/seed/nam/400/300",
    color = ColorDescomposat(vermell = 211, verd = 18, blau = 15, transparencia = 255),
    objecteCentral = objecteCentral.ForatNegre,
    radiUnitatsAstronomiques = 5.354326829109553,
    edatMilionsAnys = 8255.106893667395,
    numeroPlanetes = 8
),
SistemaPlanetari(
    id = "S1",
    nom = "Eclipse Delta",
    planetes = listOf(
        "P8",
        "P9",
        "P10",
        "P11",
        "P12",
        "P13",
        "P14",
        "P15"
    ),
    foto = "https://picsum.photos/seed/quisquam/400/300",
    color = ColorDescomposat(vermell = 220, verd = 66, blau = 127, transparencia = 255),
    objecteCentral = objecteCentral.ForatNegre,
    radiUnitatsAstronomiques = 44.88449965241696,
    edatMilionsAnys = 5533.797698864329,
    numeroPlanetes = 8
),
SistemaPlanetari(
    id = "S2",
    nom = "Galatea Delta",
    planetes = listOf(
        "P16",
        "P17",
        "P18",
        "P19",
        "P20",
        "P21",
        "P22",
        "P23"
    ),
    foto = "https://picsum.photos/seed/laboriosam/400/300",
    color = ColorDescomposat(vermell = 29, verd = 206, blau = 230, transparencia = 255),
    objecteCentral = objecteCentral.ForatNegre,
    radiUnitatsAstronomiques = 28.472975306495627,
    edatMilionsAnys = 6282.115270853043,
    numeroPlanetes = 8
)
    )
}