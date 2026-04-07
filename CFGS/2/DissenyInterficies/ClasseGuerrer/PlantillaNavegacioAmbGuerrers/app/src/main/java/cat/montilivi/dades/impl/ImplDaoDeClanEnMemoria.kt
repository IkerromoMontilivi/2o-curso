package cat.montilivi.dades.impl

import cat.montilivi.dades.interficies.IDaoDeClan
import cat.montilivi.model.Clan

class ImplDaoDeClanEnMemoria: IDaoDeClan {

//region Generem les dade a mà per incompatibilitat de la biblioteca dataFaker amb el SDK d'Android
//    val faker  = Faker()
//    private fun CreaClan ( amplada:Int = 300, alsada:Int = 200, desenfoc:Int = 1, blancINegre: Boolean=false, idTerritori:String =""): Clan {
//
//        val idKotlin = UUID.randomUUID().toString()
//
//        return Clan(
//            id = idKotlin,
//            nom = faker.gameOfThrones().house(),
//            origen = faker.country().capital(),
//            idTerritori = idTerritori,
//            lema = faker.chiquito().expressions(),
//            escut = "https://picsum.photos/id/${Random.nextInt(1,1000)}/$alsada/$amplada?blur=$desenfoc" + if (blancINegre) "&grayscale" else "",
//            anyDeFundacio = Random.nextInt(255, 1214),
//            historia = faker.chiquito().jokes(),
//            filosofia = Random.nextInt(0, Clan.Filosofia.entries.size).let { Clan.Filosofia.entries[it] },
//            lider = "",
//            membres = emptyList(),
//            enemics = mutableListOf(),
//            aliats = mutableListOf(),
//            recursosEconomics = Random.nextInt(1000,2000000),
//            tecnologiesAvancades = Random.nextBoolean(),
//            tradicions = generaTradicions(faker),
//            idiomaPrincipal = faker.nation().language(),
//            religioPredominant = "Culte a ${faker.ancient().god()}",
//            festivitatsImportants = generaFestivitats(faker),
//            relacionsInternacionals = generaRelacionsInternacionals(faker),
//            reputacioGlobal = faker.number().numberBetween(0, 101),
//            influenciaPolitica = faker.number().numberBetween(0, 101),
//            capacitatMilitar = faker.number().numberBetween(0, 101),
//            nivellTecnologic = faker.number().numberBetween(0, 101),
//            estabilitatEconomica = faker.number().numberBetween(0, 101),
//            desenvolupamentCultural = faker.number().numberBetween(0, 101),
//            benestarGeneral = faker.number().numberBetween(0, 101),
//            habilitatDiplomatica =  faker.number().numberBetween(0, 101),
//        )
//
//    }
//
//    private fun generaRelacionsInternacionals(faker: Faker): List<String> {
//        val llistaDeRelacionsInternacionals = mutableListOf<String>()
//        (0..faker.number().numberBetween(0, 4)).forEach {
//            llistaDeRelacionsInternacionals.add(faker.country().name())
//        }
//        return llistaDeRelacionsInternacionals.toList()
//    }
//
//    private fun generaFestivitats(faker: Faker): List<String> {
//        val tipus = listOf("Festival", "Celebració", "Festa", "Cerimonsa", "Jocs", "Ritual")
//        val element = listOf(
//            " de la llum",
//            " de la collita",
//            " de la victòria",
//            " de la saviesa",
//            " del Sol",
//            " de la Lluna"
//        )
//        val llistaDeFestivitats = mutableListOf<String>()
//        (0..faker.number().numberBetween(0, 4)).forEach {
//            llistaDeFestivitats.add(tipus[Random.nextInt(0, tipus.size)] + " de " + faker.ancient().god() + element[Random.nextInt(0, element.size)])
//        }
//        return llistaDeFestivitats.toList()
//    }
//
//    private fun generaTradicions(faker: Faker): List<Clan.Tradicio> {
//        val llistaDeTradicions = mutableListOf<Clan.Tradicio>()
//        Clan.Tradicio.entries.forEach { tradicio ->
//            if (faker.number().numberBetween(0, 4) == 0) {
//                llistaDeTradicions.add(tradicio)
//            }
//        }
//        return llistaDeTradicions.toList()
//    }
//
//
//    private val dades:MutableList<Clan> = generaClans()  //
//
//    private fun generaClans(): MutableList<Clan> {
//        val territoris = factoryDaoDeTerritori.creaDao(factoryDaoDeTerritori.Origen.MEMORIA).obtenTots()
//        val clans =  (1..20).toList().map{ CreaClan(idTerritori = territoris[Random.nextInt(0,territoris.size)].id) }.toMutableList()
//        for(index in clans.indices)
//        {
//            // Generem entre 0 o 1 enemics
//            (0..Random.nextInt(0,2)).forEach {
//                val indexClanEnemic  = Random.nextInt(0, clans.size)
//                if (indexClanEnemic != index &&
//                    !clans[index].enemics.contains(clans[indexClanEnemic].id) &&
//                    !clans[index].aliats.contains(clans[indexClanEnemic].id)
//                ) {
//                    clans[index].enemics.add( clans[indexClanEnemic].id)
//                }
//            }
//            // Generem entre 0 o 1 aliats
//            (0..Random.nextInt(0,2)).forEach {
//            val indexClanAliat  = Random.nextInt(0, clans.size)
//                if (indexClanAliat != index &&
//                    !clans[index].aliats.contains(clans[indexClanAliat].id) &&
//                    !clans[index].enemics.contains(clans[indexClanAliat].id)
//                ) {
//                    clans[index].aliats.add(clans[indexClanAliat].id)
//                }
//            }
//        }
//        return clans
//    }
    //endregion

    override fun insereix(clan: Clan): Boolean {
        if (dades.any{ it.id == clan.id})
            return false
        dades + clan
        return true
    }

