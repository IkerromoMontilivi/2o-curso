package dades.Impl

import dades.dadesgenerades.obtenLlistaContinents
import dades.interficies.IDaoDeContinent
import model.Continent
//import net.datafaker.Faker

object implDaoDeContinentMemory : IDaoDeContinent {/*
    fun creaContinent(idPlaneta : String) : Continent{
        val noms = listOf(
            "Jonia",
            "Demacia",
            "Shurima",
            "Noxus",
            "Piltover",
            "Zaun",
            "Freljord",
            "Runaterra",
            "Kaldia",
            "Vastaya",
            "Ixtal",
            "Bilgewater",
            "Aurea",
            "Boreal",
            "Cimmeria",
            "Dorsal",
            "Elysia",
            "Thalas",
            "Orenda",
            "Valoria",
            "Nerath",
            "Zypher",
            "Myrr",
            "Illyria",
            "Tethys",
            "Sildra",
            "Kharon",
            "Vespera",
            "Luminis",
            "Obsidia",
            "Rime",
            "Sahara",
            "Praelia",
            "Cairn",
            "Erewhon"
        )

        var id = "C${dades.size}"
        val nom = noms.random()

        val area = Random.nextDouble(1000.0, 100000.0)
        val descripcio = " The majority of the continent looks like a " + Faker().location().nature()
        val historia = Faker().lorem().paragraphs(3).joinToString("\n")
        val elevacio = Random.nextDouble(0.0, 15000.0)
        val color = ColorDescomposat(
            vermell = Random.nextInt(0, 256),
            verd = Random.nextInt(0, 256),
            blau = Random.nextInt(0, 256)
        )
        val latitud = Random.nextDouble(-90.0, 90.0)
        val longitud = Random.nextDouble(-180.0, 180.0)

        val terraForma = Continent.TerraFormaDominant.values().random()
        val recursos: Set<Continent.TipusRecurs> = Continent.TipusRecurs.values()
            .toList()
            .shuffled()
            .take(Random.nextInt(1, 4))
            .toSet()

        val llistaPuntsInteres = mutableListOf<String>()
        val numPunts = Random.nextInt(1, 4)

        val generadorsDePunts = listOf(
            { "Pic de " + Faker().mountain().name() },
            { "Ruïnes de " + Faker().ancient().god() },
            { Faker().lorem().words(2).joinToString(" ") + " Crater" },
            { "El Gran Desert de " + Faker().address().cityName() }
        )

        for(i in 0..<numPunts){
            llistaPuntsInteres.add(generadorsDePunts.random().invoke())
        }

        var continent = Continent(
            id = id,
            nom = nom,
            planeta = idPlaneta,
            areaKm2 = area,
            descripcio = descripcio,
            historia = historia,
            elevacioMaximaMetres = elevacio.toInt(),
            foto = "https://picsum.photos/seed/${Faker().lorem().word()}/400/300",
            color = color,
            actividadSimicaFrequent = Random.nextBoolean(),
            latitudCentro = latitud,
            longitudCentro = longitud,
            terraFormaDominant = terraForma,
            recursos = recursos,
            puntsInteres = llistaPuntsInteres.toList()
        )
        dades.add(continent)
        return continent
    }
*/
    private val dades = obtenLlistaContinents()

    override fun insereix(continent: Continent): Boolean {
        var added = false
        if(!(continent.id in dades.map { it.id })) {
            dades.add(continent)
            added = true
        }
        return added
    }
    override fun actualitza(id: String, continent: Continent): Boolean {
        var updated = false
        val index = dades.indexOfFirst { it.id == continent.id }
        if(index != -1) {
            dades[index] = continent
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
    override fun obtenPerId(id: String): Continent? {
        return dades.find { it.id == id }
    }

    override fun obtenTots(): List<Continent> {
        return dades
    }




}