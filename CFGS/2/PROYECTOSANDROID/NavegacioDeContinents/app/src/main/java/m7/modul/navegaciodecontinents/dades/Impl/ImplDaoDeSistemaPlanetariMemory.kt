package dades.Impl

import dades.dadesgenerades.obtenLlistaSistemesPlanetaris
import dades.interficies.IDaoDeSistemaPlanetari
import model.SistemaPlanetari
//import net.datafaker.Faker

object implDaoDeSistemaPlanetariMemory : IDaoDeSistemaPlanetari {
/*
    fun CreaSistemaPlanetari(): SistemaPlanetari {
        var id = "S${dades.size}"
        val nom1 = listOf(
            "Orion", "Helios", "Draconis", "Aurora", "Zenith", "Nebula",
            "Altair", "Eclipse", "Astralis", "Galatea", "Solara", "Umbra"
        )

        val nom2 = listOf(
            "Prime", "Major", "Sigma", "Delta", "Epsilon", "Nova",
            "Core", "Zen", "Horizon", "Cluster", "Apex", "Station"
        )

        val nom = "${nom1.random()} ${nom2.random()}"
        val objecteCentral = objecteCentral.values().random()

        val numeroPlanetes = Random.nextInt(1, 10)
        var llistaPlanetes = mutableListOf<String>()
        for (i in 0..<numeroPlanetes) {
            val planeta = implDaoDePlanetaMemory.CreaPlaneta(id)
            llistaPlanetes.add(planeta.id)
        }

        val color = ColorDescomposat(
            vermell = Random.nextInt(0, 256),
            verd = Random.nextInt(0, 256),
            blau = Random.nextInt(0, 256)
        )

        val radiUA = Random.nextDouble(1.0, 80.0)
        val edatMilions = Random.nextDouble(100.0, 9000.0)


        var sistema = SistemaPlanetari(
            id = id,
            nom = nom,
            planetes = llistaPlanetes.toList(),
            foto = "https://picsum.photos/seed/${Faker().lorem().word()}/400/300",
            color = color,
            objecteCentral = objecteCentral,
            radiUnitatsAstronomiques = radiUA,
            edatMilionsAnys = edatMilions,
            numeroPlanetes = numeroPlanetes
        )
        dades.add(sistema)
        return sistema
    }
*/
    private val dades = obtenLlistaSistemesPlanetaris()

    override fun insereix(sistemaPlanetari: SistemaPlanetari): Boolean {
        var added = false
        if(!(sistemaPlanetari.id in dades.map { it.id })) {
            dades.add(sistemaPlanetari)
            added = true
        }
        return added
    }

    override fun actualitza(sistemaPlanetari: SistemaPlanetari): Boolean {
        var updated = false
        val index = dades.indexOfFirst { it.id == sistemaPlanetari.id }
        if(index != -1) {
            dades[index] = sistemaPlanetari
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

    override fun obtenPerId(id: String): SistemaPlanetari? {
        return dades.find { it.id == id }
    }

    override fun obtenTots(): List<SistemaPlanetari> {
        return dades
    }

}
