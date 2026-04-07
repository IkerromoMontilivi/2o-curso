package cat.montilivi.dades.impl
import cat.montilivi.dades.interficies.IDaoDeGuerrer
import cat.montilivi.model.ColorDescomposat
import cat.montilivi.model.Guerrer

class ImplDaoDeGuerrerEnMemoria: IDaoDeGuerrer {


//region Generem les dades a mà per incompatibilitat de la biblioteca dataFaker amb el SDK d'Android
    //region Generació de manera manual
//    private val MASCULI = "Masculí"
//    private val FEMENI = "Femení"
//

//    private val Noms = listOf(
//        Pair("Metralleta",FEMENI),
//        Pair("Ullal",MASCULI),
//        Pair("Urpa",FEMENI),
//        Pair("Espasa",FEMENI),
//        Pair("Invasor",MASCULI),
//        Pair("Foc",MASCULI),
//        Pair("Terretrèmol",MASCULI),
//        Pair("Cigala",FEMENI),
//        Pair("Canó",MASCULI),
//        Pair("Assasí",MASCULI),
//        Pair("Bèstia",FEMENI),
//        Pair("Pandèmia",FEMENI),
//        Pair("Escurçò",MASCULI),
//        Pair("Tigre",MASCULI),
//        Pair("Rei",MASCULI),
//        Pair("Reina",FEMENI),
//    )
//
//
//    private val Adjectius = listOf(
//        Pair("Terrorific","Terrorífica"),
//        Pair("Magnífic","Magnífica"),
//        Pair("Ferotge", "Ferotge"),
//        Pair("Insaciable","Insaciable"),
//        Pair("Negre","Negra"),
//        Pair("Letal", "Letal"),
//        Pair("Estelar","Estelar"),
//        Pair("Mortal","Mortal"),
//        Pair("Platejat", "Platejada"),
//        Pair("Incansable","Incansable"),
//        Pair("Apocalíptic","Apocalíptica"),
//        Pair("Boig", "Boja"),
//    )
//
//    private fun CreaGuerrer2 (num:Int): Guerrer
//    {
//        val posNoms = Random.nextInt(0, Noms.size)
//        val posAdjectius = Random.nextInt(0, Adjectius.size)
//        var nom = Noms[posNoms].first + " "
//        if (Noms[posNoms].second == MASCULI)
//            nom += Adjectius[posAdjectius].first
//        else
//            nom += Adjectius[posAdjectius].second
//
//        return Guerrer(
//            id = num.toString(),
//            nom = nom,
//            foto = "https://loremflickr.com/300/300/warrior?lock=$num",
//            color = ColorDescomposat(Random.nextInt(256), Random.nextInt(256), Random.nextInt(256), 0xFF),
//            forsa = Random.nextInt(100),
//            resistencia = Random.nextInt(100),
//            atac = Random.nextInt(100),
//            defensa = Random.nextInt(100),
//            teAlias = false,
//            alias = "",
//            clanId = "",
//            motivacio = "",
//            historia = "",
//            enMissio = Random.nextBoolean(),
//            vida = Random.nextInt(100),
//            agilitat = Random.nextInt(100),
//            experiencia = Random.nextInt(100),
//            reputacio = Random.nextInt(100),
//            habilitatsEspecials = listOf<String>(),
//            debilitats = listOf<String>(),
//            armes = listOf<String>(),
//            rangMilitar = Random.nextInt(0, Guerrer.Rang.entries.size).let { Guerrer.Rang.entries[it] },
//            historialBatalles = listOf<String>(),
//            objectiusPersonals = listOf<String>(),
//        )
//    }
    //endregion

    //region Generació amb Faker
//    val faker  = Faker()
//    private fun CreaGuerrer (amplada:Int = 300, alsada:Int = 200, desenfoc:Int = 1, blancINegre: Boolean=false, idClan:String = ""): Guerrer
//    {
//        val idKotlin = UUID.randomUUID().toString()
//        val aliasGuerrer = when (Random.nextInt(0,4)) {
//            0 -> faker.ancient().hero() + "de" + faker.address().cityName()
//            1 -> faker.ancient().god() + " " + faker.animal().name()
//            2 -> faker.ancient().primordial() + " " + faker.book().title()
//            else -> faker.ancient().titan() + " " + faker.color().name()
//        }
//        val nomGuerrer = faker.starWars().character()
//        val teAlias = faker.bool().bool()
//
//        //val idGenerat = faker.unique().fetchFromYaml("")
//        return Guerrer(
//            id = idKotlin,
//            nom = nomGuerrer,
//            foto = "https://picsum.photos/id/${Random.nextInt(1,1000)}/$alsada/$amplada?blur=$desenfoc" + if(blancINegre) "&grayscale" else "",
//            color = ColorDescomposat(Random.nextInt(256),Random.nextInt(256),Random.nextInt(256),0xFF),
//            forsa =faker.number().numberBetween(0, 101),
//            resistencia=faker.number().numberBetween(0, 101),
//            atac = faker.number().numberBetween(0, 101),
//            defensa = faker.number().numberBetween(0, 101),
//            teAlias = teAlias,
//            alias = if(teAlias) aliasGuerrer else "",
//            idClan = idClan,
//            motivacio = faker.starWars().quotes(),
//            historia = generaHistoriaGuerrer(faker, nomGuerrer),
//            enMissio = Random.nextBoolean(),
//            vida = Random.nextInt(100),
//            agilitat = Random.nextInt(100),
//            experiencia = Random.nextInt(100),
//            reputacio = Random.nextInt(100),
//            habilitatsEspecials = generaHabilitatsEspecials(faker),
//            debilitats = generaDebilitats(faker),
//            equipament = generaEquipament(faker),
//            rangMilitar = Random.nextInt(0, Guerrer.Rang.entries.size).let { Guerrer.Rang.entries[it] },
//            historialBatalles = generaHistorialDeBatalles(faker),
//                )
//            }
//    private fun generaHistorialDeBatalles(faker: Faker): List<String> {
//        val llistaDeBatalles = mutableListOf<String>()
//        val tipus = listOf("Batalla", "Setge", "Enfrontament", "Conflicte", "Campanya", "lluita", "Escaramussa", "Conquesta", "Assalt", "Emboscada", "Invasió", "Defensa", "Ofensiva")
//        (0..faker.number().numberBetween(0, 10)).forEach {
//            llistaDeBatalles.add(tipus[Random.nextInt(0, tipus.size)] +
//                    " de " + faker.address().cityName())
//        }
//        return llistaDeBatalles.toList()
//    }
//    private fun generaEquipament(faker: Faker): List<Guerrer.Equipament> {
//        val llistaEquipament = mutableListOf<Guerrer.Equipament>()
//        Guerrer.Equipament.entries.forEach { equipament ->
//            if (faker.number().numberBetween(0, 4) == 0) {
//                llistaEquipament.add(equipament)
//            }
//        }
//        return llistaEquipament.toList()
//    }
//    private fun generaDebilitats(faker: Faker): List<String> {
//        val debilitats = mutableListOf<String>()
//        (0..faker.number().numberBetween(0, 4)).forEach {
//            debilitats.add(faker.disease().anyDisease())
//        }
//        return debilitats.toList()
//    }
//    private fun generaHabilitatsEspecials(faker: Faker): List<Guerrer.Habilitat> {
//        val habilitatsPossibles = mutableListOf<Guerrer.Habilitat>()
//        Guerrer.Habilitat.entries.forEach { habilitat ->
//            if (faker.number().numberBetween(0, 4) == 0) {
//                habilitatsPossibles.add(habilitat)
//            }
//        }
//        return habilitatsPossibles.toList()
//    }
//    private fun generaHistoriaGuerrer(faker: Faker, nomGuerrer: String): String {
//        val alias = faker.superhero().name()
//        val ciutat = faker.address().cityName()
//        val deu =  faker.ancient().god()
//        val arma = faker.options().option("espasa de foc", "destral èpica", "arc celestial")
//        val enemic = faker.ancient().titan()
//        val esdeveniment = faker.options().option("la Batalla dels Cels", "el Setge de Ferro", "la Guerra Ancestral")
//
//        return String.format(
//            "%s, conegut pel nom de '%s', va emergir de les profunditats de %s. " +
//                    "Beneït per %s i armat amb una %s que mai no falla, el seu destí es va forjar durant %s. " +
//                    "Enfrontant-se al terrible %s, el guerrer va demostrar un coratge sense limits. " +
//                    "Les seves gestes són cantades pels bards en totes les tavernes del regne, " +
//                    "i el seu nom encara fa tremolar els enemics de la llibertat. " +
//                    "La seva llegenda és eterna com les estrelles que il·luminen la nit.",
//            nomGuerrer, alias, ciutat, deu, arma, esdeveniment, enemic
//        ) + faker.lorem().paragraph(3) + faker.witcher().quote()
//    }
////endregion
//    private val dades:MutableList<Guerrer> = generaGuerrers()
//
//
//    private fun generaGuerrers(): MutableList<Guerrer> {
//        val daoClans = factoryDaoDeClan.creaDao(factoryDaoDeClan.Origen.MEMORIA)
//        val clans = daoClans.obtenTots()
//        val guerrers =  (1..100).toList().map{ CreaGuerrer() }.toMutableList()
//        for (index in guerrers.indices) {
//            val indexClan  = Random.nextInt(0, clans.size)
//            guerrers[index] = guerrers[index].copy(idClan = clans[indexClan].id)
//
//            daoClans.actualitza(clans[indexClan].copy(
//                lider = if (clans[indexClan].lider == "") guerrers[index].id else clans[indexClan].lider,
//                membres = clans[indexClan].membres + guerrers[index].id
//            ))
//        }
//        return guerrers
//    }
//endregion

    override fun insereix(guerrer: Guerrer): Boolean {
        if (dades.any{ it.id == guerrer.id})
            return false
        dades + guerrer
        return true
    }

    override fun actualitza(guerrer: Guerrer): Boolean {
        val pos = dades.indexOfFirst { it.id == guerrer.id }
        if (pos < 0)
            return false
        dades[pos] = guerrer
        return true
    }

    override fun elimina(id: String): Boolean {
        val pos = dades.indexOfFirst { it.id == id }
        if (pos < 0)
            return false
        dades.removeAt(pos)
        return true
    }

    override fun obtenPerId(id: String): Guerrer? {
        return dades.firstOrNull { it.id == id }
    }

    override fun obtenTots(): List<Guerrer> {
        return dades.toList()
    }

