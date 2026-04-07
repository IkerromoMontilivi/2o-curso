package dades.interficies

import model.Planeta

interface IDaoDePlaneta {
    fun insereix (planeta: Planeta): Boolean
    fun actualitza (planeta: Planeta): Boolean
    fun elimina (id: String): Boolean
    fun obtenPerId (id: String): Planeta?
    fun obtenTots (): List<Planeta>

}