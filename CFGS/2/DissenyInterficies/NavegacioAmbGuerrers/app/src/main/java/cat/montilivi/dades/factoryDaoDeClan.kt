package cat.montilivi.dades

import cat.montilivi.dades.impl.ImplDaoDeClanEnMemoria
import cat.montilivi.dades.interficies.IDaoDeClan

object factoryDaoDeClan {
    enum class Origen { MEMORIA, JSON, SQLITE, ROOM, JDBC }

    fun creaDao(tipus: Origen): IDaoDeClan {
        return when (tipus) {
            Origen.MEMORIA -> ImplDaoDeClanEnMemoria()
            Origen.ROOM -> TODO("Retorna instància de GuerrerDaoRoom")
            Origen.JDBC -> TODO("Retorna instància de GuerrerDaoJDBC")
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
        }
    }
}