    private val dades = mutableListOf(
        Guerrer(
            id = "e199842d-f7ae-4af5-a994-0c342fc6b317",
            nom = "Ahsoka Tano",
            teAlias = true,
            alias = "Chaos Mother Night",
            idClan = "4ea8f647-19c0-463a-9394-95da75f1a60a",
            foto = "https://picsum.photos/id/852/200/300?blur=1",
            color = ColorDescomposat(vermell = 122, verd = 87, blau = 232, transparencia = 255),
            motivacio = "Ches ko ba tuta creesta crenko ya kolska! (This is something I've been looking forward to for a long time.)",
            historia = "Ahsoka Tano, conegut pel nom de 'Dark Havok', va emergir de les profunditats de Glyndahaven. Beneït per Poseidon i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Hyperion, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Sed quo suscipit nobis neque. Minus adipisci veniam dolore ad est aspernatur sint. Vitae beatae ad repellendus adipisci facilis possimus. Dolores aspernatur magni ex quam delectus suscipit.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = false,
            forsa = 85,
            resistencia = 73,
            atac = 89,
            defensa = 59,
            vida = 83,
            agilitat = 38,
            experiencia = 55,
            reputacio = 91,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.POCIO_CURACIO
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "ovarian tumour",
                "colour blindness",
                "bronchiectasis"
            ),
            historialBatalles = listOf(
                "Invasió de Carlosside",
                "Emboscada de West Tanafort",
                "lluita de Lake Bentonstad",
                "Invasió de South Shinshire",
                "Conflicte de North Ebonie",
                "Invasió de West Lady",
                "Escaramussa de Lake Tomi"
            )
        ),
        Guerrer(
            id = "cb1c30b3-46d7-4a88-8563-e9e5a3aee422",
            nom = "Darth Maul",
            teAlias = true,
            alias = "Eurynome lime",
            idClan = "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
            foto = "https://picsum.photos/id/439/200/300?blur=1",
            color = ColorDescomposat(vermell = 207, verd = 172, blau = 214, transparencia = 255),
            motivacio = "The senate will decide your fate.",
            historia = "Darth Maul, conegut pel nom de 'Garbage Woman', va emergir de les profunditats de Port Waltontown. Beneït per Hades i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Aura, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Sapiente delectus quo architecto recusandae pariatur numquam repudiandae. Veniam quasi dolorem sint esse voluptatum. Doloremque asperiores nisi deserunt iusto atque fuga.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 94,
            resistencia = 42,
            atac = 4,
            defensa = 87,
            vida = 89,
            agilitat = 84,
            experiencia = 94,
            reputacio = 71,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.POCIO_CURACIO
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "urticaria",
                "obstruction of larynx",
                "asphyxia of the newborn"
            ),
            historialBatalles = listOf(
                "lluita de Port Marcellus",
                "Conflicte de Erdmanton",
                "Batalla de Port Raina",
                "Enfrontament de West Otha",
                "Escaramussa de Larkinchester",
                "Ofensiva de Lake Randell",
                "Emboscada de Dariastad",
                "Batalla de Port Elanor",
                "Ofensiva de Cristopherland",
                "Setge de Port Gertieland"
            )
        ),
        Guerrer(
            id = "9d71ed24-5f5d-46da-afe1-4f06e8c48cb5",
            nom = "Rune Haako",
            teAlias = true,
            alias = "Epimetheus tan",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/19/200/300?blur=1",
            color = ColorDescomposat(vermell = 165, verd = 85, blau = 2, transparencia = 255),
            motivacio = "Twice the pride, double the fall.",
            historia = "Rune Haako, conegut pel nom de 'Mr Feral', va emergir de les profunditats de North Teena. Beneït per Hera i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Hyperion, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Aspernatur odit temporibus quia aperiam quis et earum. Recusandae enim ut id reprehenderit necessitatibus ea. Blanditiis modi cupiditate illo iusto impedit illum. Adipisci earum aperiam velit.Oh year... the Elder Blood can be fiery",
            enMissio = true,
            forsa = 99,
            resistencia = 97,
            atac = 0,
            defensa = 41,
            vida = 14,
            agilitat = 67,
            experiencia = 97,
            reputacio = 78,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "amniotic fluid embolism",
                "typhoid",
                "heterotropia"
            ),
            historialBatalles = listOf(
                "Campanya de Goldnershire",
                "Batalla de Port Cherryl",
                "Conflicte de Doyleberg",
                "Emboscada de South Fatimaport",
                "Conquesta de North Devon",
                "Conflicte de Port Gwendaburgh",
                "Ofensiva de North Armand",
                "lluita de Port Norbertoberg",
                "Campanya de Port Gearldine",
                "Campanya de Hesselland"
            )
        ),
        Guerrer(
            id = "f1a2b949-23f1-4d1e-9ddb-466b4f468099",
            nom = "Padme Amidala",
            teAlias = true,
            alias = "Poseidon shark",
            idClan = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            foto = "https://picsum.photos/id/265/200/300?blur=1",
            color = ColorDescomposat(vermell = 191, verd = 199, blau = 101, transparencia = 255),
            motivacio = "Yipe! How wude!",
            historia = "Padme Amidala, conegut pel nom de 'Cyborg Molten Man Machine', va emergir de les profunditats de Port Alfonzo. Beneït per Apollo i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Metis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Modi voluptates possimus aut id. Minus vero similique vel rerum voluptatem iure consectetur. Exercitationem possimus at pariatur laborum.Damn, Eskel... you got an hourglass figure",
            enMissio = true,
            forsa = 87,
            resistencia = 85,
            atac = 71,
            defensa = 37,
            vida = 61,
            agilitat = 37,
            experiencia = 81,
            reputacio = 40,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "eczema",
                "perianorecrtal abscess",
                "corpora luteum cyst"
            ),
            historialBatalles = listOf(
                "Enfrontament de South Albertaland",
                "Escaramussa de Fredaland",
                "Setge de East Beatriceside",
                "Conquesta de Oberbrunnerfurt",
                "Assalt de West Marylandshire",
                "lluita de Christianside"
            )
        ),
        Guerrer(
            id = "de371cd6-336b-41f3-a138-0007da0bea54",
            nom = "Grand Moff Tarkin",
            teAlias = false,
            alias = "",
            idClan = "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd",
            foto = "https://picsum.photos/id/261/200/300?blur=1",
            color = ColorDescomposat(vermell = 133, verd = 36, blau = 11, transparencia = 255),
            motivacio = "Careful, Ren, that your personal interests not interfere with orders from Leader Snoke.",
            historia = "Grand Moff Tarkin, conegut pel nom de 'Supah Sif Skull', va emergir de les profunditats de Tonastad. Beneït per Aphrodite i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Tethys, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Voluptates esse non consequatur commodi. Inventore minus explicabo fugit quidem eveniet officia. Nihil asperiores iusto porro cumque nobis ipsum temporibus.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = true,
            forsa = 22,
            resistencia = 83,
            atac = 32,
            defensa = 57,
            vida = 7,
            agilitat = 56,
            experiencia = 85,
            reputacio = 44,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "concussion of brain",
                "nutritional iron deficiency anemia",
                "brain abscess"
            ),
            historialBatalles = listOf(
                "Escaramussa de North Eleni",
                "Assalt de Greenview",
                "Emboscada de New Maryland",
                "Escaramussa de Hungmouth",
                "Campanya de Delview",
                "Assalt de Veummouth",
                "Defensa de Marvinshire"
            )
        ),
        Guerrer(
            id = "c8070f9b-c2b8-4bf8-955a-037050c959dc",
            nom = "Qui-Gon Jinn",
            teAlias = true,
            alias = "Astraeus red",
            idClan = "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd",
            foto = "https://picsum.photos/id/912/200/300?blur=1",
            color = ColorDescomposat(vermell = 211, verd = 233, blau = 189, transparencia = 255),
            motivacio = "Twice the pride, double the fall.",
            historia = "Qui-Gon Jinn, conegut pel nom de 'Supah Juggernaut', va emergir de les profunditats de Batzchester. Beneït per Poseidon i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Metis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Maiores soluta et dolor fugiat ad. Sapiente inventore odit doloremque exercitationem. Quaerat id commodi amet vel. Perferendis nulla quam. Debitis dicta nulla alias excepturi dignissimos nihil.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = false,
            forsa = 100,
            resistencia = 31,
            atac = 58,
            defensa = 26,
            vida = 5,
            agilitat = 48,
            experiencia = 49,
            reputacio = 98,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "viral myocarditis"
            ),
            historialBatalles = listOf(
                "Enfrontament de Lunaview",
                "lluita de Larkinburgh",
                "Conquesta de Port Ngoc",
                "Assalt de Volkmanfort",
                "Defensa de Whiteport",
                "Setge de Lorrihaven",
                "Escaramussa de Marquardtshire",
                "Conquesta de Lake Ayesha"
            )
        ),
        Guerrer(
            id = "4d09e6f6-b563-4db8-b63d-4f7a40babc44",
            nom = "Sabine Wren",
            teAlias = true,
            alias = "OdysseusdeAngelofort",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/239/200/300?blur=1",
            color = ColorDescomposat(vermell = 3, verd = 2, blau = 179, transparencia = 255),
            motivacio = "Chosky nowy u chusu. (I'm lucky I found you first.)",
            historia = "Sabine Wren, conegut pel nom de 'Quantum', va emergir de les profunditats de South Maurice. Beneït per Hephaestus i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Rhea, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Sit est iste magnam excepturi libero praesentium. Vero explicabo quasi. Inventore odio doloremque natus fuga vero ut.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 80,
            resistencia = 89,
            atac = 12,
            defensa = 30,
            vida = 21,
            agilitat = 26,
            experiencia = 58,
            reputacio = 34,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.VIGILANCIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "herpes simplex",
                "labyrinthitis",
                "pyogenic ostcomyclitis",
                "heterotropia"
            ),
            historialBatalles = listOf(
                "Invasió de Gutmannport",
                "Invasió de Heathcoteshire",
                "Assalt de Lake Rayton",
                "Escaramussa de Dulcieport"
            )
        ),
        Guerrer(
            id = "cc64875e-631b-400f-a99e-c16adede0f7f",
            nom = "Jyn Erso",
            teAlias = false,
            alias = "",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/874/200/300?blur=1",
            color = ColorDescomposat(vermell = 28, verd = 204, blau = 69, transparencia = 255),
            motivacio = "Twice the pride, double the fall.",
            historia = "Jyn Erso, conegut pel nom de 'Absorbing XI', va emergir de les profunditats de East Melland. Beneït per Hades i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Tethys, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Modi officia illo quas porro. Voluptatem exercitationem adipisci possimus maxime. Eveniet consectetur ipsum rerum.No Lollygagin'!",
            enMissio = false,
            forsa = 60,
            resistencia = 99,
            atac = 42,
            defensa = 72,
            vida = 68,
            agilitat = 29,
            experiencia = 20,
            reputacio = 37,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CAVALL
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "hypertension"
            ),
            historialBatalles = listOf(
                "Escaramussa de Hahnberg",
                "Conflicte de Daronview",
                "Setge de Krisborough",
                "Ofensiva de North Rebbeca",
                "Ofensiva de East Beckishire",
                "Setge de New Bebechester",
                "Campanya de McLaughlinton",
                "Conquesta de Port Timothy",
                "Conflicte de Carmelinahaven",
                "Assalt de Lake Teraborough"
            )
        ),
        Guerrer(
            id = "b33bbdd5-c2f8-481e-a423-d7be7bbf07bb",
            nom = "Rune Haako",
            teAlias = false,
            alias = "",
            idClan = "293bba0a-ef9b-49d4-ba62-d915108d24e3",
            foto = "https://picsum.photos/id/614/200/300?blur=1",
            color = ColorDescomposat(vermell = 202, verd = 2, blau = 14, transparencia = 255),
            motivacio = "Show me again, grandfather, and I will finish what you started.",
            historia = "Rune Haako, conegut pel nom de 'Illustrious Blade', va emergir de les profunditats de East Michiko. Beneït per Ares i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Rhea, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Rerum cum velit enim numquam optio. Commodi accusamus nostrum itaque quisquam. Aspernatur nobis voluptate pariatur laudantium doloremque neque minus. Dignissimos eum quisquam sequi exercitationem. Eius amet ad.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 2,
            resistencia = 79,
            atac = 68,
            defensa = 0,
            vida = 49,
            agilitat = 96,
            experiencia = 26,
            reputacio = 70,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "premature rupture of membrane",
                "acute pyelonephritis"
            ),
            historialBatalles = listOf(
                "Campanya de Lake Randal"
            )
        ),
        Guerrer(
            id = "3accf95a-2e13-4dec-a19a-ebb2a0e4c405",
            nom = "Ezra Bridger",
            teAlias = false,
            alias = "",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/584/200/300?blur=1",
            color = ColorDescomposat(vermell = 134, verd = 67, blau = 246, transparencia = 255),
            motivacio = "sloan dwa spasteega el was nwo yana da gooloo? (of an Imperial starship?)",
            historia = "Ezra Bridger, conegut pel nom de 'Mr Ra's Al Ghul', va emergir de les profunditats de Port Lee. Beneït per Hera i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Hyperion, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Nostrum repudiandae in ab cupiditate inventore. Laborum corrupti delectus. Ex id minus.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = true,
            forsa = 89,
            resistencia = 21,
            atac = 63,
            defensa = 72,
            vida = 45,
            agilitat = 40,
            experiencia = 81,
            reputacio = 11,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "hypothyroidism"
            ),
            historialBatalles = listOf(
                "Assalt de Brianshire",
                "Ofensiva de Johnsview"
            )
        ),
        Guerrer(
            id = "d69e25e8-c8af-4614-82a5-be293521e846",
            nom = "Borvo the Hutt",
            teAlias = false,
            alias = "",
            idClan = "4ea8f647-19c0-463a-9394-95da75f1a60a",
            foto = "https://picsum.photos/id/186/200/300?blur=1",
            color = ColorDescomposat(vermell = 18, verd = 33, blau = 53, transparencia = 255),
            motivacio = "I will start my operations here, and pull the rebels apart piece by piece. They'll be the architects of their own destruction.",
            historia = "Borvo the Hutt, conegut pel nom de 'The Thor', va emergir de les profunditats de Batzfort. Beneït per Hera i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Mnemosyne, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Ipsa magni itaque libero aperiam accusamus nemo dolores. Odio facilis explicabo voluptatem. Nobis sunt quos sed.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = false,
            forsa = 0,
            resistencia = 16,
            atac = 88,
            defensa = 61,
            vida = 71,
            agilitat = 88,
            experiencia = 29,
            reputacio = 55,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ESCUT
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "neonatal jaundice",
                "anesthesia",
                "neurasthenia",
                "cataract"
            ),
            historialBatalles = listOf(
                "Escaramussa de New Raymonchester",
                "Ofensiva de Bryonside",
                "Conflicte de Pacochaland",
                "Assalt de Port Frankie"
            )
        ),
        Guerrer(
            id = "1a1e2e0e-2bce-4beb-90d5-f45eb9d25dd6",
            nom = "Savage Opress",
            teAlias = false,
            alias = "",
            idClan = "293bba0a-ef9b-49d4-ba62-d915108d24e3",
            foto = "https://picsum.photos/id/94/200/300?blur=1",
            color = ColorDescomposat(vermell = 92, verd = 11, blau = 16, transparencia = 255),
            motivacio = "The garbage'll do",
            historia = "Savage Opress, conegut pel nom de 'Hobgoblin', va emergir de les profunditats de New Zoraidaside. Beneït per Zeus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Asteria, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Distinctio facere optio animi unde ea. Voluptatibus ut consequatur eaque maxime. Asperiores aperiam corrupti a aliquid. Quam nostrum cum quaerat.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 41,
            resistencia = 93,
            atac = 0,
            defensa = 16,
            vida = 79,
            agilitat = 81,
            experiencia = 67,
            reputacio = 61,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.POCIO_CURACIO
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "Parkinson's disease"
            ),
            historialBatalles = listOf(
                "Conflicte de Port Mirtafurt",
                "Defensa de North Hortensiahaven",
                "Assalt de Lake Dwaynefort",
                "Conflicte de Krisberg",
                "Ofensiva de West Agnes",
                "Conflicte de Toyshire",
                "Setge de Dorathyborough",
                "lluita de Kochmouth",
                "Conquesta de Port Kenyatta",
                "Setge de East Vickey"
            )
        ),
        Guerrer(
            id = "bd7061ff-1d1b-4498-9c4a-524f303c4496",
            nom = "Han Solo",
            teAlias = true,
            alias = "CaeneusdeCorkeryside",
            idClan = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            foto = "https://picsum.photos/id/867/200/300?blur=1",
            color = ColorDescomposat(vermell = 172, verd = 66, blau = 143, transparencia = 255),
            motivacio = "Suicide is not the Jedi way, master.",
            historia = "Han Solo, conegut pel nom de 'The Sasquatch II', va emergir de les profunditats de West Alvaro. Beneït per Athena i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Cronus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Delectus asperiores laboriosam iste laudantium nam. Perferendis vel asperiores inventore vitae accusantium quia. Quis voluptatum voluptatum. Numquam quidem maiores nobis perferendis. Sed corporis quis reiciendis eligendi officiis ex.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 11,
            resistencia = 81,
            atac = 58,
            defensa = 85,
            vida = 63,
            agilitat = 89,
            experiencia = 4,
            reputacio = 30,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "rectal polyp",
                "neurasthenia",
                "peritonitis"
            ),
            historialBatalles = listOf(
                "Assalt de Lake Larissa",
                "Assalt de Schultzland",
                "Setge de South Tiffani",
                "Emboscada de Port Naidafort",
                "Setge de East Stuart"
            )
        ),
        Guerrer(
            id = "8faef49f-1f0b-4cfc-b99a-55dbb1233fbc",
            nom = "Hera Syndulla",
            teAlias = true,
            alias = "Tartarus Fame Is the Spur",
            idClan = "9282cdca-75a3-4742-b237-201b204ac24f",
            foto = "https://picsum.photos/id/74/200/300?blur=1",
            color = ColorDescomposat(vermell = 147, verd = 210, blau = 130, transparencia = 255),
            motivacio = "Wars not make one great.",
            historia = "Hera Syndulla, conegut pel nom de 'Red Atlas Knight', va emergir de les profunditats de Shiraborough. Beneït per Artemis i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Selene, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Cum deserunt voluptate reiciendis repudiandae. Quod natus debitis. Fugit accusantium unde. Maiores doloremque laborum fugiat commodi sed quos voluptatum.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 48,
            resistencia = 70,
            atac = 69,
            defensa = 74,
            vida = 17,
            agilitat = 34,
            experiencia = 52,
            reputacio = 43,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "pregnancy-hypertension syndrome",
                "tetralogy of Fallot"
            ),
            historialBatalles = listOf(
                "Emboscada de South Missy",
                "Emboscada de Brittenyville",
                "Conflicte de New Tatyana",
                "lluita de Winstonbury",
                "Conquesta de New Claude",
                "Batalla de Port Kirk",
                "Setge de Mayerland"
            )
        ),
        Guerrer(
            id = "3e2d4744-b06a-444b-b92b-2a842997265c",
            nom = "Rose Tico",
            teAlias = false,
            alias = "",
            idClan = "5cdf23c9-2beb-417a-b7e6-974e586d0ad9",
            foto = "https://picsum.photos/id/961/200/300?blur=1",
            color = ColorDescomposat(vermell = 105, verd = 119, blau = 234, transparencia = 255),
            motivacio = "Not even the dark side can give you that power.",
            historia = "Rose Tico, conegut pel nom de 'Captain Kool-Aid Man', va emergir de les profunditats de West Catina. Beneït per Zeus i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Metis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Deleniti quasi amet magni vitae eius. Nemo incidunt tenetur. Tempora sed consequuntur nostrum laboriosam eius. Dignissimos maiores quisquam neque repellat saepe molestiae vitae.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = true,
            forsa = 47,
            resistencia = 97,
            atac = 47,
            defensa = 98,
            vida = 92,
            agilitat = 53,
            experiencia = 31,
            reputacio = 24,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "herpes zoster",
                "leukemia",
                "drug eruption"
            ),
            historialBatalles = listOf(
                "Setge de East Nichelle",
                "Defensa de Pfefferborough",
                "Campanya de Jakubowskitown",
                "Assalt de Lindsayhaven"
            )
        ),
        Guerrer(
            id = "b9565d79-5a6f-44f0-a36e-4d12450f7ef7",
            nom = "Qui-Gon Jinn",
            teAlias = false,
            alias = "",
            idClan = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            foto = "https://picsum.photos/id/523/200/300?blur=1",
            color = ColorDescomposat(vermell = 34, verd = 246, blau = 128, transparencia = 255),
            motivacio = "We have no choice, General Calrissian! Our cruisers can't repel firepower of that magnitude!",
            historia = "Qui-Gon Jinn, conegut pel nom de 'Captain Faora Fist', va emergir de les profunditats de Dibbertfurt. Beneït per Hestia i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Phoebe, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Reprehenderit quam tenetur at officiis perspiciatis. Officiis similique eligendi voluptates est omnis ipsa. Error doloribus iure placeat exercitationem consectetur. Numquam eaque magnam incidunt repudiandae ipsam.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = false,
            forsa = 69,
            resistencia = 17,
            atac = 4,
            defensa = 90,
            vida = 45,
            agilitat = 75,
            experiencia = 38,
            reputacio = 39,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "carcinoma of larynx",
                "mastoiditis",
                "nutritional iron deficiency anemia"
            ),
            historialBatalles = listOf(
                "lluita de Rennerville",
                "Ofensiva de Glennport",
                "Conquesta de West Essieberg",
                "Setge de Port Agustinmouth",
                "Emboscada de Lindgrenbury",
                "Setge de Beahanview",
                "Defensa de Royfort",
                "Escaramussa de Lake Josh"
            )
        ),
        Guerrer(
            id = "2a0807ec-fe1c-448e-a317-d4be9a52034b",
            nom = "Qui-Gon Jinn",
            teAlias = false,
            alias = "",
            idClan = "1805a80b-d827-4817-9d32-b7058825668b",
            foto = "https://picsum.photos/id/857/200/300?blur=1",
            color = ColorDescomposat(vermell = 88, verd = 174, blau = 159, transparencia = 255),
            motivacio = "Not even the dark side can give you that power.",
            historia = "Qui-Gon Jinn, conegut pel nom de 'Hawk', va emergir de les profunditats de Port Isiahburgh. Beneït per Zeus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Astraeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Reprehenderit quas explicabo. Suscipit non impedit magnam ipsam repudiandae. Rerum illum doloremque distinctio sequi alias aperiam.You get what you get and be happy with it",
            enMissio = true,
            forsa = 52,
            resistencia = 91,
            atac = 11,
            defensa = 46,
            vida = 76,
            agilitat = 66,
            experiencia = 15,
            reputacio = 7,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.MAGIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.CAVALL
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "anaphylactic purpura",
                "adenomyosis",
                "labyrinthitis"
            ),
            historialBatalles = listOf(
                "Escaramussa de Lynellville",
                "Conflicte de Lake Ronnyhaven",
                "Campanya de Chetchester",
                "Invasió de New Major",
                "Ofensiva de East Lino",
                "Emboscada de Masonberg",
                "Emboscada de Gerardport"
            )
        ),
        Guerrer(
            id = "eb89c21f-6211-4073-9f4b-11b480637957",
            nom = "Grand Admiral Thrawn",
            teAlias = false,
            alias = "",
            idClan = "293bba0a-ef9b-49d4-ba62-d915108d24e3",
            foto = "https://picsum.photos/id/139/200/300?blur=1",
            color = ColorDescomposat(vermell = 61, verd = 17, blau = 233, transparencia = 255),
            motivacio = "It's a trap!",
            historia = "Grand Admiral Thrawn, conegut pel nom de 'Agent Chamber Lord', va emergir de les profunditats de Krismouth. Beneït per Ares i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Asteria, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Fuga nostrum dignissimos vel harum eveniet. Veniam tenetur reiciendis consectetur assumenda. Mollitia perspiciatis possimus.You get what you get and be happy with it",
            enMissio = false,
            forsa = 77,
            resistencia = 99,
            atac = 51,
            defensa = 17,
            vida = 17,
            agilitat = 71,
            experiencia = 75,
            reputacio = 54,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "decubitus ulcer",
                "meningitis"
            ),
            historialBatalles = listOf(
                "Escaramussa de Giuseppinaborough",
                "Conflicte de Lake Yetta",
                "Ofensiva de Kautzerland",
                "Escaramussa de Terrilynbury",
                "Setge de Angelton",
                "Batalla de Luciusfurt",
                "Ofensiva de East Elliotland",
                "Conflicte de Danielton",
                "Conflicte de Bayerburgh"
            )
        ),
        Guerrer(
            id = "14b44001-e5a3-43e3-989a-18168cf74f88",
            nom = "Darth Caedus",
            teAlias = false,
            alias = "",
            idClan = "73248009-2372-4973-b50b-6f6c87eb0dcf",
            foto = "https://picsum.photos/id/362/200/300?blur=1",
            color = ColorDescomposat(vermell = 58, verd = 174, blau = 131, transparencia = 255),
            motivacio = "I suggest a new strategy, R2. Let the Wookiee win.",
            historia = "Darth Caedus, conegut pel nom de 'Nova Man', va emergir de les profunditats de Greenfelderhaven. Beneït per Demeter i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Theia, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Sed saepe debitis error. Hic voluptatem provident harum magni facere. Eaque quas incidunt. Hic iusto necessitatibus provident ipsam.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = false,
            forsa = 34,
            resistencia = 15,
            atac = 43,
            defensa = 89,
            vida = 77,
            agilitat = 0,
            experiencia = 4,
            reputacio = 19,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "ceruminal impaction",
                "heterotropia"
            ),
            historialBatalles = listOf(
                "Emboscada de Lake Matthewview",
                "Defensa de Muellertown",
                "Conquesta de Allanbury",
                "Batalla de West Shantaefort",
                "Setge de East Odell",
                "Assalt de New Truman"
            )
        ),
        Guerrer(
            id = "b321c89f-98d3-474c-a832-d07c7c7edba2",
            nom = "Sabine Wren",
            teAlias = true,
            alias = "Eurybia turquoise",
            idClan = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            foto = "https://picsum.photos/id/582/200/300?blur=1",
            color = ColorDescomposat(vermell = 35, verd = 89, blau = 22, transparencia = 255),
            motivacio = "Obi-Wan was wise to hide her from me. Now, his failure is complete. If you will not turn to the Dark Side… then perhaps she will.",
            historia = "Sabine Wren, conegut pel nom de 'Flash the Hunter', va emergir de les profunditats de West Sanda. Beneït per Hades i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Rhea, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Quas similique architecto facere. Adipisci iure dolores corrupti. Velit consequuntur officia.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = false,
            forsa = 26,
            resistencia = 59,
            atac = 65,
            defensa = 86,
            vida = 87,
            agilitat = 45,
            experiencia = 46,
            reputacio = 78,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "pregnancy-hypertension syndrome",
                "mastoiditis",
                "intestinal obstruction"
            ),
            historialBatalles = listOf(
                "lluita de Turnerberg",
                "lluita de South Tressie",
                "Conquesta de Lake Verniceville",
                "Defensa de West Wilberfort",
                "Escaramussa de Lake Jeremytown",
                "Campanya de Clinttown",
                "Ofensiva de Darinfurt",
                "lluita de Lake Charley",
                "Campanya de Cindaside"
            )
        ),
        Guerrer(
            id = "71f2fe95-72db-4f80-8d15-4111ee9d4720",
            nom = "Mace Windu",
            teAlias = true,
            alias = "Chaos Rosemary Sutcliff",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/167/200/300?blur=1",
            color = ColorDescomposat(vermell = 217, verd = 77, blau = 253, transparencia = 255),
            motivacio = "Hold me, like you did by the lake on Naboo; so long ago when there was nothing but our love. No politics, no plotting, no war.",
            historia = "Mace Windu, conegut pel nom de 'The Ares Thirteen', va emergir de les profunditats de Bartonville. Beneït per Apollo i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Coeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Commodi odio dolor officia odio harum tempore sit. Autem consequuntur unde porro aut. Illo eos quisquam asperiores. Quibusdam sed debitis aperiam excepturi fugiat quisquam.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 77,
            resistencia = 68,
            atac = 53,
            defensa = 42,
            vida = 45,
            agilitat = 70,
            experiencia = 3,
            reputacio = 84,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESCUT
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "lobar pneumonia",
                "cerebral embolism",
                "uteroplacental apoplexy"
            ),
            historialBatalles = listOf(
                "Escaramussa de Lake Jewellbury",
                "Conflicte de New Morgan",
                "Escaramussa de East Jackie",
                "Conflicte de Port Rodolfo",
                "Enfrontament de East Dovie",
                "Ofensiva de Lake Ozzie",
                "Invasió de Port Reybury",
                "Setge de Williamsonton",
                "Defensa de East My",
                "Escaramussa de Toyburgh"
            )
        ),
        Guerrer(
            id = "c7cfc0bc-853a-420e-b78c-3c565aed45e6",
            nom = "Jango Fett",
            teAlias = false,
            alias = "",
            idClan = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            foto = "https://picsum.photos/id/796/200/300?blur=1",
            color = ColorDescomposat(vermell = 116, verd = 236, blau = 127, transparencia = 255),
            motivacio = "I have a bad feeling about...",
            historia = "Jango Fett, conegut pel nom de 'Giant Domino', va emergir de les profunditats de East Lesterfort. Beneït per Demeter i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Mnemosyne, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Velit veniam magnam occaecati optio consequuntur ad officia. Quia ipsam officia vitae incidunt delectus. Quaerat atque dignissimos.No Lollygagin'!",
            enMissio = false,
            forsa = 8,
            resistencia = 63,
            atac = 88,
            defensa = 90,
            vida = 8,
            agilitat = 2,
            experiencia = 67,
            reputacio = 2,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "intracranial hematoma",
                "placental abruption"
            ),
            historialBatalles = listOf(
                "Conflicte de Reillyhaven",
                "Campanya de MacGyverhaven",
                "Escaramussa de Port Danelle",
                "Batalla de Leroyport"
            )
        ),
        Guerrer(
            id = "b2ffd613-3db9-43a0-beab-577db4593a10",
            nom = "Rose Tico",
            teAlias = false,
            alias = "",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/857/200/300?blur=1",
            color = ColorDescomposat(vermell = 86, verd = 197, blau = 80, transparencia = 255),
            motivacio = "I have a bad feeling about...",
            historia = "Rose Tico, conegut pel nom de 'Naruto Uzumaki', va emergir de les profunditats de Fisherhaven. Beneït per Hephaestus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Themis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Iure hic repellat ipsam dolor dolores. Magni voluptate molestiae occaecati velit sit. Commodi facere cupiditate omnis blanditiis atque rerum laudantium. Eveniet placeat at illum reprehenderit doloribus veniam. Magni perspiciatis aspernatur quia temporibus.You get what you get and be happy with it",
            enMissio = false,
            forsa = 10,
            resistencia = 20,
            atac = 35,
            defensa = 33,
            vida = 32,
            agilitat = 9,
            experiencia = 49,
            reputacio = 90,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "meningitis",
                "carcinoma of cervix"
            ),
            historialBatalles = listOf(
                "Ofensiva de Quitzonland",
                "Assalt de Jennellland",
                "Invasió de South Luveniaton",
                "Escaramussa de Ernserland",
                "Setge de Murraystad",
                "Emboscada de Cesarhaven",
                "Batalla de Watsicaberg",
                "Conquesta de Keithborough",
                "Escaramussa de Dickensland"
            )
        ),
        Guerrer(
            id = "34bb6dbd-18c0-4381-a913-f0779385e14e",
            nom = "Yoda",
            teAlias = true,
            alias = "OrpheusdePort Sidney",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/171/200/300?blur=1",
            color = ColorDescomposat(vermell = 232, verd = 181, blau = 234, transparencia = 255),
            motivacio = "You can't stop change any more than you can stop the suns from setting.",
            historia = "Yoda, conegut pel nom de 'General Omniscient Dragon', va emergir de les profunditats de Ernsershire. Beneït per Zeus i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Selene, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Recusandae ullam repudiandae iure quisquam commodi illo. Soluta deserunt sequi dicta est aspernatur. Ad labore sint atque rem dolorem. Ducimus aliquid voluptatem. Facilis distinctio vitae ad cum.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 31,
            resistencia = 8,
            atac = 89,
            defensa = 42,
            vida = 27,
            agilitat = 85,
            experiencia = 68,
            reputacio = 28,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "vulvitis",
                "drug eruption",
                "lupus erythematosis",
                "arteriosclerosis"
            ),
            historialBatalles = listOf(
                "Assalt de North Dorothyview",
                "Campanya de Sookton",
                "Conflicte de Antonytown",
                "Campanya de Mckinleyland",
                "lluita de North Alphonseberg",
                "lluita de Brownview",
                "Escaramussa de Garretview",
                "Invasió de West Orval",
                "Setge de East Oliver",
                "Campanya de North Clarkchester"
            )
        ),
        Guerrer(
            id = "ccfc51ab-4be7-40c6-807d-27c9043639c2",
            nom = "Greedo",
            teAlias = false,
            alias = "",
            idClan = "4ea8f647-19c0-463a-9394-95da75f1a60a",
            foto = "https://picsum.photos/id/862/200/300?blur=1",
            color = ColorDescomposat(vermell = 97, verd = 253, blau = 57, transparencia = 255),
            motivacio = "It's the ship that made the Kessel Run in less than 12 parsecs.",
            historia = "Greedo, conegut pel nom de 'Sabretooth Skull', va emergir de les profunditats de Kertzmannville. Beneït per Ares i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Styx, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Blanditiis recusandae accusamus ex iusto nostrum et. Dignissimos dolorem sint ipsam atque. Dolor tempora assumenda. Laudantium quo hic sunt illum voluptate hic.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 71,
            resistencia = 9,
            atac = 88,
            defensa = 50,
            vida = 97,
            agilitat = 72,
            experiencia = 42,
            reputacio = 11,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "decubitus ulcer",
                "monilial vaginitis",
                "nasal sinusitis",
                "concussion of brain"
            ),
            historialBatalles = listOf(
                "Escaramussa de Port Gradyburgh",
                "Ofensiva de South Melvin",
                "Assalt de Katrinaview"
            )
        ),
        Guerrer(
            id = "97d7bcaf-a326-4c2a-82f9-6701d99c081d",
            nom = "Grand Moff Tarkin",
            teAlias = true,
            alias = "Helios salmon",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/968/200/300?blur=1",
            color = ColorDescomposat(vermell = 216, verd = 248, blau = 68, transparencia = 255),
            motivacio = "Ee mara tom tee tok maky cheesa. (You should have paid him when you had the chance.)",
            historia = "Grand Moff Tarkin, conegut pel nom de 'Namor', va emergir de les profunditats de New Edmondport. Beneït per Hera i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Coeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Id minima ex inventore quod temporibus laborum. Nobis dignissimos possimus quisquam itaque. Laboriosam eaque pariatur ex ipsa.No Lollygagin'!",
            enMissio = true,
            forsa = 41,
            resistencia = 9,
            atac = 35,
            defensa = 32,
            vida = 31,
            agilitat = 38,
            experiencia = 36,
            reputacio = 50,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT
            ),
            equipament = listOf(
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "carcinoma of skin",
                "acne",
                "choledochitis"
            ),
            historialBatalles = listOf(
                "Conflicte de South Melonyburgh",
                "Setge de Friesenberg",
                "Assalt de Port Raul",
                "Escaramussa de Ziemefurt",
                "Setge de New Johnieton",
                "Invasió de New Sal",
                "Defensa de Kuvalisfort",
                "Conquesta de Brendonport"
            )
        ),
        Guerrer(
            id = "8a9c1d4e-b79c-425e-a929-5dd01fce7730",
            nom = "Mon Mothma",
            teAlias = true,
            alias = "Leto lime",
            idClan = "870a9cf2-62b1-48a1-add2-bcda3c2bc6fd",
            foto = "https://picsum.photos/id/316/200/300?blur=1",
            color = ColorDescomposat(vermell = 0, verd = 12, blau = 96, transparencia = 255),
            motivacio = "This deal is getting worse all the time.",
            historia = "Mon Mothma, conegut pel nom de 'Stardust', va emergir de les profunditats de South Quentin. Beneït per Hades i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Selene, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Itaque eum non dolores nulla corrupti. Quia cumque architecto cumque sapiente similique nihil. In voluptate velit dicta hic.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = true,
            forsa = 73,
            resistencia = 90,
            atac = 41,
            defensa = 16,
            vida = 30,
            agilitat = 87,
            experiencia = 51,
            reputacio = 44,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "premature rupture of membrane",
                "adenomyosis"
            ),
            historialBatalles = listOf(
                "Invasió de Port Lannie",
                "Conquesta de Erikstad",
                "Campanya de South Maritza",
                "Batalla de Port Irving",
                "Escaramussa de West Catherine",
                "lluita de West Jeremiahfurt",
                "Ofensiva de South Rosannechester"
            )
        ),
        Guerrer(
            id = "7741b561-1524-4436-9100-85c6babcfbf3",
            nom = "Mon Mothma",
            teAlias = true,
            alias = "Thalassa Mother Night",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/354/200/300?blur=1",
            color = ColorDescomposat(vermell = 192, verd = 243, blau = 187, transparencia = 255),
            motivacio = "War is in your blood. I studied the art of war, worked to perfect it, but you? You were forged by it.",
            historia = "Mon Mothma, conegut pel nom de 'Hancock', va emergir de les profunditats de Port Kristieview. Beneït per Hera i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Tethys, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Architecto nisi praesentium quam officia. Nobis quis recusandae aspernatur eligendi facere accusamus voluptas. Id enim praesentium et eveniet iure officiis blanditiis. Iure culpa veniam adipisci quia exercitationem reiciendis. Pariatur minus cumque.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 76,
            resistencia = 21,
            atac = 11,
            defensa = 65,
            vida = 63,
            agilitat = 53,
            experiencia = 99,
            reputacio = 45,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "myoma of uterus"
            ),
            historialBatalles = listOf(
                "Setge de Greenholtville"
            )
        ),
        Guerrer(
            id = "8f0f567c-69be-4d45-a308-faea347d8262",
            nom = "Ben Solo",
            teAlias = false,
            alias = "",
            idClan = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            foto = "https://picsum.photos/id/736/200/300?blur=1",
            color = ColorDescomposat(vermell = 46, verd = 124, blau = 19, transparencia = 255),
            motivacio = "Fear is the path to the dark side... fear leads to anger... anger leads to hate... hate leads to suffering.",
            historia = "Ben Solo, conegut pel nom de 'Aqualad', va emergir de les profunditats de Port Aliland. Beneït per Hephaestus i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Epimetheus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Aliquam ducimus a unde dolore itaque sit. Alias voluptate doloribus quos. Numquam maiores at est doloremque. Deserunt vitae sapiente hic minima iusto nulla.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = true,
            forsa = 11,
            resistencia = 1,
            atac = 69,
            defensa = 52,
            vida = 21,
            agilitat = 55,
            experiencia = 38,
            reputacio = 36,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.MARTELL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "colour blindness",
                "bleeding of gastro-duodenal ulcer",
                "bronchial asthma"
            ),
            historialBatalles = listOf(
                "Campanya de North Tomasa",
                "Batalla de Lake Josie",
                "Defensa de Port Anjabury",
                "lluita de Eustoliastad",
                "Enfrontament de Estellahaven",
                "Enfrontament de Lake Randolphborough",
                "Batalla de Bartellport"
            )
        ),
        Guerrer(
            id = "b88d30c8-52b7-44dd-adb6-779ee08bce09",
            nom = "Sebulba",
            teAlias = true,
            alias = "Ananke To Say Nothing of the Dog",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/601/200/300?blur=1",
            color = ColorDescomposat(vermell = 242, verd = 239, blau = 184, transparencia = 255),
            motivacio = "Shut him up or shut him down.",
            historia = "Sebulba, conegut pel nom de 'Supah Doc Samson Eyes', va emergir de les profunditats de South Fleta. Beneït per Demeter i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Tethys, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Nihil totam ipsa et. Accusamus aliquid rem ratione minima sed rerum. Rem maxime magnam. Aut omnis consequuntur voluptates voluptas deleniti repellendus. Dolore tempore dicta minima facilis.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = true,
            forsa = 8,
            resistencia = 77,
            atac = 73,
            defensa = 100,
            vida = 38,
            agilitat = 85,
            experiencia = 30,
            reputacio = 12,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.MARTELL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "tonsillitis",
                "myeloma",
                "brain abscess",
                "meningitis"
            ),
            historialBatalles = listOf(
                "Escaramussa de Sipeston",
                "Conflicte de Port Santanastad",
                "Invasió de North Marilufort",
                "Conquesta de Kermittown",
                "Batalla de South Wileyville",
                "Defensa de Port Colbyport",
                "Batalla de Trompville"
            )
        ),
        Guerrer(
            id = "0ccbd0c5-7878-4fa7-a69e-4de827c94e59",
            nom = "Leia Organa",
            teAlias = true,
            alias = "AntigonedeLake Ben",
            idClan = "5cdf23c9-2beb-417a-b7e6-974e586d0ad9",
            foto = "https://picsum.photos/id/816/200/300?blur=1",
            color = ColorDescomposat(vermell = 172, verd = 119, blau = 49, transparencia = 255),
            motivacio = "Jedi business, go back to your drinks!",
            historia = "Leia Organa, conegut pel nom de 'Mera Boy', va emergir de les profunditats de Ernestshire. Beneït per Athena i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Dione, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Qui quasi maxime ea qui eaque. Asperiores eos explicabo deleniti vel enim. Incidunt vitae quisquam minus odit. Perspiciatis libero eligendi vitae quisquam.No Lollygagin'!",
            enMissio = true,
            forsa = 9,
            resistencia = 13,
            atac = 50,
            defensa = 30,
            vida = 91,
            agilitat = 73,
            experiencia = 27,
            reputacio = 96,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "epilepsy",
                "cardiac failure"
            ),
            historialBatalles = listOf(
                "Escaramussa de Lake Jonah",
                "Conquesta de East Sergioburgh",
                "Invasió de North Anberg"
            )
        ),
        Guerrer(
            id = "6169f24a-7387-41c6-9ce7-ca59a5ad2cd3",
            nom = "Galen Erso",
            teAlias = true,
            alias = "Helios purple",
            idClan = "9282cdca-75a3-4742-b237-201b204ac24f",
            foto = "https://picsum.photos/id/299/200/300?blur=1",
            color = ColorDescomposat(vermell = 170, verd = 167, blau = 105, transparencia = 255),
            motivacio = "Your presence is like a violent storm in this quiet world",
            historia = "Galen Erso, conegut pel nom de 'Juggernaut Girl', va emergir de les profunditats de Purdymouth. Beneït per Athena i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Phoebe, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Et nostrum fugiat quo architecto accusamus perspiciatis totam. Placeat laboriosam amet facilis aspernatur consequatur ratione rem. Similique nihil doloribus expedita excepturi earum. Quibusdam inventore maxime ducimus error laudantium vitae. Ipsum quae repellat dolore.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 72,
            resistencia = 98,
            atac = 60,
            defensa = 37,
            vida = 23,
            agilitat = 13,
            experiencia = 14,
            reputacio = 3,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "lupus erythematosis"
            ),
            historialBatalles = listOf(
                "Invasió de Lake Rosannfurt",
                "Defensa de North Lauretta",
                "Conquesta de Malikberg"
            )
        ),
        Guerrer(
            id = "77c9d271-d977-45c9-8e20-caa5223e52f6",
            nom = "Rose Tico",
            teAlias = true,
            alias = "Menoetius orange",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/47/200/300?blur=1",
            color = ColorDescomposat(vermell = 161, verd = 111, blau = 33, transparencia = 255),
            motivacio = "I have a bad feeling about...",
            historia = "Rose Tico, conegut pel nom de 'Cyborg Misfit', va emergir de les profunditats de South Lewisview. Beneït per Ares i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Styx, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Alias vero recusandae. A eveniet suscipit. Aspernatur neque accusamus. Accusamus maiores odio maiores minima dicta. Dolor hic quisquam quo corrupti.You get what you get and be happy with it",
            enMissio = true,
            forsa = 25,
            resistencia = 76,
            atac = 16,
            defensa = 99,
            vida = 47,
            agilitat = 82,
            experiencia = 30,
            reputacio = 29,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "colour blindness",
                "premature birth",
                "concussion of brain"
            ),
            historialBatalles = listOf(
                "Conquesta de Lake Christel",
                "Conflicte de South Nelsonchester",
                "Conflicte de Reingerfort",
                "Defensa de Lake Leota"
            )
        ),
        Guerrer(
            id = "1235d2c6-bcbb-4953-b484-07d4cc8f6655",
            nom = "Luke Skywalker",
            teAlias = false,
            alias = "",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/189/200/300?blur=1",
            color = ColorDescomposat(vermell = 43, verd = 192, blau = 13, transparencia = 255),
            motivacio = "You’ll be malfunctioning within a day, you nearsighted scrap pile.",
            historia = "Luke Skywalker, conegut pel nom de 'Armor Man', va emergir de les profunditats de South Avery. Beneït per Hera i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Ophion, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Temporibus laboriosam iure commodi quas aut mollitia. Quia repudiandae id reiciendis debitis deserunt aliquid. Ratione aliquid molestias non blanditiis blanditiis enim. Reiciendis incidunt praesentium dolor. Ipsam iste commodi autem libero nulla itaque impedit.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = false,
            forsa = 38,
            resistencia = 64,
            atac = 67,
            defensa = 50,
            vida = 65,
            agilitat = 35,
            experiencia = 88,
            reputacio = 0,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT
            ),
            equipament = emptyList(),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "hyperemesis gravidarum",
                "Parkinson's disease",
                "rhinitis"
            ),
            historialBatalles = listOf(
                "Invasió de Griselfurt",
                "Escaramussa de South Claribel",
                "Conquesta de Willmshaven",
                "Assalt de South Claudeside"
            )
        ),
        Guerrer(
            id = "7a8fbfee-ef58-4e3e-99fd-8240527b9128",
            nom = "Supreme Leader Snoke",
            teAlias = true,
            alias = "Hermes rat",
            idClan = "4ea8f647-19c0-463a-9394-95da75f1a60a",
            foto = "https://picsum.photos/id/920/200/300?blur=1",
            color = ColorDescomposat(vermell = 64, verd = 122, blau = 208, transparencia = 255),
            motivacio = "I find your lack of faith disturbing.",
            historia = "Supreme Leader Snoke, conegut pel nom de 'Longshot Claw', va emergir de les profunditats de New Bessie. Beneït per Aphrodite i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Epimetheus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Neque dolores consequuntur. Itaque ut harum eaque quis ratione doloribus. Beatae voluptates pariatur doloribus vitae dolores magnam.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 40,
            resistencia = 95,
            atac = 1,
            defensa = 74,
            vida = 59,
            agilitat = 35,
            experiencia = 21,
            reputacio = 61,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "infertility",
                "brain abscess",
                "infertility"
            ),
            historialBatalles = listOf(
                "Campanya de West Garnethaven",
                "Invasió de East Reitaberg",
                "Enfrontament de Ralphland",
                "Enfrontament de Juliuston",
                "Emboscada de South Jordanborough",
                "Setge de West Angila"
            )
        ),
        Guerrer(
            id = "6f508f29-f21b-4cdd-aeac-f8b126470c61",
            nom = "Panaka",
            teAlias = false,
            alias = "",
            idClan = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            foto = "https://picsum.photos/id/977/200/300?blur=1",
            color = ColorDescomposat(vermell = 228, verd = 67, blau = 186, transparencia = 255),
            motivacio = "Hold me, like you did by the lake on Naboo; so long ago when there was nothing but our love. No politics, no plotting, no war.",
            historia = "Panaka, conegut pel nom de 'Magnificent Watcher', va emergir de les profunditats de Port Shaville. Beneït per Athena i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Helios, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Veritatis quas eaque quasi debitis numquam ex. Assumenda maxime sit porro dolores sed tenetur rerum. Animi vero dicta.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = false,
            forsa = 61,
            resistencia = 83,
            atac = 5,
            defensa = 0,
            vida = 99,
            agilitat = 36,
            experiencia = 67,
            reputacio = 28,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "migraine",
                "carcinoma of cervix",
                "cephalhematoma",
                "angioma"
            ),
            historialBatalles = listOf(
                "Escaramussa de Isiahhaven",
                "Campanya de Lake Fawnville",
                "Conquesta de Gerholdshire",
                "Assalt de Davisstad",
                "Ofensiva de North Mica",
                "Invasió de Rickiville",
                "Batalla de Lake Windyhaven",
                "Enfrontament de West Sookfort"
            )
        ),
        Guerrer(
            id = "1409159b-1cce-4c86-a7fb-b1886465cb13",
            nom = "Shmi Skywalker",
            teAlias = false,
            alias = "",
            idClan = "73248009-2372-4973-b50b-6f6c87eb0dcf",
            foto = "https://picsum.photos/id/39/200/300?blur=1",
            color = ColorDescomposat(vermell = 233, verd = 174, blau = 222, transparencia = 255),
            motivacio = "She may not look like much, but she's got it where it counts, kid.",
            historia = "Shmi Skywalker, conegut pel nom de 'Jigsaw', va emergir de les profunditats de Lake Carlos. Beneït per Dionysus i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Cronus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Culpa fuga aut. Id et quibusdam. Nihil nisi praesentium accusamus asperiores molestias ipsum modi. Nam cumque deserunt voluptates.No Lollygagin'!",
            enMissio = true,
            forsa = 44,
            resistencia = 2,
            atac = 28,
            defensa = 49,
            vida = 77,
            agilitat = 53,
            experiencia = 36,
            reputacio = 52,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.MAGIA
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "Parkinson's disease"
            ),
            historialBatalles = listOf(
                "Batalla de Douglashaven",
                "Conflicte de South Ed",
                "Invasió de Marquardtton",
                "Conflicte de Tristaport",
                "Invasió de Deloreschester",
                "Assalt de Hermistonfurt",
                "Enfrontament de South Lottiefurt",
                "Invasió de North Otis"
            )
        ),
        Guerrer(
            id = "45809105-dcab-4ff4-9b4e-e1c4c89af726",
            nom = "Ben Solo",
            teAlias = true,
            alias = "AlcestisdeWest Prudenceborough",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/586/200/300?blur=1",
            color = ColorDescomposat(vermell = 41, verd = 35, blau = 205, transparencia = 255),
            motivacio = "Now, witness the power of this fully operational battle station.",
            historia = "Ben Solo, conegut pel nom de 'Supah Jack-Jack Lord', va emergir de les profunditats de South Ocie. Beneït per Apollo i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Eurybia, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Nobis molestiae similique quae doloribus cum. Aut hic harum. Animi similique iusto. Nam molestias adipisci ipsum numquam. Ratione ea maiores.No Lollygagin'!",
            enMissio = true,
            forsa = 43,
            resistencia = 66,
            atac = 57,
            defensa = 60,
            vida = 12,
            agilitat = 92,
            experiencia = 71,
            reputacio = 61,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "endometriosis",
                "trauma",
                "cerebral hemorrhage"
            ),
            historialBatalles = listOf(
                "Campanya de Ashantistad",
                "Ofensiva de Lake Chance"
            )
        ),
        Guerrer(
            id = "3ac3b417-17d3-4e15-8f8e-1bdb117e1e4f",
            nom = "Rey",
            teAlias = true,
            alias = "Tartarus The Glory and the Dream",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/323/200/300?blur=1",
            color = ColorDescomposat(vermell = 199, verd = 255, blau = 179, transparencia = 255),
            motivacio = "Your presence is like a violent storm in this quiet world",
            historia = "Rey, conegut pel nom de 'Supah Daredevil', va emergir de les profunditats de West Laurena. Beneït per Hestia i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Pallas, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Saepe ea reiciendis aut. Delectus nulla officiis culpa praesentium accusantium officiis necessitatibus. Quia quisquam libero laudantium nemo commodi ducimus minima. Minima harum ex a debitis. Ut magni qui culpa distinctio autem assumenda.No Lollygagin'!",
            enMissio = true,
            forsa = 0,
            resistencia = 58,
            atac = 15,
            defensa = 48,
            vida = 19,
            agilitat = 70,
            experiencia = 93,
            reputacio = 70,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "tetanus",
                "hepatitis"
            ),
            historialBatalles = listOf(
                "Setge de Robertsbury"
            )
        ),
        Guerrer(
            id = "2b44fc2d-2cbe-4fd3-a29b-34121e8b9c76",
            nom = "Hera Syndulla",
            teAlias = false,
            alias = "",
            idClan = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            foto = "https://picsum.photos/id/47/200/300?blur=1",
            color = ColorDescomposat(vermell = 19, verd = 129, blau = 56, transparencia = 255),
            motivacio = "Exsqueeze me",
            historia = "Hera Syndulla, conegut pel nom de 'Agent Scorpion', va emergir de les profunditats de Kohlerburgh. Beneït per Hephaestus i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Astraeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Odio ex iusto doloribus dolores vitae. Esse beatae perspiciatis doloribus pariatur non repudiandae. Nesciunt delectus deserunt harum. Nam laudantium mollitia neque dolorem maiores.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 66,
            resistencia = 93,
            atac = 49,
            defensa = 37,
            vida = 58,
            agilitat = 43,
            experiencia = 77,
            reputacio = 29,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "bronchiectasis",
                "congenital torticollis",
                "bone tumour"
            ),
            historialBatalles = listOf(
                "Campanya de Wymanfurt",
                "Invasió de North Reyna",
                "Escaramussa de Dareburgh",
                "Defensa de Elviraberg",
                "Batalla de South Aileen",
                "Escaramussa de Aufderharshire",
                "Ofensiva de Rhonaport",
                "Ofensiva de Williamsonchester",
                "Conflicte de Lake Frederic"
            )
        ),
        Guerrer(
            id = "4bcb00dc-e602-4037-a698-a006f701648b",
            nom = "Bendu",
            teAlias = false,
            alias = "",
            idClan = "f28d3b12-03ce-4055-ae19-3bd151602794",
            foto = "https://picsum.photos/id/341/200/300?blur=1",
            color = ColorDescomposat(vermell = 58, verd = 248, blau = 34, transparencia = 255),
            motivacio = "You can't stop change any more than you can stop the suns from setting.",
            historia = "Bendu, conegut pel nom de 'Green Scarecrow X', va emergir de les profunditats de New Elvinborough. Beneït per Hephaestus i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Astraeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Recusandae dolorem a eaque sit. Iusto maiores unde laborum distinctio dignissimos. Ipsum deleniti beatae error.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = false,
            forsa = 33,
            resistencia = 90,
            atac = 80,
            defensa = 18,
            vida = 38,
            agilitat = 90,
            experiencia = 94,
            reputacio = 0,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "labyrinthitis"
            ),
            historialBatalles = listOf(
                "Invasió de Abshireberg",
                "Defensa de Lindgrentown"
            )
        ),
        Guerrer(
            id = "0c58c7d8-3bf4-43c6-9204-d46ba389d2d2",
            nom = "Panaka",
            teAlias = true,
            alias = "Perses grey",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/995/200/300?blur=1",
            color = ColorDescomposat(vermell = 149, verd = 238, blau = 173, transparencia = 255),
            motivacio = "I have a bad feeling about...",
            historia = "Panaka, conegut pel nom de 'Supah Bishop the Fated', va emergir de les profunditats de Port Kylee. Beneït per Artemis i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Eurynome, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Sed totam laborum quam. Earum accusamus eius dolorum voluptas dolorem pariatur minus. Cumque delectus adipisci ratione. Esse ipsam in quidem hic. Consequatur aperiam voluptatum exercitationem deleniti sunt.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 42,
            resistencia = 47,
            atac = 54,
            defensa = 28,
            vida = 74,
            agilitat = 90,
            experiencia = 50,
            reputacio = 40,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "thrush",
                "hyperemesis gravidarum",
                "carcinoma of endometrium",
                "pregnancy-hypertension syndrome"
            ),
            historialBatalles = listOf(
                "Ofensiva de Arturostad",
                "Campanya de Kreigerville",
                "Defensa de Hintzview",
                "Invasió de Torphybury",
                "Assalt de East Delmer"
            )
        ),
        Guerrer(
            id = "637b033d-eb7e-467e-9e00-ffaecd6869ea",
            nom = "Count Dooku",
            teAlias = false,
            alias = "",
            idClan = "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
            foto = "https://picsum.photos/id/979/200/300?blur=1",
            color = ColorDescomposat(vermell = 203, verd = 76, blau = 152, transparencia = 255),
            motivacio = "If you're saying that coming here was a bad idea, I'm starting to agree with you.",
            historia = "Count Dooku, conegut pel nom de 'Swarm', va emergir de les profunditats de Sipesside. Beneït per Hestia i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Astraeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Beatae quis sapiente voluptatum cupiditate blanditiis. Ratione accusamus nam occaecati iste. Illo ab cum.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 17,
            resistencia = 28,
            atac = 44,
            defensa = 14,
            vida = 8,
            agilitat = 94,
            experiencia = 38,
            reputacio = 55,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "herpes zoster"
            ),
            historialBatalles = listOf(
                "Conflicte de Deckowtown",
                "Assalt de Oberbrunnerborough",
                "Invasió de Tillmanberg",
                "Setge de Hillsbury",
                "Enfrontament de South Lourieberg",
                "Campanya de Cartwrightside",
                "Assalt de East Shadmouth",
                "Campanya de North Priscila",
                "Enfrontament de New Rosy"
            )
        ),
        Guerrer(
            id = "399fcf1b-6ab6-4b00-a3f3-67d536e60f05",
            nom = "Savage Opress",
            teAlias = false,
            alias = "",
            idClan = "f28d3b12-03ce-4055-ae19-3bd151602794",
            foto = "https://picsum.photos/id/92/200/300?blur=1",
            color = ColorDescomposat(vermell = 216, verd = 26, blau = 56, transparencia = 255),
            motivacio = "I will start my operations here, and pull the rebels apart piece by piece. They'll be the architects of their own destruction.",
            historia = "Savage Opress, conegut pel nom de 'Mr Boomer', va emergir de les profunditats de Lake Debora. Beneït per Poseidon i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Oceanus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Amet et repellat consequatur magnam enim error. Molestiae porro tenetur reiciendis alias soluta ducimus laboriosam. Necessitatibus sit debitis cupiditate facere hic eum.Hide the wenches, Witcher's coming!!",
            enMissio = true,
            forsa = 66,
            resistencia = 99,
            atac = 73,
            defensa = 30,
            vida = 1,
            agilitat = 47,
            experiencia = 68,
            reputacio = 7,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.POCIO_CURACIO
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "corpora luteum cyst",
                "osteoclastoma"
            ),
            historialBatalles = listOf(
                "Batalla de Myronfort",
                "Assalt de New Kimber",
                "Defensa de Kozeybury"
            )
        ),
        Guerrer(
            id = "b37fd392-2987-4894-a08c-77e9e31becd4",
            nom = "Chewbacca",
            teAlias = true,
            alias = "Demeter mink",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/140/200/300?blur=1",
            color = ColorDescomposat(vermell = 164, verd = 236, blau = 152, transparencia = 255),
            motivacio = "Solo, we'll figure it out. We'll use the Force.",
            historia = "Chewbacca, conegut pel nom de 'ERG', va emergir de les profunditats de Walkerbury. Beneït per Hephaestus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Mnemosyne, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Aut reprehenderit facilis laudantium animi. Quasi eaque doloribus error quod culpa laborum molestias. Quibusdam debitis maiores eligendi doloribus tempora soluta dolore. Temporibus rem harum. Ad modi laudantium provident expedita vitae reiciendis.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 35,
            resistencia = 67,
            atac = 12,
            defensa = 76,
            vida = 8,
            agilitat = 92,
            experiencia = 1,
            reputacio = 23,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "tenosynovitis",
                "psychosis",
                "drug eruption"
            ),
            historialBatalles = listOf(
                "Campanya de Port Leon",
                "Conquesta de Sebastianland",
                "Ofensiva de New Brock",
                "Conquesta de Chibury"
            )
        ),
        Guerrer(
            id = "46f71552-e7ec-4e3c-826b-15aecb43a37f",
            nom = "Shmi Skywalker",
            teAlias = true,
            alias = "Oceanus sky blue",
            idClan = "73248009-2372-4973-b50b-6f6c87eb0dcf",
            foto = "https://picsum.photos/id/811/200/300?blur=1",
            color = ColorDescomposat(vermell = 104, verd = 156, blau = 133, transparencia = 255),
            motivacio = "You can run, but you'll only die tired.",
            historia = "Shmi Skywalker, conegut pel nom de 'Mr Rick Flag', va emergir de les profunditats de Estershire. Beneït per Demeter i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Dione, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Minus ex fugiat commodi. Animi voluptatem labore porro. Sed maiores voluptate ducimus natus error. Accusantium nihil reiciendis debitis at.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 72,
            resistencia = 16,
            atac = 39,
            defensa = 4,
            vida = 84,
            agilitat = 93,
            experiencia = 25,
            reputacio = 61,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.MARTELL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "corpora luteum cyst",
                "paranoid psychosis",
                "labyrinthitis"
            ),
            historialBatalles = listOf(
                "Campanya de Murazikbury",
                "Invasió de Borerberg",
                "Campanya de Ramiroshire",
                "Campanya de West Ronaldbury",
                "Conflicte de North Adalbertoville",
                "Campanya de Marksfort",
                "Defensa de Adrianneport"
            )
        ),
        Guerrer(
            id = "0882c000-dafd-4c35-b634-332fc158e1ce",
            nom = "Sebulba",
            teAlias = false,
            alias = "",
            idClan = "5cdf23c9-2beb-417a-b7e6-974e586d0ad9",
            foto = "https://picsum.photos/id/730/200/300?blur=1",
            color = ColorDescomposat(vermell = 204, verd = 137, blau = 58, transparencia = 255),
            motivacio = "Would somebody get this big walking carpet out of my way?",
            historia = "Sebulba, conegut pel nom de 'Magnificent Steel', va emergir de les profunditats de West Romainehaven. Beneït per Dionysus i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Prometheus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Officia laborum laudantium quaerat. Quia doloribus labore fugit assumenda expedita. Laboriosam temporibus quaerat praesentium distinctio aperiam reiciendis optio.No Lollygagin'!",
            enMissio = false,
            forsa = 58,
            resistencia = 63,
            atac = 51,
            defensa = 70,
            vida = 56,
            agilitat = 62,
            experiencia = 25,
            reputacio = 51,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "craniocerebral injury"
            ),
            historialBatalles = listOf(
                "Escaramussa de East Dorsey",
                "lluita de Gloverborough",
                "Ofensiva de Lake Michealshire",
                "Ofensiva de Auguststad",
                "Escaramussa de Gorczanybury"
            )
        ),
        Guerrer(
            id = "2c1e7af1-d3a3-4e9d-b881-ecc9e06c1e19",
            nom = "Supreme Leader Snoke",
            teAlias = false,
            alias = "",
            idClan = "865a8a19-9f29-48c2-81dd-109f5cf28873",
            foto = "https://picsum.photos/id/774/200/300?blur=1",
            color = ColorDescomposat(vermell = 116, verd = 105, blau = 3, transparencia = 255),
            motivacio = "I have a really bad feeling about this.",
            historia = "Supreme Leader Snoke, conegut pel nom de 'Giant Beast', va emergir de les profunditats de New Demetriusmouth. Beneït per Dionysus i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Atlas, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Veniam nulla neque quibusdam repellat similique ut consequatur. Fuga nulla dicta repellat accusantium. Sint dolore sequi iure veniam itaque officiis.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = false,
            forsa = 57,
            resistencia = 31,
            atac = 24,
            defensa = 68,
            vida = 62,
            agilitat = 22,
            experiencia = 73,
            reputacio = 95,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.CAVALL
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "pelvic inflammatory disease",
                "infertility",
                "epilepsy",
                "cataract"
            ),
            historialBatalles = listOf(
                "Campanya de Port Kenisha"
            )
        ),
        Guerrer(
            id = "3967e4b9-2dbf-40af-9987-c68a8682c41d",
            nom = "Vice Admiral Holdo",
            teAlias = true,
            alias = "Styx silver",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/854/200/300?blur=1",
            color = ColorDescomposat(vermell = 5, verd = 80, blau = 23, transparencia = 255),
            motivacio = "Show me again, grandfather, and I will finish what you started.",
            historia = "Vice Admiral Holdo, conegut pel nom de 'Illustrious Wasp Fist', va emergir de les profunditats de North Shonda. Beneït per Athena i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Aura, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Accusamus autem at dolore rem dolor. Blanditiis inventore quam exercitationem et harum ipsa ab. Magni illo cumque soluta magni. Asperiores beatae dolor quo sunt quam ea.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 8,
            resistencia = 83,
            atac = 25,
            defensa = 85,
            vida = 54,
            agilitat = 24,
            experiencia = 61,
            reputacio = 67,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.CASC
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "brain abscess",
                "bed sore",
                "bed sore",
                "tonsillitis"
            ),
            historialBatalles = listOf(
                "Conquesta de Laniport",
                "lluita de Bertramfort",
                "Conquesta de East Dewitt",
                "Batalla de Lake Michelechester",
                "Invasió de North Claudiofurt",
                "Conquesta de South Donnell",
                "Ofensiva de Ferryville",
                "Setge de Jacqueberg"
            )
        ),
        Guerrer(
            id = "e55d37e0-ade2-414e-a415-9118e5013f01",
            nom = "Sebulba",
            teAlias = true,
            alias = "Thalassa Tiger! Tiger!",
            idClan = "865a8a19-9f29-48c2-81dd-109f5cf28873",
            foto = "https://picsum.photos/id/865/200/300?blur=1",
            color = ColorDescomposat(vermell = 96, verd = 9, blau = 19, transparencia = 255),
            motivacio = "I have a very bad feeling about this.",
            historia = "Sebulba, conegut pel nom de 'Blaquesmith', va emergir de les profunditats de East Yolandostad. Beneït per Hades i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Ophion, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.At saepe nemo delectus provident repellat. Omnis laudantium doloremque sunt odit harum dignissimos. Iusto vel iure natus dolore eaque facilis magnam. Adipisci autem sint pariatur est nesciunt veniam commodi. Omnis officiis repudiandae iste architecto reiciendis exercitationem.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 52,
            resistencia = 81,
            atac = 76,
            defensa = 70,
            vida = 14,
            agilitat = 1,
            experiencia = 79,
            reputacio = 48,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "osteosarcoma",
                "malnutrition",
                "cancer of breast"
            ),
            historialBatalles = listOf(
                "Batalla de New Elvinamouth",
                "Ofensiva de Emmettton",
                "Enfrontament de East Ayako",
                "Campanya de Hipolitohaven",
                "Conflicte de Lewisland",
                "Defensa de West Adeliahaven",
                "Conflicte de New Son",
                "Conflicte de Hintzhaven"
            )
        ),
        Guerrer(
            id = "a74c4e63-645e-4370-9995-cabcb865797c",
            nom = "Bendu",
            teAlias = true,
            alias = "Phoebe plum",
            idClan = "9282cdca-75a3-4742-b237-201b204ac24f",
            foto = "https://picsum.photos/id/613/200/300?blur=1",
            color = ColorDescomposat(vermell = 171, verd = 146, blau = 0, transparencia = 255),
            motivacio = "You'll find I'm full of surprises!",
            historia = "Bendu, conegut pel nom de 'General Heat Wave Knight', va emergir de les profunditats de Lake Marjorieshire. Beneït per Hermes i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Styx, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Consequatur corrupti porro tenetur officia omnis ratione repellendus. Deleniti cumque est. Molestiae est pariatur possimus dolorem ea animi voluptatem. Consequuntur est minima reprehenderit.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = false,
            forsa = 70,
            resistencia = 1,
            atac = 60,
            defensa = 18,
            vida = 46,
            agilitat = 48,
            experiencia = 1,
            reputacio = 88,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.ESCUT
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "melanoma"
            ),
            historialBatalles = listOf(
                "Ofensiva de Valeriashire",
                "lluita de New Louisa",
                "Enfrontament de Bruenview",
                "Setge de Luettgenshire"
            )
        ),
        Guerrer(
            id = "72cbcbe7-425a-4427-abc4-e9036cfdf8d5",
            nom = "Finn",
            teAlias = false,
            alias = "",
            idClan = "9282cdca-75a3-4742-b237-201b204ac24f",
            foto = "https://picsum.photos/id/135/200/300?blur=1",
            color = ColorDescomposat(vermell = 53, verd = 64, blau = 96, transparencia = 255),
            motivacio = "Hold me, like you did by the lake on Naboo; so long ago when there was nothing but our love. No politics, no plotting, no war.",
            historia = "Finn, conegut pel nom de 'General Bumblebee Machine', va emergir de les profunditats de Royalfort. Beneït per Demeter i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Metis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Et consequuntur numquam eaque facilis adipisci ea. Reiciendis tempora eum laborum ipsum ipsa. Beatae quidem cupiditate blanditiis incidunt omnis.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = false,
            forsa = 70,
            resistencia = 29,
            atac = 65,
            defensa = 58,
            vida = 68,
            agilitat = 83,
            experiencia = 90,
            reputacio = 59,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "nasal sinusitis"
            ),
            historialBatalles = listOf(
                "Setge de Lake Johnie",
                "Defensa de Lake Brentonmouth",
                "Conquesta de Toystad",
                "Invasió de Youngchester"
            )
        ),
        Guerrer(
            id = "56ed8659-1a54-4f16-9a37-68221a84b79d",
            nom = "Grand Moff Tarkin",
            teAlias = true,
            alias = "ElectradeDorlafort",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/997/200/300?blur=1",
            color = ColorDescomposat(vermell = 168, verd = 16, blau = 40, transparencia = 255),
            motivacio = "Suicide is not the Jedi way, master.",
            historia = "Grand Moff Tarkin, conegut pel nom de 'Predator the Fated', va emergir de les profunditats de New Alverta. Beneït per Hermes i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Perses, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Debitis sequi natus quae numquam vel dolorum. Voluptates ab aut maiores facilis magnam. Eos recusandae fugit.Oh year... the Elder Blood can be fiery",
            enMissio = true,
            forsa = 37,
            resistencia = 96,
            atac = 28,
            defensa = 74,
            vida = 55,
            agilitat = 66,
            experiencia = 81,
            reputacio = 55,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "neonatal jaundice",
                "ancylostomiasis"
            ),
            historialBatalles = listOf(
                "Escaramussa de Lyndsayfurt",
                "Conflicte de Littelstad",
                "Assalt de Strosinstad",
                "Defensa de Willmsmouth",
                "Batalla de Kuphaltown",
                "Batalla de North Kristopherstad"
            )
        ),
        Guerrer(
            id = "d0768523-164d-4028-b6fd-9d8136e0d462",
            nom = "Shmi Skywalker",
            teAlias = true,
            alias = "Nyx The Painted Veil",
            idClan = "21e18a72-0dc4-40ed-b0b5-f8ce6a7af5c9",
            foto = "https://picsum.photos/id/66/200/300?blur=1",
            color = ColorDescomposat(vermell = 41, verd = 31, blau = 160, transparencia = 255),
            motivacio = "You need a teacher. I can show you the ways of the Force.",
            historia = "Shmi Skywalker, conegut pel nom de 'Red Curse', va emergir de les profunditats de Grantton. Beneït per Hera i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Mnemosyne, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Est praesentium doloribus quae corrupti laudantium nostrum. Fugiat culpa iste itaque aliquid ipsa maxime dolore. Unde nulla nihil cum alias. Expedita iusto voluptatum nulla ea. Aperiam eius aliquam laudantium laborum aliquid.Oh year... the Elder Blood can be fiery",
            enMissio = true,
            forsa = 91,
            resistencia = 30,
            atac = 58,
            defensa = 96,
            vida = 30,
            agilitat = 84,
            experiencia = 41,
            reputacio = 64,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = emptyList(),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "herpes simplex"
            ),
            historialBatalles = listOf(
                "Campanya de Hermilastad",
                "Invasió de Port Jacquestown",
                "Batalla de McLaughlinchester",
                "Escaramussa de Harrisfurt",
                "Campanya de North Yvonne",
                "lluita de West Daysi",
                "Batalla de Haneberg"
            )
        ),
        Guerrer(
            id = "2509d206-ff9c-415d-8649-7f9159f558ea",
            nom = "Bail Organa",
            teAlias = false,
            alias = "",
            idClan = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            foto = "https://picsum.photos/id/644/200/300?blur=1",
            color = ColorDescomposat(vermell = 69, verd = 225, blau = 242, transparencia = 255),
            motivacio = "You can run, but you'll only die tired.",
            historia = "Bail Organa, conegut pel nom de 'Ben Fist', va emergir de les profunditats de Port Mariahbury. Beneït per Hestia i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Clymene, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Eaque labore nostrum omnis in expedita laboriosam. In commodi et nesciunt. Unde vero id maxime molestias delectus eius. Ex iste magnam ducimus accusamus ex officia alias.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = false,
            forsa = 63,
            resistencia = 1,
            atac = 16,
            defensa = 56,
            vida = 15,
            agilitat = 96,
            experiencia = 93,
            reputacio = 52,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "keratitis"
            ),
            historialBatalles = listOf(
                "Conquesta de Lake Lorena",
                "lluita de Shannanfurt",
                "Invasió de West Betsymouth",
                "Batalla de Mintaton",
                "Assalt de North Ardellebury",
                "Campanya de East Kip",
                "Ofensiva de South Malka",
                "Emboscada de Floydmouth"
            )
        ),
        Guerrer(
            id = "4960ec16-8a02-4b11-b0a0-1961c97e27b6",
            nom = "Leia Organa",
            teAlias = true,
            alias = "Hyperion plum",
            idClan = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            foto = "https://picsum.photos/id/748/200/300?blur=1",
            color = ColorDescomposat(vermell = 229, verd = 239, blau = 246, transparencia = 255),
            motivacio = "Sorry to interrupt your playtime, Grumpy, but wouldn't you prefer a challenge?",
            historia = "Leia Organa, conegut pel nom de 'Vibe Ivy', va emergir de les profunditats de Walshton. Beneït per Zeus i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Theia, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Cum non amet. Accusantium natus quia quod. Vel explicabo accusamus eveniet facere. Voluptas quibusdam dolorum consequatur sunt tempore blanditiis minus.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 77,
            resistencia = 71,
            atac = 37,
            defensa = 46,
            vida = 70,
            agilitat = 71,
            experiencia = 97,
            reputacio = 90,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "irregular menstruation",
                "decubitus ulcer",
                "bed sore"
            ),
            historialBatalles = listOf(
                "Batalla de Port Bryonberg"
            )
        ),
        Guerrer(
            id = "f3bb874b-0e51-4338-9fca-6acdc338bba2",
            nom = "Obi-Wan Kenobi",
            teAlias = true,
            alias = "Hermes marten",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/72/200/300?blur=1",
            color = ColorDescomposat(vermell = 87, verd = 22, blau = 195, transparencia = 255),
            motivacio = "This deal is getting worse all the time.",
            historia = "Obi-Wan Kenobi, conegut pel nom de 'Agent Predator', va emergir de les profunditats de Boehmshire. Beneït per Ares i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Eurybia, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Voluptates doloremque animi aliquam perspiciatis voluptates odio. Iure quis consequuntur aliquid et atque natus. Quo non fugiat facilis eveniet quia. Qui maiores eos quos sint excepturi ipsa ea. Commodi quas corporis nisi deleniti a vel necessitatibus.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 58,
            resistencia = 21,
            atac = 47,
            defensa = 27,
            vida = 36,
            agilitat = 40,
            experiencia = 21,
            reputacio = 98,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.MAGIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "chorio-epithelioma"
            ),
            historialBatalles = listOf(
                "Emboscada de East Ruebenland",
                "Ofensiva de East Raynafort",
                "Ofensiva de Lake Efren",
                "Invasió de Port Boberg",
                "lluita de Robttown"
            )
        ),
        Guerrer(
            id = "0d0f0da3-0e89-46ec-a626-e5aef9e07bfd",
            nom = "Darth Caedus",
            teAlias = true,
            alias = "MedeadeLangview",
            idClan = "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
            foto = "https://picsum.photos/id/799/200/300?blur=1",
            color = ColorDescomposat(vermell = 107, verd = 119, blau = 32, transparencia = 255),
            motivacio = "I have a bad feeling about this.",
            historia = "Darth Caedus, conegut pel nom de 'Dagger', va emergir de les profunditats de Nicolasshire. Beneït per Hephaestus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Phoebe, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Omnis quos nulla iste voluptatum. Delectus inventore debitis maiores quae voluptas iste assumenda. Asperiores reiciendis maiores nostrum nulla cumque officiis. Voluptates possimus deserunt exercitationem repudiandae quasi.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = false,
            forsa = 33,
            resistencia = 81,
            atac = 1,
            defensa = 73,
            vida = 77,
            agilitat = 50,
            experiencia = 31,
            reputacio = 66,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "pancreatitis",
                "colour blindness",
                "cervical spondylosis"
            ),
            historialBatalles = listOf(
                "lluita de East Ricardo",
                "Escaramussa de Taunyabury",
                "Conflicte de Parkerstad",
                "Conflicte de Port Malcom",
                "Enfrontament de West Stan",
                "Defensa de Lockmanfurt",
                "Invasió de West Denaestad",
                "Campanya de New Emilport",
                "Conquesta de North Warnerfurt"
            )
        ),
        Guerrer(
            id = "373cb9a8-2469-4745-8917-c8a2fd108b2a",
            nom = "General Hux",
            teAlias = false,
            alias = "",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/353/200/300?blur=1",
            color = ColorDescomposat(vermell = 220, verd = 196, blau = 8, transparencia = 255),
            motivacio = "The Shield is down! Commence attack on the Death star's main reactor.",
            historia = "General Hux, conegut pel nom de 'Bloodwraith', va emergir de les profunditats de New Estellview. Beneït per Hermes i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Helios, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Earum facilis quas. Sit provident quibusdam tenetur iure. Consequatur est ut iste officia esse possimus.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 4,
            resistencia = 78,
            atac = 47,
            defensa = 81,
            vida = 21,
            agilitat = 31,
            experiencia = 84,
            reputacio = 67,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "patent ductus arteriosis",
                "nutritional iron deficiency anemia",
                "choledochitis",
                "urticaria"
            ),
            historialBatalles = listOf(
                "Ofensiva de Johnniefurt",
                "Emboscada de Halvorsontown",
                "Campanya de Kundefurt",
                "Defensa de Rauburgh"
            )
        ),
        Guerrer(
            id = "e9d64aeb-558b-4197-8b5d-d5f2835fd17a",
            nom = "Vice Admiral Holdo",
            teAlias = false,
            alias = "",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/882/200/300?blur=1",
            color = ColorDescomposat(vermell = 105, verd = 237, blau = 56, transparencia = 255),
            motivacio = "I have a bad feeling about this.",
            historia = "Vice Admiral Holdo, conegut pel nom de 'Magnificent Hancock', va emergir de les profunditats de South Roscoeberg. Beneït per Hestia i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Eurybia, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Quas quo aspernatur facere fugiat illo veritatis. Doloribus veniam repudiandae optio tempore facilis ut. Incidunt odio ipsa nisi dolor aperiam. Accusamus dolorem beatae aliquid aspernatur dicta fuga saepe.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = true,
            forsa = 50,
            resistencia = 90,
            atac = 11,
            defensa = 58,
            vida = 16,
            agilitat = 17,
            experiencia = 47,
            reputacio = 15,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "amblyopia",
                "laryngitis",
                "pyogenic ostcomyclitis",
                "multiple pregnancy"
            ),
            historialBatalles = listOf(
                "Conflicte de South Bariport",
                "Campanya de West Genesiston",
                "Defensa de West Georgeanna",
                "Conquesta de Myrleport",
                "Conflicte de Murazikton",
                "Invasió de Isrealburgh"
            )
        ),
        Guerrer(
            id = "281d437a-d032-4f35-b0be-541919d63b00",
            nom = "Padme Amidala",
            teAlias = true,
            alias = "Artemis raven",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/33/200/300?blur=1",
            color = ColorDescomposat(vermell = 133, verd = 83, blau = 57, transparencia = 255),
            motivacio = "Not even the dark side can give you that power.",
            historia = "Padme Amidala, conegut pel nom de 'Daredevil', va emergir de les profunditats de South Bradlyview. Beneït per Hades i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Clymene, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Dolore voluptatem sapiente distinctio rerum officiis rerum officia. Doloribus ipsa nam dignissimos nemo perferendis. Ab iure totam impedit autem.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 75,
            resistencia = 59,
            atac = 94,
            defensa = 83,
            vida = 46,
            agilitat = 51,
            experiencia = 91,
            reputacio = 30,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.MARTELL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "carcinoma of esophagus",
                "malaria",
                "mastoiditis",
                "pleuritis"
            ),
            historialBatalles = listOf(
                "Campanya de O'Konchester",
                "Conquesta de Haneberg",
                "Ofensiva de Hamillburgh",
                "Batalla de East Marcelo",
                "Setge de Lake Joanfurt",
                "lluita de West Hubert",
                "Invasió de Pagacport",
                "Setge de Port Harrychester",
                "Enfrontament de Parkerfurt"
            )
        ),
        Guerrer(
            id = "2ce58548-8193-41eb-bdb1-30effd31d93f",
            nom = "Asajj Ventress",
            teAlias = false,
            alias = "",
            idClan = "1805a80b-d827-4817-9d32-b7058825668b",
            foto = "https://picsum.photos/id/703/200/300?blur=1",
            color = ColorDescomposat(vermell = 169, verd = 132, blau = 120, transparencia = 255),
            motivacio = "But how could they be jamming us if they don't know that we're coming?",
            historia = "Asajj Ventress, conegut pel nom de 'Hollow Woman', va emergir de les profunditats de New Coyborough. Beneït per Hestia i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Cronus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Amet adipisci non maiores numquam dolor repudiandae. Pariatur unde nesciunt. Enim ut ipsum iste ratione quo.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = true,
            forsa = 46,
            resistencia = 84,
            atac = 27,
            defensa = 40,
            vida = 51,
            agilitat = 21,
            experiencia = 37,
            reputacio = 13,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.POCIO_CURACIO
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "carcinoma of nasphyarynx",
                "perianorecrtal abscess"
            ),
            historialBatalles = listOf(
                "Emboscada de Gutmannborough",
                "Invasió de North Erinchester",
                "Emboscada de Lehnerberg"
            )
        ),
        Guerrer(
            id = "ca61bc65-5b20-4155-9359-6558c8f39335",
            nom = "Count Dooku",
            teAlias = false,
            alias = "",
            idClan = "f28d3b12-03ce-4055-ae19-3bd151602794",
            foto = "https://picsum.photos/id/516/200/300?blur=1",
            color = ColorDescomposat(vermell = 235, verd = 238, blau = 173, transparencia = 255),
            motivacio = "Ee ya ba ma dookie massa... (But if you fail me again...)",
            historia = "Count Dooku, conegut pel nom de 'Swarm', va emergir de les profunditats de East Minna. Beneït per Demeter i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Styx, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Quidem sed perferendis hic dolorem deserunt cupiditate. Eveniet magni quia dolorem eum quos. Molestias aut eligendi iure illo. Nulla quod excepturi. Est quidem autem cupiditate velit laboriosam minima.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 8,
            resistencia = 25,
            atac = 96,
            defensa = 90,
            vida = 4,
            agilitat = 92,
            experiencia = 71,
            reputacio = 7,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "nutritional iron deficiency anemia"
            ),
            historialBatalles = listOf(
                "lluita de North Murray",
                "Assalt de Lake Rudy",
                "Batalla de North Donnieview",
                "Escaramussa de Hansenfurt",
                "Assalt de Talishafort",
                "Batalla de Beverleeview"
            )
        ),
        Guerrer(
            id = "47b8ed5f-e07f-408b-b31a-a15b86f1b6df",
            nom = "Rey",
            teAlias = true,
            alias = "Helios mint green",
            idClan = "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
            foto = "https://picsum.photos/id/222/200/300?blur=1",
            color = ColorDescomposat(vermell = 100, verd = 180, blau = 42, transparencia = 255),
            motivacio = "You need a teacher. I can show you the ways of the Force.",
            historia = "Rey, conegut pel nom de 'Agent Huntress', va emergir de les profunditats de South Valeriabury. Beneït per Hermes i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Crius, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Ab modi neque perferendis laboriosam soluta ducimus. Facilis iusto ullam reiciendis quas. Perferendis eos nesciunt vitae maiores facere harum qui.You get what you get and be happy with it",
            enMissio = true,
            forsa = 38,
            resistencia = 83,
            atac = 28,
            defensa = 58,
            vida = 7,
            agilitat = 8,
            experiencia = 37,
            reputacio = 79,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CAVALL
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "herpes zoster"
            ),
            historialBatalles = listOf(
                "Conflicte de East Tashinahaven",
                "Emboscada de East Lynwood",
                "Assalt de Daltonland",
                "Batalla de Christianside",
                "lluita de West Garrett"
            )
        ),
        Guerrer(
            id = "61dd52b4-2423-4ed4-a473-9335d5f9449d",
            nom = "Poe Dameron",
            teAlias = true,
            alias = "Nesoi Dance Dance Dance",
            idClan = "293bba0a-ef9b-49d4-ba62-d915108d24e3",
            foto = "https://picsum.photos/id/984/200/300?blur=1",
            color = ColorDescomposat(vermell = 232, verd = 216, blau = 208, transparencia = 255),
            motivacio = "Twice the pride, double the fall.",
            historia = "Poe Dameron, conegut pel nom de 'Huntress Skull', va emergir de les profunditats de Odellberg. Beneït per Demeter i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Mnemosyne, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Praesentium reprehenderit nostrum. Accusamus omnis quos natus inventore adipisci. Voluptate sapiente aperiam sint. Consectetur eius distinctio. Eum nobis veniam.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = true,
            forsa = 27,
            resistencia = 91,
            atac = 44,
            defensa = 84,
            vida = 4,
            agilitat = 44,
            experiencia = 21,
            reputacio = 38,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = emptyList(),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "cerebral thrombosis"
            ),
            historialBatalles = listOf(
                "Assalt de Olgatown",
                "Ofensiva de East Cecila",
                "Escaramussa de East Augustfort",
                "Escaramussa de Damionshire",
                "lluita de Blockton",
                "Conquesta de Erwinburgh"
            )
        ),
        Guerrer(
            id = "ee62f6f0-28d1-406c-905a-03d6a3460c0a",
            nom = "Leia Organa",
            teAlias = false,
            alias = "",
            idClan = "4ea8f647-19c0-463a-9394-95da75f1a60a",
            foto = "https://picsum.photos/id/745/200/300?blur=1",
            color = ColorDescomposat(vermell = 24, verd = 215, blau = 154, transparencia = 255),
            motivacio = "Help me Obi-Wan. You're my only hope",
            historia = "Leia Organa, conegut pel nom de 'Falcon of Hearts', va emergir de les profunditats de South Hollis. Beneït per Apollo i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Aura, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Delectus corrupti alias repellat enim iste voluptates. Perspiciatis sunt porro numquam eum accusamus blanditiis pariatur. Praesentium occaecati vel magnam quas possimus animi.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = true,
            forsa = 3,
            resistencia = 41,
            atac = 58,
            defensa = 50,
            vida = 17,
            agilitat = 56,
            experiencia = 25,
            reputacio = 51,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "influenza"
            ),
            historialBatalles = listOf(
                "Batalla de West Valentinestad",
                "Conquesta de North Rosalieview"
            )
        ),
        Guerrer(
            id = "697a3db1-3b5c-4e93-adad-b7ec223d8a36",
            nom = "Kanan Jarrus",
            teAlias = false,
            alias = "",
            idClan = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            foto = "https://picsum.photos/id/230/200/300?blur=1",
            color = ColorDescomposat(vermell = 16, verd = 243, blau = 187, transparencia = 255),
            motivacio = "Soong peetch alay. (It's too late.)",
            historia = "Kanan Jarrus, conegut pel nom de 'Ariel', va emergir de les profunditats de Granvillefort. Beneït per Artemis i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Dione, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Porro amet nam. Deserunt odit tempora non sapiente. Corporis nesciunt maiores id. Aut id aut. Quaerat nihil dicta cumque facilis aliquam impedit.Oh year... the Elder Blood can be fiery",
            enMissio = true,
            forsa = 93,
            resistencia = 33,
            atac = 22,
            defensa = 65,
            vida = 45,
            agilitat = 30,
            experiencia = 57,
            reputacio = 36,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.ARC
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "herpes simplex",
                "cholelithiasis",
                "chorio-epithelioma"
            ),
            historialBatalles = listOf(
                "Setge de Aufderharfort",
                "Emboscada de New Jacinda",
                "Enfrontament de Port Al"
            )
        ),
        Guerrer(
            id = "acbae571-e7d5-413a-9982-9a717b03559c",
            nom = "General Hux",
            teAlias = false,
            alias = "",
            idClan = "906f6f77-f115-4b7e-b5c3-229e3a4cdeef",
            foto = "https://picsum.photos/id/900/200/300?blur=1",
            color = ColorDescomposat(vermell = 183, verd = 235, blau = 46, transparencia = 255),
            motivacio = "Governor Tarkin, I should've expected to find you holding Vader's leash. I recognized your foul stench when I was brought on board.",
            historia = "General Hux, conegut pel nom de 'Annihilus III', va emergir de les profunditats de East Tyree. Beneït per Demeter i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Phoebe, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Nulla placeat error pariatur perferendis quis fugiat magni. Perspiciatis reprehenderit non et odio. Officia quos repellat numquam repellat. Alias voluptas dignissimos.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = false,
            forsa = 13,
            resistencia = 100,
            atac = 73,
            defensa = 88,
            vida = 25,
            agilitat = 12,
            experiencia = 49,
            reputacio = 49,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "extrauterine pregnancy",
                "pneumonia"
            ),
            historialBatalles = listOf(
                "Assalt de West Harryshire"
            )
        ),
        Guerrer(
            id = "80ef17ef-dd3c-41a0-b1a4-6cdff104cfbb",
            nom = "Asajj Ventress",
            teAlias = true,
            alias = "HermionedeWest Homer",
            idClan = "9282cdca-75a3-4742-b237-201b204ac24f",
            foto = "https://picsum.photos/id/769/200/300?blur=1",
            color = ColorDescomposat(vermell = 235, verd = 65, blau = 150, transparencia = 255),
            motivacio = "I am altering the deal. Pray I don't alter it any further.",
            historia = "Asajj Ventress, conegut pel nom de 'Northstar', va emergir de les profunditats de Georgettamouth. Beneït per Athena i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Astraeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Quasi error voluptatem modi numquam aspernatur doloribus. Aut autem eos velit placeat. Beatae aut beatae. Sint modi qui tenetur suscipit cumque. Saepe quo rerum.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 29,
            resistencia = 10,
            atac = 68,
            defensa = 26,
            vida = 89,
            agilitat = 93,
            experiencia = 67,
            reputacio = 94,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.EXPLORACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "concussion of brain",
                "concussion of brain"
            ),
            historialBatalles = listOf(
                "Ofensiva de Prestonshire",
                "lluita de Hesselchester",
                "lluita de Jennyland",
                "Campanya de Port Nikiaside",
                "Conflicte de Roderickborough",
                "lluita de New Andy",
                "Ofensiva de New Will"
            )
        ),
        Guerrer(
            id = "21d8a86c-042b-4578-879c-d43860b35a2c",
            nom = "Padme Amidala",
            teAlias = false,
            alias = "",
            idClan = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            foto = "https://picsum.photos/id/428/200/300?blur=1",
            color = ColorDescomposat(vermell = 107, verd = 150, blau = 251, transparencia = 255),
            motivacio = "It's a trap!",
            historia = "Padme Amidala, conegut pel nom de 'Star-Lord Fist', va emergir de les profunditats de Leannonbury. Beneït per Poseidon i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Iapetus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Fuga corrupti ratione a nobis molestias. Porro aliquam voluptas. Ab accusantium rerum similique expedita totam quo. Quidem vitae atque laboriosam natus quis adipisci qui. Voluptas reiciendis consequatur nihil aliquam.Oh year... the Elder Blood can be fiery",
            enMissio = true,
            forsa = 63,
            resistencia = 2,
            atac = 21,
            defensa = 3,
            vida = 76,
            agilitat = 22,
            experiencia = 5,
            reputacio = 54,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ESCUT
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "acne",
                "meningitis"
            ),
            historialBatalles = listOf(
                "Emboscada de Yukikomouth",
                "Batalla de Hodkiewiczview",
                "lluita de Kilbackmouth",
                "Emboscada de West Leona",
                "Campanya de Ceciliabury",
                "Emboscada de Kubside",
                "Campanya de Port Jeanna",
                "Setge de South Ted"
            )
        ),
        Guerrer(
            id = "3810c391-7c93-402f-a422-ee52152198b9",
            nom = "Qui-Gon Jinn",
            teAlias = true,
            alias = "Hades guinea pig",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/599/200/300?blur=1",
            color = ColorDescomposat(vermell = 112, verd = 28, blau = 61, transparencia = 255),
            motivacio = "I won't have you question my methods.",
            historia = "Qui-Gon Jinn, conegut pel nom de 'Nova III', va emergir de les profunditats de East Britteny. Beneït per Poseidon i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Mnemosyne, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Repellat exercitationem odit officiis perspiciatis totam dolorum nihil. Velit exercitationem quis. Quibusdam itaque sed beatae. Facilis repudiandae earum.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 71,
            resistencia = 62,
            atac = 52,
            defensa = 20,
            vida = 86,
            agilitat = 86,
            experiencia = 7,
            reputacio = 98,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA
            ),
            equipament = listOf(
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "rhinitis"
            ),
            historialBatalles = listOf(
                "Defensa de Port Lance",
                "Defensa de West Henryfurt",
                "Conquesta de North Glady",
                "Emboscada de West Addieshire",
                "Campanya de West Christeenstad",
                "Conquesta de Schillerfurt",
                "Conquesta de Caryland",
                "Assalt de West Dewayneland",
                "Defensa de Dexterhaven",
                "Conquesta de O'Reillyton"
            )
        ),
        Guerrer(
            id = "d05343dd-f953-4524-9706-8c2274fcf4ec",
            nom = "Darth Caedus",
            teAlias = true,
            alias = "Hephaestus minnow",
            idClan = "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
            foto = "https://picsum.photos/id/585/200/300?blur=1",
            color = ColorDescomposat(vermell = 121, verd = 235, blau = 180, transparencia = 255),
            motivacio = "The Force will be with you. Always.",
            historia = "Darth Caedus, conegut pel nom de 'Doctor Astro Boy Knight', va emergir de les profunditats de Weberview. Beneït per Artemis i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Menoetius, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Dolores modi distinctio. Ut itaque praesentium tempore. Ab quo nesciunt nostrum rerum iure id. Nulla praesentium odio molestias architecto nostrum corporis. Odit aperiam id architecto sit ut doloribus.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = true,
            forsa = 31,
            resistencia = 36,
            atac = 73,
            defensa = 80,
            vida = 59,
            agilitat = 42,
            experiencia = 6,
            reputacio = 94,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "varicose vein of lower limb"
            ),
            historialBatalles = listOf(
                "Assalt de Daughertyside",
                "Defensa de West Ashlynshire",
                "lluita de East Georgettabury",
                "Conquesta de Wunschtown"
            )
        ),
        Guerrer(
            id = "62f07814-e5b7-4a3e-8736-83e61561aa26",
            nom = "Vice Admiral Holdo",
            teAlias = true,
            alias = "Helios magenta",
            idClan = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            foto = "https://picsum.photos/id/897/200/300?blur=1",
            color = ColorDescomposat(vermell = 108, verd = 136, blau = 153, transparencia = 255),
            motivacio = "Careful, Ren, that your personal interests not interfere with orders from Leader Snoke.",
            historia = "Vice Admiral Holdo, conegut pel nom de 'Mr Gardner Eyes', va emergir de les profunditats de Kohlerberg. Beneït per Athena i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Iapetus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Saepe voluptatum minus. Nobis sequi a. Dicta saepe similique necessitatibus sed ipsa doloribus. Corrupti sapiente harum provident ipsam consequuntur vero veritatis. Minus ab recusandae nam magni.Damn, Eskel... you got an hourglass figure",
            enMissio = true,
            forsa = 69,
            resistencia = 47,
            atac = 85,
            defensa = 2,
            vida = 96,
            agilitat = 5,
            experiencia = 39,
            reputacio = 97,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "intracranial tumour",
                "varicella"
            ),
            historialBatalles = listOf(
                "Enfrontament de Eddieborough",
                "Assalt de Francisview",
                "lluita de East Blakestad",
                "Setge de Lake Hayden",
                "Campanya de Port Lamar",
                "Setge de Gottliebstad",
                "Enfrontament de Lake Yuko",
                "Batalla de West Prestonborough",
                "lluita de Adamsville",
                "Escaramussa de East Frankiefort"
            )
        ),
        Guerrer(
            id = "5e8c1f00-df22-4bb3-bc65-784c7d96bed7",
            nom = "Ezra Bridger",
            teAlias = true,
            alias = "Hades duck",
            idClan = "7d0a0220-ccd7-4b11-b9e6-daa6996a998d",
            foto = "https://picsum.photos/id/204/200/300?blur=1",
            color = ColorDescomposat(vermell = 62, verd = 91, blau = 137, transparencia = 255),
            motivacio = "There is a great disturbance in the Force.",
            historia = "Ezra Bridger, conegut pel nom de 'Magneto Machine', va emergir de les profunditats de East Gabrieleborough. Beneït per Hephaestus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Phoebe, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Expedita blanditiis veniam. Facere sed in. Quas tempora debitis eius rem qui.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = false,
            forsa = 76,
            resistencia = 75,
            atac = 76,
            defensa = 62,
            vida = 77,
            agilitat = 95,
            experiencia = 98,
            reputacio = 84,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA
            ),
            equipament = listOf(
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "premature rupture of membrane",
                "rupture of uterus"
            ),
            historialBatalles = listOf(
                "Conquesta de Lake Alexander",
                "Conflicte de Fredbury",
                "Setge de Lueilwitzview",
                "Campanya de New Yesenia",
                "lluita de Port Lakia",
                "Campanya de Danielport"
            )
        ),
        Guerrer(
            id = "441a407a-a53c-4e1b-8f52-1607c4b05abc",
            nom = "Darth Vader",
            teAlias = false,
            alias = "",
            idClan = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            foto = "https://picsum.photos/id/949/200/300?blur=1",
            color = ColorDescomposat(vermell = 200, verd = 66, blau = 21, transparencia = 255),
            motivacio = "Let's just say my master will always do what needs to be done. I'm not even sure how peacetime will agree with him.",
            historia = "Darth Vader, conegut pel nom de 'Mr Yellowjacket Claw', va emergir de les profunditats de Rolandoport. Beneït per Apollo i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Iapetus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Laboriosam impedit quisquam error debitis quaerat placeat placeat. Beatae tempore dignissimos. Inventore labore doloremque dolor est ut hic magnam. Illo autem laboriosam vitae nihil doloribus repellat hic.You get what you get and be happy with it",
            enMissio = true,
            forsa = 85,
            resistencia = 17,
            atac = 36,
            defensa = 7,
            vida = 61,
            agilitat = 65,
            experiencia = 10,
            reputacio = 48,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.CAVALL
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "intracranial hematoma",
                "rickets",
                "peritonsillar abscess"
            ),
            historialBatalles = listOf(
                "Emboscada de West Chong"
            )
        ),
        Guerrer(
            id = "31af5029-422f-40d2-b49b-941f3dbb4933",
            nom = "General Hux",
            teAlias = true,
            alias = "Lelantos azure",
            idClan = "f93a0f83-a80f-4a75-9cde-4bc00b70ba98",
            foto = "https://picsum.photos/id/481/200/300?blur=1",
            color = ColorDescomposat(vermell = 197, verd = 45, blau = 58, transparencia = 255),
            motivacio = "Remember your focus determines your reality.",
            historia = "General Hux, conegut pel nom de 'Predator Fist', va emergir de les profunditats de West Kasey. Beneït per Athena i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Clymene, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Ipsa consequatur soluta. Tempore accusamus voluptates eum quae excepturi nesciunt. Architecto porro qui soluta tenetur. Temporibus nemo facere pariatur consectetur. Amet maiores ullam quibusdam esse fugit libero.I'll stick me boot so far up yer arse your tongue'll taste like wench twat",
            enMissio = true,
            forsa = 0,
            resistencia = 38,
            atac = 56,
            defensa = 20,
            vida = 89,
            agilitat = 67,
            experiencia = 55,
            reputacio = 23,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "Cushing's syndrome",
                "chorio-epithelioma"
            ),
            historialBatalles = listOf(
                "Invasió de New Stefania",
                "Escaramussa de Whitneyberg",
                "Defensa de East Sadye",
                "Ofensiva de Schinnerville",
                "Escaramussa de Lake Vitotown",
                "Conflicte de Samanthabury",
                "Conquesta de Strackeshire",
                "lluita de Douglasberg"
            )
        ),
        Guerrer(
            id = "e137d13a-101e-4d3a-8513-984886bdb031",
            nom = "Grand Admiral Thrawn",
            teAlias = false,
            alias = "",
            idClan = "c5405eb0-0421-4812-8a31-430943361cea",
            foto = "https://picsum.photos/id/747/200/300?blur=1",
            color = ColorDescomposat(vermell = 242, verd = 131, blau = 191, transparencia = 255),
            motivacio = "But how could they be jamming us if they don't know that we're coming?",
            historia = "Grand Admiral Thrawn, conegut pel nom de 'Atom', va emergir de les profunditats de Jeraldchester. Beneït per Artemis i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Rhea, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Repellendus repudiandae eveniet placeat repellat. Quos optio nisi ducimus eum accusamus rerum. Reiciendis excepturi dolor voluptatem et vitae possimus. Perferendis non ut adipisci ut optio.Hide the wenches, Witcher's coming!!",
            enMissio = false,
            forsa = 23,
            resistencia = 20,
            atac = 75,
            defensa = 39,
            vida = 28,
            agilitat = 53,
            experiencia = 98,
            reputacio = 96,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.EXPLORACIO,
                Guerrer.Habilitat.MAGIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "angioma",
                "allergic purpura",
                "intracranial hematoma",
                "typhoid"
            ),
            historialBatalles = listOf(
                "Escaramussa de East Carlton",
                "Setge de South Clarita",
                "Emboscada de Reggiefurt",
                "lluita de North Alphonse",
                "Defensa de East Tarshabury",
                "Conquesta de Walshstad",
                "Conflicte de Rippinborough",
                "Conquesta de Gradyside"
            )
        ),
        Guerrer(
            id = "78a04456-b2b2-45c6-9ae3-ca426ad14341",
            nom = "Boba Fett",
            teAlias = true,
            alias = "Iapetus violet",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/780/200/300?blur=1",
            color = ColorDescomposat(vermell = 106, verd = 84, blau = 233, transparencia = 255),
            motivacio = "That's no moon. It's a space station.",
            historia = "Boba Fett, conegut pel nom de 'The Forge Woman', va emergir de les profunditats de Port Felipaburgh. Beneït per Hades i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Selene, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Ipsum earum accusantium ipsum dolores. Minima dignissimos consequuntur atque magnam. Nisi officia culpa. Nihil deleniti harum. Molestias exercitationem sed.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 74,
            resistencia = 85,
            atac = 57,
            defensa = 31,
            vida = 65,
            agilitat = 75,
            experiencia = 11,
            reputacio = 21,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "anaphylactic purpura",
                "eczema",
                "infective endocarditis",
                "drug eruption"
            ),
            historialBatalles = listOf(
                "Escaramussa de Ratketon",
                "Conflicte de West Kristelchester",
                "Assalt de Langworthhaven"
            )
        ),
        Guerrer(
            id = "d030ad0e-ca3b-4d63-b660-e0202c993269",
            nom = "Sheev Palpatine",
            teAlias = true,
            alias = "Erebus Unweaving the Rainbow",
            idClan = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            foto = "https://picsum.photos/id/959/200/300?blur=1",
            color = ColorDescomposat(vermell = 161, verd = 142, blau = 159, transparencia = 255),
            motivacio = "The senate will decide your fate.",
            historia = "Sheev Palpatine, conegut pel nom de 'Trickster', va emergir de les profunditats de Beierbury. Beneït per Hermes i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Metis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Molestias nesciunt odio odio amet culpa. Distinctio autem minus atque totam esse. Harum amet assumenda soluta soluta sunt nulla nesciunt.No Lollygagin'!",
            enMissio = true,
            forsa = 51,
            resistencia = 71,
            atac = 37,
            defensa = 35,
            vida = 48,
            agilitat = 39,
            experiencia = 19,
            reputacio = 43,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "obstruction of larynx"
            ),
            historialBatalles = listOf(
                "lluita de Aliciahaven",
                "lluita de Hauckburgh"
            )
        ),
        Guerrer(
            id = "1cfb0e6c-56a4-44e5-a223-5cbf8eceb2f7",
            nom = "Leia Organa",
            teAlias = false,
            alias = "",
            idClan = "148829b2-0aa9-4101-b0ac-8c213264b37c",
            foto = "https://picsum.photos/id/224/200/300?blur=1",
            color = ColorDescomposat(vermell = 130, verd = 9, blau = 97, transparencia = 255),
            motivacio = "You can run, but you'll only die tired.",
            historia = "Leia Organa, conegut pel nom de 'Supah Granny Goodness', va emergir de les profunditats de Edwardville. Beneït per Artemis i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Epimetheus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Quas nam consequatur nisi tempora voluptatibus. Numquam libero ipsam voluptatibus exercitationem. Officiis officia vel nemo minus recusandae quisquam eos. Neque et libero.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 42,
            resistencia = 62,
            atac = 73,
            defensa = 64,
            vida = 33,
            agilitat = 14,
            experiencia = 95,
            reputacio = 74,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "hyperthyroidism",
                "neurosis",
                "furuncle of nasalvestibule"
            ),
            historialBatalles = listOf(
                "Conflicte de Minhshire",
                "Ofensiva de Omarfurt",
                "Ofensiva de Deckowview",
                "Assalt de Ortizton",
                "Ofensiva de North Chelseybury",
                "Campanya de North Mitchellfort",
                "Conflicte de New Solport",
                "Setge de New Art",
                "Escaramussa de Gaylordside"
            )
        ),
        Guerrer(
            id = "d37e3574-5ff9-4429-ac36-b86310313546",
            nom = "Wedge Antilles",
            teAlias = true,
            alias = "Aura green",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/177/200/300?blur=1",
            color = ColorDescomposat(vermell = 38, verd = 34, blau = 114, transparencia = 255),
            motivacio = "Bounty hunters! We don't need this scum.",
            historia = "Wedge Antilles, conegut pel nom de 'Onslaught Claw', va emergir de les profunditats de Marcosmouth. Beneït per Hestia i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Themis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Dolores excepturi inventore vel iste rerum. Modi praesentium repellendus. Porro suscipit nemo quaerat.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = false,
            forsa = 20,
            resistencia = 26,
            atac = 55,
            defensa = 43,
            vida = 33,
            agilitat = 14,
            experiencia = 98,
            reputacio = 89,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "neurasthenia",
                "intracranial hematoma"
            ),
            historialBatalles = listOf(
                "Emboscada de North Lorileeton",
                "Escaramussa de West Dale"
            )
        ),
        Guerrer(
            id = "7e86ca89-4c35-4b92-9740-babf075925c8",
            nom = "Finn",
            teAlias = false,
            alias = "",
            idClan = "865a8a19-9f29-48c2-81dd-109f5cf28873",
            foto = "https://picsum.photos/id/362/200/300?blur=1",
            color = ColorDescomposat(vermell = 231, verd = 72, blau = 193, transparencia = 255),
            motivacio = "I'm backwards you filthy furball!",
            historia = "Finn, conegut pel nom de 'Dash', va emergir de les profunditats de McCulloughmouth. Beneït per Athena i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Pallas, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Voluptate ratione aut inventore. Ab dolor illum. Incidunt adipisci occaecati magnam assumenda cupiditate. Quasi suscipit ullam voluptatibus libero quia in. Debitis a asperiores.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 37,
            resistencia = 95,
            atac = 96,
            defensa = 50,
            vida = 97,
            agilitat = 59,
            experiencia = 66,
            reputacio = 75,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "megaloblastic anemia",
                "acute perforation of gastro-duodenal"
            ),
            historialBatalles = listOf(
                "Batalla de Port Almeda",
                "Escaramussa de North Bernardhaven",
                "Ofensiva de Daltonstad",
                "Setge de Alfredaland",
                "lluita de Rethaport"
            )
        ),
        Guerrer(
            id = "7b3a092c-5043-4a02-8071-fa3c598205b1",
            nom = "Sabine Wren",
            teAlias = true,
            alias = "PenelopedeNew Changborough",
            idClan = "c5405eb0-0421-4812-8a31-430943361cea",
            foto = "https://picsum.photos/id/231/200/300?blur=1",
            color = ColorDescomposat(vermell = 235, verd = 15, blau = 19, transparencia = 255),
            motivacio = "Now, witness the power of this fully operational battle station.",
            historia = "Sabine Wren, conegut pel nom de 'Thundra', va emergir de les profunditats de East Carroll. Beneït per Ares i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Metis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Repellendus laudantium dignissimos odio explicabo architecto nulla. Dolorem fuga autem rerum sint optio quo officiis. Est aliquam temporibus magni atque quaerat alias vero. Sint eos fugiat voluptates debitis ea tenetur.No Lollygagin'!",
            enMissio = false,
            forsa = 55,
            resistencia = 0,
            atac = 10,
            defensa = 62,
            vida = 44,
            agilitat = 39,
            experiencia = 75,
            reputacio = 17,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "carcinoma of nasphyarynx",
                "iron deficiency anemia",
                "edema-proteinuria-hypertension"
            ),
            historialBatalles = listOf(
                "lluita de Nienowland",
                "Enfrontament de Neilmouth",
                "Invasió de Tracistad",
                "Setge de Port Irmaburgh",
                "Assalt de Jaysonshire",
                "Setge de Lake Sixtachester"
            )
        ),
        Guerrer(
            id = "362adbac-e0c8-44d1-b805-391fc0fc4ab9",
            nom = "Kanan Jarrus",
            teAlias = false,
            alias = "",
            idClan = "73248009-2372-4973-b50b-6f6c87eb0dcf",
            foto = "https://picsum.photos/id/453/200/300?blur=1",
            color = ColorDescomposat(vermell = 168, verd = 243, blau = 196, transparencia = 255),
            motivacio = "Twice the pride, double the fall.",
            historia = "Kanan Jarrus, conegut pel nom de 'Agent Triton', va emergir de les profunditats de Hillsfurt. Beneït per Aphrodite i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Tethys, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Aperiam enim quaerat distinctio molestias. Et blanditiis atque magnam ipsum. A saepe praesentium veniam commodi in dolorem vero.No Lollygagin'!",
            enMissio = true,
            forsa = 8,
            resistencia = 25,
            atac = 92,
            defensa = 21,
            vida = 41,
            agilitat = 96,
            experiencia = 47,
            reputacio = 0,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.GENERAL,
            debilitats = listOf(
                "sepsis of the newborn",
                "hyperopia",
                "placenta previa"
            ),
            historialBatalles = listOf(
                "Campanya de O'Konburgh",
                "Campanya de Rileyshire",
                "lluita de East Antwan",
                "Enfrontament de Port Gilbertotown",
                "Invasió de McClurestad",
                "Emboscada de Rosendoburgh"
            )
        ),
        Guerrer(
            id = "b70c85cb-2fc2-4c92-bc0a-e05cbba107d0",
            nom = "Grand Moff Tarkin",
            teAlias = true,
            alias = "HecubadeHayleyshire",
            idClan = "865a8a19-9f29-48c2-81dd-109f5cf28873",
            foto = "https://picsum.photos/id/751/200/300?blur=1",
            color = ColorDescomposat(vermell = 96, verd = 225, blau = 140, transparencia = 255),
            motivacio = "You’ll be malfunctioning within a day, you nearsighted scrap pile.",
            historia = "Grand Moff Tarkin, conegut pel nom de 'Mr Granny Goodness Lord', va emergir de les profunditats de New Riley. Beneït per Hera i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Coeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Cupiditate doloremque illum et suscipit assumenda atque. Placeat rerum expedita expedita iusto quibusdam ad. Hic magnam illo fuga modi veritatis quos. Debitis omnis pariatur dolore culpa facere animi. At veniam et sapiente laborum.Hide the wenches, Witcher's coming!!",
            enMissio = true,
            forsa = 25,
            resistencia = 77,
            atac = 66,
            defensa = 18,
            vida = 36,
            agilitat = 53,
            experiencia = 53,
            reputacio = 15,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = emptyList(),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "anaphylaxis",
                "migraine",
                "cerebral hemorrhage"
            ),
            historialBatalles = listOf(
                "Batalla de Port Dickbury",
                "Defensa de Waltonmouth",
                "Conquesta de North Julianneport"
            )
        ),
        Guerrer(
            id = "b980a360-bf2c-433e-9f78-4476e4f8861e",
            nom = "Rose Tico",
            teAlias = false,
            alias = "",
            idClan = "7ffb1c2c-021c-46df-b97f-de0b2c87ae53",
            foto = "https://picsum.photos/id/307/200/300?blur=1",
            color = ColorDescomposat(vermell = 253, verd = 19, blau = 50, transparencia = 255),
            motivacio = "You have failed me for the last time, Admiral.",
            historia = "Rose Tico, conegut pel nom de 'Phantom Girl', va emergir de les profunditats de Port Denis. Beneït per Aphrodite i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Metis, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Quaerat voluptatibus doloribus reprehenderit nostrum neque. Ut ea ipsum. Praesentium sapiente asperiores voluptate iure. Quas suscipit ipsam in maxime.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 86,
            resistencia = 35,
            atac = 81,
            defensa = 20,
            vida = 87,
            agilitat = 26,
            experiencia = 74,
            reputacio = 97,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.MAGIA
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "pancreatitis",
                "tonsillitis"
            ),
            historialBatalles = listOf(
                "Ofensiva de Quigleyland",
                "Enfrontament de Osvaldohaven",
                "Invasió de New Rodrigo",
                "Conquesta de Lake Franklin",
                "Conflicte de Dennyport",
                "Conquesta de Adelineton",
                "Campanya de Zandrafort",
                "lluita de New Angelita"
            )
        ),
        Guerrer(
            id = "776bd798-b4a2-49cc-bf8f-8a4fe15cd783",
            nom = "Kanan Jarrus",
            teAlias = false,
            alias = "",
            idClan = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            foto = "https://picsum.photos/id/243/200/300?blur=1",
            color = ColorDescomposat(vermell = 93, verd = 128, blau = 133, transparencia = 255),
            motivacio = "Why you slimy, double-crossing, no-good swindler. You've got a lot of guts coming here, after what you pulled.",
            historia = "Kanan Jarrus, conegut pel nom de 'Wolverine', va emergir de les profunditats de East Jalisa. Beneït per Hades i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Perses, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Ipsa ea possimus temporibus quas. Iusto quis odit suscipit autem maxime ad. Odit consequuntur suscipit. A voluptatum velit. Dolor sapiente occaecati illo.No Lollygagin'!",
            enMissio = true,
            forsa = 67,
            resistencia = 62,
            atac = 29,
            defensa = 96,
            vida = 58,
            agilitat = 10,
            experiencia = 10,
            reputacio = 25,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.CAVALL,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "bed sore",
                "anaphylactic purpura"
            ),
            historialBatalles = listOf(
                "Enfrontament de Thompsonshire"
            )
        ),
        Guerrer(
            id = "918d9084-a81c-4711-882e-3980bd39c796",
            nom = "Finn",
            teAlias = true,
            alias = "AndromachedeLinwoodland",
            idClan = "1805a80b-d827-4817-9d32-b7058825668b",
            foto = "https://picsum.photos/id/295/200/300?blur=1",
            color = ColorDescomposat(vermell = 149, verd = 221, blau = 163, transparencia = 255),
            motivacio = "Would somebody get this big walking carpet out of my way?",
            historia = "Finn, conegut pel nom de 'Rick Flag Ivy', va emergir de les profunditats de West Hiram. Beneït per Zeus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Helios, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Neque quidem cum aliquam eaque enim adipisci. Adipisci debitis quas quod nihil voluptates similique. Hic sit facilis aspernatur veritatis necessitatibus. Et doloribus architecto.You get what you get and be happy with it",
            enMissio = false,
            forsa = 20,
            resistencia = 59,
            atac = 36,
            defensa = 70,
            vida = 81,
            agilitat = 78,
            experiencia = 75,
            reputacio = 77,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "necrotic enterocolitis of newborn",
                "purulent meningitis",
                "psoriasis",
                "cerebral hemorrhage"
            ),
            historialBatalles = listOf(
                "Setge de Lake Donovan",
                "Campanya de Jerdefort"
            )
        ),
        Guerrer(
            id = "83d8e3c3-f601-4b91-8bb7-c031dbcb3cc5",
            nom = "Jar Jar Binks",
            teAlias = true,
            alias = "Cronus purple",
            idClan = "2524b7f4-e97b-4ac6-b430-31ce7e481c46",
            foto = "https://picsum.photos/id/853/200/300?blur=1",
            color = ColorDescomposat(vermell = 173, verd = 239, blau = 6, transparencia = 255),
            motivacio = "Give in to your anger. With each passing moment you make yourself more my servant.",
            historia = "Jar Jar Binks, conegut pel nom de 'Longshot', va emergir de les profunditats de Celestinefort. Beneït per Hestia i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Rhea, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Fugiat nam excepturi nisi cumque ipsam odit. Vitae ipsa eos mollitia consequatur. Ipsam exercitationem mollitia tempore. Unde dolorem distinctio distinctio minus veritatis eius.Oh year... the Elder Blood can be fiery",
            enMissio = true,
            forsa = 8,
            resistencia = 13,
            atac = 69,
            defensa = 27,
            vida = 9,
            agilitat = 69,
            experiencia = 33,
            reputacio = 73,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.SOLDAT,
            debilitats = listOf(
                "placental abruption",
                "eczema",
                "craniocerebral injury",
                "meningitis"
            ),
            historialBatalles = listOf(
                "Emboscada de New Stanleyville",
                "Conquesta de Port Phoebeshire"
            )
        ),
        Guerrer(
            id = "2d6cda0e-181f-4348-939c-6a5d9734c858",
            nom = "Hera Syndulla",
            teAlias = false,
            alias = "",
            idClan = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            foto = "https://picsum.photos/id/672/200/300?blur=1",
            color = ColorDescomposat(vermell = 198, verd = 26, blau = 228, transparencia = 255),
            motivacio = "I have a really bad feeling about this.",
            historia = "Hera Syndulla, conegut pel nom de 'Nova Strange', va emergir de les profunditats de Danielberg. Beneït per Dionysus i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Atlas, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Voluptatem ad sequi cumque. Aspernatur animi sit dicta labore quae iure. Magnam sapiente vitae praesentium quo. Veniam provident dolorum. Ratione minus veritatis cum est eligendi fugiat debitis.Just five more minutes… Is it 1358 yet? No? Then fuck off!",
            enMissio = false,
            forsa = 53,
            resistencia = 9,
            atac = 51,
            defensa = 57,
            vida = 79,
            agilitat = 13,
            experiencia = 96,
            reputacio = 84,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.DAGA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "rickets"
            ),
            historialBatalles = listOf(
                "Escaramussa de Delorsetown",
                "Batalla de Schmidtberg",
                "Invasió de South Princessborough",
                "Setge de Grimesland",
                "Campanya de Jonshire",
                "Assalt de North Maria",
                "Campanya de Clotildeberg"
            )
        ),
        Guerrer(
            id = "e5c1e946-89d5-4372-abb5-8076f7e7c3d3",
            nom = "Nute Gunray",
            teAlias = true,
            alias = "MedeadeEast Armando",
            idClan = "9282cdca-75a3-4742-b237-201b204ac24f",
            foto = "https://picsum.photos/id/848/200/300?blur=1",
            color = ColorDescomposat(vermell = 212, verd = 174, blau = 100, transparencia = 255),
            motivacio = "Would somebody get this big walking carpet out of my way?",
            historia = "Nute Gunray, conegut pel nom de 'Silverclaw', va emergir de les profunditats de South Maryanneton. Beneït per Hermes i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Atlas, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Deleniti illo velit nulla aperiam animi. Dolorum quas nostrum sapiente. Mollitia perspiciatis expedita illo nam. Maiores laudantium doloribus reprehenderit.You get what you get and be happy with it",
            enMissio = true,
            forsa = 23,
            resistencia = 36,
            atac = 13,
            defensa = 17,
            vida = 82,
            agilitat = 34,
            experiencia = 46,
            reputacio = 18,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.DAGA,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.LLEGENDA,
            debilitats = listOf(
                "nasal sinusitis",
                "progressive muscular dystrophy",
                "poliomyelitis",
                "acne"
            ),
            historialBatalles = listOf(
                "Emboscada de Abernathyside"
            )
        ),
        Guerrer(
            id = "04447499-784d-43f7-9e07-474380cd41be",
            nom = "Jar Jar Binks",
            teAlias = true,
            alias = "Zeus cricket",
            idClan = "73248009-2372-4973-b50b-6f6c87eb0dcf",
            foto = "https://picsum.photos/id/324/200/300?blur=1",
            color = ColorDescomposat(vermell = 147, verd = 241, blau = 138, transparencia = 255),
            motivacio = "Careful, Ren, that your personal interests not interfere with orders from Leader Snoke.",
            historia = "Jar Jar Binks, conegut pel nom de 'The Heat Wave Knight', va emergir de les profunditats de Strosinview. Beneït per Poseidon i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Epimetheus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Facere nobis aperiam alias perspiciatis. Ea culpa ipsum ea at tempora assumenda. Molestias non rem sequi modi. Totam occaecati est mollitia ad nulla magnam totam. Praesentium natus sequi quo hic quia nemo quidem.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 28,
            resistencia = 77,
            atac = 89,
            defensa = 7,
            vida = 94,
            agilitat = 65,
            experiencia = 91,
            reputacio = 71,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ESCUT,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.NOVELL,
            debilitats = listOf(
                "premature infant",
                "ancylostomiasis",
                "amniotic fluid embolism"
            ),
            historialBatalles = listOf(
                "Conflicte de Gerrishire",
                "Assalt de Demetriachester"
            )
        ),
        Guerrer(
            id = "26a228f8-c589-4526-ae10-cb6dc4e1e9ae",
            nom = "Captain Phasma",
            teAlias = false,
            alias = "",
            idClan = "906f6f77-f115-4b7e-b5c3-229e3a4cdeef",
            foto = "https://picsum.photos/id/676/200/300?blur=1",
            color = ColorDescomposat(vermell = 250, verd = 130, blau = 30, transparencia = 255),
            motivacio = "Mesa day startin pretty okee-day with a brisky morning munchy, then BOOM! Gettin very scared and grabbin that Jedi and POW! Mesa here! Mesa gettin' very very scared!",
            historia = "Captain Phasma, conegut pel nom de 'Longshot Skull', va emergir de les profunditats de Lake Erminiastad. Beneït per Aphrodite i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Ophion, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Harum eius illo nam. Animi earum est nemo beatae. Voluptatem quibusdam facilis ut maxime. Hic sit blanditiis.Finish all your business before you die. Bid loved ones farewell. Write your will. Apologize to those you’ve wronged. Otherwise, you’ll never truly leave this world.",
            enMissio = true,
            forsa = 24,
            resistencia = 4,
            atac = 81,
            defensa = 11,
            vida = 47,
            agilitat = 43,
            experiencia = 96,
            reputacio = 11,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT
            ),
            equipament = listOf(
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.MARTELL,
                Guerrer.Equipament.FONDA
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "migraine"
            ),
            historialBatalles = listOf(
                "Conquesta de Bartellberg",
                "Defensa de Funkville",
                "lluita de Tomekaside",
                "Invasió de West Magdalena",
                "Defensa de Greenfelderton",
                "Conflicte de Prestonmouth",
                "lluita de South Xiomarabury",
                "Defensa de West Pearlene",
                "Campanya de North Lorineshire",
                "Campanya de Jakubowskifort"
            )
        ),
        Guerrer(
            id = "0e6ec82a-a5b7-44a7-89cb-322d9b95c0b0",
            nom = "Darth Caedus",
            teAlias = false,
            alias = "",
            idClan = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            foto = "https://picsum.photos/id/981/200/300?blur=1",
            color = ColorDescomposat(vermell = 215, verd = 23, blau = 49, transparencia = 255),
            motivacio = "Just for once, let me look on you with my own eyes.",
            historia = "Darth Caedus, conegut pel nom de 'Titan', va emergir de les profunditats de Mooreberg. Beneït per Athena i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Guerra Ancestral. Enfrontant-se al terrible Menoetius, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Repudiandae quaerat adipisci. Velit libero dolor tempora voluptate id excepturi. Accusantium eius dicta eius vitae et explicabo. Pariatur asperiores qui nihil debitis fuga minima.Oh year... the Elder Blood can be fiery",
            enMissio = true,
            forsa = 8,
            resistencia = 89,
            atac = 49,
            defensa = 70,
            vida = 7,
            agilitat = 98,
            experiencia = 80,
            reputacio = 84,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.ESPIONATGE
            ),
            equipament = listOf(
                Guerrer.Equipament.DESTRAL,
                Guerrer.Equipament.CASC,
                Guerrer.Equipament.POCIO_CURACIO,
                Guerrer.Equipament.MARTELL
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "paranoid psychosis",
                "epilepsy",
                "anaphylaxis"
            ),
            historialBatalles = listOf(
                "Emboscada de South Versie",
                "Campanya de Port Zachery",
                "Defensa de Kubchester",
                "Batalla de Josefside",
                "Enfrontament de East Huey",
                "Enfrontament de East Remedios",
                "Escaramussa de Larrybury",
                "Conquesta de Germanmouth",
                "Enfrontament de East Brenda"
            )
        ),
        Guerrer(
            id = "685f28b9-5505-46c3-9264-490fe06e083d",
            nom = "Jango Fett",
            teAlias = true,
            alias = "Pallas silver",
            idClan = "c5405eb0-0421-4812-8a31-430943361cea",
            foto = "https://picsum.photos/id/169/200/300?blur=1",
            color = ColorDescomposat(vermell = 149, verd = 83, blau = 153, transparencia = 255),
            motivacio = "You’ll be malfunctioning within a day, you nearsighted scrap pile.",
            historia = "Jango Fett, conegut pel nom de 'Ripcord', va emergir de les profunditats de Lake Peter. Beneït per Dionysus i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Astraeus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Sit consectetur quibusdam doloribus. Consequuntur debitis maiores nihil ullam. Excepturi praesentium distinctio doloremque sapiente deserunt illum.No Lollygagin'!",
            enMissio = true,
            forsa = 51,
            resistencia = 23,
            atac = 84,
            defensa = 43,
            vida = 45,
            agilitat = 90,
            experiencia = 88,
            reputacio = 95,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.VIGILANCIA,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.CAVALL
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "psychosis",
                "progressive muscular dystrophy",
                "gout",
                "vulvitis"
            ),
            historialBatalles = listOf(
                "Emboscada de Vincetown",
                "Batalla de East Tijuana",
                "Conflicte de East Angelo"
            )
        ),
        Guerrer(
            id = "09e04250-f823-413a-a219-0d5b5d3cb5f9",
            nom = "Yoda",
            teAlias = false,
            alias = "",
            idClan = "9282cdca-75a3-4742-b237-201b204ac24f",
            foto = "https://picsum.photos/id/184/200/300?blur=1",
            color = ColorDescomposat(vermell = 125, verd = 152, blau = 227, transparencia = 255),
            motivacio = "The Republic doesn't exist out here. We must survive on our own.",
            historia = "Yoda, conegut pel nom de 'Fixer', va emergir de les profunditats de Lake Shanekahaven. Beneït per Ares i armat amb una espasa de foc que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Asteria, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Nam nobis sint perspiciatis. Voluptates sit voluptas nam nulla. Quam commodi ut minus adipisci harum quod. Rem nobis veritatis magni vitae ipsam quas.You get what you get and be happy with it",
            enMissio = true,
            forsa = 20,
            resistencia = 64,
            atac = 44,
            defensa = 66,
            vida = 22,
            agilitat = 28,
            experiencia = 57,
            reputacio = 53,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.MAGIA,
                Guerrer.Habilitat.CURACIO
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARC
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "concussion of brain",
                "cardiac arrhythmia",
                "hemophilia"
            ),
            historialBatalles = listOf(
                "Campanya de Daniton",
                "Ofensiva de Gorczanyborough",
                "Conflicte de Hassieberg",
                "Emboscada de West Stephenstad",
                "Batalla de Cruickshanktown",
                "Batalla de Noelville",
                "Defensa de New Luisview",
                "Enfrontament de East Melvintown",
                "Defensa de Ronbury",
                "Batalla de Port Sadyeshire"
            )
        ),
        Guerrer(
            id = "49da347c-0a9e-42aa-8653-4ecc2dfee7bf",
            nom = "Admiral Ackbar",
            teAlias = true,
            alias = "Hades buffalo",
            idClan = "f8a04957-21ba-4d74-a80e-d85bc68b0b77",
            foto = "https://picsum.photos/id/264/200/300?blur=1",
            color = ColorDescomposat(vermell = 243, verd = 48, blau = 164, transparencia = 255),
            motivacio = "Now, witness the power of this fully operational battle station.",
            historia = "Admiral Ackbar, conegut pel nom de 'Booster Gold the Fated', va emergir de les profunditats de New Jarred. Beneït per Apollo i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant el Setge de Ferro. Enfrontant-se al terrible Eos, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Neque odio a provident. Molestias labore iure ad placeat optio doloremque. Voluptate esse reprehenderit cumque. Soluta animi delectus possimus natus natus. Ipsum inventore nemo quisquam fugit distinctio dolor excepturi.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 44,
            resistencia = 26,
            atac = 98,
            defensa = 1,
            vida = 96,
            agilitat = 66,
            experiencia = 16,
            reputacio = 45,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.ESPIONATGE,
                Guerrer.Habilitat.CURACIO,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.ARC,
                Guerrer.Equipament.ARMADURA
            ),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "megaloblastic anemia"
            ),
            historialBatalles = listOf(
                "Ofensiva de Port Orvilleburgh",
                "Campanya de Rebecaville",
                "Escaramussa de Port Martyland",
                "Batalla de Eberthaven",
                "Invasió de Port Marylouside",
                "Setge de North Rossstad",
                "Conquesta de Hudsonchester"
            )
        ),
        Guerrer(
            id = "495dd633-3f44-49ab-9893-82b585b00c3a",
            nom = "Bendu",
            teAlias = false,
            alias = "",
            idClan = "267a188c-1fbb-4ebe-b3f8-11316568245d",
            foto = "https://picsum.photos/id/487/200/300?blur=1",
            color = ColorDescomposat(vermell = 184, verd = 94, blau = 48, transparencia = 255),
            motivacio = "Somebody has to save our skins. Into the garbage chute, flyboy!",
            historia = "Bendu, conegut pel nom de 'Colin Wagner', va emergir de les profunditats de New Busterfort. Beneït per Aphrodite i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Crius, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Nam libero sequi consectetur. Beatae fugiat modi atque iusto. Quos enim nulla animi eligendi in.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 24,
            resistencia = 49,
            atac = 82,
            defensa = 81,
            vida = 4,
            agilitat = 26,
            experiencia = 55,
            reputacio = 54,
            habilitatsEspecials = emptyList(),
            equipament = emptyList(),
            rangMilitar = Guerrer.Rang.CAP,
            debilitats = listOf(
                "psychosis",
                "abdominal external hernia",
                "drug eruption",
                "psoriasis"
            ),
            historialBatalles = listOf(
                "Campanya de Shanahanstad",
                "Assalt de New Domingofurt",
                "Conflicte de Deberaview",
                "Escaramussa de West Sebastianstad",
                "Conquesta de South Kevenberg"
            )
        ),
        Guerrer(
            id = "2f5d2586-2f0e-4fae-a6d9-37558dc95d4b",
            nom = "Supreme Leader Snoke",
            teAlias = false,
            alias = "",
            idClan = "832a77a4-c824-4cfb-acf4-8e45c710b9b3",
            foto = "https://picsum.photos/id/992/200/300?blur=1",
            color = ColorDescomposat(vermell = 245, verd = 94, blau = 239, transparencia = 255),
            motivacio = "The Republic doesn't exist out here. We must survive on our own.",
            historia = "Supreme Leader Snoke, conegut pel nom de 'Mr Tempest the Fated', va emergir de les profunditats de Krismouth. Beneït per Zeus i armat amb una destral èpica que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Epimetheus, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Iste nisi et quibusdam fugiat eum eum. Voluptas delectus quia blanditiis et. Quis excepturi beatae deserunt corrupti quod nostrum nulla.Damn, Eskel... you got an hourglass figure",
            enMissio = false,
            forsa = 37,
            resistencia = 93,
            atac = 84,
            defensa = 2,
            vida = 78,
            agilitat = 67,
            experiencia = 12,
            reputacio = 78,
            habilitatsEspecials = listOf(
                Guerrer.Habilitat.COMBAT,
                Guerrer.Habilitat.ESTRATEGIA,
                Guerrer.Habilitat.SIGIL
            ),
            equipament = listOf(
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.CAVALL
            ),
            rangMilitar = Guerrer.Rang.VETERA,
            debilitats = listOf(
                "Parkinson's disease",
                "pharyngitis"
            ),
            historialBatalles = listOf(
                "Setge de North Austinberg",
                "Enfrontament de Kaylenemouth",
                "Escaramussa de East Houston",
                "Emboscada de Edenberg",
                "Batalla de New Darrelberg",
                "Escaramussa de North Faustino",
                "Campanya de South Kalachester"
            )
        ),
        Guerrer(
            id = "6d6953ac-2562-4caa-9de5-6339fa7b38e7",
            nom = "Galen Erso",
            teAlias = false,
            alias = "",
            idClan = "1805a80b-d827-4817-9d32-b7058825668b",
            foto = "https://picsum.photos/id/657/200/300?blur=1",
            color = ColorDescomposat(vermell = 97, verd = 32, blau = 47, transparencia = 255),
            motivacio = "Careful, Ren, that your personal interests not interfere with orders from Leader Snoke.",
            historia = "Galen Erso, conegut pel nom de 'Iron Fist', va emergir de les profunditats de Lake Kandy. Beneït per Zeus i armat amb una arc celestial que mai no falla, el seu destí es va forjar durant la Batalla dels Cels. Enfrontant-se al terrible Styx, el guerrer va demostrar un coratge sense limits. Les seves gestes són cantades pels bards en totes les tavernes del regne, i el seu nom encara fa tremolar els enemics de la llibertat. La seva llegenda és eterna com les estrelles que il·luminen la nit.Recusandae temporibus mollitia esse. Esse libero quaerat. Doloribus laboriosam magni enim quis eius. Porro quo sit. Fugiat iste tenetur perferendis dolores.Oh year... the Elder Blood can be fiery",
            enMissio = false,
            forsa = 83,
            resistencia = 26,
            atac = 72,
            defensa = 40,
            vida = 30,
            agilitat = 64,
            experiencia = 87,
            reputacio = 90,
            habilitatsEspecials = emptyList(),
            equipament = listOf(
                Guerrer.Equipament.ESPASA,
                Guerrer.Equipament.LLANSA,
                Guerrer.Equipament.ARMADURA,
                Guerrer.Equipament.CASC
            ),
            rangMilitar = Guerrer.Rang.OFICIAL,
            debilitats = listOf(
                "astigmatism"
            ),
            historialBatalles = listOf(
                "Assalt de Lucasfort",
                "Campanya de East Annelle",
                "Setge de North Wadehaven",
                "Escaramussa de Sidtown"
            )
        )
    )
}