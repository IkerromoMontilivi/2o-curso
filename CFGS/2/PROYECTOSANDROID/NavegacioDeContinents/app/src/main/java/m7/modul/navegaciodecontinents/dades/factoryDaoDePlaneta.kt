package dades

import dades.interficies.IDaoDePlaneta
import dades.Impl.implDaoDePlanetaMemory
object factoryDaoDePlaneta {
    enum class Origen { MEMORY, JSON, SQLITE, ROOM, JDBC }

    fun creaDao(tipus : Origen) : IDaoDePlaneta{
        return when(tipus) {
            Origen.MEMORY -> implDaoDePlanetaMemory
            Origen.JSON -> TODO()
            Origen.SQLITE -> TODO()
            Origen.ROOM -> TODO()
            Origen.JDBC -> TODO()

        }
    }
}