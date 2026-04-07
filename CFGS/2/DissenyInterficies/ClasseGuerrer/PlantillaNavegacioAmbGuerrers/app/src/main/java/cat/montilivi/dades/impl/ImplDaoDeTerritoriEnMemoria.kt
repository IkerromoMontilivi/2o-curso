package cat.montilivi.dades.impl

import cat.montilivi.dades.interficies.IDaoDeTerritori
import cat.montilivi.model.Territori


class ImplDaoDeTerritoriEnMemoria: IDaoDeTerritori {

    //region Generem les dades a mà per incompatibilitat de la biblioteca dataFaker amb el SDK d'Android
//    val faker  = Faker()
//    private fun creaTerritori (amplada:Int = 300, alsada:Int = 200, desenfoc:Int = 1, blancINegre: Boolean=false): Territori {
//        val idKotlin = UUID.randomUUID().toString()
//        return Territori(
//            id = idKotlin,
//            nom = faker.lordOfTheRings().location(),
//            ubicacioGeografica = faker.country().name(),
//            grandariaKm2 = Random.nextDouble(100_000.0, 1_000_000_000.0),
//            tipus =Random.nextInt(0, Territori.TipusTerritori.entries.size).let { Territori.TipusTerritori.entries[it] },
//            recursosNaturals = generaRecursosNaturals(faker),
//            clima = Random.nextInt(0, Territori.Clima.entries.size).let { Territori.Clima.entries[it] },
//            poblacio = Random.nextInt(2500, 10000000),
//            historia = faker.chiquito().jokes(),
//            foto = "https://picsum.photos/id/${Random.nextInt(1,1000)}/$alsada/$amplada?blur=$desenfoc" + if(blancINegre) "&grayscale" else ""
//        )
//    }
//
//    private fun generaRecursosNaturals(faker: Faker): List<String> {
//        val llistaDeRecursosNaturals = mutableListOf<String>()
//        val tipus = listOf("Ferro", "Or", "Plata", "Petroli", "Alumini", "Carbó", "Cavalls", "Cotó", "Seda", "Sucre", "Marbre")
//        (0..faker.number().numberBetween(0, 4)).forEach {
//            llistaDeRecursosNaturals.add(tipus[Random.nextInt(0, tipus.size)])
//        }
//        return llistaDeRecursosNaturals.toList()
//    }
//
//    private val dades:MutableList<Territori> = (1..6).toList().map{ creaTerritori() }.toMutableList()
    //endregion

    override fun insereix(territori: Territori): Boolean {
        if (dades.any{ it.id == territori.id})
            return false
        dades + territori
        return true
    }

    override fun actualitza(territori: Territori): Boolean {
        val index = dades.indexOfFirst { it.id == territori.id }
        if (index == -1)
            return false
        dades[index] = territori
        return true
    }

    override fun elimina(id: String): Boolean {
        val index = dades.indexOfFirst { it.id == id }
        if (index == -1)
            return false
        dades.removeAt(index)
        return true
    }

    override fun obtenPerId(id: String): Territori? {
        return dades.firstOrNull { it.id == id }
    }

    override fun obtenTots(): List<Territori> {
        return dades.toList()
    }

