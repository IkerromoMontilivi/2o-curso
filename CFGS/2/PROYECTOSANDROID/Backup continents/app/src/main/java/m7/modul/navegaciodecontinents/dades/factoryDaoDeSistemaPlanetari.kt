package dades

import dades.interficies.IDaoDeSistemaPlanetari
import dades.Impl.implDaoDeSistemaPlanetariMemory

object factoryDaoDeSistemaPlanetari {
    enum class Origen { MEMORY, JSON, SQLITE, ROOM, JDBC }

    fun creaDao(tipus : Origen) : IDaoDeSistemaPlanetari{
        return when(tipus) {
            Origen.MEMORY -> implDaoDeSistemaPlanetariMemory
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
            Origen.ROOM -> TODO()
            Origen.JDBC -> TODO()
        }
    }
}