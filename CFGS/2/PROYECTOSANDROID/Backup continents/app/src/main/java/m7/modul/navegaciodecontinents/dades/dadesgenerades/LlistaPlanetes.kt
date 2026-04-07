package dades.dadesgenerades

import model.*

fun obtenLlistaPlanetes(): MutableList<Planeta> {
    return mutableListOf(
        Planeta(
    id = "P0",
    nom = "Dravida Hinvernal",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 8.182322063757397, exponent = 25, unitats = "kg"),
    radiKm = 14931,
    temperaturaMitjanaSuperficieCelsius = -142.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Nitrogen,
        Planeta.Atoms.Carboni
    ),
    descubridors = listOf(
        "Sherly Lesch DVM",
        "Bud Rippin",
        "Dalia Toy"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 24.48,
    foto = "https://picsum.photos/seed/corrupti/400/300",
    color = ColorDescomposat(vermell = 209, verd = 133, blau = 185, transparencia = 255),
    continents = listOf(
        "C0",
        "C1",
        "C2"
    )
),
Planeta(
    id = "P1",
    nom = "Calystron Escaldant",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 9.71700339803055, exponent = 25, unitats = "kg"),
    radiKm = 11600,
    temperaturaMitjanaSuperficieCelsius = 45.0,
    tipusTemperatura = Planeta.TempPlaneta.Templat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen
    ),
    descubridors = listOf(
        "Miss Palma Kautzer",
        "Oretha Gerhold",
        "Delpha Block"
    ),
    conteAigua = true,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 48.17,
    foto = "https://picsum.photos/seed/debitis/400/300",
    color = ColorDescomposat(vermell = 63, verd = 236, blau = 68, transparencia = 255),
    continents = listOf(
        "C3"
    )
),
Planeta(
    id = "P2",
    nom = "Nerion",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 4.572065579843546, exponent = 25, unitats = "kg"),
    radiKm = 17012,
    temperaturaMitjanaSuperficieCelsius = 7.0,
    tipusTemperatura = Planeta.TempPlaneta.Templat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Heli,
        Planeta.Atoms.Carboni
    ),
    descubridors = listOf(
        "Joslyn Haley",
        "Lisette Stanton",
        "Patrica Jacobson"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 10.54,
    foto = "https://picsum.photos/seed/voluptatibus/400/300",
    color = ColorDescomposat(vermell = 123, verd = 244, blau = 91, transparencia = 255),
    continents = listOf(
        "C4"
    )
),
Planeta(
    id = "P3",
    nom = "Eryndor Escaldant",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 8.289717975454248, exponent = 25, unitats = "kg"),
    radiKm = 10455,
    temperaturaMitjanaSuperficieCelsius = 48.0,
    tipusTemperatura = Planeta.TempPlaneta.Templat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Oxigen,
        Planeta.Atoms.Heli
    ),
    descubridors = listOf(
        "Jordon Mann",
        "Pauletta Frami III",
        "Hannah Cummerata"
    ),
    conteAigua = false,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 50.58,
    foto = "https://picsum.photos/seed/rem/400/300",
    color = ColorDescomposat(vermell = 56, verd = 83, blau = 20, transparencia = 255),
    continents = listOf(
        "C5"
    )
),
Planeta(
    id = "P4",
    nom = "Eryndor Borrascos",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 8.444717326056544, exponent = 25, unitats = "kg"),
    radiKm = 17828,
    temperaturaMitjanaSuperficieCelsius = -115.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen
    ),
    descubridors = listOf(
        "Maritza Considine",
        "Marceline Jakubowski"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 17.72,
    foto = "https://picsum.photos/seed/incidunt/400/300",
    color = ColorDescomposat(vermell = 87, verd = 138, blau = 180, transparencia = 255),
    continents = listOf(
        "C6",
        "C7",
        "C8",
        "C9"
    )
),
Planeta(
    id = "P5",
    nom = "Selvador Hinvernal",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 2.919245353837268, exponent = 25, unitats = "kg"),
    radiKm = 14403,
    temperaturaMitjanaSuperficieCelsius = -71.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Heli,
        Planeta.Atoms.Hidrogen
    ),
    descubridors = listOf(
        "Ms. Arden Jast"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 9.39,
    foto = "https://picsum.photos/seed/vel/400/300",
    color = ColorDescomposat(vermell = 181, verd = 116, blau = 85, transparencia = 255),
    continents = listOf(
        "C10",
        "C11",
        "C12"
    )
),
Planeta(
    id = "P6",
    nom = "Crynthia Arid",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 2.5036072015323985, exponent = 25, unitats = "kg"),
    radiKm = 10251,
    temperaturaMitjanaSuperficieCelsius = 113.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen,
        Planeta.Atoms.Carboni
    ),
    descubridors = listOf(
        "Ngan Berge"
    ),
    conteAigua = false,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 15.89,
    foto = "https://picsum.photos/seed/placeat/400/300",
    color = ColorDescomposat(vermell = 229, verd = 128, blau = 176, transparencia = 255),
    continents = listOf(
        "C13",
        "C14",
        "C15",
        "C16",
        "C17",
        "C18",
        "C19"
    )
),
Planeta(
    id = "P7",
    nom = "Pyronis Escaldant",
    sistemaAlQuePertany = "S0",
    massa = Exponent(base = 7.403004201110636, exponent = 25, unitats = "kg"),
    radiKm = 19890,
    temperaturaMitjanaSuperficieCelsius = 179.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Altres,
        Planeta.Atoms.Oxigen
    ),
    descubridors = listOf(
        "Catalina Stanton",
        "Eric Morissette III"
    ),
    conteAigua = false,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 12.48,
    foto = "https://picsum.photos/seed/placeat/400/300",
    color = ColorDescomposat(vermell = 206, verd = 193, blau = 53, transparencia = 255),
    continents = listOf(
        "C20",
        "C21"
    )
),
Planeta(
    id = "P8",
    nom = "Fornalis Brillant",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 8.885090133698448, exponent = 25, unitats = "kg"),
    radiKm = 13972,
    temperaturaMitjanaSuperficieCelsius = 199.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen,
        Planeta.Atoms.Heli
    ),
    descubridors = listOf(
        "Jerry Bechtelar Jr."
    ),
    conteAigua = true,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 30.36,
    foto = "https://picsum.photos/seed/voluptatem/400/300",
    color = ColorDescomposat(vermell = 238, verd = 237, blau = 117, transparencia = 255),
    continents = listOf(
        "C22",
        "C23",
        "C24",
        "C25",
        "C26",
        "C27"
    )
),
Planeta(
    id = "P9",
    nom = "Dravida Fogos",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 4.885946062849815, exponent = 25, unitats = "kg"),
    radiKm = 12366,
    temperaturaMitjanaSuperficieCelsius = 196.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen,
        Planeta.Atoms.Oxigen
    ),
    descubridors = listOf(
        "Nicola Schowalter",
        "Maximina Padberg",
        "Deshawn Dibbert Sr."
    ),
    conteAigua = false,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 21.31,
    foto = "https://picsum.photos/seed/ut/400/300",
    color = ColorDescomposat(vermell = 242, verd = 76, blau = 225, transparencia = 255),
    continents = listOf(
        "C28",
        "C29",
        "C30",
        "C31"
    )
),
Planeta(
    id = "P10",
    nom = "Aurevia",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 3.5372175854129844, exponent = 25, unitats = "kg"),
    radiKm = 10357,
    temperaturaMitjanaSuperficieCelsius = 33.0,
    tipusTemperatura = Planeta.TempPlaneta.Templat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Carboni,
        Planeta.Atoms.Nitrogen
    ),
    descubridors = listOf(
        "Ms. Terence Pollich",
        "Mrs. Tasha Fay"
    ),
    conteAigua = true,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 21.99,
    foto = "https://picsum.photos/seed/doloribus/400/300",
    color = ColorDescomposat(vermell = 128, verd = 234, blau = 194, transparencia = 255),
    continents = listOf(
        "C32"
    )
),
Planeta(
    id = "P11",
    nom = "Dravida Escarpat",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 7.186896222045662, exponent = 25, unitats = "kg"),
    radiKm = 11135,
    temperaturaMitjanaSuperficieCelsius = -29.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen,
        Planeta.Atoms.Heli
    ),
    descubridors = listOf(
        "Marge King"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 38.66,
    foto = "https://picsum.photos/seed/animi/400/300",
    color = ColorDescomposat(vermell = 70, verd = 163, blau = 180, transparencia = 255),
    continents = listOf(
        "C33",
        "C34",
        "C35",
        "C36",
        "C37",
        "C38"
    )
),
Planeta(
    id = "P12",
    nom = "Oberion Artic",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 8.10023479768157, exponent = 25, unitats = "kg"),
    radiKm = 10697,
    temperaturaMitjanaSuperficieCelsius = -50.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Heli,
        Planeta.Atoms.Hidrogen
    ),
    descubridors = listOf(
        "Herta Boyle",
        "Rebeca Streich"
    ),
    conteAigua = true,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 47.22,
    foto = "https://picsum.photos/seed/dignissimos/400/300",
    color = ColorDescomposat(vermell = 227, verd = 189, blau = 29, transparencia = 255),
    continents = listOf(
        "C39"
    )
),
Planeta(
    id = "P13",
    nom = "Eryndor Arid",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 2.3281886910027842, exponent = 25, unitats = "kg"),
    radiKm = 12713,
    temperaturaMitjanaSuperficieCelsius = 119.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen,
        Planeta.Atoms.Oxigen
    ),
    descubridors = listOf(
        "Vicente Marvin MD",
        "Loretta Carter"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 9.61,
    foto = "https://picsum.photos/seed/eveniet/400/300",
    color = ColorDescomposat(vermell = 110, verd = 25, blau = 245, transparencia = 255),
    continents = listOf(
        "C40",
        "C41",
        "C42",
        "C43",
        "C44"
    )
),
Planeta(
    id = "P14",
    nom = "Selvador Gelat",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 3.5113774149744943, exponent = 25, unitats = "kg"),
    radiKm = 13597,
    temperaturaMitjanaSuperficieCelsius = -165.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Oxigen,
        Planeta.Atoms.Hidrogen
    ),
    descubridors = listOf(
        "Alla Bogan PhD"
    ),
    conteAigua = false,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 12.67,
    foto = "https://picsum.photos/seed/rem/400/300",
    color = ColorDescomposat(vermell = 175, verd = 93, blau = 101, transparencia = 255),
    continents = listOf(
        "C45",
        "C46",
        "C47"
    )
),
Planeta(
    id = "P15",
    nom = "Zyphora",
    sistemaAlQuePertany = "S1",
    massa = Exponent(base = 7.52996212981106, exponent = 25, unitats = "kg"),
    radiKm = 12118,
    temperaturaMitjanaSuperficieCelsius = 38.0,
    tipusTemperatura = Planeta.TempPlaneta.Templat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen,
        Planeta.Atoms.Carboni
    ),
    descubridors = listOf(
        "Daisey Doyle",
        "Carlton Vandervort",
        "Dalila Conroy"
    ),
    conteAigua = true,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 34.2,
    foto = "https://picsum.photos/seed/itaque/400/300",
    color = ColorDescomposat(vermell = 0, verd = 239, blau = 102, transparencia = 255),
    continents = listOf(
        "C48",
        "C49",
        "C50",
        "C51",
        "C52",
        "C53",
        "C54"
    )
),
Planeta(
    id = "P16",
    nom = "Veltrax",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 3.5097327216345975, exponent = 25, unitats = "kg"),
    radiKm = 18512,
    temperaturaMitjanaSuperficieCelsius = 18.0,
    tipusTemperatura = Planeta.TempPlaneta.Templat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Oxigen,
        Planeta.Atoms.Carboni
    ),
    descubridors = listOf(
        "Torie Gerhold",
        "Miss Santo Mohr",
        "Margarite Stark"
    ),
    conteAigua = false,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 6.83,
    foto = "https://picsum.photos/seed/non/400/300",
    color = ColorDescomposat(vermell = 219, verd = 48, blau = 138, transparencia = 255),
    continents = listOf(
        "C55",
        "C56",
        "C57",
        "C58"
    )
),
Planeta(
    id = "P17",
    nom = "Oberion",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 8.916953711817525, exponent = 25, unitats = "kg"),
    radiKm = 14413,
    temperaturaMitjanaSuperficieCelsius = 31.0,
    tipusTemperatura = Planeta.TempPlaneta.Templat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Oxigen,
        Planeta.Atoms.Hidrogen
    ),
    descubridors = listOf(
        "Galen Wintheiser"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 28.63,
    foto = "https://picsum.photos/seed/voluptates/400/300",
    color = ColorDescomposat(vermell = 8, verd = 125, blau = 225, transparencia = 255),
    continents = listOf(
        "C59",
        "C60",
        "C61",
        "C62"
    )
),
Planeta(
    id = "P18",
    nom = "Aurevia Fogos",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 8.620175565487779, exponent = 25, unitats = "kg"),
    radiKm = 18814,
    temperaturaMitjanaSuperficieCelsius = 65.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Heli,
        Planeta.Atoms.Oxigen
    ),
    descubridors = listOf(
        "Aja Bergstrom Sr."
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 16.24,
    foto = "https://picsum.photos/seed/nobis/400/300",
    color = ColorDescomposat(vermell = 112, verd = 109, blau = 37, transparencia = 255),
    continents = listOf(
        "C63",
        "C64",
        "C65",
        "C66"
    )
),
Planeta(
    id = "P19",
    nom = "Dravida Fogos",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 1.520776714413218, exponent = 25, unitats = "kg"),
    radiKm = 10801,
    temperaturaMitjanaSuperficieCelsius = 111.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Hidrogen,
        Planeta.Atoms.Nitrogen
    ),
    descubridors = listOf(
        "Dara Champlin",
        "Imogene Mante PhD"
    ),
    conteAigua = false,
    coloniesHumanes = false,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 8.69,
    foto = "https://picsum.photos/seed/repellendus/400/300",
    color = ColorDescomposat(vermell = 120, verd = 5, blau = 125, transparencia = 255),
    continents = listOf(
        "C67"
    )
),
Planeta(
    id = "P20",
    nom = "Calystron Nevos",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 3.223449754587738, exponent = 25, unitats = "kg"),
    radiKm = 12368,
    temperaturaMitjanaSuperficieCelsius = -153.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Nitrogen,
        Planeta.Atoms.Altres
    ),
    descubridors = listOf(
        "Howard Harber",
        "Gretta Ryan PhD",
        "Leandro Satterfield"
    ),
    conteAigua = false,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 14.06,
    foto = "https://picsum.photos/seed/sed/400/300",
    color = ColorDescomposat(vermell = 155, verd = 96, blau = 225, transparencia = 255),
    continents = listOf(
        "C68",
        "C69",
        "C70",
        "C71",
        "C72"
    )
),
Planeta(
    id = "P21",
    nom = "Talandor Artic",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 3.1024372256120447, exponent = 25, unitats = "kg"),
    radiKm = 18962,
    temperaturaMitjanaSuperficieCelsius = -34.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Nitrogen,
        Planeta.Atoms.Oxigen
    ),
    descubridors = listOf(
        "Alysia Zboncak",
        "Racheal Veum"
    ),
    conteAigua = true,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 5.76,
    foto = "https://picsum.photos/seed/dolorum/400/300",
    color = ColorDescomposat(vermell = 108, verd = 235, blau = 236, transparencia = 255),
    continents = listOf(
        "C73"
    )
),
Planeta(
    id = "P22",
    nom = "Luminara Gelid",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 3.779879387742281, exponent = 25, unitats = "kg"),
    radiKm = 13809,
    temperaturaMitjanaSuperficieCelsius = -193.0,
    tipusTemperatura = Planeta.TempPlaneta.Gelat,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Altres,
        Planeta.Atoms.Oxigen
    ),
    descubridors = listOf(
        "Latanya Kub"
    ),
    conteAigua = true,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 13.22,
    foto = "https://picsum.photos/seed/ipsa/400/300",
    color = ColorDescomposat(vermell = 153, verd = 176, blau = 235, transparencia = 255),
    continents = listOf(
        "C74",
        "C75",
        "C76",
        "C77",
        "C78",
        "C79",
        "C80"
    )
),
Planeta(
    id = "P23",
    nom = "Talandor Flamejant",
    sistemaAlQuePertany = "S2",
    massa = Exponent(base = 8.066892151774805, exponent = 25, unitats = "kg"),
    radiKm = 15929,
    temperaturaMitjanaSuperficieCelsius = 101.0,
    tipusTemperatura = Planeta.TempPlaneta.Calent,
    composicioAtmosfera = listOf(
        Planeta.Atoms.Altres,
        Planeta.Atoms.Heli
    ),
    descubridors = listOf(
        "Melaine Gaylord",
        "Young Jakubowski"
    ),
    conteAigua = true,
    coloniesHumanes = true,
    acceleracioGravetatSuperficieMetresPerSegonQuadrat = 21.21,
    foto = "https://picsum.photos/seed/enim/400/300",
    color = ColorDescomposat(vermell = 221, verd = 182, blau = 165, transparencia = 255),
    continents = listOf(
        "C81",
        "C82",
        "C83"
    )
)
    )
}