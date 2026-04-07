package cat.montilivi.dades

import cat.montilivi.dades.impl.ImplDaoDeGuerrerEnMemoria
import cat.montilivi.dades.interficies.IDaoDeGuerrer

object factoryDaoDeGuerrer
{
    enum class Origen { MEMORIA, JSON, SQLITE, ROOM, JDBC }

    fun creaDao(tipus: Origen): IDaoDeGuerrer {
        return when (tipus) {
            Origen.MEMORIA -> ImplDaoDeGuerrerEnMemoria()
            Origen.ROOM -> TODO("Retorna instància de GuerrerDaoRoom")
            Origen.JDBC -> TODO("Retorna instància de GuerrerDaoJDBC")
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
        }
    }
}