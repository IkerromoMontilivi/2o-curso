package m7.modul.piedrapapeltijeralagartospock.preferences

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences

val PLAYER_NAME = stringPreferencesKey("player_name")
val GAME_MODE = stringPreferencesKey("game_mode")
val ROUNDS_TO_WIN = intPreferencesKey("rounds_to_win")

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class PreferencesDataStore(private val context: Context) {

    fun playerNameFlow() = context.dataStore.data.map {
        it[PLAYER_NAME] ?: "Jugador"
    }

    fun gameModeFlow() = context.dataStore.data.map {
        it[GAME_MODE] ?: "CLASSIC"
    }

    fun roundsToWinFlow() = context.dataStore.data.map {
        it[ROUNDS_TO_WIN] ?: 3
    }

    suspend fun setPlayerName(name: String) {
        context.dataStore.edit {
            it[PLAYER_NAME] = name
        }
    }

    suspend fun setGameMode(mode: String) {
        context.dataStore.edit {
            it[GAME_MODE] = mode
        }
    }

    suspend fun setRoundsToWin(rounds: Int) {
        context.dataStore.edit {
            it[ROUNDS_TO_WIN] = rounds
        }
    }
}