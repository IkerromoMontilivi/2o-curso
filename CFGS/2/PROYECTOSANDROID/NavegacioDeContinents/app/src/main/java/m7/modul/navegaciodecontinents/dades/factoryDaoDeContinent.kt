package dades

import dades.interficies.IDaoDeContinent
import dades.Impl.implDaoDeContinentMemory

object factoryDaoDeContinent {
    enum class Origen { MEMORY, JSON, SQLITE, ROOM, JDBC }

    fun creaDao(tipus: Origen): IDaoDeContinent {
        return when (tipus) {
            Origen.MEMORY -> implDaoDeContinentMemory
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
            Origen.ROOM -> TODO()
            Origen.JDBC -> TODO()
        }
    }
}