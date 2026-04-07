package dades.interficies

import model.Continent


interface IDaoDeContinent {
    fun insereix (continent: Continent): Boolean
    fun actualitza (id: String, continent: Continent): Boolean
    fun elimina (id: String): Boolean
    fun obtenPerId (id: String): Continent?
    fun obtenTots (): List<Continent>
}