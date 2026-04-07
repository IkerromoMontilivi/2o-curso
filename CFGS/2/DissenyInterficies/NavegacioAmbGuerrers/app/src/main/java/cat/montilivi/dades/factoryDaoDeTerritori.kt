package cat.montilivi.dades

import cat.montilivi.dades.impl.ImplDaoDeTerritoriEnMemoria
import cat.montilivi.dades.interficies.IDaoDeTerritori

object factoryDaoDeTerritori {
    enum class Origen { MEMORIA, JSON, SQLITE, ROOM, JDBC }

    fun creaDao(tipus: Origen): IDaoDeTerritori {
        return when (tipus) {
            Origen.MEMORIA -> ImplDaoDeTerritoriEnMemoria()
            Origen.ROOM -> TODO("Retorna instància de GuerrerDaoRoom")
            Origen.JDBC -> TODO("Retorna instància de GuerrerDaoJDBC")
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
        }
    }
}