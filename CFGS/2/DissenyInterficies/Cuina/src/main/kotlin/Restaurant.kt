package org.example

import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
import org.example.Model.Comanda
import org.example.Model.Estadistiques
import org.example.Model.Ingredient
import org.example.Model.Plat
import kotlin.random.Random

class Restaurant : CoroutineScope {
    private val job = SupervisorJob()
    override val coroutineContext = job + Dispatchers.Default

    private val _estadistiques = MutableStateFlow(Estadistiques())
    val estadistiques: StateFlow<Estadistiques> = _estadistiques.asStateFlow()

    private val _megafonia = MutableSharedFlow<String>()
    val megafonia: SharedFlow<String> = _megafonia.asSharedFlow()

    fun rebreComanda(comanda: Comanda) {
        launch {
            _estadistiques.update { it.copy(platsEnElaboracio = it.platsEnElaboracio + comanda.plats.size) }
            try {
                withTimeout(comanda.tempsMaximEspera) {
                    try {
                        ServeiCuina.gestionaComanda(comanda)
                        _megafonia.emit("la comanda ${comanda.id} esta preparada per servir")
                        _estadistiques.update { it.copy(comandesServides = it.comandesServides + 1) }
                    } catch (e: IngredientCrematException) {
                        _estadistiques.update { it.copy(ingredientsCremats = it.ingredientsCremats + 1) }
                    } catch (e: PlatCaigutException) {
                        _estadistiques.update { it.copy(platsCaiguts = it.platsCaiguts + 1) }
                    }
                }
            } catch (e: TimeoutCancellationException) {
                println("Client impacient")
            } finally {
                _estadistiques.update { it.copy(platsEnElaboracio = it.platsEnElaboracio - comanda.plats.size) }
            }
        }
    }

    fun obrePortes(): Flow<Comanda> = flow {
        while (currentCoroutineContext().isActive) {
            val id = GeneradorTickets.generaNouId()
            val ingredients = listOf(
                Ingredient("Filet", 1000, TipusRecurs.BARBACOA),
                Ingredient("Patates", 500, TipusRecurs.FOGONS)
            )
            val plat = Plat("Plat $id", ingredients, 200)
            emit(Comanda(id, listOf(plat), 15000))
            delay(Random.nextLong(500, 2000))
        }
    }

    fun tancar() = job.cancel()
}