    private val dades =  mutableListOf(
        Territori(
            id = "293fff4b-b5e4-41aa-87f8-dda36724427f",
            nom = "Aglarond",
            ubicacioGeografica = "Vanuatu",
            grandariaKm2 = 8.320012836966741E8,
            tipus = Territori.TipusTerritori.DESERT,
            recursosNaturals = listOf(
                "Sucre"
            ),
            clans = mutableListOf(
                "f28d3b12-03ce-4055-ae19-3bd151602794",
                "267a188c-1fbb-4ebe-b3f8-11316568245d",
                "148829b2-0aa9-4101-b0ac-8c213264b37c",
                "f93a0f83-a80f-4a75-9cde-4bc00b70ba98",
                "4ea8f647-19c0-463a-9394-95da75f1a60a"
            ),
            clima = Territori.Clima.MUNTANYOS,
            poblacio = 6724247,
            historia = "- Cómo viene de borracho, ¡va usté muy cargado!\n - ¿Qué quiere que dé dos viajes?",
            foto = "https://picsum.photos/id/910/200/300?blur=1"
        ),
        Territori(
            id = "5a572158-6d99-4ec7-8f05-6806605cddfc",
            nom = "Máhanaxar",
            ubicacioGeografica = "Thailand",
            grandariaKm2 = 2.4351155318093067E8,
            tipus = Territori.TipusTerritori.SELVA,
            recursosNaturals = listOf(
                "Carbó",
                "Seda",
                "Cotó",
                "Petroli"
            ),
            clans = mutableListOf(
                "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
                "5cdf23c9-2beb-417a-b7e6-974e586d0ad9"
            ),
            clima = Territori.Clima.DESERTIC,
            poblacio = 2694284,
            historia = "- Papár papár llévame al circo!\n - Noorl! El que quiera verte que venga a la casa",
            foto = "https://picsum.photos/id/799/200/300?blur=1"
        ),
        Territori(
            id = "d8d43c78-8606-46db-b851-734405f88c58",
            nom = "Henneth Annûn",
            ubicacioGeografica = "Portugal",
            grandariaKm2 = 8.304719261576396E7,
            tipus = Territori.TipusTerritori.DESERT,
            recursosNaturals = listOf(
                "Cavalls",
                "Sucre"
            ),
            clans = mutableListOf(
                "293bba0a-ef9b-49d4-ba62-d915108d24e3",
                "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd"
            ),
            clima = Territori.Clima.CONTINENTAL,
            poblacio = 2294297,
            historia = "- Cómo viene de borracho, ¡va usté muy cargado!\n - ¿Qué quiere que dé dos viajes?",
            foto = "https://picsum.photos/id/892/200/300?blur=1"
        ),
        Territori(
            id = "f6ba4ada-69dc-4e5f-97e9-9e2c731ffa54",
            nom = "Ilmen",
            ubicacioGeografica = "Israel",
            grandariaKm2 = 7.436503563669957E8,
            tipus = Territori.TipusTerritori.SELVA,
            recursosNaturals = listOf(
                "Cavalls"
            ),
            clans = mutableListOf(
                "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
                "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
                "21e18a72-0dc4-40ed-b0b5-f8ce6a7af5c9",
                "c5405eb0-0421-4812-8a31-430943361cea"
            ),
            clima = Territori.Clima.CONTINENTAL,
            poblacio = 5979149,
            historia = "- Cómo viene de borracho, ¡va usté muy cargado!\n - ¿Qué quiere que dé dos viajes?",
            foto = "https://picsum.photos/id/227/200/300?blur=1"
        ),
        Territori(
            id = "c36b5009-8179-4a37-9b6b-05202989ce92",
            nom = "Minhiriath",
            ubicacioGeografica = "India",
            grandariaKm2 = 8.460137399415171E8,
            tipus = Territori.TipusTerritori.PLA,
            recursosNaturals = listOf(
                "Alumini",
                "Ferro",
                "Or"
            ),
            clans = mutableListOf(
                "9282cdca-75a3-4742-b237-201b204ac24f",
                "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
                "1805a80b-d827-4817-9d32-b7058825668b"
            ),
            clima = Territori.Clima.TROPICAL,
            poblacio = 1471670,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            foto = "https://picsum.photos/id/843/200/300?blur=1"
        ),
        Territori(
            id = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            nom = "Orthanc",
            ubicacioGeografica = "Austria",
            grandariaKm2 = 3.71240570544721E8,
            tipus = Territori.TipusTerritori.COSTA,
            recursosNaturals = listOf(
                "Alumini",
                "Cotó"
            ),
            clans = mutableListOf(
                "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
                "865a8a19-9f29-48c2-81dd-109f5cf28873",
                "906f6f77-f115-4b7e-b5c3-229e3a4cdeef",
                "73248009-2372-4973-b50b-6f6c87eb0dcf"
            ),
            clima = Territori.Clima.TROPICAL,
            poblacio = 9620609,
            historia = "- Papár papár llévame al circo!\n - Noorl! El que quiera verte que venga a la casa",
            foto = "https://picsum.photos/id/247/200/300?blur=1"
        )
    )
}