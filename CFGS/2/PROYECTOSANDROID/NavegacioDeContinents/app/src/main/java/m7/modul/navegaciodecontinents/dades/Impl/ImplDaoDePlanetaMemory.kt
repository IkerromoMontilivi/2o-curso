package dades.Impl


import dades.dadesgenerades.obtenLlistaPlanetes
import dades.interficies.IDaoDePlaneta
import model.Planeta
//import net.datafaker.Faker

object implDaoDePlanetaMemory : IDaoDePlaneta {
/*
    val Noms = listOf(
        "Virelia",
        "Calystron",
        "Tharion",
        "Aurevia",
        "Selvador",
        "Orphina",
        "Nerion",
        "Zyphora",
        "Luminara",
        "Castoria",
        "Dravida",
        "Eryndor",
        "Veltrax",
        "Fornalis",
        "Oberion",
        "Pyronis",
        "Xelvara",
        "Morvane",
        "Talandor",
        "Crynthia"
    )

    val AdjectiusFred = listOf(
        "Gelat",
        "Artic",
        "Gelid",
        "Nevos",
        "Ventos",
        "Congelat",
        "Frigic",
        "Borrascos",
        "Hinvernal",
        "Escarpat"
    )

    val AdjectiusCalents = listOf(
        "Fogos",
        "Escaldant",
        "Sofocant",
        "Brillant",
        "Infernal",
        "Abrasiu",
        "Roent",
        "Arid",
        "Flamejant",
        "Cremant"
    )

    val AdjectiusPetits = listOf(
        "Xic",
        "Reduit",
        "Minim",
        "Compacte",
        "Diminut",
        "Escas",
        "Minimale",
        "Petit",
        "Estret",
        "Minimor"
    )

    val AdjectiusGrans = listOf(
        "Gran",
        "Immense",
        "Enorme",
        "Vast",
        "Majestic",
        "Colossal",
        "Gigant",
        "Ampli",
        "Extens",
        "Monumental"
    )

    fun CreaPlaneta(idSistema : String) : Planeta {
        var id = "P${dades.size}"
        val temperatura = Random.nextInt(-200,201)
        var adjectiuTemperatura : String = ""
        if(temperatura < 0)
            adjectiuTemperatura = AdjectiusFred[Random.nextInt(0,AdjectiusFred.size)]
        else if (temperatura > 40)
            adjectiuTemperatura = AdjectiusCalents[Random.nextInt(0,AdjectiusCalents.size)]

        val radiKm = Random.nextInt(10000, 20000)
        var adjectiuMida : String = ""
        if(radiKm < 6000)
            adjectiuMida = AdjectiusPetits[Random.nextInt(0,AdjectiusPetits.size)]
        else if (radiKm > 50000)
            adjectiuMida = AdjectiusGrans[Random.nextInt(0,AdjectiusGrans.size)]

        val nom = (Noms[Random.nextInt(0,Noms.size)] + " " + adjectiuTemperatura + " " + adjectiuMida).trim()

        var conteAigua = false
        if(Random.nextInt(10) > 5)
            conteAigua = true
        val massa = Exponent(
            base = Random.nextDouble(1.00, 9.99),
            exponent = Random.nextInt(25, 26),
            unitats = "kg"
        )

        var acceleracio = ((6.67 * 10.00.pow(-11.00)) * massa.base * Math.pow(10.00, massa.exponent.toDouble())) / Math.pow(radiKm * 1000.00, 2.00)
        acceleracio = round(acceleracio * 100) / 100.0

        var color = ColorDescomposat(
            vermell = Random.nextInt(0, 256),
            verd = Random.nextInt(0, 256),
            blau = Random.nextInt(0, 256)
        )

        var numeroContinents = Random.nextInt(1, 8)
        var llistaContinents = mutableListOf<String>()
        for (i in 0..<numeroContinents) {
            val continent = implDaoDeContinentMemory.creaContinent(id)
            llistaContinents.add(continent.id)
        }

        var enumTemp : Planeta.TempPlaneta
        if(temperatura < 0)
            enumTemp = Planeta.TempPlaneta.Gelat
        else if (temperatura > 60)
            enumTemp = Planeta.TempPlaneta.Calent
        else
            enumTemp = Planeta.TempPlaneta.Templat

        var composicioAtmosfera : MutableSet<Planeta.Atoms> = mutableSetOf()
        var atomsPosibles = Planeta.Atoms.values().toList()
        composicioAtmosfera.add(atomsPosibles.random())
        composicioAtmosfera.add(atomsPosibles.random())

        var llistaDescobridor = mutableListOf<String>()
        val faker = Faker()
        val numeroDescobridor = Random.nextInt(1,4)
        for(i in 0..<numeroDescobridor){
            llistaDescobridor.add(faker.name().fullName())
        }

        val coloniesHumanes = Random.nextBoolean()

        var planeta = Planeta(
            id = id,
            nom = nom,
            sistemaAlQuePertany = idSistema,
            massa = massa,
            radiKm = radiKm,
            temperaturaMitjanaSuperficieCelsius = temperatura.toDouble(),
            tipusTemperatura = enumTemp,
            composicioAtmosfera = composicioAtmosfera.toList(),
            descubridors = llistaDescobridor.toList(),
            conteAigua = conteAigua,
            coloniesHumanes = coloniesHumanes,
            acceleracioGravetatSuperficieMetresPerSegonQuadrat = acceleracio,
            foto = "https://picsum.photos/seed/${Faker().lorem().word()}/400/300",
            color = color,
            continents = llistaContinents.toList()
        )
        dades.add(planeta)
        return planeta
    }
*/
    private val dades = obtenLlistaPlanetes()

    override fun insereix(planeta: Planeta): Boolean {
        var added = false
        if(!(planeta.id in dades.map { it.id })) {
            dades.add(planeta)
            added = true
        }
        return added
    }

    override fun actualitza(planeta: Planeta): Boolean {
        var updated = false
        val index = dades.indexOfFirst { it.id == planeta.id }
        if(index != -1) {
            dades[index] = planeta
            updated = true
        }
        return updated
    }

    override fun elimina(id: String): Boolean {
        var eliminat = false
        val index = dades.indexOfFirst { it.id == id }
        if (index != -1) {
            dades.removeAt(index)
            eliminat = true
        }
        return eliminat
    }

    override fun obtenPerId(id: String): Planeta? {
        return dades.find { it.id == id }
    }

    override fun obtenTots(): List<Planeta> {
        return dades
    }
}
