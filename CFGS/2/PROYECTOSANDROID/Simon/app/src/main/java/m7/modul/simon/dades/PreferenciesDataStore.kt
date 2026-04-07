package m7.modul.simon.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "preferencies_simon")

val NOM_JUGADOR = stringPreferencesKey("nom_jugador")
val TEMPS_ILUMINAT = longPreferencesKey("temps_iluminat")
val TEMPS_ENTRE_ILUMINACIONS = longPreferencesKey("temps_entre_iluminacions")

class PreferenciesDataStore(private val context: Context) {

    val preferencies = context.dataStore.data.map { prefs ->
        Triple(
            prefs[NOM_JUGADOR] ?: "Jugador",
            prefs[TEMPS_ILUMINAT] ?: 600L,
            prefs[TEMPS_ENTRE_ILUMINACIONS] ?: 200L
        )
    }

    suspend fun guardarNomJugador(nom: String) {
        context.dataStore.edit { prefs ->
            prefs[NOM_JUGADOR] = nom
        }
    }

    suspend fun guardarTempsIluminat(temps: Long) {
        context.dataStore.edit { prefs ->
            prefs[TEMPS_ILUMINAT] = temps
        }
    }

    suspend fun guardarTempsEntreIluminacions(temps: Long) {
        context.dataStore.edit { prefs ->
            prefs[TEMPS_ENTRE_ILUMINACIONS] = temps
        }
    }
}