    override fun actualitza(clan: Clan): Boolean {
        val index = dades.indexOfFirst { it.id == clan.id }
        if (index == -1)
            return false
        dades[index] = clan
        return true
    }

    override fun elimina(id: String): Boolean {
        val index = dades.indexOfFirst { it.id == id }
        if (index == -1)
            return false
         dades.removeAt(index)
        return true
    }

    override fun obtenPerId(id: String): Clan? {
        return dades.firstOrNull { it.id == id }
    }

    override fun obtenTots(): List<Clan> {
        return dades.toList()
    }


    val dades =  mutableListOf(
        Clan(
            id = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            nom = "Kenning of Harlaw",
            origen = "Minsk",
            idTerritori = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            lema = "¡Fuegorrrl!",
            escut = "https://picsum.photos/id/117/200/300?blur=1",
            anyDeFundacio = 581,
            historia = "- Está la cosa muy mar muy mar muy mar\n - A mí me lo va a decir que me he casao y estoy haciendo el viaje de novios solo",
            filosofia = Clan.Filosofia.LLIBERTAT,
            lider = "bd7061ff-1d1b-4498-9c4a-524f303c4496",
            membres = listOf(
                "bd7061ff-1d1b-4498-9c4a-524f303c4496",
                "6f508f29-f21b-4cdd-aeac-f8b126470c61",
                "697a3db1-3b5c-4e93-adad-b7ec223d8a36",
                "21d8a86c-042b-4578-879c-d43860b35a2c",
                "62f07814-e5b7-4a3e-8736-83e61561aa26",
                "0e6ec82a-a5b7-44a7-89cb-322d9b95c0b0",
                "2f5d2586-2f0e-4fae-a6d9-37558dc95d4b"
            ),
            enemics = mutableListOf(
                "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd"
            ),
            aliats = mutableListOf(
                "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
                "7d0a0220-ccd7-4b11-b9e6-daa6996a998d"
            ),
            recursosEconomics = 1898334,
            tecnologiesAvancades = false,
            tradicions = emptyList(),
            idiomaPrincipal = "Romanian",
            religioPredominant = "Culte a Athena",
            festivitatsImportants = listOf(
                "Cerimonsa de Hermes del Sol"
            ),
            relacionsInternacionals = listOf(
                "Mexico",
                "Moldova, Republic of"
            ),
            reputacioGlobal = 72,
            influenciaPolitica = 84,
            capacitatMilitar = 31,
            nivellTecnologic = 96,
            estabilitatEconomica = 34,
            desenvolupamentCultural = 1,
            benestarGeneral = 24,
            habilitatDiplomatica = 50
        ),
        Clan(
            id = "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
            nom = "Ryswell of the Rills",
            origen = "Asuncion",
            idTerritori = "293fff4b-b5e4-41aa-87f8-dda36724427f",
            lema = "¡Al ataqueer!",
            escut = "https://picsum.photos/id/2/200/300?blur=1",
            anyDeFundacio = 1070,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            filosofia = Clan.Filosofia.VALOR,
            lider = "cb1c30b3-46d7-4a88-8563-e9e5a3aee422",
            membres = listOf(
                "cb1c30b3-46d7-4a88-8563-e9e5a3aee422",
                "637b033d-eb7e-467e-9e00-ffaecd6869ea",
                "0d0f0da3-0e89-46ec-a626-e5aef9e07bfd",
                "47b8ed5f-e07f-408b-b31a-a15b86f1b6df",
                "d05343dd-f953-4524-9706-8c2274fcf4ec",
                "83d8e3c3-f601-4b91-8bb7-c031dbcb3cc5"
            ),
            enemics = mutableListOf(
                "293bba0a-ef9b-49d4-ba62-d915108d24e3",
                "c5405eb0-0421-4812-8a31-430943361cea"
            ),
            aliats = mutableListOf(
                "f28d3b12-03ce-4055-ae19-3bd151602794"
            ),
            recursosEconomics = 1974141,
            tecnologiesAvancades = true,
            tradicions = listOf(
                Clan.Tradicio.RELIGIOSA,
                Clan.Tradicio.SOCIAL,
                Clan.Tradicio.CULTURAL
            ),
            idiomaPrincipal = "Telugu",
            religioPredominant = "Culte a Dionysus",
            festivitatsImportants = listOf(
                "Ritual de Apollo de la Lluna"
            ),
            relacionsInternacionals = listOf(
                "Egypt"
            ),
            reputacioGlobal = 39,
            influenciaPolitica = 39,
            capacitatMilitar = 50,
            nivellTecnologic = 12,
            estabilitatEconomica = 41,
            desenvolupamentCultural = 78,
            benestarGeneral = 52,
            habilitatDiplomatica = 36
        ),
        Clan(
            id = "293bba0a-ef9b-49d4-ba62-d915108d24e3",
            nom = "Arryn of the Eyrie",
            origen = "Marigot",
            idTerritori = "d8d43c78-8606-46db-b851-734405f88c58",
            lema = "No puedor",
            escut = "https://picsum.photos/id/758/200/300?blur=1",
            anyDeFundacio = 1146,
            historia = "- Cómo viene de borracho, ¡va usté muy cargado!\n - ¿Qué quiere que dé dos viajes?",
            filosofia = Clan.Filosofia.SAVIESA,
            lider = "b33bbdd5-c2f8-481e-a423-d7be7bbf07bb",
            membres = listOf(
                "b33bbdd5-c2f8-481e-a423-d7be7bbf07bb",
                "1a1e2e0e-2bce-4beb-90d5-f45eb9d25dd6",
                "eb89c21f-6211-4073-9f4b-11b480637957",
                "61dd52b4-2423-4ed4-a473-9335d5f9449d"
            ),
            enemics = mutableListOf(
                "c5405eb0-0421-4812-8a31-430943361cea"
            ),
            aliats = mutableListOf(
                "148829b2-0aa9-4101-b0ac-8c213264b37c"
            ),
            recursosEconomics = 1760669,
            tecnologiesAvancades = true,
            tradicions = listOf(
                Clan.Tradicio.RELIGIOSA,
                Clan.Tradicio.SOCIAL,
                Clan.Tradicio.FESTIVA
            ),
            idiomaPrincipal = "German",
            religioPredominant = "Culte a Hestia",
            festivitatsImportants = listOf(
                "Cerimonsa de Artemis de la llum",
                "Jocs de Athena de la collita"
            ),
            relacionsInternacionals = listOf(
                "Indonesia",
                "Myanmar",
                "Egypt"
            ),
            reputacioGlobal = 59,
            influenciaPolitica = 44,
            capacitatMilitar = 96,
            nivellTecnologic = 90,
            estabilitatEconomica = 88,
            desenvolupamentCultural = 88,
            benestarGeneral = 56,
            habilitatDiplomatica = 25
        ),
        Clan(
            id = "f28d3b12-03ce-4055-ae19-3bd151602794",
            nom = "Toland of Ghost Hill",
            origen = "Vientiane",
            idTerritori = "d8d43c78-8606-46db-b851-734405f88c58",
            lema = "Apiticaaaan, apiticandemorenau",
            escut = "https://picsum.photos/id/925/200/300?blur=1",
            anyDeFundacio = 307,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            filosofia = Clan.Filosofia.VALOR,
            lider = "4bcb00dc-e602-4037-a698-a006f701648b",
            membres = listOf(
                "4bcb00dc-e602-4037-a698-a006f701648b",
                "399fcf1b-6ab6-4b00-a3f3-67d536e60f05",
                "ca61bc65-5b20-4155-9359-6558c8f39335"
            ),
            enemics = mutableListOf(
                "5cdf23c9-2beb-417a-b7e6-974e586d0ad9",
                "f93a0f83-a80f-4a75-9cde-4bc00b70ba98"
            ),
            aliats = mutableListOf(
                "21e18a72-0dc4-40ed-b0b5-f8ce6a7af5c9",
                "2524b7f4-e97b-4ac6-b430-31ce7e481c46"
            ),
            recursosEconomics = 1674731,
            tecnologiesAvancades = true,
            tradicions = emptyList(),
            idiomaPrincipal = "Swedish",
            religioPredominant = "Culte a Poseidon",
            festivitatsImportants = listOf(
                "Jocs de Hestia de la llum",
                "Festival de Aphrodite de la Lluna",
                "Festa de Hera del Sol"
            ),
            relacionsInternacionals = listOf(
                "Latvia",
                "Denmark",
                "Belize"
            ),
            reputacioGlobal = 83,
            influenciaPolitica = 20,
            capacitatMilitar = 46,
            nivellTecnologic = 66,
            estabilitatEconomica = 34,
            desenvolupamentCultural = 37,
            benestarGeneral = 64,
            habilitatDiplomatica = 65
        ),
        Clan(
            id = "21e18a72-0dc4-40ed-b0b5-f8ce6a7af5c9",
            nom = "Toland of Ghost Hill",
            origen = "Caracas",
            idTerritori = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            lema = "¡Al ataqueer!",
            escut = "https://picsum.photos/id/794/200/300?blur=1",
            anyDeFundacio = 710,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            filosofia = Clan.Filosofia.LLIBERTAT,
            lider = "d0768523-164d-4028-b6fd-9d8136e0d462",
            membres = listOf(
                "d0768523-164d-4028-b6fd-9d8136e0d462"
            ),
            enemics = mutableListOf(
                "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd"
            ),
            aliats = mutableListOf(
                "865a8a19-9f29-48c2-81dd-109f5cf28873"
            ),
            recursosEconomics = 407151,
            tecnologiesAvancades = false,
            tradicions = emptyList(),
            idiomaPrincipal = "Hindi",
            religioPredominant = "Culte a Ares",
            festivitatsImportants = listOf(
                "Cerimonsa de Dionysus de la llum",
                "Festival de Athena del Sol"
            ),
            relacionsInternacionals = listOf(
                "Kiribati"
            ),
            reputacioGlobal = 87,
            influenciaPolitica = 4,
            capacitatMilitar = 0,
            nivellTecnologic = 50,
            estabilitatEconomica = 52,
            desenvolupamentCultural = 58,
            benestarGeneral = 5,
            habilitatDiplomatica = 9
        ),
        Clan(
            id = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            nom = "Harlaw of Harlaw Hall",
            origen = "Kingstown",
            idTerritori = "5a572158-6d99-4ec7-8f05-6806605cddfc",
            lema = "No puedor",
            escut = "https://picsum.photos/id/719/200/300?blur=1",
            anyDeFundacio = 1152,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            filosofia = Clan.Filosofia.COMPASSIO,
            lider = "b321c89f-98d3-474c-a832-d07c7c7edba2",
            membres = listOf(
                "b321c89f-98d3-474c-a832-d07c7c7edba2",
                "2b44fc2d-2cbe-4fd3-a29b-34121e8b9c76",
                "4960ec16-8a02-4b11-b0a0-1961c97e27b6",
                "441a407a-a53c-4e1b-8f52-1607c4b05abc",
                "776bd798-b4a2-49cc-bf8f-8a4fe15cd783",
                "2d6cda0e-181f-4348-939c-6a5d9734c858",
                "495dd633-3f44-49ab-9893-82b585b00c3a"
            ),
            enemics = mutableListOf(
                "7ffb1c2c-021c-46df-b97f-de0b2c87ae53"
            ),
            aliats = mutableListOf(
                "7d0a0220-ccd7-4b11-b9e6-daa6996a998d"
            ),
            recursosEconomics = 1525549,
            tecnologiesAvancades = true,
            tradicions = emptyList(),
            idiomaPrincipal = "German",
            religioPredominant = "Culte a Zeus",
            festivitatsImportants = listOf(
                "Festa de Aphrodite de la collita",
                "Cerimonsa de Poseidon del Sol",
                "Festival de Ares de la llum"
            ),
            relacionsInternacionals = listOf(
                "Fiji",
                "Solomon Islands",
                "Micronesia (Federated States of)"
            ),
            reputacioGlobal = 59,
            influenciaPolitica = 14,
            capacitatMilitar = 35,
            nivellTecnologic = 17,
            estabilitatEconomica = 66,
            desenvolupamentCultural = 11,
            benestarGeneral = 81,
            habilitatDiplomatica = 90
        ),
        Clan(
            id = "9282cdca-75a3-4742-b237-201b204ac24f",
            nom = "Harlaw of Harlaw Hall",
            origen = "Madrid",
            idTerritori = "d8d43c78-8606-46db-b851-734405f88c58",
            lema = "¡Hombre malo, violento!",
            escut = "https://picsum.photos/id/580/200/300?blur=1",
            anyDeFundacio = 1091,
            historia = "- Está la cosa muy mar muy mar muy mar\n - A mí me lo va a decir que me he casao y estoy haciendo el viaje de novios solo",
            filosofia = Clan.Filosofia.JUSTICIA,
            lider = "8faef49f-1f0b-4cfc-b99a-55dbb1233fbc",
            membres = listOf(
                "8faef49f-1f0b-4cfc-b99a-55dbb1233fbc",
                "6169f24a-7387-41c6-9ce7-ca59a5ad2cd3",
                "a74c4e63-645e-4370-9995-cabcb865797c",
                "72cbcbe7-425a-4427-abc4-e9036cfdf8d5",
                "80ef17ef-dd3c-41a0-b1a4-6cdff104cfbb",
                "e5c1e946-89d5-4372-abb5-8076f7e7c3d3",
                "09e04250-f823-413a-a219-0d5b5d3cb5f9"
            ),
            enemics = mutableListOf(
                "f93a0f83-a80f-4a75-9cde-4bc00b70ba98"
            ),
            aliats = mutableListOf(
                "2524b7f4-e97b-4ac6-b430-31ce7e481c46"
            ),
            recursosEconomics = 1405514,
            tecnologiesAvancades = false,
            tradicions = emptyList(),
            idiomaPrincipal = "Japanese",
            religioPredominant = "Culte a Poseidon",
            festivitatsImportants = listOf(
                "Ritual de Zeus de la llum",
                "Celebració de Hera de la Lluna"
            ),
            relacionsInternacionals = listOf(
                "Latvia"
            ),
            reputacioGlobal = 85,
            influenciaPolitica = 13,
            capacitatMilitar = 5,
            nivellTecnologic = 56,
            estabilitatEconomica = 32,
            desenvolupamentCultural = 80,
            benestarGeneral = 36,
            habilitatDiplomatica = 95
        ),
        Clan(
            id = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            nom = "Flint of Flint's Finger",
            origen = "Ljubljana",
            idTerritori = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            lema = "¡Al ataqueer!",
            escut = "https://picsum.photos/id/979/200/300?blur=1",
            anyDeFundacio = 1133,
            historia = "- Papár papár llévame al circo!\n - Noorl! El que quiera verte que venga a la casa",
            filosofia = Clan.Filosofia.HONOR,
            lider = "4d09e6f6-b563-4db8-b63d-4f7a40babc44",
            membres = listOf(
                "4d09e6f6-b563-4db8-b63d-4f7a40babc44",
                "3accf95a-2e13-4dec-a19a-ebb2a0e4c405",
                "34bb6dbd-18c0-4381-a913-f0779385e14e",
                "1235d2c6-bcbb-4953-b484-07d4cc8f6655",
                "56ed8659-1a54-4f16-9a37-68221a84b79d",
                "78a04456-b2b2-45c6-9ae3-ca426ad14341",
                "d37e3574-5ff9-4429-ac36-b86310313546",
                "49da347c-0a9e-42aa-8653-4ecc2dfee7bf"
            ),
            enemics = mutableListOf(
                "9282cdca-75a3-4742-b237-201b204ac24f",
                "7ffb1c2c-021c-46df-b97f-de0b2c87ae53"
            ),
            aliats = mutableListOf(
                "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd"
            ),
            recursosEconomics = 34776,
            tecnologiesAvancades = true,
            tradicions = listOf(
                Clan.Tradicio.SOCIAL
            ),
            idiomaPrincipal = "Korean",
            religioPredominant = "Culte a Hera",
            festivitatsImportants = listOf(
                "Festival de Hera de la Lluna",
                "Festival de Zeus de la victòria",
                "Festa de Hestia del Sol"
            ),
            relacionsInternacionals = listOf(
                "Oman",
                "Malaysia",
                "Benin",
                "United States of America"
            ),
            reputacioGlobal = 8,
            influenciaPolitica = 93,
            capacitatMilitar = 45,
            nivellTecnologic = 92,
            estabilitatEconomica = 80,
            desenvolupamentCultural = 51,
            benestarGeneral = 5,
            habilitatDiplomatica = 88
        ),
        Clan(
            id = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            nom = "Mallery",
            origen = "Gibraltar",
            idTerritori = "d8d43c78-8606-46db-b851-734405f88c58",
            lema = "¡Fuegorrrl!",
            escut = "https://picsum.photos/id/214/200/300?blur=1",
            anyDeFundacio = 923,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            filosofia = Clan.Filosofia.VALOR,
            lider = "f1a2b949-23f1-4d1e-9ddb-466b4f468099",
            membres = listOf(
                "f1a2b949-23f1-4d1e-9ddb-466b4f468099",
                "b9565d79-5a6f-44f0-a36e-4d12450f7ef7",
                "c7cfc0bc-853a-420e-b78c-3c565aed45e6",
                "8f0f567c-69be-4d45-a308-faea347d8262",
                "2509d206-ff9c-415d-8649-7f9159f558ea",
                "d030ad0e-ca3b-4d63-b660-e0202c993269",
                "1cfb0e6c-56a4-44e5-a223-5cbf8eceb2f7"
            ),
            enemics = mutableListOf(
                "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
                "7ffb1c2c-021c-46df-b97f-de0b2c87ae53"
            ),
            aliats = mutableListOf(
                "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
                "1805a80b-d827-4817-9d32-b7058825668b"
            ),
            recursosEconomics = 374241,
            tecnologiesAvancades = true,
            tradicions = listOf(
                Clan.Tradicio.CULTURAL,
                Clan.Tradicio.FESTIVA
            ),
            idiomaPrincipal = "Korean",
            religioPredominant = "Culte a Hades",
            festivitatsImportants = listOf(
                "Cerimonsa de Ares de la victòria",
                "Festa de Artemis de la collita",
                "Ritual de Zeus del Sol",
                "Cerimonsa de Hephaestus de la victòria"
            ),
            relacionsInternacionals = listOf(
                "Fiji"
            ),
            reputacioGlobal = 63,
            influenciaPolitica = 46,
            capacitatMilitar = 20,
            nivellTecnologic = 52,
            estabilitatEconomica = 35,
            desenvolupamentCultural = 47,
            benestarGeneral = 66,
            habilitatDiplomatica = 19
        ),
        Clan(
            id = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            nom = "Woodwright",
            origen = "Andorra la Vella",
            idTerritori = "293fff4b-b5e4-41aa-87f8-dda36724427f",
            lema = "No puedor",
            escut = "https://picsum.photos/id/408/200/300?blur=1",
            anyDeFundacio = 1058,
            historia = "- Está la cosa muy mar muy mar muy mar\n - A mí me lo va a decir que me he casao y estoy haciendo el viaje de novios solo",
            filosofia = Clan.Filosofia.HONOR,
            lider = "cc64875e-631b-400f-a99e-c16adede0f7f",
            membres = listOf(
                "cc64875e-631b-400f-a99e-c16adede0f7f",
                "71f2fe95-72db-4f80-8d15-4111ee9d4720",
                "b2ffd613-3db9-43a0-beab-577db4593a10",
                "97d7bcaf-a326-4c2a-82f9-6701d99c081d",
                "7741b561-1524-4436-9100-85c6babcfbf3",
                "0c58c7d8-3bf4-43c6-9204-d46ba389d2d2",
                "3967e4b9-2dbf-40af-9987-c68a8682c41d",
                "f3bb874b-0e51-4338-9fca-6acdc338bba2",
                "373cb9a8-2469-4745-8917-c8a2fd108b2a",
                "e9d64aeb-558b-4197-8b5d-d5f2835fd17a",
                "281d437a-d032-4f35-b0be-541919d63b00",
                "5e8c1f00-df22-4bb3-bc65-784c7d96bed7"
            ),
            enemics = mutableListOf(
                "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
                "865a8a19-9f29-48c2-81dd-109f5cf28873"
            ),
            aliats = mutableListOf(
                "293bba0a-ef9b-49d4-ba62-d915108d24e3"
            ),
            recursosEconomics = 161575,
            tecnologiesAvancades = false,
            tradicions = listOf(
                Clan.Tradicio.FESTIVA
            ),
            idiomaPrincipal = "Russian",
            religioPredominant = "Culte a Hermes",
            festivitatsImportants = listOf(
                "Cerimonsa de Hades de la collita",
                "Celebració de Hestia de la saviesa",
                "Ritual de Aphrodite de la victòria"
            ),
            relacionsInternacionals = listOf(
                "Monaco",
                "South Sudan",
                "Panama"
            ),
            reputacioGlobal = 88,
            influenciaPolitica = 28,
            capacitatMilitar = 7,
            nivellTecnologic = 78,
            estabilitatEconomica = 52,
            desenvolupamentCultural = 40,
            benestarGeneral = 33,
            habilitatDiplomatica = 68
        ),
        Clan(
            id = "c5405eb0-0421-4812-8a31-430943361cea",
            nom = "Estermont of Greenstone",
            origen = "Longyearbyen",
            idTerritori = "d8d43c78-8606-46db-b851-734405f88c58",
            lema = "Físicamente, moralmente, diplomáticamente",
            escut = "https://picsum.photos/id/826/200/300?blur=1",
            anyDeFundacio = 586,
            historia = "- Cómo viene de borracho, ¡va usté muy cargado!\n - ¿Qué quiere que dé dos viajes?",
            filosofia = Clan.Filosofia.COMPASSIO,
            lider = "e137d13a-101e-4d3a-8513-984886bdb031",
            membres = listOf(
                "e137d13a-101e-4d3a-8513-984886bdb031",
                "7b3a092c-5043-4a02-8071-fa3c598205b1",
                "685f28b9-5505-46c3-9264-490fe06e083d"
            ),
            enemics = mutableListOf(
                "f8a04957-21ba-4d74-a80e-d85bc68b0b77"
            ),
            aliats = mutableListOf(
                "293bba0a-ef9b-49d4-ba62-d915108d24e3"
            ),
            recursosEconomics = 1554845,
            tecnologiesAvancades = true,
            tradicions = emptyList(),
            idiomaPrincipal = "Japanese",
            religioPredominant = "Culte a Hades",
            festivitatsImportants = listOf(
                "Ritual de Dionysus de la Lluna",
                "Jocs de Demeter de la Lluna",
                "Cerimonsa de Hephaestus de la victòria"
            ),
            relacionsInternacionals = listOf(
                "Ecuador"
            ),
            reputacioGlobal = 33,
            influenciaPolitica = 69,
            capacitatMilitar = 52,
            nivellTecnologic = 12,
            estabilitatEconomica = 31,
            desenvolupamentCultural = 96,
            benestarGeneral = 28,
            habilitatDiplomatica = 85
        ),
        Clan(
            id = "f93a0f83-a80f-4a75-9cde-4bc00b70ba98",
            nom = "Hardyng",
            origen = "Amman",
            idTerritori = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            lema = "¡Hombre malo, violento!",
            escut = "https://picsum.photos/id/327/200/300?blur=1",
            anyDeFundacio = 1159,
            historia = "- Está la cosa muy mar muy mar muy mar\n - A mí me lo va a decir que me he casao y estoy haciendo el viaje de novios solo",
            filosofia = Clan.Filosofia.LLIBERTAT,
            lider = "31af5029-422f-40d2-b49b-941f3dbb4933",
            membres = listOf(
                "31af5029-422f-40d2-b49b-941f3dbb4933"
            ),
            enemics = mutableListOf(
                "f8a04957-21ba-4d74-a80e-d85bc68b0b77"
            ),
            aliats = mutableListOf(
                "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
                "293bba0a-ef9b-49d4-ba62-d915108d24e3"
            ),
            recursosEconomics = 1479835,
            tecnologiesAvancades = true,
            tradicions = emptyList(),
            idiomaPrincipal = "Zulu",
            religioPredominant = "Culte a Apollo",
            festivitatsImportants = listOf(
                "Celebració de Hestia de la collita"
            ),
            relacionsInternacionals = listOf(
                "Tajikistan",
                "Slovakia"
            ),
            reputacioGlobal = 85,
            influenciaPolitica = 84,
            capacitatMilitar = 6,
            nivellTecnologic = 83,
            estabilitatEconomica = 92,
            desenvolupamentCultural = 64,
            benestarGeneral = 79,
            habilitatDiplomatica = 62
        ),
        Clan(
            id = "865a8a19-9f29-48c2-81dd-109f5cf28873",
            nom = "Cafferen of Fawnton",
            origen = "Papeete",
            idTerritori = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            lema = "Por la gloria de mi madre",
            escut = "https://picsum.photos/id/373/200/300?blur=1",
            anyDeFundacio = 689,
            historia = "- Está la cosa muy mar muy mar muy mar\n - A mí me lo va a decir que me he casao y estoy haciendo el viaje de novios solo",
            filosofia = Clan.Filosofia.PODER,
            lider = "2c1e7af1-d3a3-4e9d-b881-ecc9e06c1e19",
            membres = listOf(
                "2c1e7af1-d3a3-4e9d-b881-ecc9e06c1e19",
                "e55d37e0-ade2-414e-a415-9118e5013f01",
                "7e86ca89-4c35-4b92-9740-babf075925c8",
                "b70c85cb-2fc2-4c92-bc0a-e05cbba107d0"
            ),
            enemics = mutableListOf(
                "f93a0f83-a80f-4a75-9cde-4bc00b70ba98",
                "7d0a0220-ccd7-4b11-b9e6-daa6996a998d"
            ),
            aliats = mutableListOf(
                "906f6f77-f115-4b7e-b5c3-229e3a4cdeef"
            ),
            recursosEconomics = 1584751,
            tecnologiesAvancades = true,
            tradicions = listOf(
                Clan.Tradicio.MILITAR,
                Clan.Tradicio.FESTIVA
            ),
            idiomaPrincipal = "Arabic",
            religioPredominant = "Culte a Athena",
            festivitatsImportants = listOf(
                "Celebració de Dionysus de la Lluna"
            ),
            relacionsInternacionals = listOf(
                "Indonesia",
                "Comoros"
            ),
            reputacioGlobal = 93,
            influenciaPolitica = 39,
            capacitatMilitar = 76,
            nivellTecnologic = 94,
            estabilitatEconomica = 36,
            desenvolupamentCultural = 49,
            benestarGeneral = 42,
            habilitatDiplomatica = 45
        ),
        Clan(
            id = "4ea8f647-19c0-463a-9394-95da75f1a60a",
            nom = "Durwell",
            origen = "San Marino",
            idTerritori = "5a572158-6d99-4ec7-8f05-6806605cddfc",
            lema = "Apiticaaaan, apiticandemorenau",
            escut = "https://picsum.photos/id/267/200/300?blur=1",
            anyDeFundacio = 899,
            historia = "- Papár papár llévame al circo!\n - Noorl! El que quiera verte que venga a la casa",
            filosofia = Clan.Filosofia.LLIBERTAT,
            lider = "e199842d-f7ae-4af5-a994-0c342fc6b317",
            membres = listOf(
                "e199842d-f7ae-4af5-a994-0c342fc6b317",
                "d69e25e8-c8af-4614-82a5-be293521e846",
                "ccfc51ab-4be7-40c6-807d-27c9043639c2",
                "7a8fbfee-ef58-4e3e-99fd-8240527b9128",
                "ee62f6f0-28d1-406c-905a-03d6a3460c0a"
            ),
            enemics = mutableListOf(
                "832a77a4-c824-4cfb-acf4-8e45c710b9b3"
            ),
            aliats = mutableListOf(
                "5cdf23c9-2beb-417a-b7e6-974e586d0ad9",
                "21e18a72-0dc4-40ed-b0b5-f8ce6a7af5c9"
            ),
            recursosEconomics = 1683984,
            tecnologiesAvancades = true,
            tradicions = emptyList(),
            idiomaPrincipal = "Kazakh",
            religioPredominant = "Culte a Apollo",
            festivitatsImportants = listOf(
                "Festa de Athena de la collita"
            ),
            relacionsInternacionals = listOf(
                "Chad"
            ),
            reputacioGlobal = 4,
            influenciaPolitica = 52,
            capacitatMilitar = 39,
            nivellTecnologic = 65,
            estabilitatEconomica = 52,
            desenvolupamentCultural = 29,
            benestarGeneral = 38,
            habilitatDiplomatica = 66
        ),
        Clan(
            id = "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd",
            nom = "Stane of Driftwood Hall",
            origen = "Kyiv",
            idTerritori = "293fff4b-b5e4-41aa-87f8-dda36724427f",
            lema = "¡Hasta luego Luca!",
            escut = "https://picsum.photos/id/982/200/300?blur=1",
            anyDeFundacio = 576,
            historia = "- Está la cosa muy mar muy mar muy mar\n - A mí me lo va a decir que me he casao y estoy haciendo el viaje de novios solo",
            filosofia = Clan.Filosofia.PODER,
            lider = "de371cd6-336b-41f3-a138-0007da0bea54",
            membres = listOf(
                "de371cd6-336b-41f3-a138-0007da0bea54",
                "c8070f9b-c2b8-4bf8-955a-037050c959dc",
                "8a9c1d4e-b79c-425e-a929-5dd01fce7730"
            ),
            enemics = mutableListOf(
                "267a188c-1fbb-4ebe-b3f8-11316568245d"
            ),
            aliats = mutableListOf(
                "c5405eb0-0421-4812-8a31-430943361cea"
            ),
            recursosEconomics = 867217,
            tecnologiesAvancades = false,
            tradicions = listOf(
                Clan.Tradicio.RELIGIOSA,
                Clan.Tradicio.FESTIVA
            ),
            idiomaPrincipal = "Portuguese",
            religioPredominant = "Culte a Demeter",
            festivitatsImportants = listOf(
                "Ritual de Apollo de la llum",
                "Jocs de Athena de la Lluna",
                "Ritual de Dionysus de la victòria",
                "Ritual de Aphrodite del Sol"
            ),
            relacionsInternacionals = listOf(
                "Myanmar",
                "Djibouti",
                "Comoros"
            ),
            reputacioGlobal = 78,
            influenciaPolitica = 75,
            capacitatMilitar = 90,
            nivellTecnologic = 80,
            estabilitatEconomica = 49,
            desenvolupamentCultural = 77,
            benestarGeneral = 50,
            habilitatDiplomatica = 90
        ),
        Clan(
            id = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            nom = "Erenford",
            origen = "Seoul",
            idTerritori = "293fff4b-b5e4-41aa-87f8-dda36724427f",
            lema = "¡Reláhese usted!",
            escut = "https://picsum.photos/id/861/200/300?blur=1",
            anyDeFundacio = 750,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            filosofia = Clan.Filosofia.PODER,
            lider = "9d71ed24-5f5d-46da-afe1-4f06e8c48cb5",
            membres = listOf(
                "9d71ed24-5f5d-46da-afe1-4f06e8c48cb5",
                "b88d30c8-52b7-44dd-adb6-779ee08bce09",
                "77c9d271-d977-45c9-8e20-caa5223e52f6",
                "45809105-dcab-4ff4-9b4e-e1c4c89af726",
                "3ac3b417-17d3-4e15-8f8e-1bdb117e1e4f",
                "b37fd392-2987-4894-a08c-77e9e31becd4",
                "3810c391-7c93-402f-a422-ee52152198b9",
                "b980a360-bf2c-433e-9f78-4476e4f8861e"
            ),
            enemics = mutableListOf(
                "906f6f77-f115-4b7e-b5c3-229e3a4cdeef"
            ),
            aliats = mutableListOf(
                "9282cdca-75a3-4742-b237-201b204ac24f",
                "f93a0f83-a80f-4a75-9cde-4bc00b70ba98"
            ),
            recursosEconomics = 1875633,
            tecnologiesAvancades = true,
            tradicions = emptyList(),
            idiomaPrincipal = "Hindi",
            religioPredominant = "Culte a Aphrodite",
            festivitatsImportants = listOf(
                "Celebració de Zeus de la llum",
                "Celebració de Hephaestus del Sol",
                "Celebració de Hestia de la victòria"
            ),
            relacionsInternacionals = listOf(
                "Nauru",
                "Kiribati",
                "United Arab Emirates",
                "Bosnia and Herzegovina"
            ),
            reputacioGlobal = 3,
            influenciaPolitica = 65,
            capacitatMilitar = 45,
            nivellTecnologic = 99,
            estabilitatEconomica = 90,
            desenvolupamentCultural = 49,
            benestarGeneral = 28,
            habilitatDiplomatica = 0
        ),
        Clan(
            id = "906f6f77-f115-4b7e-b5c3-229e3a4cdeef",
            nom = "Rosby of Rosby",
            origen = "Skopje",
            idTerritori = "c36b5009-8179-4a37-9b6b-05202989ce92",
            lema = "¡Al ataqueer!",
            escut = "https://picsum.photos/id/714/200/300?blur=1",
            anyDeFundacio = 1101,
            historia = "- Papár papár llévame al circo!\n - Noorl! El que quiera verte que venga a la casa",
            filosofia = Clan.Filosofia.PODER,
            lider = "acbae571-e7d5-413a-9982-9a717b03559c",
            membres = listOf(
                "acbae571-e7d5-413a-9982-9a717b03559c",
                "26a228f8-c589-4526-ae10-cb6dc4e1e9ae"
            ),
            enemics = mutableListOf(
                "f28d3b12-03ce-4055-ae19-3bd151602794"
            ),
            aliats = mutableListOf(
                "f8a04957-21ba-4d74-a80e-d85bc68b0b77"
            ),
            recursosEconomics = 1078187,
            tecnologiesAvancades = false,
            tradicions = listOf(
                Clan.Tradicio.SOCIAL
            ),
            idiomaPrincipal = "Zulu",
            religioPredominant = "Culte a Demeter",
            festivitatsImportants = listOf(
                "Festa de Hades del Sol",
                "Festa de Ares de la saviesa",
                "Jocs de Ares de la llum"
            ),
            relacionsInternacionals = listOf(
                "Algeria",
                "Gabon"
            ),
            reputacioGlobal = 13,
            influenciaPolitica = 94,
            capacitatMilitar = 9,
            nivellTecnologic = 34,
            estabilitatEconomica = 10,
            desenvolupamentCultural = 21,
            benestarGeneral = 31,
            habilitatDiplomatica = 84
        ),
        Clan(
            id = "5cdf23c9-2beb-417a-b7e6-974e586d0ad9",
            nom = "Torrent of Littlesister",
            origen = "Ljubljana",
            idTerritori = "c36b5009-8179-4a37-9b6b-05202989ce92",
            lema = "¡Reláhese usted!",
            escut = "https://picsum.photos/id/387/200/300?blur=1",
            anyDeFundacio = 883,
            historia = "- Papár papár llévame al circo!\n - Noorl! El que quiera verte que venga a la casa",
            filosofia = Clan.Filosofia.COMPASSIO,
            lider = "3e2d4744-b06a-444b-b92b-2a842997265c",
            membres = listOf(
                "3e2d4744-b06a-444b-b92b-2a842997265c",
                "0ccbd0c5-7878-4fa7-a69e-4de827c94e59",
                "0882c000-dafd-4c35-b634-332fc158e1ce"
            ),
            enemics = mutableListOf(
                "9282cdca-75a3-4742-b237-201b204ac24f",
                "267a188c-1fbb-4ebe-b3f8-11316568245d"
            ),
            aliats = mutableListOf(
                "293bba0a-ef9b-49d4-ba62-d915108d24e3"
            ),
            recursosEconomics = 1372907,
            tecnologiesAvancades = false,
            tradicions = emptyList(),
            idiomaPrincipal = "French",
            religioPredominant = "Culte a Demeter",
            festivitatsImportants = listOf(
                "Celebració de Demeter de la saviesa"
            ),
            relacionsInternacionals = listOf(
                "Slovakia",
                "Senegal",
                "Malaysia",
                "Sao Tome and Principe"
            ),
            reputacioGlobal = 6,
            influenciaPolitica = 98,
            capacitatMilitar = 86,
            nivellTecnologic = 90,
            estabilitatEconomica = 65,
            desenvolupamentCultural = 100,
            benestarGeneral = 31,
            habilitatDiplomatica = 88
        ),
        Clan(
            id = "1805a80b-d827-4817-9d32-b7058825668b",
            nom = "Weaver",
            origen = "Brasilia",
            idTerritori = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            lema = "Apiticaaaan, apiticandemorenau",
            escut = "https://picsum.photos/id/452/200/300?blur=1",
            anyDeFundacio = 1011,
            historia = "Nació un niño tan feo tan feo que la madre en vez de darle el pecho le daba la espalda",
            filosofia = Clan.Filosofia.SAVIESA,
            lider = "2a0807ec-fe1c-448e-a317-d4be9a52034b",
            membres = listOf(
                "2a0807ec-fe1c-448e-a317-d4be9a52034b",
                "2ce58548-8193-41eb-bdb1-30effd31d93f",
                "918d9084-a81c-4711-882e-3980bd39c796",
                "6d6953ac-2562-4caa-9de5-6339fa7b38e7"
            ),
            enemics = mutableListOf(
                "f93a0f83-a80f-4a75-9cde-4bc00b70ba98"
            ),
            aliats = mutableListOf(
                "832a77a4-c824-4cfb-acf4-8e45c710b9b3"
            ),
            recursosEconomics = 1626623,
            tecnologiesAvancades = true,
            tradicions = listOf(
                Clan.Tradicio.MILITAR
            ),
            idiomaPrincipal = "Tagalog",
            religioPredominant = "Culte a Apollo",
            festivitatsImportants = listOf(
                "Ritual de Hera de la Lluna",
                "Ritual de Zeus del Sol",
                "Festival de Apollo del Sol"
            ),
            relacionsInternacionals = listOf(
                "North Macedonia",
                "Benin",
                "Trinidad and Tobago"
            ),
            reputacioGlobal = 71,
            influenciaPolitica = 61,
            capacitatMilitar = 85,
            nivellTecnologic = 99,
            estabilitatEconomica = 99,
            desenvolupamentCultural = 64,
            benestarGeneral = 60,
            habilitatDiplomatica = 81
        ),
        Clan(
            id = "73248009-2372-4973-b50b-6f6c87eb0dcf",
            nom = "Marbrand of Ashemark",
            origen = "Tunis",
            idTerritori = "2c3a5730-d238-4007-8aa8-e3f98dba8027",
            lema = "Físicamente, moralmente, diplomáticamente",
            escut = "https://picsum.photos/id/831/200/300?blur=1",
            anyDeFundacio = 1120,
            historia = "- Papár papár llévame al circo!\n - Noorl! El que quiera verte que venga a la casa",
            filosofia = Clan.Filosofia.LLEIALTAT,
            lider = "14b44001-e5a3-43e3-989a-18168cf74f88",
            membres = listOf(
                "14b44001-e5a3-43e3-989a-18168cf74f88",
                "1409159b-1cce-4c86-a7fb-b1886465cb13",
                "46f71552-e7ec-4e3c-826b-15aecb43a37f",
                "362adbac-e0c8-44d1-b805-391fc0fc4ab9",
                "04447499-784d-43f7-9e07-474380cd41be"
            ),
            enemics = mutableListOf(
                "f28d3b12-03ce-4055-ae19-3bd151602794"
            ),
            aliats = mutableListOf(
                "7d0a0220-ccd7-4b11-b9e6-daa6996a998d"
            ),
            recursosEconomics = 1935421,
            tecnologiesAvancades = false,
            tradicions = listOf(
                Clan.Tradicio.SOCIAL
            ),
            idiomaPrincipal = "Dutch",
            religioPredominant = "Culte a Athena",
            festivitatsImportants = listOf(
                "Ritual de Apollo de la victòria",
                "Festa de Dionysus de la collita",
                "Ritual de Athena del Sol",
                "Jocs de Hestia de la victòria"
            ),
            relacionsInternacionals = listOf(
                "Egypt",
                "Slovenia"
            ),
            reputacioGlobal = 74,
            influenciaPolitica = 84,
            capacitatMilitar = 81,
            nivellTecnologic = 56,
            estabilitatEconomica = 49,
            desenvolupamentCultural = 37,
            benestarGeneral = 92,
            habilitatDiplomatica = 16
        )
    )
}