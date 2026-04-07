package dades.interficies

import model.SistemaPlanetari

interface IDaoDeSistemaPlanetari{
    fun insereix (sistemaPlanetari: SistemaPlanetari) : Boolean
    fun actualitza (sistemaPlanetari: SistemaPlanetari): Boolean
    fun elimina (id: String): Boolean
    fun obtenPerId (id: String): SistemaPlanetari?
    fun obtenTots (): List<SistemaPlanetari>
}