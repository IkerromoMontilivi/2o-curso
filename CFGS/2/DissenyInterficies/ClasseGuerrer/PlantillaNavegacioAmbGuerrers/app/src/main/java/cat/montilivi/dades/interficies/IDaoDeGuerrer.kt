package cat.montilivi.dades.interficies

import cat.montilivi.model.Guerrer

interface IDaoDeGuerrer {
    fun insereix(guerrer: Guerrer): Boolean
    fun actualitza(guerrer: Guerrer): Boolean
    fun elimina(id: String): Boolean
    fun obtenPerId(id: String): Guerrer?
    fun obtenTots(): List<Guerrer>

}