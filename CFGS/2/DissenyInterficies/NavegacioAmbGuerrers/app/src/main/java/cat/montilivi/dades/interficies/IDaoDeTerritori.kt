package cat.montilivi.dades.interficies
import cat.montilivi.model.Territori

interface IDaoDeTerritori {
    fun insereix(territori: Territori): Boolean
    fun actualitza(territori: Territori): Boolean
    fun elimina(id: String): Boolean
    fun obtenPerId(id: String): Territori?
    fun obtenTots(): List<Territori>
}