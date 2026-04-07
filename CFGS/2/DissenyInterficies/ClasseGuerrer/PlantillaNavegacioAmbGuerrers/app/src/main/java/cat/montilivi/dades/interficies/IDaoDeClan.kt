package cat.montilivi.dades.interficies
import cat.montilivi.model.Clan


interface IDaoDeClan {
    fun insereix(clan: Clan): Boolean
    fun actualitza(clan: Clan): Boolean
    fun elimina(id: String): Boolean
    fun obtenPerId(id: String): Clan?
    fun obtenTots(): List<Clan>
}